package App.CustomerLoginDetails;

import java.util.LinkedList;

import App.LoginPage.Login;

public class Customer {
    private static int id = 1;
    private String name;
    private String username;
    private String password;
    private String accountCreatedOn;

    static LinkedList<Customer> customerList = new LinkedList<>();

    public Customer(CustomerDTO customer){
        this.name = customer.name;
        this.username = customer.username;
        this.password = customer.password;
        // this.accountCreatedOn = {add date of creation}
    }
    public static void add(Customer customer){
        addToCustomerList(customer);
        addToCredentials(customer);
    }

    static void addToCredentials(Customer customer){
        Login.credentials.put(customer.username, customer.password);
    }
    static void addToCustomerList(Customer customer){
        customerList.add(customer);
        id++;
    }

    // Add to linkedlist and file (handling)
}
