//package model;

//import java.awt.*;
//import java.util.ArrayList;
//import java.util.Arrays;

/*
public class FoodManager {
    public ArrayList<String> food;
    public FoodManager() {
        food = new ArrayList<>();
        myPizzas();
    }

    public void myPizzas() {
        Pizza pizza1 = new Pizza("KebabPizza", new ArrayList<>(Arrays.asList(Topping.Tomato_sauce, Topping.Cheese, Topping.Kebab)));
        Pizza pizza2 = new Pizza("KycklingPizza", new ArrayList<>(Arrays.asList(Topping.Tomato_sauce, Topping.Cheese, Topping.Chicken)));
        Pizza pizza3 = new Pizza("SpecialPizza", new ArrayList<>(Arrays.asList(Topping.Tomato_sauce, Topping.Olives, Topping.Kebab)));
        Pizza pizza4 = new Pizza("MixPizza", new ArrayList<>(Arrays.asList(Topping.Tomato_sauce, Topping.Chicken, Topping.Kebab)));
        Pizza pizza5 = new Pizza("StandardPizza", new ArrayList<>(Arrays.asList(Topping.Cheese, Topping.Tomato_sauce, Topping.Olives)));

        addMenuItem(pizza1.toString());
        addMenuItem(pizza2.toString());
        addMenuItem(pizza3.toString());
        addMenuItem(pizza4.toString());
        addMenuItem(pizza5.toString());

    }

    public void addMenuItem(String item) {
        food.add(item);
    }

    @Override
    public String toString() {
        return food.toString();
    }
}

 */

package model;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Denna klassens syfte skapar pizza objekten som kommer att användas i programmet.
 *
 * @author Mohamed
 */
public class FoodManager {
    private List<MenuItem> myFood;

    /**
     * När en ny FoodManager instans skapas, anropar konstruktorn myPizzas() metoden vilket skapar 5 olika
     * pizza instanser med olika namn och toppings.
     */
    public FoodManager() {
        myPizzas();
    }

    /**
     * Denna metod skapar alla pizza objekten med namnet och alla toppings som kommer att ingå.
     * Sedan läggs dessa objekten i myFood arrayen.
     */
    public void myPizzas() {
        Pizza pizza1 = new Pizza("KebabPizza", new ArrayList<>(Arrays.asList(Topping.TomatoSauce, Topping.Cheese, Topping.Kebab)));
        Pizza pizza2 = new Pizza("KycklingPizza", new ArrayList<>(Arrays.asList(Topping.TomatoSauce, Topping.Cheese, Topping.Chicken)));
        Pizza pizza3 = new Pizza("SpecialPizza", new ArrayList<>(Arrays.asList(Topping.TomatoSauce, Topping.Olives, Topping.Kebab)));
        Pizza pizza4 = new Pizza("MixPizza", new ArrayList<>(Arrays.asList(Topping.TomatoSauce, Topping.Chicken, Topping.Kebab)));
        Pizza pizza5 = new Pizza("StandardPizza", new ArrayList<>(Arrays.asList(Topping.Cheese, Topping.TomatoSauce, Topping.Olives)));

        myFood = Arrays.asList(pizza1, pizza2, pizza3, pizza4, pizza5);

    }

    /**
     *
     * @return returnerar hela myFood arrayen
     */
    public List<MenuItem> getMyFood() {
        return myFood;
    }

    /**
     *
     * @return returnerar myFood arrayen som en sträng.
     */
    @Override
    public String toString() {
        return myFood.toString();
    }
}


