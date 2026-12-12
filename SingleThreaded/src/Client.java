import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;

public class Client {
    public static void main(String[] args){
        try{
            int port = 8080;
            InetAddress addr = InetAddress.getByName("localhost");
            Socket socket = new Socket(addr,port);
            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String msg = br.readLine();
            System.out.println("Message from server : "+msg);
            PrintWriter pw = new PrintWriter(socket.getOutputStream(),true);
            pw.println("Hello from client");
            br.close();
            pw.close();
            socket.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
