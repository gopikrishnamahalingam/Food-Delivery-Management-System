package App.OrderDetails;

public class Order {
    public static int orderCounter = 0;
    public Order(){
        orderCounter++;
    }
    // No Order is stored
    public void displayOrder(OrderList orderList){
        System.out.println("----------------- Order Details --------------------- ");
        System.out.println("Order No.: "+orderCounter);
        double total = 0;
        System.out.printf("%-5s %-25s %-10s %-4s %-10s%n","FID","Name","Price", "Qtn", "Price");
        for (int i = 0; i < orderList.CustomerOrderList.toArray().length; i++) {
            OrderedFoodItems ofi = orderList.CustomerOrderList.get(i);
            System.out.printf("%-5d %-25s %-10.2f %-4d %-10.2f%n",ofi.id, ofi.name, ofi.price, ofi.quantiity, (ofi.price*ofi.quantiity));
            total += (ofi.price * ofi.quantiity);
        }
        System.out.println("-----------------------------------------------------");
        System.out.printf("%-47s %-10.2f","Total",total);
    }
}
