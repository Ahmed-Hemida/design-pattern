package filters;


public class OtpFilter extends AFilter  {

    public boolean doFilter(String username, String otp){
        return checkOtp(username,otp);

    }
    private boolean  checkOtp(String username, String otp){
         //get usern name form database 
        String user = "user123";
        String dbOtp = "otp:123" ; 

        if (username.equals(user)&&otp.equalsIgnoreCase(dbOtp)
        ) {
            System.out.println("pass : "+getClass());

            return true;
        }
         
        return this.checkNext(username, otp);
    }

}
