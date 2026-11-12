package App.CustomerLoginDetails;

import java.io.Serializable;
import java.util.LinkedList;

import App.Database_FileHandling.CustomerDetails;
import App.LoginPage.Login;

public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int id = 1;
    private String name;
    private String username;
    private String password;
    private String accountCreatedOn;
    private String address = null;

    public static LinkedList<Customer> customerList = new LinkedList<>();

    public Customer(CustomerDTO customer){
        this.name = customer.name;
        this.username = customer.username;
        this.password = customer.password;
        // this.accountCreatedOn = {add date of creation}
    }
    public Customer(){
    }
    public static void add(Customer customer){
        addToCustomerList(customer);
        addToCredentials(customer);
        new CustomerDetails().serialization(customerList);
    }
    public static void refreshCredentials(){
        for (Customer customer : customerList) {
            addToCredentials(customer);
        }
    }
    static void addToCredentials(Customer customer){
        Login.credentials.put(customer.username, customer.password);
    }
    static void addToCustomerList(Customer customer){
        customerList.add(customer);
        id++;
    }
    public static Customer getCustomerByUsername(String username){
        for(int i=0; i< customerList.size(); i++){
            if(customerList.get(i).username.equals(username)){
                return customerList.get(i);
            }   
        }
        return null;
    }
    public String getCustomerName(){
        return this.name;
    }
    public String getCustomerAddress(){
        // if(this.address == null){
        //     return "NA";
        // }
        // else{
            return this.address;
        // }
    }
    public void addAddress(String address){
        this.address = address;
    }
    // Add to linkedlist and file (handling)
}
