package nioolegode.infnet;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Exercicio2 {
    public static void main(String[] args) throws Exception {
        for (int id = 1; id <= 8; id++) {
            URL url = new URL("https://apichallenges.eviltester.com/sim/entities/" + id);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            System.out.println("ID " + id + " - Status: " + con.getResponseCode());

            BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();
            System.out.println("---");
        }
    }
}