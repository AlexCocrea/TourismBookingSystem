package Tema1;

import java.io.*;
import java.net.*;
import com.google.gson.Gson;

public class Client {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 12346;

    public static void main(String[] args) {
        try (
                Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
                BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))
        ) {
            Gson gson = new Gson();

            MyMessage msg = new MyMessage("Salut de la client Java!");
            out.write(gson.toJson(msg));
            out.newLine();
            out.flush();

            String line;
            while ((line = in.readLine()) != null) {
                if (line.trim().isEmpty())
                    continue;
                MyMessage response = gson.fromJson(line, MyMessage.class);
                System.out.println("Raspuns de la server: " + response.getContent());
                break;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
