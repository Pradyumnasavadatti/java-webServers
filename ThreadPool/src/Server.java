import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

public class Server {
    public static void main(String[] args){
        int port = 8081;
        try(
                ExecutorService es = Executors.newFixedThreadPool(10);
                ServerSocket server = new ServerSocket(port);
                ){
            System.out.println("Server started at : "+port);
            while(true){
                Socket socket = server.accept();
                System.out.println("Connected with : "+socket.getRemoteSocketAddress());
                es.execute(()->{
                    try{
                        PrintWriter pw = new PrintWriter(socket.getOutputStream(),true);
                        pw.println("Message from server");
                        pw.close();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                });
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }
}
