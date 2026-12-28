
import java.util.Scanner;
import java.io.IOException;
import org.json.JSONException;

public class Main {

    public static void main(String[] args) {

        String apiKey = System.getenv("WEATHER_API_KEY");

        if (apiKey == null || apiKey.isBlank()) {
            System.out.println("Weather API key is missing.");
            return;
        }

        WeatherService weatherService =
                new WeatherService(apiKey);

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== WEATHER APPLICATION =====");

        while (true) {

            System.out.print("\nEnter city name (or exit): ");

            String city = scanner.nextLine().trim();

            if (city.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }

            if (city.isEmpty()) {
                System.out.println("Please enter a city.");
                continue;
            }

            try {

                WeatherData weather =
                        weatherService.getWeather(city);

                weather.displayWeather();

            } catch (IOException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                System.out.println("Request interrupted.");
                break;

            } catch (JSONException e) {

                System.out.println("Unexpected weather data.");
            }
        }

        scanner.close();
    }
}
