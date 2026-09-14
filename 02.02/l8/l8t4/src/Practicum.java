enum Continent {
    ASIA,
    AFRICA,
    NORTH_AMERICA,
    SOUTH_AMERICA,
    ANTARCTICA,
    EUROPE,
    AUSTRALIA
}

public class Practicum {
    public static void main(String[] args) {
        System.out.println(PopulationInformer.getPopulationPercent(Continent.ASIA));
        System.out.println(PopulationInformer.getPopulationPercent(Continent.AFRICA));
        System.out.println(PopulationInformer.getPopulationPercent(Continent.NORTH_AMERICA));
        System.out.println(PopulationInformer.getPopulationPercent(Continent.SOUTH_AMERICA));
        System.out.println(PopulationInformer.getPopulationPercent(Continent.ANTARCTICA));
        System.out.println(PopulationInformer.getPopulationPercent(Continent.AUSTRALIA));
    }
}