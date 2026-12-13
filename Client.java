import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    
    public static void main(String[] args) throws IOException{
        Socket socket = new Socket("localhost", 7777);

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            
            String massage, response;

            System.out.print("Client : ");

            massage = scanner.nextLine();
            out.println(massage);

            response = in.readLine();
            System.out.println("Server : " + response);
            
            if(massage.equalsIgnoreCase("q")) break;
        }
    }
}
