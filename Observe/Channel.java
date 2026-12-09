package Observe;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

public class  Channel implements Subject {

    final private Hashtable<String, List<Observer>> observers = new Hashtable<>();

    Channel(String... topics) {
        for (String topic : topics) {
            this.observers.put(topic, new ArrayList<>());
        }

    }

    @Override
    public void addObserver(String topic, Observer observer) {
         List<Observer> users = observers.get(topic);
            if (users == null) {
                throw new IllegalArgumentException("Unknown topic: " + topic);
            }
            users.add(observer);

    }

    @Override
    public void removeObserver(String topic, Observer observer) {
        List<Observer> users = observers.get(topic);
        users.remove(observer);
    }

    @Override
    public void notifyObservers(String topic,String event) {
        List<Observer> list = observers.get(topic);
        for (Observer observer : list) {
            observer.update(event);
        }
    }
     
    public void notifyAllObservers(String event) {
            observers.values().stream()
                    .flatMap(List::stream)
                    .forEach(observer -> observer.update(event));
    }

}
