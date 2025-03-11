package Tema1;

public interface UserRepository extends Repository<String, User> {
    User findUser(String username, String password);
}
