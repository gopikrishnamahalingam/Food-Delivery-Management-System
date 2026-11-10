// package Learning.FileHandling.Buffered;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Customers {
    int id;
    String name;
    String phoneNumber;

    public Customers(int id, String name, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public static void addToText(List<Customers> list) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("customer.txt"))) {
            for (Customers customer : list) {
                writer.write("" + customer.id + "," + customer.name + "," + customer.phoneNumber);
                writer.newLine();
            }
        } catch (IOException ioe) {
            System.out.println(ioe.getMessage());
        }
    }

    public static void takeFromText(List<Customers> list){
        try (BufferedReader reader = new BufferedReader(new FileReader("customer.txt"))) {
            // list.add(new)
            String line;
           while((line = reader.readLine()) != null){
            // System.out.println(line);
            String[] fields = line.split("\\,");
            // System.out.println(Integer.parseInt(fields[0]));
            list.add(new Customers(Integer.parseInt(fields[0]),fields[1],fields[2]));           
           }
        } catch (IOException ioe) {
            System.out.println(ioe.getMessage());
        }
    }
}
