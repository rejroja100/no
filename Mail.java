import java.io.*;
import java.util.Base64;
import javax.net.ssl.*;

class Mail {

    static PrintWriter out;
    static BufferedReader in;

    public static void main(String[] args) throws Exception {

        String user = "rejwoan.mrp@gmail.com";
        String pass = "hlxcujjkyvslmhal";   // Gmail App Password
        String to   = "rejwoan.cse@gmail.com";

        // Gmail wants the username and password in Base64
        String username = Base64.getEncoder().encodeToString(user.getBytes());
        String password = Base64.getEncoder().encodeToString(pass.getBytes());

        // Connect to Gmail
        SSLSocket s = (SSLSocket) SSLSocketFactory.getDefault().createSocket("smtp.gmail.com", 465);
        out = new PrintWriter(s.getOutputStream(), true);   // true = send immediately
        in = new BufferedReader(new InputStreamReader(s.getInputStream()));

        readReply();                          // greeting from server

        send("EHLO smtp.gmail.com");
        readReply();

        send("AUTH LOGIN");
        readReply();
        send(username);
        readReply();
        send(password);
        readReply();

        send("MAIL FROM:<" + user + ">");
        readReply();
        send("RCPT TO:<" + to + ">");
        readReply();

        send("DATA");
        readReply();

        send("From: " + user);
        send("To: " + to);
        send("Subject: Email test");
        send("");                             // empty line = headers end, message starts
        send("THIS IS A TEST EMAIL. THANK YOU");
        send(".");                            // a single dot ends the message
        readReply();

        send("QUIT");
        readReply();

        s.close();
    }

    // Sends one line to the server
    static void send(String text) {
        out.print(text + "\r\n");
        out.flush();
        System.out.println("CLIENT: " + text);
    }

    // Reads the server's reply and prints it
    static void readReply() throws Exception {
        String line = in.readLine();
        System.out.println("SERVER: " + line);

        // If the 4th character is '-', the reply has more lines, so keep reading
        while (line.charAt(3) == '-') {
            line = in.readLine();
            System.out.println("SERVER: " + line);
        }
    }
}


// hlxc ujjk yvsl mhal