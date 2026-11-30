public class UserInterface {

    public void HomeScreen(){
        System.out.println("""
                1 - Add Taco
                0 - Exit
             
                """);
    }
    public void OrderScreen(){
        System.out.println("""
                1 - Add Taco
                2 - Add Drink
                3 - Add Chips & Salsa
                4 - Checkout
                0 - Cancel Order
                """);
    }
    public void AddTaco(){
        System.out.println("""
                Select shell:
                1 - soft corn tortilla
                2 - soft flour tortilla
                3 - hard shell tortilla
                4 - convert to a bowl
                5 - convert to a Burrito
                0 - Cancel Order
                """);
    }
    public void TacoSize(){
        System.out.println("""
                Choose taco amount:
                1 - Single
                2 - 3-Tacos
                0 - Cancel Order
                """);

    }
    public void Toppings(){
        System.out.println("""
                
                """);
    }

}