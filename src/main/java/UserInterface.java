public class UserInterface {

    private Order currentOrder;
    private ReceiptFileManager receiptManager = new ReceiptFileManager();


    private String[] shells = {"corn", "flour", "hard shell", "bowl"};
    private String[] sizes = {"single", "3-taco", "burrito"};
    private String[] meats = {"carne asada", "al pastor", "carnitas", "pollo", "chorizo", "pescado"};
    private String[] cheeses = {"queso fresco", "oaxaca", "cotija", "cheddar"};
    private String[] regularToppings = {"lettuce", "cilantro", "onions", "tomatoes", "jalapenos",
            "radishes", "pico de gallo", "guacamole", "corn"};
    private String[] sauces = {"salsa verde", "salsa roja", "chipotle", "habanero", "extra hot"};
    private String[] sides = {"lime wedges", "crema"};
    private String[] drinkSizes = {"small", "medium", "large"};
    private String[] drinkFlavors = {"horchata", "jamaica", "tamarindo", "coke", "sprite", "water"};
    private String[] salsaTypes = {"salsa verde", "salsa roja", "chipotle", "habanero"};


    // ===== Home screen =====
    public void display() {
        while (true) {
            System.out.println();
            System.out.println("===== TACOS DEL BARRIO =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            int choice = Console.promptForInt("Enter your choice: ");

            if (choice == 1) {
                processNewOrder();
            } else if (choice == 0) {
                System.out.println("Goodbye!");
                return;
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
    }

    private void processNewOrder() {
        currentOrder = new Order();
        displayOrderMenu();
    }

    /**
    * Display the order screen
     */
    private void displayOrderMenu() {
        while (true) {
            System.out.println();
            System.out.println("===== YOUR ORDER =====");
            if (currentOrder.isValidOrder()) {
                System.out.println(currentOrder.getOrderDetails());
            } else {
                System.out.println("(no items yet)");
            }

            System.out.println();
            System.out.println("1) Add Taco");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips & Salsa");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            int choice = Console.promptForInt("Enter your choice: ");

            if (choice == 1) {
                processAddTaco();
            } else if (choice == 2) {
                processAddDrink();
            } else if (choice == 3) {
                processAddChipsAndSalsa();
            } else if (choice == 4) {
                if (currentOrder.isValidOrder()) {
                    processCheckout();
                    return;
                }
                System.out.println("Your order is empty. Add a taco, drink, or chips first.");
            } else if (choice == 0) {
                currentOrder = null;
                System.out.println("Order canceled.");
                return;
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
    }

    /**
     * process of selecting taco, size meat, cheese and sides
     */
    private void processAddTaco() {
        String shell = chooseOption("Select your shell:", shells);
        String size = chooseOption("Select taco size:", sizes);
        Taco taco = new Taco(size, shell);

        addToppings(taco, "meat", meats);
        addToppings(taco, "cheese", cheeses);
        addToppings(taco, "regular", regularToppings);

        while (true) {
            String sauce = chooseOptionOrDone("Select sauces:", sauces);
            if (sauce == null) {
                break;
            }
            taco.addSauce(sauce);
        }


        while (true) {
            String side = chooseOptionOrDone("Select sides:", sides);
            if (side == null) {
                break;
            }
            taco.addSide(side);
        }

        boolean covered = Console.promptForBoolean("Would you like it covered in salsa and queso?");
        taco.setCoveredInSalsaAndQueso(covered);

        currentOrder.addItem(taco);
        System.out.println("Taco added!");
    }

    private void addToppings(Taco taco, String category, String[] options) {
        while (true) {
            String topping = chooseOptionOrDone("Select " + category + " toppings:", options);
            if (topping == null) {
                return;
            }
            taco.addTopping(new Topping(topping, category, false));

            boolean wantsExtra = Console.promptForBoolean("Extra " + topping + "?");
            if (wantsExtra) {
                taco.addTopping(new Topping(topping, category, true));
            }
        }
    }

    // ===== Add Drink =====
    private void processAddDrink() {
        String size = chooseOption("Select drink size:", drinkSizes);
        String flavor = chooseOption("Select drink flavor:", drinkFlavors);
        currentOrder.addItem(new Drink(size, flavor));
        System.out.println("Drink added!");
    }


    private void processAddChipsAndSalsa() {
        String salsa = chooseOption("Select salsa type:", salsaTypes);
        currentOrder.addItem(new ChipsAndSalsa(salsa));
        System.out.println("Chips & Salsa added!");
    }


    private void processCheckout() {

    }



    private String chooseOption(String title, String[] options) {
      return null;
    }


    private String chooseOptionOrDone(String title, String[] options) {
        return null;

    }
}
