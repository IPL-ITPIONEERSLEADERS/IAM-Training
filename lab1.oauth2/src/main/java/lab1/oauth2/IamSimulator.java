package lab1.oauth2;

import java.util.*;

public class IamSimulator {
    // Simulated user store: username → {password, roles}
    private static final Map<String, User> USER_STORE = new HashMap<>();
    static {
        USER_STORE.put("alice", new User("pass123", Set.of("user")));
        USER_STORE.put("bob", new User("admin123", Set.of("admin")));
    }

    // Policy: role → allowed actions
    private static final Map<String, Set<String>> POLICIES = Map.of(
        "user", Set.of("read"),
        "admin", Set.of("read", "delete")
    );

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Username: ");
        String user = sc.nextLine();
        System.out.print("Password: ");
        String pwd = sc.nextLine();
        System.out.print("Action (read/delete): ");
        String action = sc.nextLine();

        if (authenticate(user, pwd)) {
            if (authorize(user, action)) {
                System.out.println("✅ Access granted: " + action);
            } else {
                System.out.println("❌ Access denied: insufficient privileges");
            }
        } else {
            System.out.println("❌ Authentication failed");
        }
    }

    private static boolean authenticate(String username, String password) {
        User u = USER_STORE.get(username);
        return u != null && u.password.equals(password);
    }

    private static boolean authorize(String username, String action) {
        Set<String> userRoles = USER_STORE.get(username).roles;
        for (String role : userRoles) {
            if (POLICIES.getOrDefault(role, Set.of()).contains(action)) {
                return true;
            }
        }
        return false;
    }

    static class User {
        String password;
        Set<String> roles;
        User(String pwd, Set<String> roles) {
            this.password = pwd;
            this.roles = roles;
        }
    }
}
