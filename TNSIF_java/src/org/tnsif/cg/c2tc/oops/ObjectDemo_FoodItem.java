package org.tnsif.cg.c2tc.oops;

public class ObjectDemo_FoodItem {

    String name;
    double price;
    String category;
     void DisplayDetails(){
         System.out.println("Food Name: "+name);
         System.out.println("Price:"+price);
         System.out.println("Category:"+category);
         System.out.println();
     }

    public static void main(String[] args) {
        ObjectDemo_FoodItem item1 = new ObjectDemo_FoodItem();
        item1.name="big burger";
        item1.price=120.22;
        item1.category="italian";



        ObjectDemo_FoodItem item2 = new ObjectDemo_FoodItem();
        item2.name="small burger";
        item2.price=120.22;
        item2.category="indian";


        ObjectDemo_FoodItem item3 = new ObjectDemo_FoodItem();
        item3.name="panner";
        item3.price=120.22;
        item3.category="indian";


        item1.DisplayDetails();
        item3.DisplayDetails();
        item2.DisplayDetails();


    }
}
