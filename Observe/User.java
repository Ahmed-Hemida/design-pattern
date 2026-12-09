 package Observe;
public class User implements Observer {
    private final String name;
    User(String name){
        this.name = name;

    }
    @Override
    public void update(String event) {

        System.out.println(this.name + " : "+event);
        
    }

}
