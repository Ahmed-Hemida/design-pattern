package Observe; 

public class ObserveDesignPattern {
    public static void main(String[] args) {

        Subject channel =   new Channel("sports","politics","entertainment" ,"Drama","fishon");

        Observer Ahmed = new User("Ahmed");
        Observer Abdo = new User("Abdo");
        Observer nada = new User("nada");
        Observer sayed = new User("sayed");
        Observer mohamed = new User("mohamed");
        Observer Ail = new User("Ail");
        Observer mona = new User("mona");

        channel.addObserver("sports",mohamed);
        channel.addObserver("sports",Ail);

        channel.addObserver("politics",Ahmed);
        channel.addObserver("politics",Abdo);
        channel.addObserver("politics",sayed);
        
        channel.addObserver("entertainment",sayed);
        channel.addObserver("entertainment",nada);
        channel.addObserver("Drama",mona);
        channel.addObserver("fishon",mona);
        channel.addObserver("fishon",nada);
        channel.addObserver("fishon",mohamed);

       
        channel.notifyObservers("fishon","{new collection now avalabe }");
        // channel.notifyAllObservers("channel");
        System.out.println("########################################################");
        channel.notifyObservers("politics","free Palsten");
        System.out.println("########################################################");
        channel.notifyObservers("sports","AH 2-0 zum");
    }

}
