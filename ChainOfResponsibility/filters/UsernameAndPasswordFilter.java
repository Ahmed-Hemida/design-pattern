package filters;


public class UsernameAndPasswordFilter extends AFilter  {

    public boolean doFilter(String username, String password){

        return checkUsernamePasseord(username,password);

    }
    private boolean  checkUsernamePasseord(String username, String password){
         //get usern name form database 
        String user = "user123";
        String Pass = "pass:123" ; 

        if (username.equals(user)&&password.equals(Pass)
        ) {
                System.out.println("pass : "+getClass());

            return true;
        }
         
        return this.checkNext(username, password);
    }

}
