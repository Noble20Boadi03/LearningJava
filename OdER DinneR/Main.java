
public class Main{
    public static void main(String[] args){

        Order jane = new Order("Jane");
        jane.makeOrder("waakye","3 scoops",20.0);
        jane.makeOrder("egg","1",3.5);
        jane.makeOrder("gari","1 scoop",2.0);


        Order kathe = new Order("kathe");
        kathe.makeOrder("rice","3 scoops",20.0);
        kathe.makeOrder("egg","1",3.5);
        kathe.makeOrder("salad","1 scoop",2.0);

        jane.getBill();
        kathe.getBill();

    }
}