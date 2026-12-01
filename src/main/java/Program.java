public class Program {
    public static void main(String[] args) {


        testChipsAndSalsa();
        testDrink();

    }
    public static void testChipsAndSalsa(){
        System.out.println("--- Chips and Salsa ---");
        ChipsAndSalsa chips = new ChipsAndSalsa("salsa verde");
        System.out.println(chips.getSummary());
        System.out.println(chips.getPrice());
        System.out.println(chips.getName());
    }
    public static void testDrink(){
        System.out.println("--- Drink ---");
        Drink d1 = new Drink("small","horchata");
        Drink d2 = new Drink("Medium", "jamaica");
        Drink d3 = new Drink("Large", "Sandia");
        System.out.println(d1.getSummary());
        System.out.println(d2.getSummary());
        System.out.println(d3.getSummary());
        System.out.println(d2.getPrice());
        System.out.println(d1.getName());
    }
}