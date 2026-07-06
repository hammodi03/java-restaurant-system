package model;

/**
 * Denna enum filen innehåller alla toppings som kommer att ingå i pizzan
 * och vad varje topping kostar.
 * @author Arjanzmarej
 */
public enum Topping {

    TomatoSauce(5),
    Cheese(5),
    Olives(10),
    Kebab(25),
    Chicken(30);

    private final int toppingPrice;

    /**
     *
     * @param toppingPrice
     */
    Topping(int toppingPrice) {
        this.toppingPrice = toppingPrice;
    }

    /**
     * Metodens syfte är till för att kalla på den från andra klasser och kunna få fram priset.
     * @return returnerar toppingpriset för varje topping
     */
    public int getPrice() {
        return toppingPrice;
    }
}
