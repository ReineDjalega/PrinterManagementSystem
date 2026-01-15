import printer.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════╗");
        System.out.println("║  SYSTÈME DE GESTION D'IMPRIMANTES                ║");
        System.out.println("║  Respect du Principe de Ségrégation d'Interfaces ║");
        System.out.println("╚═══════════════════════════════════════════════════╝\n");

        // Création des différentes imprimantes
        BasicPrinter basicPrinter = new BasicPrinter("HP LaserJet 1020", "Bureau A - Étage 1");
        MultiFunctionPrinter multiFunctionPrinter = new MultiFunctionPrinter(
                "Canon PIXMA MX920", "Salle de réunion", true
        );
        ScannerPrinter scannerPrinter = new ScannerPrinter(
                "Epson WorkForce", "Bureau B - Étage 2"
        );

        // Test de l'imprimante basique
        System.out.println("\n>>> TEST IMPRIMANTE BASIQUE <<<");
        basicPrinter.displayInfo();
        basicPrinter.print("Rapport_Mensuel.pdf");

        // Test de l'imprimante multifonction
        System.out.println("\n>>> TEST IMPRIMANTE MULTIFONCTION <<<");
        multiFunctionPrinter.displayInfo();
        multiFunctionPrinter.print("Contrat_Client.pdf");
        multiFunctionPrinter.scan("Document_Identite.jpg");
        multiFunctionPrinter.fax("Facture_2024.pdf", "+33 1 23 45 67 89");

        // Test de l'imprimante avec scanner
        System.out.println("\n>>> TEST IMPRIMANTE AVEC SCANNER <<<");
        scannerPrinter.displayInfo();
        scannerPrinter.print("Présentation.pptx");
        scannerPrinter.scan("Photo_Equipe.png");

        // Démonstration ISP
        System.out.println("\n>>> DÉMONSTRATION ISP <<<");
        demonstrateISP();

        // Test polymorphisme - toutes les imprimantes peuvent imprimer
        System.out.println("\n>>> TEST POLYMORPHISME - IMPRESSION <<<");
        List<Printable> allPrinters = new ArrayList<>();
        allPrinters.add(basicPrinter);
        allPrinters.add(multiFunctionPrinter);
        allPrinters.add(scannerPrinter);

        System.out.println("Impression d'un document sur toutes les imprimantes:");
        for (Printable printer : allPrinters) {
            printer.print("Document_Test.txt");
        }

        // Test - seulement les imprimantes avec scanner
        System.out.println("\n>>> TEST - NUMÉRISATION (uniquement avec scanner) <<<");
        List<Scannable> scannablePrinters = new ArrayList<>();
        scannablePrinters.add(multiFunctionPrinter);
        scannablePrinters.add(scannerPrinter);
        // basicPrinter ne peut PAS être ajouté car il n'implémente pas Scannable

        System.out.println("Numérisation sur les imprimantes compatibles:");
        for (Scannable scanner : scannablePrinters) {
            scanner.scan("Archive_2024.pdf");
        }

        // Test - seulement les imprimantes avec fax
        System.out.println("\n>>> TEST - FAX (uniquement multifonction) <<<");
        List<Faxable> faxablePrinters = new ArrayList<>();
        faxablePrinters.add(multiFunctionPrinter);
        // Seule la multifonction peut envoyer des fax

        System.out.println("Envoi de fax:");
        for (Faxable fax : faxablePrinters) {
            fax.fax("Urgent_Document.pdf", "+33 6 78 90 12 34");
        }

        System.out.println("\n╔═══════════════════════════════════════════════════╗");
        System.out.println("║  FIN DU PROGRAMME                                 ║");
        System.out.println("╚═══════════════════════════════════════════════════╝");
    }

    private static void demonstrateISP() {
        System.out.println("Le principe ISP est respecté car:");
        System.out.println("1. BasicPrinter implémente UNIQUEMENT Printable");
        System.out.println("2. ScannerPrinter implémente Printable + Scannable");
        System.out.println("3. MultiFunctionPrinter implémente Printable + Scannable + Faxable");
        System.out.println("4. Chaque classe a SEULEMENT les méthodes dont elle a besoin");
        System.out.println("5. Pas de méthodes vides ou d'exceptions NotSupported\n");

        System.out.println("✓ BasicPrinter n'est PAS obligée d'implémenter scan() ou fax()");
        System.out.println("✓ Chaque interface est petite et spécialisée");
        System.out.println("✓ Les classes n'ont que les responsabilités nécessaires\n");
    }
}