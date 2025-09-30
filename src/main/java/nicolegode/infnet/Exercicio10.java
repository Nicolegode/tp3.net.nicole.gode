package nicolegode.infnet;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Exercicio10 {
    public static void main(String[] args) throws Exception {
        HttpURLConnection con = (HttpURLConnection) new URL("https://apichallenges.eviltester.com/sim/entities/2").openConnection();
        con.setRequestMethod("DELETE");

        System.out.println("Status: " + con.getResponseCode());

        BufferedReader reader = new BufferedReader(new InputStreamReader(con.getErrorStream()));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();
    }
}