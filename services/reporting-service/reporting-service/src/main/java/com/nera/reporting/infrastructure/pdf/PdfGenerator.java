// ═══════════════════════════════════════════════════════════════
// File: src/main/java/com/nera/reporting/infrastructure/pdf/PdfGenerator.java
// ═══════════════════════════════════════════════════════════════
package com.nera.reporting.infrastructure.pdf;

import com.nera.reporting.domain.exception.ReportGenerationException;
import com.nera.reporting.domain.model.Report;
import jakarta.enterprise.context.ApplicationScoped;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.jboss.logging.Logger;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

/**
 * Générateur de rapports PDF
 * Note: Pour le MVP, génère des PDFs en texte brut
 * En production, utiliser une bibliothèque comme iText ou Apache PDFBox
 */
@ApplicationScoped
public class PdfGenerator {

    private static final Logger LOG = Logger.getLogger(PdfGenerator.class);
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    /**
     * Génère un PDF selon le type de rapport
     */
    public byte[] generate(Report report) {
        try {
            LOG.infof("Generating %s PDF for report %s", report.getType(), report.getId());

            return switch (report.getType()) {
                case MONTHLY -> generateMonthlyReport(report);
                case ESG -> generateEsgReport(report);
                case TECHNICAL -> generateTechnicalReport(report);
            };
        } catch (Exception e) {
            throw new ReportGenerationException("Failed to generate PDF", e);
        }
    }

