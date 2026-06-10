import java.util.*;
public class RestaurantBilling{
    public static void main(String args[])
    {
        HashMap<String,Integer> menu=new HashMap<String,Integer>();
        menu.put("Biryani",550);
        menu.put("juicymandi",400);
        menu.put("Butterchick",450);
        menu.put("Paneerbiryani",399);
        int total=0;
        Scanner sc=new Scanner(System.in);
        String choice="yes";
        while((choice.equals("yes")))
        {
            System.out.println("Enter food to order");
            String food=sc.next();
            if(menu.containsKey(food))
            {
                total+=menu.get(food);
            }
            else{
                System.out.println(food+"not available");
            }
            System.out.println("wants to order more (yes/no)?");
            choice=sc.next();
        }
        System.out.println(total+((total*10)/100));
    }
}
