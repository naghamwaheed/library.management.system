package library.management.system;


public class user {
 private final int id;
 private String name;
 private String role;

    public user(int id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name!=null && ! name.trim().isEmpty()){
        this.name = name;
        }
        else{
            System.out.println("try again");
        }
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        if(role.equalsIgnoreCase("student") || role.equalsIgnoreCase("teacher") )
        this.role = role;
    }

  
    public String dataOfUser() {
        return "user{" + "id=" + id + ", name=" + name + ", role=" + role + '}';
    }

    public int getId() {
        return id;
    }
    
    
 
}
