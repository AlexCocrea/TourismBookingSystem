package Tema1;

public class User implements BEntity <String>{
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getId(){
        return username;
    }
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
