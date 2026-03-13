
public class Main{
    public static void main(String[] args){

        Bankacc Debb = new Bankacc("Debb");
        Debb.deposit(2583.0);
        Debb.withdraw(583.0);

        Bankacc Jess = new Bankacc("Jess");
        Jess.deposit(1783.0);
        Jess.withdraw(713.0);

        Debb.transfer(1000.0, Jess);
        Jess.transfer(1000.0, Debb);

    }
}