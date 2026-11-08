package App;

import java.util.Arrays;
import java.util.Scanner;

import App.CustomExceptions.CustomExceptions;
import App.CustomerLoginDetails.Customer;
import App.CustomerLoginDetails.CustomerDTO;
import App.LoginPage.Login;
import App.LoginPage.Validation;

public class Menu {
    Login login = new Login();
    Scanner sc = new Scanner(System.in);
    CustomExceptions customExceptions = new CustomExceptions();

    Menu() {
        // loginMenu();
        foodMenu();
    }

    void loginMenu() {
        while (true) {

            System.out.println("\n**** Welcome ****");
            System.out.print("New (N) or Existing (E) Customer: ");
            char choice = sc.next().toLowerCase().charAt(0);

            try {
                if (choice == 'e') {
                    System.out.println("\nNice to have you back!");
                    System.out.print("Enter Username: ");
                    String username = sc.next();
                    System.out.print("Enter Password: ");
                    String password = sc.next();
                    if (login.correctCredentials(username, password)) {
                        System.out.println("Entering the app...");
                        break;
                    } else {
                        throw customExceptions.new InvalidCredentialsException("Invalid Username or Password");
                    }
                } else if (choice == 'n') {
                    System.out.println("\nEnter your details: ");
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    sc.next();
                    String username, password;
                    Validation validation = new Validation();
                    while (true) {
                        try {
                            System.out.print("Enter Username: ");
                            username = sc.next().toLowerCase();
                            if (!validation.validateUsername(username)) {
                                throw customExceptions.new InvalidUsernameException("Username already taken");
                            } else {
                                break;
                            }
                        } catch (CustomExceptions.InvalidUsernameException iue) {
                            System.out.println(iue.getLocalizedMessage());
                        }
                    }
                    while (true) {
                        try {
                            System.out.print("Enter Password: ");
                            password = sc.next();
                            if (validation.validatePasswordLength(password)) {
                                throw customExceptions.new InvalidLengthException("Password length must be atleast 8");
                            } else if (!validation.validatePassword(password)) {
                                // System.out.println(password);
                                throw customExceptions.new InvalidPasswordException(
                                        "Password must contain a number, an uppercase and a lowercase alphabet");
                            }
                            break;
                        } catch (CustomExceptions.InvalidLengthException ile) {
                            System.out.println(ile.getLocalizedMessage());
                        } catch (CustomExceptions.InvalidPasswordException ipe) {
                            System.out.println(ipe.getLocalizedMessage());
                        }
                    }
                    CustomerDTO customerdto = new CustomerDTO(name, username, password);
                    Customer customer = new Customer(customerdto);
                    Customer.add(customer);
                    System.out.println("Added succesfully");
                    // Return
                } else {
                    System.out.println("Enter a valid operation!");
                }
            } catch (CustomExceptions.InvalidCredentialsException ice) {
                System.out.println(ice.getLocalizedMessage());
            }
        }
    }

    void foodMenu() {
        System.out.println("The Indian Restaurant ~~~~");
        System.out.println(" --------------- MENU --------------- ");
        System.out.printf("%-5s %-25s %-6s%n", "No.", "Food Item", "Price");
        TheIndianRestaurant theIndianRestaurant = new TheIndianRestaurant();
        theIndianRestaurant.createPredefinedMenu();
        TheIndianRestaurant.TheIndianRestaurantMenu.forEach(foodItem -> {
            System.out.printf("%-5d %-25s %6s%n", foodItem.id, foodItem.name, "₹"+foodItem.price);
        });
        // Another method
        // for(int i=0; i<TheIndianRestaurant.TheIndianRestaurantMenu.size(); i++){
        // FoodItem foodItem = TheIndianRestaurant.TheIndianRestaurantMenu.get(i);
        // System.out.printf("%-5d %-25s
        // ₹%6.2f%n",foodItem.id,foodItem.name,foodItem.price);
        // }

        // 
        System.out.println("Follow the given format: {{ID,Qnt},{ID,Qnt}}");
        System.out.print("Enter your order: ");
        String order = sc.next();
        OrderList orderList = new OrderList();
        orderList.deserializeOrder(order);
        // System.out.println(Arrays.toString(orderList.orderList.toArray()));
        for (int i = 0; i < orderList.orderList.toArray().length; i++) {
            OrderedFoodItems ofi = orderList.orderList.get(i);
            System.out.println(ofi.id+" "+ofi.name+" "+ofi.price+" "+ofi.quantiity);
        }
        // Format output

    }
}
