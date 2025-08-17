package Tema1;

import java.io.*;
import java.net.*;
import java.util.List;
import java.util.concurrent.*;
import com.google.gson.Gson;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Server {
    private static final int PORT = 12346;
    private static ExecutorService threadPool = Executors.newFixedThreadPool(10);

    private static SessionFactory sessionFactory;
    private static ExcursieService excursieService;

    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        sessionFactory = configuration.buildSessionFactory();

        ExcursieHibernateRepository excursieRepository = new ExcursieHibernateRepository(sessionFactory);
        excursieService = new ExcursieService(excursieRepository);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server pornit pe portul " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                threadPool.submit(new ClientHandler(clientSocket, excursieService));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static class ClientHandler implements Runnable {
        private Socket socket;
        private Gson gson = new Gson();
        private ExcursieService excursieService;

        public ClientHandler(Socket socket, ExcursieService excursieService) {
            this.socket = socket;
            this.excursieService = excursieService;
        }

        @Override
        public void run() {
            try (
                    BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()))
            ) {
                String line;
                while ((line = in.readLine()) != null) {
                    MyMessage message = gson.fromJson(line, MyMessage.class);
                    System.out.println("Mesaj primit: " + message.getContent());

                    List<Excursie> excursii = (List<Excursie>) excursieService.getAllExcursii();

                    MyMessage response = new MyMessage("Sunt " + excursii.size() + " excursii in baza de date.");
                    String jsonResp = gson.toJson(response);
                    out.write(jsonResp);
                    out.newLine();
                    out.flush();
                }
            } catch (IOException e) {
                System.out.println("Client deconectat.");
            }
        }
    }
}


