package printer;

public class ScannerPrinter implements Printable, Scannable {
    private String model;
    private String location;

    public ScannerPrinter(String model, String location) {
        this.model = model;
        this.location = location;
    }

    @Override
    public void print(String document) {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│ [ScannerPrinter] " + model);
        System.out.println("│ 🖨️  Impression en cours...");
        System.out.println("│ Document: " + document);
        System.out.println("│ ✓ Impression terminée");
        System.out.println("└─────────────────────────────────────────┘");
    }

    @Override
    public void scan(String document) {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│ [ScannerPrinter] " + model);
        System.out.println("│ 📄 Numérisation en cours...");
        System.out.println("│ Document: " + document);
        System.out.println("│ ✓ Numérisation terminée");
        System.out.println("└─────────────────────────────────────────┘");
    }

    public void displayInfo() {
        System.out.println("\n=== Informations Imprimante ===");
        System.out.println("Type: Imprimante avec Scanner");
        System.out.println("Modèle: " + model);
        System.out.println("Localisation: " + location);
        System.out.println("Fonctionnalités: Impression, Numérisation");
        System.out.println("================================\n");
    }
}