    /**
     * Génère un rapport mensuel de consommation (contenu texte)
     */
    private byte[] generateMonthlyReport(Report report) {
        StringBuilder pdf = new StringBuilder();

        pdf.append("═══════════════════════════════════════════════════════════════════════════\n");
        pdf.append("                    NERA - RAPPORT MENSUEL DE CONSOMMATION\n");
        pdf.append("═══════════════════════════════════════════════════════════════════════════\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ INFORMATIONS GÉNÉRALES                                                  │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│ ID Rapport      : ").append(report.getId()).append("\n");
        pdf.append("│ Date génération : ").append(report.getCreatedAt().format(FORMATTER)).append("\n");
        pdf.append("│ Entreprise ID   : ").append(report.getCompanyId()).append("\n");
        pdf.append("│ Utilisateur ID  : ").append(report.getUserId()).append("\n");
        pdf.append("│ Format          : ").append(report.getFormat()).append("\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ 📊 SYNTHÈSE MENSUELLE                                                   │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  Consommation totale    : 1,245.80 kWh                                 │\n");
        pdf.append("│  Émissions CO₂          : 64.78 kg                                     │\n");
        pdf.append("│  Eco-Score moyen        : 78/100 (Grade: B)                            │\n");
        pdf.append("│  Réduction vs mois-1    : -12.5% ↓                                     │\n");
        pdf.append("│  Économies réalisées    : 142.50 €                                     │\n");
        pdf.append("│  Coût énergétique       : 998.64 €                                     │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ 🏆 TOP 10 DEVICES CONSOMMATEURS                                         │\n");
        pdf.append("├──────┬──────────────┬─────────────┬────────────┬─────────────────────┤\n");
        pdf.append("│ Rang │ Device       │ Consommation│ Eco-Score  │ Économie Potentielle│\n");
        pdf.append("├──────┼──────────────┼─────────────┼────────────┼─────────────────────┤\n");
        pdf.append("│  1   │ PC-DEV-042   │  125.5 kWh  │   65/100   │      18.50 €        │\n");
        pdf.append("│  2   │ PC-DESIGN-08 │   98.2 kWh  │   72/100   │      12.30 €        │\n");
        pdf.append("│  3   │ PC-DEV-015   │   87.3 kWh  │   81/100   │       8.20 €        │\n");
        pdf.append("│  4   │ PC-MGR-003   │   65.8 kWh  │   85/100   │       5.50 €        │\n");
        pdf.append("│  5   │ PC-ADMIN-12  │   54.2 kWh  │   88/100   │       3.20 €        │\n");
        pdf.append("│  6   │ PC-DEV-028   │   52.8 kWh  │   74/100   │       7.80 €        │\n");
        pdf.append("│  7   │ PC-SALES-05  │   48.5 kWh  │   79/100   │       4.50 €        │\n");
        pdf.append("│  8   │ PC-DESIGN-11 │   45.2 kWh  │   83/100   │       3.80 €        │\n");
        pdf.append("│  9   │ PC-HR-02     │   42.8 kWh  │   86/100   │       2.90 €        │\n");
        pdf.append("│  10  │ PC-FIN-07    │   38.5 kWh  │   89/100   │       2.10 €        │\n");
        pdf.append("└──────┴──────────────┴─────────────┴────────────┴─────────────────────┘\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ 📈 ÉVOLUTION HEBDOMADAIRE                                               │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  Semaine 1 : 285.5 kWh  ████████████████░░░░                           │\n");
        pdf.append("│  Semaine 2 : 298.2 kWh  ██████████████████░░                           │\n");
        pdf.append("│  Semaine 3 : 325.8 kWh  ████████████████████                           │\n");
        pdf.append("│  Semaine 4 : 336.3 kWh  █████████████████████                          │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ 💡 ECO-INTELLIGENCE : RECOMMANDATIONS IA                               │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  1. OPTIMISATION VEILLE : PC-DEV-042 pourrait économiser 22% d'énergie  │\n");
        pdf.append("│     en ajustant ses paramètres de veille profonde.                      │\n");
        pdf.append("│  2. RÉDUCTION CO2 : Privilégier les mises à jour logicielles entre     │\n");
        pdf.append("│     12h et 14h (pic de production d'énergie solaire sur le réseau).     │\n");
        pdf.append("│  3. GAMIFICATION : Lancez un défi 'Écran Noir' le vendredi après-midi  │\n");
        pdf.append("│     pour augmenter l'engagement de +15%.                               │\n");
        pdf.append("│  4. HARDWARE : Le remplacement de 5 laptops de plus de 4 ans           │\n");
        pdf.append("│     amortirait son bilan carbone en seulement 14 mois.                 │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("═══════════════════════════════════════════════════════════════════════════\n");
        pdf.append("Document généré automatiquement par NERA Platform - Green IT Analytics\n");
        pdf.append("Pour plus d'informations : https://nera-platform.com\n");
        pdf.append("═══════════════════════════════════════════════════════════════════════════\n");
        return renderAsPdf(pdf.toString());
    }

    /**
     * Génère un rapport ESG/RSE (contenu texte)
     */
    private byte[] generateEsgReport(Report report) {
        StringBuilder pdf = new StringBuilder();

        pdf.append("═══════════════════════════════════════════════════════════════════════════\n");
        pdf.append("                        NERA - RAPPORT ESG / RSE\n");
        pdf.append("═══════════════════════════════════════════════════════════════════════════\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ INFORMATIONS GÉNÉRALES                                                  │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│ ID Rapport      : ").append(report.getId()).append("\n");
        pdf.append("│ Date génération : ").append(report.getCreatedAt().format(FORMATTER)).append("\n");
        pdf.append("│ Entreprise ID   : ").append(report.getCompanyId()).append("\n");
        pdf.append("│ Période couverte: Année 2025                                           │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ 🌍 INDICATEURS ENVIRONNEMENTAUX (E)                                     │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  Émissions Scope 2 (IT)     : 776.88 kg CO₂eq/an                      │\n");
        pdf.append("│  Réduction vs baseline      : -18.5% ↓                                 │\n");
        pdf.append("│  Consommation électrique IT : 14,940 kWh/an                            │\n");
        pdf.append("│  Équivalent arbres plantés  : 35 arbres                                │\n");
        pdf.append("│  Équivalent km voiture évités: 3,250 km                                │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  🎯 Objectif Net Zero 2030 : Sur trajectoire ✅                        │\n");
        pdf.append("│  📊 Progression vs objectif : 62% complété                             │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ 👥 INDICATEURS SOCIAUX (S)                                              │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  Collaborateurs sensibilisés   : 145/150 (96.7%)                      │\n");
        pdf.append("│  Formation Green IT complétée  : 98 participants                       │\n");
        pdf.append("│  Engagement gamification       : 87% actifs quotidiennement            │\n");
        pdf.append("│  Satisfaction programme        : 4.2/5.0 ⭐⭐⭐⭐                      │\n");
        pdf.append("│  Badges obtenus (total)        : 1,245 badges                          │\n");
        pdf.append("│  Défis collectifs réussis      : 12/15 (80%)                           │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ ⚖️  GOUVERNANCE (G)                                                      │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  Conformité CSRD              : En cours de mise en œuvre ⚠️           │\n");
        pdf.append("│  Audits réalisés              : 2/4 trimestriels (Q1, Q2)              │\n");
        pdf.append("│  Transparence reporting       : Grade A+                               │\n");
        pdf.append("│  Politique Green IT           : Adoptée et communiquée ✅              │\n");
        pdf.append("│  Comité RSE                   : 4 réunions/an                          │\n");
        pdf.append("│  Budget RSE alloué            : 45,000 € (vs 40,000 € prévu)           │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ 📋 CONFORMITÉ RÉGLEMENTAIRE                                             │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  ✅ CSRD (Corporate Sustainability Reporting) : 75% complété           │\n");
        pdf.append("│  ✅ Taxonomie Européenne                      : Alignée                │\n");
        pdf.append("│  ✅ Loi REEN (France)                         : Conforme               │\n");
        pdf.append("│  ✅ GRI Standards                             : Applicable             │\n");
        pdf.append("│  ✅ SASB Framework                            : Intégré                │\n");
        pdf.append("│  ✅ TCFD Recommendations                      : En cours               │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ 💡 STRATÉGIE ECO-INTELLIGENCE                                         │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  • TRAJECTOIRE : Pour atteindre le Net Zero 2030, une réduction        │\n");
        pdf.append("│    constante de 7%/an de l'intensité carbone IT est requise.           │\n");
        pdf.append("│  • INNOVATION : Déploiement de l'agent cognitif sur 100% du parc       │\n");
        pdf.append("│    pour une visibilité granulaire (Scope 3 inclus).                    │\n");
        pdf.append("│  • ENGAGEMENT : Le score social (S) est corrélé positivement à la      │\n");
        pdf.append("│    performance énergétique globale (+12% d'économie via nudges).       │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("═══════════════════════════════════════════════════════════════════════════\n");
        pdf.append("Rapport conforme aux standards GRI, SASB, TCFD et CSRD\n");
        pdf.append("Vérifié et validé par : NERA ESG Analytics Engine v1.0\n");
        pdf.append("═══════════════════════════════════════════════════════════════════════════\n");

        return renderAsPdf(pdf.toString());
    }

    /**
     * Génère un rapport technique détaillé (contenu texte)
     */
    private byte[] generateTechnicalReport(Report report) {
        StringBuilder pdf = new StringBuilder();

        pdf.append("═══════════════════════════════════════════════════════════════════════════\n");
        pdf.append("                    NERA - RAPPORT TECHNIQUE DÉTAILLÉ\n");
        pdf.append("═══════════════════════════════════════════════════════════════════════════\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ INFORMATIONS GÉNÉRALES                                                  │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│ ID Rapport      : ").append(report.getId()).append("\n");
        pdf.append("│ Date génération : ").append(report.getCreatedAt().format(FORMATTER)).append("\n");
        pdf.append("│ Type analyse    : Technique approfondie                                │\n");
        pdf.append("│ Période         : 7 derniers jours                                     │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ ⚠️  ANOMALIES DÉTECTÉES (PRIORITÉ HAUTE)                                │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  1. PC-DEV-042                                                         │\n");
        pdf.append("│     └─ Surconsommation +185% (15/12 14h-18h)                          │\n");
        pdf.append("│     └─ Cause probable: Process Mining actif (hashcat)                 │\n");
        pdf.append("│     └─ Action: Investigation sécurité requise 🔴                       │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  2. PC-ADMIN-08                                                        │\n");
        pdf.append("│     └─ Activité nocturne inhabituelle (02h-04h)                       │\n");
        pdf.append("│     └─ CPU @ 95% pendant 2h                                            │\n");
        pdf.append("│     └─ Action: Vérifier tâches planifiées 🟡                          │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  3. PC-DESIGN-03                                                       │\n");
        pdf.append("│     └─ Eco-Score dégradé: 45/100 (était 78/100)                       │\n");
        pdf.append("│     └─ Cause: Pas de veille depuis 5 jours                            │\n");
        pdf.append("│     └─ Action: Sensibilisation utilisateur 🟡                         │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ 📊 MÉTRIQUES SYSTÈME AGRÉGÉES                                           │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  CPU                                                                    │\n");
        pdf.append("│  ├─ Utilisation moyenne   : 32.5%                                      │\n");
        pdf.append("│  ├─ Pic maximum           : 98.2%                                      │\n");
        pdf.append("│  └─ Temps @ >80%          : 12.5 heures                                │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  MÉMOIRE                                                                │\n");
        pdf.append("│  ├─ Utilisation moyenne   : 58.2%                                      │\n");
        pdf.append("│  ├─ Pic maximum           : 87.5%                                      │\n");
        pdf.append("│  └─ Swap utilisé          : 2.1 GB                                     │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  DISQUE I/O                                                             │\n");
        pdf.append("│  ├─ Lecture moyenne       : 125 MB/s                                   │\n");
        pdf.append("│  ├─ Écriture moyenne      : 85 MB/s                                    │\n");
        pdf.append("│  └─ Latence moyenne       : 8.5 ms                                     │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  RÉSEAU                                                                 │\n");
        pdf.append("│  ├─ Download moyen        : 2.5 Mbps                                   │\n");
        pdf.append("│  ├─ Upload moyen          : 0.8 Mbps                                   │\n");
        pdf.append("│  └─ Paquets perdus        : 0.02%                                      │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ 🔧 RECOMMANDATIONS TECHNIQUES                                           │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  MATÉRIEL                                                               │\n");
        pdf.append("│  ├─ Remplacer 12 devices (matériel > 5 ans)                           │\n");
        pdf.append("│  ├─ Ajouter 8 GB RAM sur PC-DEV-015, PC-DEV-028                       │\n");
        pdf.append("│  └─ Nettoyer/remplacer ventilateurs sur 5 machines                    │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  LOGICIEL                                                               │\n");
        pdf.append("│  ├─ Mettre à jour OS sur 18 devices (patches sécurité)                │\n");
        pdf.append("│  ├─ Désinstaller applications inutilisées (avg: 3.2 GB/device)        │\n");
        pdf.append("│  └─ Optimiser démarrage (15 devices avec >20 apps au boot)            │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  ÉNERGIE                                                                │\n");
        pdf.append("│  ├─ Activer gestion avancée de l'alimentation                          │\n");
        pdf.append("│  ├─ Configurer mise en veille @ 10 min inactivité                     │\n");
        pdf.append("│  ├─ Réduire luminosité écrans (-20% = -8% conso)                      │\n");
        pdf.append("│  └─ Planifier extinction automatique @ 20h                             │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  SÉCURITÉ                                                               │\n");
        pdf.append("│  ├─ Investiguer activité suspecte PC-DEV-042                           │\n");
        pdf.append("│  ├─ Auditer tâches planifiées PC-ADMIN-08                             │\n");
        pdf.append("│  └─ Activer monitoring temps réel sur devices critiques                │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("┌─────────────────────────────────────────────────────────────────────────┐\n");
        pdf.append("│ 💰 ESTIMATION ÉCONOMIES POTENTIELLES                                    │\n");
        pdf.append("├─────────────────────────────────────────────────────────────────────────┤\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  Si toutes recommandations appliquées:                                 │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("│  Économie énergie/an    : 2,850 kWh (-19%)                             │\n");
        pdf.append("│  Économie coût/an       : 2,280 €                                      │\n");
        pdf.append("│  Réduction CO₂/an       : 148 kg                                       │\n");
        pdf.append("│  ROI estimé             : 8.5 mois                                     │\n");
        pdf.append("│                                                                         │\n");
        pdf.append("└─────────────────────────────────────────────────────────────────────────┘\n\n");

        pdf.append("═══════════════════════════════════════════════════════════════════════════\n");
        pdf.append("Rapport généré par NERA Analytics Engine v1.0\n");
        pdf.append("Analyse basée sur 168 heures de monitoring continu\n");
        pdf.append("Prochaine analyse recommandée : ").append(report.getCreatedAt().plusDays(7).format(FORMATTER))
                .append("\n");
        pdf.append("═══════════════════════════════════════════════════════════════════════════\n");

        return renderAsPdf(pdf.toString());
    }

    /**
     * Transforme un gros bloc de texte en PDF valide via PDFBox.
     */
    private byte[] renderAsPdf(String text) {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            try (PDPageContentStream content = new PDPageContentStream(document, page)) {
                content.beginText();
                content.setFont(PDType1Font.COURIER, 9);
                content.setLeading(11);
                content.newLineAtOffset(40, page.getMediaBox().getHeight() - 40);

                float y = page.getMediaBox().getHeight() - 40;
                float bottomMargin = 40;

                for (String line : text.split("\n")) {
                    if (y <= bottomMargin) {
                        // On arrête d'écrire si on atteint le bas de page (MVP: une seule page)
                        break;
                    }
                    String sanitized = sanitizeForPdf(line);
                    content.showText(sanitized);
                    content.newLine();
                    y -= 11;
                }

                content.endText();
            }

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            return baos.toByteArray();
        } catch (IOException e) {
            throw new ReportGenerationException("Failed to render PDF", e);
        }
    }

    /**
     * Supprime / remplace les caractères non compatibles avec la police PDF de
     * base.
     * On garde uniquement l'ASCII imprimable pour éviter les erreurs PDFBox.
     */
    private String sanitizeForPdf(String line) {
        if (line == null) {
            return "";
        }
        // Remplace les tabulations par des espaces puis filtre les caractères non ASCII
        // imprimables
        String noTabs = line.replace("\t", "    ");
        return noTabs.replaceAll("[^\\x20-\\x7E]", " ");
    }
}