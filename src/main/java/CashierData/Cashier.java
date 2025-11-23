
package CashierData;

public class Cashier {
  
    private int CashierID;
    private String CashierUsername;
    private String CashierPassword;

    public Cashier(int CashierID, String CashierUsername, String CashierPassword) {
        this.CashierID = CashierID;
        this.CashierUsername = CashierUsername;
        this.CashierPassword = CashierPassword;
    }

    public int getCashierID() {
        return CashierID;
    }

    public void setCashierID(int CashierID) {
        this.CashierID = CashierID;
    }

    public String getCashierUsername() {
        return CashierUsername;
    }

    public void setCashierUsername(String CashierUsername) {
        this.CashierUsername = CashierUsername;
    }

    public String getCashierPassword() {
        return CashierPassword;
    }

    public void setCashierPassword(String CashierPassword) {
        this.CashierPassword = CashierPassword;
    }


}
    

