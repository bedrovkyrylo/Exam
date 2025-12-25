class PhoneClient implements Observer {
        @Override
        public void update(WeatherData data) {
            System.out.println("Phone got update: " + data.temp + "C, " + data.humidity);
        }
    }