    import java.io.*;
    import java.net.*;

    class Receiver {
        static int key[][] = { {3,3},{2,5} };
        static int modInverse(int a){
            a = a % 26;
            for(int x=1;x<26;x++){
                if((a*x)%26==1) return x;
            }
            return -1;
        }
        static int[][] findInverse(){
            int a = key[0][0];
            int b = key[0][1];
            int c = key[1][0];
            int d = key[1][1];
            int det = (a*d - b*c) % 26;
            if(det<0) det+=26;
            int detInv = modInverse(det);
            int inv[][] = new int[2][2];
            inv[0][0] = ( d * detInv) % 26;
            inv[0][1] = ((-b+26) * detInv) % 26;
            inv[1][0] = ((-c+26) * detInv) % 26;
            inv[1][1] = ( a * detInv) % 26;
            return inv;
        }

        static String dec(String s){
            int inv[][] = findInverse();
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<s.length();i+=2){
                int c1 = s.charAt(i)-'A';
                int c2 = s.charAt(i+1)-'A';
                int p1 = (inv[0][0]*c1 + inv[0][1]*c2) % 26;
                int p2 = (inv[1][0]*c1 + inv[1][1]*c2) % 26;
                sb.append((char)(p1+'A'));
                sb.append((char)(p2+'A'));
            }
            return sb.toString();
        }

        public static void main(String[] args) throws Exception{
            ServerSocket ss = new ServerSocket(9000);
            Socket s = ss.accept();
            DataInputStream in = new DataInputStream(s.getInputStream());
            String cipher = in.readUTF();
            String plain = dec(cipher);
            System.out.println("Plain = "+plain);
            s.close();
            ss.close();
        }
    }