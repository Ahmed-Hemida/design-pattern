
import filters.AFilter;
import filters.OtpFilter;
import filters.TokenFilter;
import filters.UsernameAndPasswordFilter;

public class ChainOfResponsibilityDesignPattern {
    public static void main(String[] args) {
    AFilter  first = linkFilters( new UsernameAndPasswordFilter(),new TokenFilter(),new OtpFilter()); 
    
     first.doFilter("user123", "Token:123") ;
    }

     public static AFilter linkFilters(AFilter first, AFilter... chain) {
        AFilter head = first;
        for (AFilter nextInChain: chain) {
            head.setNext(nextInChain);
            head = nextInChain;
        }
        return first;
    }

}
