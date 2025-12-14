class Taxi {
    String number;
    String driver;

    public Taxi(String number, String driver) {
        this.number = number;
        this.driver = driver;
    }

    @Override
    public String toString() {
        return "{Авто: " + number + ", Водій: " + driver + "}";
    }
}