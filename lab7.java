import java.io.*;
import java.net.*;
public class TCPServer
{
 public Static void main(String args[])throws Exception{
 ServerSocket sersock =new ServerSocket(4000);
 System.out.println("Server is ready for connection");
 Socket sock =sersock.accept();
 System.out.println("Connection is successfull and waiting for chatting");
 InputStream istream =sock.getInputStream();
 BufferedReader fileRead =new BufferedReader(new InputStreamReader(istream));
 String frame=fileRead.readLine();
 BufferedReader contentRead = new BufferedReader(new fileReader(fname));
 OutputStream ostream =sock.getOutputStream();
 PrintWriter pwrite =new PrintWriter(ostream,true);
 String str;
 while((str =contentRead.readLine())!=null){
 pwrite.println(str);
 }
 sock.close();sersock.close();
 pwrite.close();
 fileRead.close();contentRead.close();
 }}

import java.net.*; 
import java.io.*;
public class TCPClient
{
public static void main( String args[ ] ) throws Exception
{
Socket sock = new Socket( "127.0.0.1", 4000);
// reading the file name from keyboard. Uses input stream 
System.out.print("Enter the file name");
BufferedReader keyRead = new BufferedReader(new InputStreamReader(System.in)); 
String fname = keyRead.readLine();
// sending the file name to server. Uses PrintWriter 
OutputStream ostream = sock.getOutputStream( ); 
PrintWriter pwrite = new PrintWriter(ostream, true); 
pwrite.println(fname);
// receiving the contents from server. Uses input stream 
InputStream istream = sock.getInputStream();
BufferedReader socketRead = new BufferedReader(new InputStreamReader(istream));
String str;
while((str = socketRead.readLine()) != null) // reading line-by-line
{
System.out.println(str);
}
pwrite.close(); socketRead.close(); keyRead.close();
}}
