package Package1;

public class Country {
    private static int counter = 2021;
    private int countryCode;
    private String countryName;
    private double population;

    {
        countryCode = counter++;
        countryName = "Zambia";
    }

    public Country(double population) {
        this.population = population;
    }

    public int getCountryCode() {
        return countryCode;
    }
    public String getCountryName() {
        return countryName;
    }
    public double getPopulation() {
        return population;
    }
}