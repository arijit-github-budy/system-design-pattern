package ChainOfResponsibility;

import java.util.ArrayList;
import java.util.List;

abstract class Middleware {
    private Middleware next;

    public static Middleware link(Middleware first, Middleware... chain) {
        Middleware head = first;

        for (Middleware nextInChain : chain) {
            head.next = nextInChain;
            head = nextInChain;
        }

        return first;
    }

    public abstract boolean check(String url, String token, String ip);

    protected boolean checkNext(String url, String token, String ip) {
        if (next == null) {
            return true;
        }

        return next.check(url, token, ip);
    }
}

// 2. Concrete Middleware: Rate Limiting
class ThrottlingMiddleware extends Middleware {
    private int requestLimit = 100;

    @Override
    public boolean check(String url, String token, String ip) {
        System.out.println("-> Checking Rate Limit for IP: " + ip);
        // Business Logic: Count requests from this IP
        return checkNext(url, token, ip);
    }
}

// 3. Concrete Middleware: IP Blacklist
class BlacklistMiddleware extends Middleware {
    List<String> ipLists = new ArrayList<>(List.of("10.0.0.1", "10.0.0.2", "10.0.0.3"));

    @Override
    public boolean check(String url, String token, String ip) {
        if (ip.contains(ip)) { // Malicious IP
            System.out.println("!!! BLOCKED: IP is Blacklisted.");
            return false; // Break the chain
        }
        System.out.println("-> IP check passed.");
        return checkNext(url, token, ip);
    }
}

// 4. Concrete Middleware: JWT Auth
class AuthMiddleware extends Middleware {
    @Override
    public boolean check(String url, String token, String ip) {
        if (!token.equals("secret_jwt_token")) {
            System.out.println("!!! UNAUTHORIZED: Invalid Token.");
            return false; // Break the chain
        }
        System.out.println("-> Token authenticated.");
        return checkNext(url, token, ip);
    }
}

public class Another {
    private Middleware middlewareChain;

    public void setMiddlewareChain(Middleware chain){
        this.middlewareChain = chain;
    }

    public void handleRequest(String url, String token, String ip){
        if(middlewareChain.check(url, token, ip)){
           System.out.println("=== SUCCESS: Access Granted to " + url + " ===\n");
        } else {
            System.out.println("=== REJECTED: Request Dropped ===\n");
        }
    }

    public static void main(String[] args) {
        Another server = new Another();

        // Chain Setup: Order Matters!
        // 1. Rate Limit -> 2. IP Blacklist -> 3. JWT Auth
        Middleware pipeline =  Middleware.link(
            new ThrottlingMiddleware(),
            new BlacklistMiddleware(),
            new AuthMiddleware()
        );

        System.out.println(pipeline);

        server.setMiddlewareChain(pipeline);

        // Test Case 1: All Good
        server.handleRequest("/api/v1/data", "secret_jwt_token", "192.168.1.1");

        // Test Case 2: Blacklisted IP
        server.handleRequest("/api/v1/delete", "secret_jwt_token", "10.0.0.1");

        // Test Case 3: Wrong Token
        server.handleRequest("/api/v1/data", "wrong_token", "192.168.1.1");
    }
}
