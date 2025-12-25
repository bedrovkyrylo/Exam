import java.util.ArrayList;
import java.util.List;

class RealWeatherService implements WeatherService, Subject {

    private final List<Observer> observers = new ArrayList<>();
    private WeatherData current = new WeatherData(0, 0);

    @Override
    public void subscribe(Observer o) {
        observers.add(o);
    }

    @Override
    public void unsubscribe(Observer o) {
        observers.remove(o);
    }

    @Override
    public WeatherData getWeather() {
        return current;
    }

    public void setWeather(double temp, double humidity) {
        current = new WeatherData(temp, humidity);
        dataChanged();
    }

    private void dataChanged() {
        for (Observer o : observers) {
            o.update(current);
        }
    }
}