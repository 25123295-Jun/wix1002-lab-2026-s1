import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class L7Q2 {
    public static void main(String[] args) {
        try {
            URL u = new URL("http://www.fsktm.um.edu.my");
            URLConnection cnn = u.openConnection();
            InputStream stream = cnn.getInputStream();
            Scanner in = new Scanner(stream);
            PrintWriter out = new PrintWriter(new FileOutputStream("index.htm"));

            while (in.hasNextLine()) {
                out.println(in.nextLine());
            }

            in.close();
            out.close();
            System.out.println("Web page saved to index.htm");
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}
