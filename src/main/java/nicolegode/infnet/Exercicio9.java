package nicolegode.infnet;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Exercicio9 {
    public static void main(String[] args) throws Exception {

        // DELETE
        HttpURLConnection con = (HttpURLConnection) new URL("https://apichallenges.eviltester.com/sim/entities/9").openConnection();
        con.setRequestMethod("DELETE");
        System.out.println("DELETE: " + con.getResponseCode());

        // Get -  404
        con = (HttpURLConnection) new URL("https://apichallenges.eviltester.com/sim/entities/9").openConnection();
        System.out.println("GET: " + con.getResponseCode());

        if (con.getResponseCode() == 404) {
            System.out.println("Entidade deletada com sucesso - 404 confirmado");
        }
    }
}