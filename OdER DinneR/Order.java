import java.util.ArrayList;

public class Order {
    
    private Double amount = 0.00;
    private String name;
    private ArrayList<String> Fd;
    private ArrayList<Double> Prc;

    public Order(String name){
        this.name = name;
        Fd = new ArrayList<>();
        Prc = new ArrayList<>();
    }

    public void makeOrder(String food, String quantity, Double price){
        Fd.add(food);
        Prc.add(price);
        amount += price;
    }

    public void getBill(){
        System.out.println(name + " Here is your bill:");
        System.out.println("\n");

        for(int i = 0; i < Fd.size(); i++) {
            System.out.println(Fd.get(i));
        }
        System.out.println("total amount: " + amount);
        System.out.println("\n");
    }

}
