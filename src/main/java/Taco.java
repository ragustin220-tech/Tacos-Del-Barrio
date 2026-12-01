import java.util.ArrayList;

public class Taco extends OrderItem{

    private String size;
    private String shellType;
    private ArrayList<Topping> toppings;
    private ArrayList<String> sauces;
    private ArrayList<String> sides;
    private boolean coveredInSalsaAndQueso;

    public Taco(String size, String shellType){
        super("Taco");
        this.size = size;
        this.shellType = shellType;
        this.toppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.sides = new ArrayList<>();
        this.coveredInSalsaAndQueso = false;
    }

    public void addTopping(Topping topping){
        toppings.add(topping);
    }
    public void addSauce(String sauce){
        sauces.add(sauce);
    }
    public void addSide(String side){
        sides.add(side);
    }
    public void setCoveredInSalsaAndQueso(boolean covered){
        this.coveredInSalsaAndQueso = covered;
    }

    private double getShellPrice(){
        switch (size.toLowerCase()){
            case "single" :
                return 3.50;
            case"3-taco":
                return 5.00;
            default:
                return 8.50;
        }
    }
    @Override
    public 
}
