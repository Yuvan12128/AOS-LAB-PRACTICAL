import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class MessageReceiver {
    public static void main(String[] args)
{
try (ServerSocket ss = new ServerSocket(7777))
{
System.out.println("Server is waiting for connection...");
Socket s = ss.accept();
System.out.println("Message has been received");
File file = new File("send.txt");
if (!file.exists())
{
System.out.println("Error: send.txt not found!");
return;
}
try (FileInputStream fin = new FileInputStream(file);
DataOutputStream dout = new DataOutputStream(s.getOutputStream()))
{
int r;
while ((r = fin.read()) != -1)
{
dout.write(r);
}}
System.out.println("Message transfer completed");
s.close();
}
catch (Exception e)
{
e.printStackTrace();
}
}
}