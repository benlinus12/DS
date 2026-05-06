import java.io.*;
import java.net.*;

public class WebClient {

    public static void main(String[] args)
            throws Exception {

        URL url = new URL(
            "http://localhost:9090/?a=10&b=20&op=add"
        );

        BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()));

        String line;

        while((line = br.readLine()) != null) {

            System.out.println(line);
        }

        br.close();
    }
}