package model;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import model.Topping;

/**
 * Detta är en model klass och lagrar datan för pizzorna.
 * Denna klassens syfte är att lagra all information om pizza objekten här i denna klassen.
 * Här initierar vi att en pizza behöver toppings, att den har ett baspris och totalpris beroende på
 * hur mångs toppings som ingår i den.
 * @author Arjanzmarej
 */
public class Pizza extends MenuItem {

    private final int basePrice = 50;
    private final ArrayList<Topping> toppings;


    /**
     * Initierar namnet och alla toppings som ska ingå i pizzan objekten.
     * @param name
     * @param toppings
     */
    public Pizza(String name, ArrayList<Topping> toppings) {
        super(name);
        this.toppings = new ArrayList<>(toppings);
        //getPrice();
    }

    /**
     * Metoden kommer från den abstrakta metoden i menuitem getPrice som räknar ut totalpriset för pizzan
     *
     * @return returnerar totalpriset för pizzan inklusive alla toppings
     */
    @Override
    public double getPrice() {
        double totalPrice = basePrice;
        for (Topping topping : toppings) {
            totalPrice += topping.getPrice();
        }
        return totalPrice;
    }


    /**
     *
     * @return returnerar superklassens toString metod vilket är Name, price och lägger till toppings.
     */
    @Override
    public String toString() {
        return super.toString() + toppings;
    }

}
