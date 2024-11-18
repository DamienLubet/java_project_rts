public class Inhabitant {
    // Attributs de l'habitant
    private final String name;        // Nom ou identifiant de l'habitant
    private boolean isWorker;   // Indique si l'habitant est un travailleur
    private Building home;      // Le bâtiment où l'habitant est logé

    // Constructeur
    public Inhabitant(String name, boolean isWorker, Building home) {
        this.name = name;
        this.isWorker = isWorker;
        this.home = home;
    }

    // Getters et setters
    public String getName() {
        return name;
    }

    public boolean isWorker() {
        return isWorker;
    }

    public void setWorker(boolean worker) {
        isWorker = worker;
    }

    public Building getHome() {
        return home;
    }

    public void setHome(Building home) {
        this.home = home;
    }

    // Méthode pour consommer de la nourriture
    public int consumeFood() {
        return 1; // Chaque habitant consomme une unité de nourriture par unité de temps
    }

    @Override
    public String toString() {
        return "Inhabitant{" +
                "name='" + name + '\'' +
                ", isWorker=" + isWorker +
                ", home=" + (home != null ? home.getName() : "None") +
                '}';
    }
}