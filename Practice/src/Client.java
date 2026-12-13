import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception{
        Socket ss = new Socket("localhost", 7777);

        BufferedReader in = new BufferedReader(new InputStreamReader(ss.getInputStream()));
        PrintWriter out = new PrintWriter(ss.getOutputStream(), true);
        Scanner scanner = new Scanner(System.in);

        String massege, response;

        while(true){
            response = null;
            System.out.print("Client : ");
            massege = scanner.nextLine();
            out.println(massege);

            response = in.readLine();
            System.out.println("Server : " + response);

            if(massege.equalsIgnoreCase("Quit")) break;
        }

        ss.close();
    }
}
