package com.pluralsight;

public class Program {
    public static void main(String[] args) {

      UserInterface ui = new UserInterface();
      ui.display();



//
//        testChipsAndSalsa();
//        testDrink();
//        testTopping();
//        testTaco();
//        testOrder();
//        testReceipt();


    }
    public static void testChipsAndSalsa(){
        System.out.println("--- Chips and Salsa ---");
        ChipsAndSalsa chips = new ChipsAndSalsa("salsa verde");
        System.out.println(chips.getSummary());
        System.out.println(chips.getPrice());
        System.out.println(chips.getName());
    }
    public static void testDrink(){
        System.out.println("--- com.pluralsight.Drink ---");
        Drink d1 = new Drink("small","horchata");
        Drink d2 = new Drink("Medium", "jamaica");
        Drink d3 = new Drink("Large", "Sandia");
        System.out.println(d1.getSummary());
        System.out.println(d2.getSummary());
        System.out.println(d3.getSummary());
        System.out.println(d2.getPrice());
        System.out.println(d1.getName());
    }
    public static void testTopping(){
        System.out.println("--- com.pluralsight.Topping ---");
        System.out.println(new Topping("carne asada", "meat",false).getPrice("single"));
        System.out.println(new Topping("carnitas","meat",true).getPrice("burrito"));
        System.out.println(new Topping("cheddar", "cheese",false).getPrice("3-taco"));
        System.out.println(new Topping("cotija", "cheese", true).getPrice("single"));
        System.out.println(new Topping("lettuce","regular",false).getPrice("burrito"));
    }
    public static void testTaco(){
        System.out.println("--- com.pluralsight.Taco ---");

        Taco burrito = new Taco("burrito", "flour");
        burrito.addTopping(new Topping("carnitas","meat", false));
        burrito.addTopping(new Topping("carnitas", "meat", true));
        burrito.addTopping(new Topping("cheddar", "cheese", false));
        burrito.addTopping(new Topping("lettuce", "regular", false));
        burrito.addSauce("salsa verde");
        burrito.addSide("crema");
        burrito.setCoveredInSalsaAndQueso(true);
        System.out.println(burrito.getSummary());


        Taco single = new Taco("single", "corn");
        single.addTopping(new Topping("carne asada", "meat", false));
        single.addTopping(new Topping("cilantro", "regular", false));
        single.addSauce("salsa roja");
        System.out.println(single.getSummary());


        OrderItem item = burrito;
        System.out.println("As com.pluralsight.OrderItem: " + item.getPrice());
    }
    public static void testOrder(){
        System.out.println("--- com.pluralsight.Order ---");

        Order emptyOrder = new Order();
        System.out.println("Empty order" + emptyOrder.isValidOrder());

        Order order = new Order();

        Taco taco = new Taco("single", "corn");
        taco.addTopping(new Topping("carne asada", "meat",false));
        order.addItem(taco);
        order.addItem(new Drink("medium", "horchata"));
        order.addItem(new ChipsAndSalsa("salsa roja"));

        System.out.println("com.pluralsight.Order valid" + order.isValidOrder());
        System.out.println(order.getOrderDetails());
        System.out.println("com.pluralsight.Order date:" + order.getOrderDate());
    }
    public static void testReceipt() {
        System.out.println("--- Receipt ---");

        Order order = new Order();
        Taco taco = new Taco("burrito", "flour");
        taco.addTopping(new Topping("al pastor", "meat", false));
        order.addItem(taco);
        order.addItem(new Drink("large", "horchata"));

        ReceiptFileManager receiptManager = new ReceiptFileManager();
        receiptManager.saveReceipt(order);
    }
}