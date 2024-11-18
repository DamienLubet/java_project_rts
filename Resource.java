public class Resource {
    // Attributs de la ressource
    private final String name;  // Nom de la ressource (ex : Food, Wood)
    private int quantity; // Quantité disponible de la ressource

    // Constructeur
    public Resource(String name, int initialQuantity) {
        this.name = name;
        this.quantity = initialQuantity;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    // Méthodes pour gérer les ressources
    public void addQuantity(int amount) {
        if (amount < 0) {
            System.out.println("Erreur : Vous ne pouvez pas ajouter une quantité négative.");
            return;
        }
        quantity += amount;
    }

    public void removeQuantity(int amount) {
        if (amount > quantity) {
            System.out.println("Pas assez de " + name + " disponible. Réduction maximale appliquée.");
            quantity = 0; // On évite des quantités négatives.
        } else if (amount < 0) {
            System.out.println("Erreur : Vous ne pouvez pas retirer une quantité négative.");
        } else {
            quantity -= amount;
        }
    }

    @Override
    public String toString() {
        return "Resource: " + name + ", Quantity: " + quantity;
    }
}