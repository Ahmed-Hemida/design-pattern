 package Observe;
public interface Subject {
    void addObserver(String topic,Observer observer);
    void removeObserver(String topic,Observer observer);
    void notifyObservers(String topic,String event);

}
