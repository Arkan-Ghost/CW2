package Package1;

public class Country {
    private static int counter = 2021;
    private int countryCode;
    private String countryName;
    private double population;
    private String capital;

    {
        countryCode = counter++;
        countryName = "Zambia";
        capital = "Lusaka";
    }

    public Country(double population) {
        if (population < 0) {
            this.population = 0;
            System.out.println("Attention: Population négative convertie à 0");
        } else {
            this.population = population;
        }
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
    public String getCapital() {
        return capital;
    }
}