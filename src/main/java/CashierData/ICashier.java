
package CashierData;

import java.util.ArrayList;

public interface ICashier {
    
    
public abstract boolean add(Cashier cashier);
    public abstract boolean delete(int cashierID);
    public abstract boolean update(Cashier cashier);
    public abstract Cashier find(int cashierID);
    public abstract  Cashier find(String CashierUsername);
    public abstract ArrayList<Cashier> getAll();
    public abstract boolean findcheck(int cashierID);

}
    
 

    

