import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDate;
import java.time.LocalTime;


public class Server {

    public static void main(String[] args) throws IOException {

        ServerSocket ss = new ServerSocket(7777);
        System.out.println("Server is waiting ---");
        Socket socket = ss.accept();
        System.out.println("Server is connected");

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        String massage;

        while ((massage = in.readLine()) != null) {

            System.out.println("Client : " + massage);

            if (massage.equalsIgnoreCase("q"))
                break;

            else if (massage.equalsIgnoreCase("hi")) {
                out.println("hello, How are you??");
            } else if (massage.equalsIgnoreCase("date")) {
                String date = LocalDate.now().toString();
                out.println(date);
            } else if (massage.equalsIgnoreCase("time")) {
                String time = LocalTime.now().toString();
                out.println(time);
            } else {
                out.println("invalied");
            }
        }

        socket.close();
        ss.close();

    }
}



