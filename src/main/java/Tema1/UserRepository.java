package Tema1;

public interface UserRepository {
    User findUser(String username, String password);
}
