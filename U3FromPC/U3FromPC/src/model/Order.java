package model;

import java.util.List;

/**
 * Detta är en model klass och lagrar datan för ordrarna.
 * Denna klass är den klassen som kommer att lagra och hålla koll på ordrarna.
 * Varje order kommer att ha ett id, totalpris och kommer att innehålla objekt från klassen menuitem.
 * @author Mohamed
 */
public class Order {

    private final Integer orderId;
    private final Double totalPrice;
    private final List<String> menuItems;

    /**
     * Initierar orderid, totalpris och arrayen för ordrarna.
     *
     * @param orderId
     * @param totalPrice
     * @param currentOrderArray
     */
    public Order(int orderId, double totalPrice, List<String> currentOrderArray){
        this.orderId = orderId;
        this.totalPrice = totalPrice;
        this.menuItems = currentOrderArray;
    }

    /**
     * Metoden anropas från controllern för att hämta ut orderid.
     *
     * @return returnerar orderid
     */
    public int getOrderId() {
        return orderId;
    }

    /**
     * Denna metod anropas för att räkna ut totalpriset för ordern
     *
     * @return returnerar variabeln som håller koll på totalpriset.
     */
    public double getTotalPrice() {
        return totalPrice;
    }

    /**
     *
     * @return returnerar menuitem objekten som kommer att användas av controllern.
     */
    public List<String> getMenuItems() {
        return menuItems;
    }


    /**
     * Metoden ska användas från controllern för att lägga ett orderid på varje order
     * och skriva ut dess totalpris
     * @return returnerar ett orderid som håller koll på varje order med dess totalpris
     */
    public String toString() {
        return "Order id "+ orderId + " with total price: "+ totalPrice;
    }
}
