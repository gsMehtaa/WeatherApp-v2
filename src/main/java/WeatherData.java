
public class WeatherData {

    private final String city;
    private final String country;
    private final double temperature;
    private final double feelsLike;
    private final String description;
    private final int humidity;
    private final double windSpeed;

    public WeatherData(String city, String country,
                       double temperature, double feelsLike,
                       String description, int humidity,
                       double windSpeed) {

        this.city = city;
        this.country = country;
        this.temperature = temperature;
        this.feelsLike = feelsLike;
        this.description = description;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
    }
    public String getClothingRecommendation() {

        if (feelsLike <= 0) {
            return "Wear a heavy winter jacket and gloves.";
        } else if (feelsLike <= 10) {
            return "Wear a warm jacket.";
        } else if (feelsLike <= 20) {
            return "Wear a hoodie or light jacket.";
        } else if (feelsLike <= 30) {
            return "A T-shirt should be comfortable.";
        } else {
            return "Wear light clothing and stay hydrated.";
        }
    }
    public double getFahrenheit() {
        return (temperature * 9.0 / 5.0) + 32;
    }
    public String getWindCondition() {
        if (windSpeed < 2) {
            return "Calm";
        } else if (windSpeed < 6) {
            return "Light breeze";
        } else if (windSpeed < 11) {
            return "Moderate wind";
        } else {
            return "Strong wind";
        }
    }

    public void displayWeather() {
        System.out.println("\n------------------------------");

        System.out.println("City: " + city + ", " + country);

        System.out.printf("Temperature: %.1f°C%n", temperature);
        System.out.printf("Feels Like: %.1f°C%n", feelsLike);

        System.out.println("Conditions: " + description);
        System.out.println("Humidity: " + humidity + "%");

        System.out.printf("Wind Speed: %.1f m/s%n", windSpeed);

        System.out.printf("Fahrenheit: %.1f°F%n", getFahrenheit());
        System.out.println("Wind Condition: " + getWindCondition());

        System.out.println("------------------------------");
    }
}
