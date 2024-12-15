package RTS.Game;

import RTS.Resident;
import RTS.building.Building;
import RTS.building.BuildingFactory;
import RTS.Game.Event;

public class Ticket {
    private Event event;
    private Object object;

    public Ticket(Event event, Object object) {
        this.event = event;
        this.object = object;
    }

    public boolean validTicket(){
        if(event == Event.CONSTRUIRE_BATIMENT || event == Event.DETRUIRE_BATIMENT || event == Event.INFORMATION_BATIMENT){
            if(object instanceof Building){
                return true;
            }
        }
        if(event == Event.FIN_CONSTRUCTION){
            if(object instanceof Building){
                return true;
            }
        }

        if(event == Event.ASSIGNER_TRAVAILLEUR_A_BATIMENT || event == Event.ENLEVER_TRAVAILLEUR 
        || event == Event.ENLEVER_RESIDENTS || event == Event.AJOUTER_RESIDENT || event == Event.ENLEVER_RESIDENTS){ 
            if(object instanceof Building){
                return true;
            }
        }
        if(event == Event.MISE_A_JOUR){
            return true;
        }
        return false;
    }

    public Event getEvent() {
        return event;
    }

    public Object getObject() {
        return object;
    }

   



} 
