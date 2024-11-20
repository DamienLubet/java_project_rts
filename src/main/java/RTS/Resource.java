package src.main.java.RTS;
public class Resource{
    private String name;
    private int quantity;
    
    public Resource(String name, int quantity){
        this.name = name;
        this.quantity = quantity;
    }

    public String getName(){
        return name;
    }

    public int getQuantity(){
        return quantity;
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