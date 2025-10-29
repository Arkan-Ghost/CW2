import Package1.Country;

public class Main {
    public static void main(String[] args) {
        Country c1 = new Country(4500000);
        Country c2 = new Country(7800000);
        Country c3 = new Country(1200000);
        Country c4 = new Country(1500000);

        System.out.println("Result 1 -> Year: " + c1.getCountryCode() +
                ", Country Name: " + c1.getCountryName() +
                ", Population: " + c1.getPopulation() + ", Capital: " + c1.getCapital());

        System.out.println("Result 2 -> Year: " + c2.getCountryCode() +
                ", Country Name: " + c2.getCountryName() +
                ", Population: " + c2.getPopulation() + ", Capital: " + c1.getCapital());

        System.out.println("Result 3 -> Year: " + c3.getCountryCode() +
                ", Country Name: " + c3.getCountryName() +
                ", Population: " + c3.getPopulation() + ", Capital: " + c1.getCapital());

        System.out.println("Result 4 -> Year: " + c4.getCountryCode() +
                ", Country Name: " + c4.getCountryName() +
                ", Population: " + c4.getPopulation() + ", Capital: " + c1.getCapital());
    }
}