//package Tema1;
//
//import java.sql.Connection;
//import java.sql.SQLException;
//import java.util.List;
//
//public class Main {
//    public static void main(String[] args) {
//        try (Connection connection = ConnectionManager.getConnection()) {
//            if (connection != null) {
//                System.out.println("Conectat!");
//                LoggerManager.log("Conectat la baza de date!");
//
////                UserRepository userRepository = new UserRepository();
////                User user = new User("admin2", "parola1234");
////
////                userRepository.save(user);
////                List<User> users = (List<User>) userRepository.findAll();
//                for (User u : users) {
//                    System.out.println("Username: " + u.getUsername() + ", Parola: " + u.getPassword());
//                }
//            }
//        }catch (SQLException e) {
//            e.printStackTrace();
//            LoggerManager.log("Eroare la conectarea la baza de date: " + e.getMessage());
//        }
//
//    }
//}
//
