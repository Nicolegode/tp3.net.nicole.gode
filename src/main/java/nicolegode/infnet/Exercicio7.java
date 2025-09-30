package nicolegode.infnet;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Exercicio7 {
    public static void main(String[] args) throws Exception {



        // Post
        HttpURLConnection con = (HttpURLConnection) new URL("https://apichallenges.eviltester.com/sim/entities/10").openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);
        con.getOutputStream().write("{'name': 'atualizado'}".getBytes());
        System.out.println("POST: " + con.getResponseCode());

        // Get
        con = (HttpURLConnection) new URL("https://apichallenges.eviltester.com/sim/entities/10").openConnection();
        System.out.println("GET: " + con.getResponseCode());

        BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();
    }
}