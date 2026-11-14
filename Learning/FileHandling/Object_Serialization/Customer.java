// package Learning.FileHandling.Object_Serialization;

import java.io.Serializable;

public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;

    String name;
    int age;

    Customer(String n, int a) {
        name = n;
        age = a;
    }

}
