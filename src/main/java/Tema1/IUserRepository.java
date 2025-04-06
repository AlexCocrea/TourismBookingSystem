package Tema1;

public interface IUserRepository extends Repository<String, User>{
    User findUser(String username, String password);
}
