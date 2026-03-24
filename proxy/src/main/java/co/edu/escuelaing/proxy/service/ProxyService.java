package co.edu.escuelaing.proxy.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.springframework.stereotype.Service;

@Service
public class ProxyService {
    private String primaryUrl;
    private String secondaryUrl;
    
    public ProxyService() {
        this.primaryUrl = "http://ec2-18-205-28-9.compute-1.amazonaws.com:8081";
        this.secondaryUrl = "http://ec2-100-55-81-225.compute-1.amazonaws.com:8081";
    }
    
    public String callMathService(int number) throws Exception {
        String urlf = primaryUrl + "/proxy/fibwin?number=" + number;
        String urls = secondaryUrl + "/proxy/fibwin?number=" + number;
        try {
            String result = makeHttpRequest(urlf);
            return result;
        } catch (Exception e) {
        }
        
        try {
            String result = makeHttpRequest(urls);
            return result;
        } catch (Exception e) {
            throw new Exception("Ambos nodos están caídos");
        }
    }

    private String makeHttpRequest(String urlString) throws Exception {
            URL url = new URL(urlString);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            BufferedReader in = new BufferedReader(new InputStreamReader(
                    con.getInputStream()));
            String inputLine;
            StringBuffer response = new StringBuffer();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();
            return response.toString();
    }
}
    