package RTS.Game;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import RTS.Game.building.Building;
import RTS.Game.building.BuildingFactory;
import RTS.View.Observer;

public class GameManager implements Subject {

    private final Map map;
    private static GameManager instance;
    private final List<Building> buildings;
    private final List<Resident> residents;
    private final List<Resource> resources;
    private final List<Observer> observers;
    private Queue<Ticket> tickets = new LinkedList<>();
    private int numberResidents;
    private int numberWorkers;

    // Constructeur privé (Singleton)
    private GameManager(Map map) {
        this.map = map;
        this.buildings = new ArrayList<>();
        this.residents = new ArrayList<>();
        this.resources = initializeResources();
        this.observers = new ArrayList<>();
    }

    // Implémentation du Singleton
    public static GameManager getInstance(Map map) {
        if (instance == null) {
            instance = new GameManager(map);
        }
        return instance;
    }

    /* *********************************************************************
                               INITIALISATION
       ********************************************************************* */

    // Initialiser les ressources
    private List<Resource> initializeResources() {
        List<Resource> resources = new ArrayList<>();
        String[] names = {"Food", "Wood", "Iron", "Stone", "Coal", "Steel", "Cement", "Lumber", "Tools"};
        int[] quantities = {20, 20, 0, 10, 0, 0, 0, 0, 0};
        String[] icons = {
            "/Sprites/food.png", "/Sprites/wood.png", "/Sprites/iron.png",
            "/Sprites/stone.png", "/Sprites/coal.png", "/Sprites/steel.png", "/Sprites/cement.png", "/Sprites/lumber.png", "/Sprites/tools.png"
        };

        for (int i = 0; i < names.length; i++) {
            resources.add(new Resource(names[i], quantities[i], getClass().getResource(icons[i]).toExternalForm()));
        }

        return resources;
    }

    /* *********************************************************************
                                GESTION DES BÂTIMENTS
       ********************************************************************* */

