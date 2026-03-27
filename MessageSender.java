import java.io.DataInputStream;
import java.io.FileOutputStream;
import java.net.Socket;

public class MessageSender {
    public static void main(String[] args) {
try (Socket s = new Socket("localhost", 7777)) {
System.out.println("Connected to server. Message is transmitting...");
try (FileOutputStream fout = new FileOutputStream("received.txt");
DataInputStream din = new DataInputStream(s.getInputStream()))
{
int r;
while ((r = din.read()) != -1)
{
fout.write(r);
}
}
System.out.println("Message received successfully!");
} catch (Exception e) {
e.printStackTrace();
}
}
}