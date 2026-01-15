package printer;

public class MultiFunctionPrinter implements Printable, Scannable, Faxable {
    private String model;
    private String location;
    private boolean isNetworkConnected;

    public MultiFunctionPrinter(String model, String location, boolean isNetworkConnected) {
        this.model = model;
        this.location = location;
        this.isNetworkConnected = isNetworkConnected;
    }

    @Override
    public void print(String document) {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│ [MultiFunctionPrinter] " + model);
        System.out.println("│ 🖨️  Impression en cours...");
        System.out.println("│ Document: " + document);
        System.out.println("│ Localisation: " + location);
        System.out.println("│ ✓ Impression haute qualité terminée");
        System.out.println("└─────────────────────────────────────────┘");
    }

    @Override
    public void scan(String document) {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│ [MultiFunctionPrinter] " + model);
        System.out.println("│ 📄 Numérisation en cours...");
        System.out.println("│ Document: " + document);
        if (isNetworkConnected) {
            System.out.println("│ Sauvegarde réseau: activée");
        }
        System.out.println("│ ✓ Numérisation terminée");
        System.out.println("└─────────────────────────────────────────┘");
    }

    @Override
    public void fax(String document, String phoneNumber) {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│ [MultiFunctionPrinter] " + model);
        System.out.println("│ 📠 Envoi de fax en cours...");
        System.out.println("│ Document: " + document);
        System.out.println("│ Destinataire: " + phoneNumber);
        System.out.println("│ ✓ Fax envoyé avec succès");
        System.out.println("└─────────────────────────────────────────┘");
    }

    public void displayInfo() {
        System.out.println("\n=== Informations Imprimante ===");
        System.out.println("Type: Imprimante Multifonction");
        System.out.println("Modèle: " + model);
        System.out.println("Localisation: " + location);
        System.out.println("Réseau: " + (isNetworkConnected ? "Connectée" : "Non connectée"));
        System.out.println("Fonctionnalités: Impression, Numérisation, Fax");
        System.out.println("================================\n");
    }
}