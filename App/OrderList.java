package App;

import java.util.ArrayList;

import App.CustomExceptions.CustomExceptions.InvalidOrderFormatException;

public class OrderList {
    void createIntoOrder(String s) {

    }
    public ArrayList<OrderedFoodItems> orderList = new ArrayList<>();
    void deserializeOrder(String order) {
        try{
            for(int i=0; i<order.length(); i++){
                if(order.charAt(i) == '{' || order.charAt(i) == '}' || order.charAt(i) == ','){
                    continue;
                }
                // {{,},{,}}
                FoodItem foodItem = null;
                int foodId = Integer.parseInt(order.substring(i, order.indexOf(',', i)));
                for(int j=0; j<TheIndianRestaurant.TheIndianRestaurantMenu.size(); j++){
                    if(TheIndianRestaurant.TheIndianRestaurantMenu.get(j).id == foodId){
                        foodItem = TheIndianRestaurant.TheIndianRestaurantMenu.get(j);
                        break;
                    }
                }
                // Add validation
                // if(foodItem == null){
                    // throw an error
                // }
                orderList.add(new OrderedFoodItems(foodItem, Integer.parseInt(order.substring(order.indexOf(',', i)+1,order.indexOf('}', i)))));
                i = order.indexOf('}', i);
    
            }
        }catch(Exception e){
            // System.out.println(e.getMessage());
            // throw new InvalidOrderFormatException("");   
        }
    }
}
