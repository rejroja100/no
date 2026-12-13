import java.io.*;
import java.net.*;
import java.time.LocalDate;

public class Server {
    public static void main(String[] args) throws IOException{

        ServerSocket ss = new ServerSocket(7777);
        System.out.println("Server is waiting for the client...");
        Socket s1 = ss.accept();
        System.out.println("Server is connected to the Client");

        BufferedReader in = new BufferedReader(new InputStreamReader(s1.getInputStream()));
        PrintWriter out = new PrintWriter(s1.getOutputStream(), true);

        String massage;

        while((massage = in.readLine()) != null){
            System.out.println("Client : " + massage);

            if(massage.equalsIgnoreCase("hi")){
                out.println("Hello");
            }
            else if(massage.equalsIgnoreCase("date")){
                String date = LocalDate.now().toString();
                out.println(date);
            }

            else if(massage.equalsIgnoreCase("quit")){
                out.println("Quit");
                break;
            }
            else {
                out.println("Unknown inputs");
            }
        }

        s1.close();
        ss.close();
    }
}
