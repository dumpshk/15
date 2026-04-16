import java.io.*;
import java.net.*;

class Sender {

    static int key[][] = { {3,3},{2,5} };

    static String enc(String s){
        if(s.length()%2!=0) s += "X";
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i+=2){
            int p1 = s.charAt(i)-'A';
            int p2 = s.charAt(i+1)-'A';
            int c1 = (key[0][0]*p1 + key[0][1]*p2) % 26;
            int c2 = (key[1][0]*p1 + key[1][1]*p2) % 26;
            sb.append((char)(c1+'A'));
            sb.append((char)(c2+'A'));
        }
        return sb.toString();
    }
    public static void main(String[] args) throws Exception{
        Socket s = new Socket("localhost",9000);
        DataOutputStream out = new DataOutputStream(s.getOutputStream());
        String plain = "HELLO";
        String cipher = enc(plain);
        System.out.println("Cipher = "+cipher);
        out.writeUTF(cipher);
        s.close();
    }
}