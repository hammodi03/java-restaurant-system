package model;

import java.util.Arrays;
import java.util.List;

/**
 * Denna klassen skapar dryckorna som läggs till i drinks arrayen.
 * @author Mohamed
 */
public class DrinkManager {
    private List<Drink> drinks;

    /**
     * När en ny DrinkManager instans skapas, anropar konstruktorn myDrinks() metoden vilket skapar 5 olika
     * dryck instanser med namn och deras innehåll på alkohol eller inte.
     */
    public DrinkManager() {
        myDrinks();
    }


    /**
     * Denna metod skapar alla dryck objekten med namnet och ifall dessa innehåller alkohol eller inte.
     * Sedan läggs dessa objekten i drinks arrayen.
     */
    public void myDrinks() {
        Drink drink1 = new Drink("Cola",false, 0);
        Drink drink2 = new Drink("Fanta",false, 0);
        Drink drink3 = new Drink("Vodka",true, 20);
        Drink drink4 = new Drink("Öl",true, 8);
        Drink drink5 = new Drink("Sprite",false, 0);

        drinks = Arrays.asList(drink1, drink2, drink3, drink4, drink5);
    }

    /**
     *
     * @return returneerar drinks arrayen som Drink instanser.
     */

    public List<Drink> getDrinks() {
        return drinks;
    }

    /**
     *
     * @return returnerar drinks arrayen som sträng.
     */
    @Override
    public String toString() {
        return drinks.toString();
    }
}
