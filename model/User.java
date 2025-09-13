package model;

public class User {
    
    public enum Role {
        LIBRARIAN,
        MEMBER
    }

    private final String id;
    private String name;
    private Role role;

    public User(String id, String name, Role role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Role getRole() { return role; }

    @Override
    public String toString() {
        return "[" + id + "] " + name + " (" + role + ")";
    }
    
}

//package model;

// public class User {
//     private final String id;
//     private final String name;

//     public User(String id, String name) {
//         this.id = id;
//         this.name = name;
//     }

//     public String getId() { return id; }
//     public String getName() { return name; }

//     @Override
//     public String toString() {
//         return "[" + id + "] " + name;
//     }
// }

