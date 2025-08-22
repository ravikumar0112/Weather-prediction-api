import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONObject;

public class Weather_prediction {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter city name: ");
        String city = scanner.nextLine();
        
        // Your OpenWeatherMap API key
        String apiKey = "my api i dont shared for safe purpose";  
        
        // API URL
        String urlString = "https://api.openweathermap.org/data/2.5/weather?q=" + 
                            city + ",IN&units=metric&appid=" + apiKey;

        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            JSONObject json = new JSONObject(response.toString());

            String weather = json.getJSONArray("weather")
                                 .getJSONObject(0)
                                 .getString("description");

            double temp = json.getJSONObject("main").getDouble("temp");
            double feelsLike = json.getJSONObject("main").getDouble("feels_like");

            System.out.println("Weather in " + city + ": " + weather);
            System.out.println("Temperature: " + temp + "°C");
            System.out.println("Feels like: " + feelsLike + "°C");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}
