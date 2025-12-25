class WebClient implements Observer {
    @Override
    public void update(WeatherData data) {
        System.out.println("Web got update: " + data.temp + "C, " + data.humidity);
    }
}