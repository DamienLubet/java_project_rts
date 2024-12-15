package RTS.Game;

public class Resource{
    private final String name;
    private int quantity;
    private final String iconPath;
    
    public Resource(String name, int quantity, String iconPath){
        this.name = name;
        this.quantity = quantity;
        this.iconPath = iconPath;
    }

    public String getName(){
        return name;
    }

    public int getQuantity(){
        return quantity;
    }

    public String getIconPath(){
        return iconPath;
    }

    public void addAmount(int amount){
        this.quantity += amount;
    }

    public void removeAmount(int amount){
        if(amount > this.quantity){
            throw new IllegalArgumentException("Not enough ressource");
        }
        this.quantity -= amount;
    }

    @Override
    public String toString(){
        return this.name + " : " + this.quantity;
    }
}