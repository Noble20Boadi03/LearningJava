 public class Bankacc {
    
    private Double balance;
     private String name;

     public Bankacc(String name){
         this.name = name;
         balance = 0.00;
     }

    public String getName(){
        return name;
    }

    public void deposit(Double amount){
        balance += amount;
    }

    public Double getBalance(){
        return balance;
    }

    public void withdraw(Double amount){
        if(amount <= this.balance){
            balance -= amount;
            System.out.println(name + " has balance " + balance);
        }
        else{
            System.out.println( "Transaction to " + name + " failed" );
        }
    }

    public void transfer(Double amount, Bankacc bA){
        if(amount <= this.balance){
            this.balance -= amount;
            bA.balance += amount;
            System.out.println("New balance: " + balance);
        }
        else{
            System.out.println("Transaction to " + name + " failed");
        }
    }
}
