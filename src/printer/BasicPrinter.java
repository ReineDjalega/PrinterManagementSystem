package printer;

public class BasicPrinter implements Printable {
    private String model;
    private String location;

    public BasicPrinter(String model, String location) {
        this.model = model;
        this.location = location;
    }

    @Override
    public void print(String document) {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│ [BasicPrinter] " + model);
        System.out.println("│ Impression en cours...");
        System.out.println("│ Document: " + document);
        System.out.println("│ Localisation: " + location);
        System.out.println("│ ✓ Impression terminée");
        System.out.println("└─────────────────────────────────────────┘");
    }

    public void displayInfo() {
        System.out.println("\n=== Informations Imprimante ===");
        System.out.println("Type: Imprimante Basique");
        System.out.println("Modèle: " + model);
        System.out.println("Localisation: " + location);
        System.out.println("Fonctionnalités: Impression uniquement");
        System.out.println("================================\n");
    }
}
