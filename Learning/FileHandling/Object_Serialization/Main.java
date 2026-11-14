// package Learning.FileHandling.Object_Serialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.UncheckedIOException;
import java.util.ArrayList;

// import Learning.FileHandling.Object_Serialization.Customer;

public class Main {
    void serialization(ArrayList<Customer> al){
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("CustomerData.dat"))) {
            out.writeObject(al);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            // TODO: handle exception
        }
        //TODO Chocolate
    }
    @SuppressWarnings("unchecked")
    void deserialization(ArrayList<Customer> al)  {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("CustomerData.dat"))) {
            // al = (ArrayList<Customer>) in.readObject();
            // System.out.println(al);
            ArrayList<Customer> g  = (ArrayList<Customer>) in.readObject();
            for (Customer customer : g) {
                al.add(customer);                
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            // TODO: handle exception
        }
    }
    public static void main(String[] args) {
        Main m = new Main();
        ArrayList<Customer> al = new ArrayList<>();
        m.deserialization(al);
        al.add(new Customer("Leen", 19));
        // al.add(new Customer("Gopi", 20));
        m.serialization(al);
        for (Customer c : al) {
            System.out.println(c.name);
        }
        // TODO Validation

        // 
        // 
    }
}
