package RTS.Model;

import RTS.View.Observer;

public interface Subject {
    void attach ( Observer observer );
    void detach ( Observer observer );
    void notifyObserver();
    }
