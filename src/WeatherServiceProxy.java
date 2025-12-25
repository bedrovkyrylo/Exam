class WeatherServiceProxy implements WeatherService {
        private final WeatherService realService;

        private WeatherData cache;
        private boolean cacheValid = false;

        WeatherServiceProxy(WeatherService realService) {
            this.realService = realService;
        }

        @Override
        public WeatherData getWeather() {
            if (cacheValid) {
                return cache;
            }

            cache = realService.getWeather();
            cacheValid = true;
            return cache;
        }

        public void invalidateCache() {
            cacheValid = false;
        }
    }
