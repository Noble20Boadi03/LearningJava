
public class Main{
    public static void main(String[] args){

        CoperateCompany freebedCompany = new CoperateCompany();

        freebedCompany.buy(34.2, 20);
        freebedCompany.buy(21.8, 43);
        freebedCompany.sell(4.9, 22);

        System.out.println("Total number of shares: " + freebedCompany.getShares());
        System.out.println("Current stock price: " + freebedCompany.getPrice());
        System.out.println("Average share price: " + freebedCompany.getAverage());
    }
}