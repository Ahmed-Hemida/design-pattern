package filters;


public abstract class AFilter {

    private AFilter next ;

    public abstract boolean doFilter(String userName, String Password);

    public boolean checkNext(String userName, String Password){
        System.out.println("not pass : "+getClass());

        if (next == null) {
            return  false;
            // throw new IllegalStateException("No next filter exists");
        }
        return next.doFilter(userName, Password);
    }

    public void setNext(AFilter next) {
        this.next = next;
    }


}
