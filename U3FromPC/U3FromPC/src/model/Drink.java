package model;

/**
 * Detta är en model klass och lagrar datan för dryckorna.
 * Denna klassens syfte är den information som varje drycka kommer att innehålla. Ett namn, pris
 * Ifall den innehåller alkohol eller ej och alkoholhalten.
 * @author Arjanzmarej
 */
public class Drink extends MenuItem {

    private boolean isAlcohol;
    private double alcoholPercentage;
    private final int basePrice = 50;


    /**
     * Initierar namn, alkohol som true eller false och att dryckorna har en alkoholhalt.
     * @param name
     * @param isAlcohol
     * @param alcoholPercentage
     */
    public Drink(String name, boolean isAlcohol, double alcoholPercentage) {
        super(name);
        this.isAlcohol = isAlcohol;
        this.alcoholPercentage = alcoholPercentage;
    }

    /**
     *
     * @return returnerar antingen true eller false ifall drickan innehåller alkohol eller inte.
     */
    public boolean isAlcohol() {
        return isAlcohol;
    }

    /**
     *
     * @return returnerar alkoholhalten för varje dricka.
     */
    public double getAlcoholPercentage() {
        return alcoholPercentage;
    }

    /**
     *
     * @return returnerar namnet för dryckan som kommer från interfacet.
     */
    @Override
    public String getName() {
        return super.getName();
    }


    /**
     *
     * @return returnerar totalpriset för dryckan.
     */
    @Override
    public double getPrice() {
        double totalPrice = basePrice;
        if (isAlcohol) {
            totalPrice += 50;
        }
        return totalPrice;
    }

    /**
     *
     * @return returnerar superklassens toString metod som innehåller namn och pris.
     * Sedan lägger denna även till alcoholhalten som dryckan innehåller.
     */
    @Override
    public String toString() {
        return super.toString() + "Alcohol%: " + alcoholPercentage;
    }
}
