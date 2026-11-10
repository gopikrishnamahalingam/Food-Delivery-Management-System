// package Learning.FileHandling.Buffered;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.BufferedWriter;
public class Main {
    public static void main(String[] args) {

        Customers cs = new Customers(0, null, null);
        
        List<Customers> list = new ArrayList<>();
        cs.takeFromText(list);
        // list.add(new Customers(1, "Khush", "9876598765"));
        // list.add(new Customers(2, "Gopi", "9876598665"));
        // list.add(new Customers(3, "Krishna", "9876598745"));
        cs.addToText(list);
        for (Customers customers : list) {
            System.out.println(customers.name);
        }
    }
    // 3,Krishna,9876598745
}
