package nicolegode.infnet;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Exercicio6 {
    public static void main(String[] args) throws Exception {
        HttpURLConnection con = (HttpURLConnection) new URL("https://apichallenges.eviltester.com/sim/entities/11").openConnection();

        System.out.println("Status: " + con.getResponseCode());

        BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();
    }
}