package RTS.Game;

public enum Event {

    CONSTRUIRE_BATIMENT("Construire un bâtiment", "1"),
    DETRUIRE_BATIMENT("Détruire un bâtiment", "2"),
    AJOUTER_RESIDENT("Ajouter un résident", "3"),
    ASSIGNER_TRAVAILLEUR_A_BATIMENT("Assigner un résident comme travailleur à un bâtiment", "4"),
    ENLEVER_RESIDENTS("Enlever les résidents d'un bâtiment", "5"),
    ENLEVER_TRAVAILLEUR("Enlever un travailleur d'un bâtiment", "6"),
    INFORMATION_BATIMENT("Information sur un bâtiment", "7"),
    MISE_A_JOUR("Mise à jour", "8"),
    FIN_CONSTRUCTION("Fin de construction", "9");
    

    private final String text;
    private final String id;

    Event(String text, String id) {
        this.text = text;
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public String getId() {
        return id;
    }

    public static Event eventById(String id) {
        for (Event event : Event.values()) {
            if (event.id.equals(id)) {
                return event;
            }
        }
        throw new IllegalArgumentException("No event found with ID: " + id);
    }

}
