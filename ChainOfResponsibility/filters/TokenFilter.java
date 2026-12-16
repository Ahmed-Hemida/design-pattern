package filters;


public class TokenFilter extends AFilter  {

    public boolean doFilter(String username, String token){
        return checkToken(username,token);

    }
    private boolean  checkToken(String username, String token){
         //get usern name form database 
        String user = "user123";
        String tokenDb = "Token:123" ; 

        if (username.equals(user)&&token.equals(tokenDb)
        ) {
            System.out.println("pass : "+getClass());

            return true;
        }
         
        return this.checkNext(username, token);
    }

}
