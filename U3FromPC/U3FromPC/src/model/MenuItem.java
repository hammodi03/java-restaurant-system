package model;

/**
 * Denna klassens syfte är den almänna informationen som varje menuitem objekt kommer innehålla.
 * De kommer ha ett pris och ett namn.
 * Denna abstrakta klassen implementerar IProduct interfacet som innehållet getName metoden.
 * @author Mohamed
 */
public abstract class MenuItem implements IProduct{

    private String name;

    /**
     * Initierar name variabeln i konstruktorn som varje objekt kommer att innehålla.
     *
     * @param name
     */
    public MenuItem(String name) {
        this.name = name;
    }

    /**
     *
     * @return returnerar namnet till objektet.
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     *
     * @return deklarerar den abstrakta metoden getPrice som kommer att användas av subklasserna.
     */
    @Override
    public abstract double getPrice();

    /**
     *
     * @return returnerar namnet och priset som en sträng.
     */
    public String toString() {
        return getName() + ", Price: " + getPrice();
    }
}
