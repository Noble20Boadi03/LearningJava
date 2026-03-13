public class CoperateCompany {
    
    private int shares;
    private double price;
    private double capital;

    public void buy(double p, int s){
        price = p;
        shares += s;
        capital += s * p;
    }
    public void sell(double p, int s){
        price = p;
        shares -= s;
        capital -= s * p;
    }

    public int getShares(){
        return shares;
    }
    public double getPrice(){
        return price;
    }
    public double getAverage(){
        return capital / getShares();
    }
}
