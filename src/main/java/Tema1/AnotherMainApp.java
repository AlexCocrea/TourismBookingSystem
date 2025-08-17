package Tema1;

import com.google.gson.Gson;
import javafx.application.Application;
import javafx.stage.Stage;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.io.*;
import java.net.*;

public class AnotherMainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();


        UserRepository userRepository = new UserRepository();
        ExcursieHibernateRepository excursieRepository = new ExcursieHibernateRepository(sessionFactory);
        UserService userService = new UserService(userRepository);
        ExcursieService excursieService = new ExcursieService(excursieRepository);

        LoginView loginView = new LoginView(userService, excursieService);
        loginView.start(primaryStage);

        new Thread(this::runClient).start();
    }

    public static void main(String[] args) {
        launch(args);
    }

    private void runClient() {
        try (Socket socket = new Socket("localhost", 12346);
             BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            Gson gson = new Gson();

            MyMessage msg = new MyMessage("Salut de la clientul 2 Java!");
            String json = gson.toJson(msg);
            out.write(json);
            out.newLine();
            out.flush();

            String responseLine;
            while ((responseLine = in.readLine()) != null) {
                if (responseLine.trim().isEmpty())
                    continue;
                MyMessage response = gson.fromJson(responseLine, MyMessage.class);
                System.out.println("Raspuns de la server: " + response.getContent());
                break;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
