public class Main {
    public static void main(String[] args) {

        RealWeatherService real = new RealWeatherService();

        real.subscribe(new PhoneClient());
        real.subscribe(new WebClient());

        WeatherServiceProxy proxy = new WeatherServiceProxy(real);

        real.setWeather(21.5, 55.0);

        proxy.getWeather();
        proxy.getWeather();

        proxy.invalidateCache();
        real.setWeather(18.0, 60.0);
    }
}
