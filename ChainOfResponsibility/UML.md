 
 # Chain of Responsibility UML

```mermaid
classDiagram
    class ChainOfResponsibilityDesignPattern {
        +main(String[] args)
        +link(AFilter first, AFilter... chain) AFilter
    }

    class AFilter {
        <<abstract>>
        -AFilter next
        +doFilter(String username, String value) boolean
        +checkNext(String username, String value) boolean
        +setNext(AFilter next) void
    }

    class UsernameAndPasswordFilter {
        +doFilter(String username, String password) boolean
        -checkUsernamePassword(String username, String password) boolean
    }

    class TokenFilter {
        +doFilter(String username, String token) boolean
        -checkToken(String username, String token) boolean
    }

    class OtpFilter {
        +doFilter(String username, String otp) boolean
        -checkOtp(String username, String otp) boolean
    }

    ChainOfResponsibilityDesignPattern ..> AFilter : creates and links
    AFilter <|-- UsernameAndPasswordFilter
    AFilter <|-- TokenFilter
    AFilter <|-- OtpFilter
    AFilter --> AFilter : next filter
```
## UML sequence diagram

The following sequence shows the current call:

```mermaid
sequenceDiagram
    actor Client
    participant Main as Server
    participant Username as UsernameAndPasswordFilter
    participant Token as TokenFilter
    participant OTP as OtpFilter

    Client->>Main: main()
    Main->>Main: link(Username, Token, OTP)
    Main->>Username: doFilter("user123", "Token:1234")
    Username->>Username: Check username and password
    Username-->>Username: Authentication fails
    Username->>Token: checkNext("user123", "Token:1234")
    Token->>Token: Check username and token
    Token-->>Token: Authentication succeeds
    Token-->>OTP: checkNext("user123", "Token:1234")

    Token->>Main: true
    Main-->>Client: Request accepted

    
```


## Filter chain

```text
UsernameAndPasswordFilter
          |
          v
     TokenFilter
          |
          v
       OtpFilter
```

## Pattern

This system uses the **Chain of Responsibility** design pattern. Each filter
tries to handle the request. If it cannot handle it, the request is passed to
the next filter in the chain.

