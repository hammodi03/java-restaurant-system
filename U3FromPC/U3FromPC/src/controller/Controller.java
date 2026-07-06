package controller;

import model.DrinkManager;
import model.FoodManager;
import model.MenuItem;
import model.Order;
import view.ButtonType;
import view.MainFrame;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Detta är controller klassen som ansvarer för flödet i programmet blir korrekt.
 * @author Mohamed.
 */
public class Controller {
    private final MainFrame view;
    private ButtonType currentLeftMenu = ButtonType.NoChoice;
    private final List<String> currentOrderArray;
    private final List<Order> orderHistory;
    private double costCurrentOrder = 0;
    private FoodManager foodManager;
    private DrinkManager drinkManager;
    private int orderID = 0;
    private boolean isFoodAdded = false;


    /**
     * Skapar en instans av Controller. Initialiserar gränssnittet och manager klasserna,
     * Instansierar även listor för att hålla koll på order och historyordrarna.
     */
    public Controller() {
        view = new MainFrame(1000, 500, this);

        this.foodManager = new FoodManager();
        this.drinkManager = new DrinkManager();
        currentOrderArray = new ArrayList<>();
        orderHistory = new ArrayList<>();
        view.enableAllButtons();
        view.disableAddMenuButton();
        view.disableViewSelectedOrderButton();
    }

    //This method is called by class MinFrame when a button in teh GUI is pressed

    /**
     * Hanterar händelser från användargränssnittets knappar och utför vad som ska ske när
     * knapparna nedtrycks.
     * @param button den typ av knapp som har tryckts (till exempel lägga till, visa orderhistorik, etc.)
     */
    public void buttonPressed(ButtonType button) {

        switch (button) {
            case Add:
                addItemToOrder(view.getSelectionLeftPanel());
                break;

            case Food:
                setToFoodMenu();
                break;

            case Drinks:
                setToDrinkMenu();
                break;

            case MakePizza:
                break;


            case OrderHistory:
                setToOrderHistoryMenu();
                break;

            case Order:
                placeOrder();
                break;

            case ViewOrder:
                viewSelectedOrder(view.getSelectionLeftPanel());
                break;
        }
    }

    /**
     * Lägger till ett valt objekt från menyn till order listan beroende på användarens val
     * i gränssnittet. Hanterar även kostnadsberäkningen för den nuvarande ordern.
     * @param selectionIndex indexet för det valda objektet i menyn.
     */
    public void addItemToOrder(int selectionIndex) {
        if (selectionIndex != -1) { // if something is selected in the left menu list
            switch (currentLeftMenu) {
                case Food:
                    currentOrderArray.add(foodManager.getMyFood().get(selectionIndex).toString());
                    costCurrentOrder += foodManager.getMyFood().get(selectionIndex).getPrice();
                    isFoodAdded = true;
                    break;
                case Drinks:
                    if (!drinkManager.getDrinks().get(selectionIndex).isAlcohol()) {
                        currentOrderArray.add(drinkManager.getDrinks().get(selectionIndex).toString());
                        costCurrentOrder += drinkManager.getDrinks().get(selectionIndex).getPrice();
                    } else {
                        boolean isEighteenOrAbove = view.getConfirmDialogAndInput() == 0;
                        if (isEighteenOrAbove) {
                            currentOrderArray.add(drinkManager.getDrinks().get(selectionIndex).toString());
                            costCurrentOrder += drinkManager.getDrinks().get(selectionIndex).getPrice();
                        }
                    }
                    break;
            }
            view.populateRightPanel(currentOrderArray.toArray(new String[10])); //update left panel with new item - this takes a shortcut in updating the entire information in the panel not just adds to the end
            view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        }

    }

    /**
     * Visar en specifik order från orderhistoriken i användargränssnittet baserat på användarens val.
     * @param selectionIndex indexet för den valda ordern i orderhistoriken.
     */
    public void viewSelectedOrder(int selectionIndex) {
        if ((selectionIndex != -1) && currentLeftMenu == ButtonType.OrderHistory) {
            view.populateRightPanel(orderHistory.get(selectionIndex).getMenuItems().toArray(new String[20])); //update left panel with order details - this takes a shortcut in updating the entire information in the panel not just adds to the end
            view.setTextCostLabelRightPanel("Total cost of order: " + orderHistory.get(selectionIndex).getTotalPrice()); //set the text to show cost of current order
        }
    }


    /**
     * Ställer in gränssnittet för att visa menyn för mat.
     */
    public void setToFoodMenu() {
        currentLeftMenu = ButtonType.Food;
        List<String> tempList = new ArrayList<>();
        for (MenuItem item : foodManager.getMyFood()) {
            tempList.add(item.toString());
        }
        String[] stringFoodMenu = tempList.toArray(new String[0]);
        view.populateLeftPanel(stringFoodMenu);

        /*
            String[] stringFoodMenu = foodManager.getMyFood().stream()
                    .map(MenuItem::toString)
                    .toArray(String[]::new);
            view.populateLeftPanel(stringFoodMenu);
         */

        view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder));
        view.enableAllButtons();
        view.disableFoodMenuButton();
        view.disableViewSelectedOrderButton();
        view.populateRightPanel(currentOrderArray.toArray(new String[10]));
    }

    /**
     * Ställer in gränssnittet för att visa menyn för drycker.
     */
    public void setToDrinkMenu() {
        currentLeftMenu = ButtonType.Drinks;

        List<String> tempList = new ArrayList<>();
        for (MenuItem drink : drinkManager.getDrinks()) {
            tempList.add(drink.toString());
        }
        String[] stringDrinkMenu = tempList.toArray(new String[0]);
        view.populateLeftPanel(stringDrinkMenu);

        view.populateRightPanel(currentOrderArray.toArray(new String[10])); //update left panel with new item - this takes a shortcut in updating the entire information in the panel not just adds to the end
        view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        view.enableAllButtons();
        view.disableDrinksMenuButton();
        view.disableViewSelectedOrderButton();
    }

    /**
     * Ställer in gränssnittet för att visa orderhistoriken.
     */
    public void setToOrderHistoryMenu() {
        currentLeftMenu = ButtonType.OrderHistory;
        view.clearRightPanel();

        List<String> tempList = new ArrayList<>();
        for (Order order : orderHistory) {
            tempList.add(order.toString());
        }
        String[] stringOrderHistory = tempList.toArray(new String[0]);

        view.setTextCostLabelRightPanel("Total cost of order: 0");
        view.populateLeftPanel(stringOrderHistory);
        view.enableAllButtons();
        view.disableAddMenuButton();
        view.disableOrderButton();
    }

    /**
     * Denna metoden skapar en order beroende på vilka objekt som valts i Food och dryck menyn
     * och lägger till dessa i orderhistory listan.
     */

    public void placeOrder() {
        if (currentOrderArray.isEmpty()) {
            view.showMessageDialog1();
            return;
        }
        if (!isFoodAdded) {
            view.showMessageDialog2();
            return;
        }
        List<String> orderItems = new ArrayList<>(currentOrderArray);
        Order order = new Order(orderID, costCurrentOrder, orderItems);
        orderHistory.add(order);
        view.clearRightPanel();
        view.setTextCostLabelRightPanel("Total cost of order: 0");
        costCurrentOrder = 0;
        view.enableAllButtons();
        view.disableAddMenuButton();
        view.disableViewSelectedOrderButton();
        orderID++;
        currentOrderArray.clear();
        isFoodAdded = false;
    }
}
