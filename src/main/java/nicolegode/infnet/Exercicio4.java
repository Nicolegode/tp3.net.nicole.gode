package nicolegode.infnet;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Exercicio4 {
    public static void main(String[] args) throws Exception {
        String urlCompleta = "https://apichallenges.eviltester.com/sim/entities?categoria=teste&limite=5";

        System.out.println("URL: " + urlCompleta);

        HttpURLConnection con = (HttpURLConnection) new URL(urlCompleta).openConnection();
        con.setRequestMethod("GET");

        System.out.println("Status: " + con.getResponseCode());

        BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();
    }
}