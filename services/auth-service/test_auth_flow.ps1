$ErrorActionPreference = "Stop"
$BaseUrl = "http://localhost:8081/api/v1/auth"
$Timestamp = Get-Date -Format "yyyyMMddHHmmss"
$Email = "testuser_$Timestamp@nera.com"
$Password = "password123"

function Invoke-ApiRequest {
    param (
        [string]$Method,
        [string]$Url,
        [hashtable]$Headers = @{},
        [object]$Body = $null
    )
    try {
        $params = @{
            Method = $Method
            Uri = $Url
            Headers = $Headers
            ContentType = "application/json"
        }
        if ($Body) {
            $params.Body = ($Body | ConvertTo-Json -Depth 10)
        }
        
        $response = Invoke-RestMethod @params
        Write-Host "[$Method] $Url - SUCCESS" -ForegroundColor Green
        return $response
    } catch {
        Write-Host "[$Method] $Url - FAILED" -ForegroundColor Red
        Write-Host $_.Exception.Message
        if ($_.Exception.Response) {
             # Read the error stream directly
            $reader = New-Object System.IO.StreamReader $_.Exception.Response.GetResponseStream()
            $errorBody = $reader.ReadToEnd()
            Write-Host "Response Body: $errorBody"
        }
        exit 1
    }
}

Write-Host "--- Starting Auth Service E2E Test ---" -ForegroundColor Cyan

# 1. Register
Write-Host "`n1. Testing Registration..."
$RegisterBody = @{
    email = $Email
    password = $Password
    firstName = "Test"
    lastName = "User"
    companyName = "TestCompany_$Timestamp"
}
$RegisterResponse = Invoke-ApiRequest -Method "POST" -Url "$BaseUrl/register" -Body $RegisterBody
$UserId = $RegisterResponse.id
Write-Host "Registered User ID: $UserId"

# 2. Login
Write-Host "`n2. Testing Login..."
$LoginBody = @{
    email = $Email
    password = $Password
}
$LoginResponse = Invoke-ApiRequest -Method "POST" -Url "$BaseUrl/login" -Body $LoginBody
$AccessToken = $LoginResponse.accessToken
$RefreshToken = $LoginResponse.refreshToken
$ApiKey = $LoginResponse.user.apiKey

Write-Host "Login Successful."
Write-Host "Access Token received."
Write-Host "Refresh Token received."
Write-Host "API Key: $ApiKey"

# 3. Validate Token
Write-Host "`n3. Testing Token Validation..."
$AuthHeaders = @{
    Authorization = "Bearer $AccessToken"
}
$ValidateResponse = Invoke-ApiRequest -Method "GET" -Url "$BaseUrl/validate" -Headers $AuthHeaders
if ($ValidateResponse.valid -eq $true) {
    Write-Host "Token is VALID" -ForegroundColor Green
} else {
    Write-Host "Token is INVALID" -ForegroundColor Red
    exit 1
}

# 4. Get User Profile (Me)
Write-Host "`n4. Testing Get Profile (/me)..."
$MeResponse = Invoke-ApiRequest -Method "GET" -Url "$BaseUrl/me" -Headers $AuthHeaders
if ($MeResponse.email -eq $Email) {
    Write-Host "Profile retrieved successfully for $Email" -ForegroundColor Green
} else {
    Write-Host "Profile email mismatch!" -ForegroundColor Red
    exit 1
}

# 5. Validate API Key
Write-Host "`n5. Testing API Key Validation..."
$ApiKeyHeaders = @{
    "X-API-Key" = $ApiKey
}
$ApiKeyResponse = Invoke-ApiRequest -Method "GET" -Url "$BaseUrl/validate-api-key" -Headers $ApiKeyHeaders
if ($ApiKeyResponse.valid -eq $true) {
    Write-Host "API Key is VALID" -ForegroundColor Green
} else {
    Write-Host "API Key is INVALID" -ForegroundColor Red
    exit 1
}

# 6. Refresh Token
Write-Host "`n6. Testing Token Refresh..."
$RefreshBody = @{
    refreshToken = $RefreshToken
}
$RefreshResponse = Invoke-ApiRequest -Method "POST" -Url "$BaseUrl/refresh" -Body $RefreshBody
if ($RefreshResponse.accessToken) {
    Write-Host "Token Refreshed Successfully" -ForegroundColor Green
} else {
    Write-Host "Token Refresh Failed" -ForegroundColor Red
    exit 1
}

Write-Host "`n--- All Tests Passed Successfully! ---" -ForegroundColor Cyan
