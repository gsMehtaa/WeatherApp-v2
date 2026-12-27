import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.io.IOException;

import org.json.JSONObject;

public class WeatherService {
    private static final String BASE_URL =
            "https://api.openweathermap.org/data/2.5/weather";

    private final String apiKey;
    private final HttpClient client;

    public WeatherService(String apiKey) {
        this.apiKey = apiKey;

        this.client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    public WeatherData getWeather(String city)
            throws IOException, InterruptedException {

        String encodedCity = URLEncoder.encode(
                city, StandardCharsets.UTF_8);

        String url = BASE_URL
                + "?q=" + encodedCity
                + "&appid=" + apiKey
                + "&units=metric";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(15))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        int statusCode = response.statusCode();

        if (statusCode == 404) {
            throw new IOException("City not found.");
        }

        if (statusCode == 401) {
            throw new IOException("Invalid or inactive API key.");
        }

        if (statusCode == 429) {
            throw new IOException("API request limit reached.");
        }

        if (statusCode != 200) {
            throw new IOException(
                    "API request failed: " + statusCode);
        }
        JSONObject json = new JSONObject(response.body());

        JSONObject main = json.getJSONObject("main");

        String cityName = json.getString("name");

        String country = json.getJSONObject("sys")
                .getString("country");

        double temperature = main.getDouble("temp");

        double feelsLike = main.getDouble("feels_like");

        int humidity = main.getInt("humidity");

        String description = json.getJSONArray("weather")
                .getJSONObject(0)
                .getString("description");

        double windSpeed = json.getJSONObject("wind")
                .getDouble("speed");

        return new WeatherData(
                cityName,
                country,
                temperature,
                feelsLike,
                description,
                humidity,
                windSpeed
        );
    }
}