    // Construire un bâtiment
    public Building build(String buildingName, int x, int y) {
        try {
            Building building = BuildingFactory.build(buildingName, x, y);
            if (building != null) {
                if(!enoughWorkers(building)){
                    throw new IllegalArgumentException("Pas assez de résidents au chômage pour travailler dans ce bâtiment");
                }

                map.addBuilding(building);                                      // Ajouter le bâtiment à la carte
                BuildingFactory.manageResources(building, resources);           // Si ajouté, déduire les ressources
                buildings.add(building);                                        // Si déduit, ajouter le bâtiment à la liste
                // NOTIFICATION
                Ticket ticket = new Ticket(Event.CONSTRUIRE_BATIMENT, building);
                tickets.add(ticket);

                notifyObserver();
                
                return building;
            }
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
        return null;
    }

    private boolean enoughWorkers(Building building) {
        if(building.getMinResident() + residents.size() < building.getMinWorker()){
            return false;
        }
        return true;
    }

    // Ajouter les résidents et travailleurs nécessaires à un bâtiment
    private void addRequiredResidentsAndWorkers(Building building) {
        while (building.getNumberResident() < building.getMinResident()) {
            addResidentToANewBuilding(building);
        }

        boolean workerAssigned = assignWorkerToBuilding(building);
        if(!workerAssigned){
            throw new IllegalArgumentException("Pas assez de résidents au chômage pour travailler dans ce bâtiment");
        }
    }

    // Assigner un résident comme travailleur à un bâtiment (si possible)
    private boolean assignWorkerToBuilding(Building building) {
        int count = 0;
        for (Resident resident : residents) {
            if (!resident.isWorking()) {
                count++;
            }
        }
        if (count < building.getMinWorker()) {
            return false;
        }

        count = 0;
        for (Resident resident : residents) {
            if( count >= building.getMinWorker()){
                break;
            }
            if (!resident.isWorking()) {
                resident.setWorkAt(building);
                building.addWorker(resident);
                numberWorkers++;
                count++;
            }
        }
        return true;
    }

    public void destructBuilding(Building building) {
        buildings.remove(building);
        map.removeBuilding(building);
        numberResidents -= building.getNumberResident();
        numberWorkers -= building.getNumberWorker();

        // NOTIFICATION
        Ticket ticket = new Ticket(Event.DETRUIRE_BATIMENT, building);
        tickets.add(ticket);
        notifyObserver();
    }

    public Building getBuildingAt(int x, int y) {
        if (x < 0 || x >= map.getWidth() || y < 0 || y >= map.getHeight()) {
            throw new IllegalArgumentException("Coordonnées en dehors des limites de la carte.");
        }
        return map.getBuildingAt(x, y);
    }

    /* *********************************************************************
                                GESTION DES RÉSIDENTS
       ********************************************************************* */
    public void addResidentToANewBuilding(Building building) {
        Resident resident = new Resident(null, building);
        building.addResident(resident);
        residents.add(resident);
        numberResidents++;
    }
    
    public void addResident(Building building) {
        if(building.getNumberResident() >= building.getMaxResident()){
            throw new IllegalArgumentException("Le bâtiment ne peut pas accueillir plus de " + building.getMaxResident() + " résidents");
        }
        Resident resident = new Resident(null, building);
        building.addResident(resident);

        residents.add(resident);
        numberResidents++;

        // NOTIFICATION
        Ticket ticket = new Ticket(Event.AJOUTER_RESIDENT, building);
        tickets.add(ticket);
        notifyObserver();
    }

    public void removeResident(Building building) {
        if(building.getNumberResident() <= building.getMinResident()){
            throw new IllegalArgumentException("Le bâtiment doit avoir au moins " + building.getMinResident() + " résidents");
        }
        Resident resident = building.getResidents().get(0);
        building.removeResident(resident);
        
        if(resident.isWorking()) {
            resident.getWork().removeWorker(resident);
        }
        residents.remove(resident);
        numberResidents--;
        // NOTIFICATION
        Ticket ticket = new Ticket(Event.ENLEVER_RESIDENTS, building);
        tickets.add(ticket);
        notifyObserver();
    }

    public void addWorker(Building work){
        if(work.getNumberWorker() >= work.getMaxWorker()){
            throw new IllegalArgumentException("Le bâtiment ne peut pas accueillir plus de " + work.getMaxWorker() + " travailleurs");
        }
        for(Resident resident : residents){
            if(!resident.isWorking()){
                work.addWorker(resident);
                // NOTIFICATION
                Ticket ticket = new Ticket(Event.ASSIGNER_TRAVAILLEUR_A_BATIMENT, work);
                tickets.add(ticket);
                notifyObserver();
                return;
            }
        }
    }
    
    public void removeWorker(Building work){
        if(work.getNumberWorker() <= work.getMinWorker()){
            throw new IllegalArgumentException("Le bâtiment doit avoir au moins " + work.getMinWorker() + " travailleurs");
        }
        Resident worker = work.getWorkers().get(0); // Assumes first worker is the one to remove
        work.removeWorker(worker);
        // NOTIFICATION
        Ticket ticket = new Ticket(Event.ENLEVER_TRAVAILLEUR, work);
        tickets.add(ticket);
        notifyObserver();
    }
    
    
    /* *********************************************************************
                        Mise à jour des ressources du jeu
       ********************************************************************* */

    public void update() {
        for(Resident resident : residents){
            resident.FoodConsumption(resources.get(0));
            Building work = resident.getWork();
            if(work != null && work.isBuilt()){
                work.production(resources);
            }
        }
        for(Building building : buildings){
            if(!building.isBuilt()){
                building.reduceTimeToBuild();
                if(building.isBuilt()){
                    addRequiredResidentsAndWorkers(building);
                    // NOTIFICATION
                    Ticket ticket = new Ticket(Event.FIN_CONSTRUCTION, building);
                    tickets.add(ticket);
                    notifyObserver();
                }
            }
        }
        // NOTIFICATION
        Ticket ticket = new Ticket(Event.MISE_A_JOUR, null);
        tickets.add(ticket);
        notifyObserver();
    }

    /* *********************************************************************
                                 OBSERVATEURS
       ********************************************************************* */

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObserver() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }

    /* *********************************************************************
                                  ACCESSEURS
       ********************************************************************* */

    public Map getMap() {
        return map;
    }

    public List<Building> getBuildings() {
        return buildings;
    }

    public List<Resident> getResidents() {
        return residents;
    }

    public List<Resource> getRessources() {
        return resources;
    }

    public int getNumberResidents() {
        return numberResidents;
    }

    public int getNumberWorkers() {
        return numberWorkers;
    }

    public Queue<Ticket> getTickets() {
        return tickets;
    }


}
