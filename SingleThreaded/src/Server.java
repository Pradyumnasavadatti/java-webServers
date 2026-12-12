import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args){
        int port = 8080;
        try(
                ServerSocket socket = new ServerSocket(port);
        ){
            socket.setSoTimeout(10000);
            System.out.println("Server ready to accept connect at "+port);
            Socket accept = socket.accept();
            System.out.println("Connected to "+accept.getInetAddress());
            PrintWriter pw = new PrintWriter(accept.getOutputStream(),true);
            pw.println("Hello from server");
            System.out.println("Message sent to client "+accept.getRemoteSocketAddress());
            BufferedReader br = new BufferedReader(new InputStreamReader(accept.getInputStream()));
            System.out.println("Client Message : "+br.readLine());
            pw.close();
            br.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
