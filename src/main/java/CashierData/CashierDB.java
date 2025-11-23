package CashierData;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;


public class CashierDB implements ICashier {

    private File file;

    public CashierDB() {
        file = new File("CashierDetails.txt");
        
    }

    @Override
    public boolean add(Cashier cashier) {
        try {
            FileWriter fw = new FileWriter(file, true);
            String line = cashier.getCashierID() + ":";
            line = line + cashier.getCashierUsername() + ":";
            line = line + cashier.getCashierPassword() + "\n";
            fw.write(line);
            fw.close();
            return true;
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return false;
        }

    }

    @Override
    public boolean delete(int cashierID) {
        ArrayList<Cashier> cashierList = getAll();
        boolean check = false;
        for (Cashier cashier : cashierList) {
            check = cashier.getCashierID() == cashierID;
            if (check) {
                cashierList.remove(cashier);
                break;
            }
        }
        if (check == false) {
            return false;
        }
        try {
            FileWriter fw = new FileWriter(file);
            for (Cashier cashier : cashierList) {
                add(cashier);
            }
            return true;
        } catch (Exception e) {
            System.out.println("An error occured in writing to the file" + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Cashier cashier) {
        ArrayList<Cashier> cashierList = getAll();
        for (Cashier cashier1 : cashierList) {
            if (cashier1.getCashierID() == cashier.getCashierID()) {
                cashierList.remove(cashier1);
                cashierList.add(cashier);
                break;
            }
        }
        try {
            FileWriter fw = new FileWriter(file);

            for (Cashier cashier1 : cashierList) {
                add(cashier1);
            }
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }

    }

    @Override
    public Cashier find(int cashierID) {
        ArrayList<Cashier> cashierList = getAll();
        for (Cashier cashier : cashierList) {
            if (cashier.getCashierID() == cashierID) {
                return cashier;
            }
        }
        return null;
    }
    
        @Override
    public Cashier find(String CashierUsername) {
        ArrayList<Cashier> cashierList = getAll();
        for (Cashier cashier : cashierList) {
            if (cashier.getCashierUsername().equals(CashierUsername)) {
                return cashier;
            }
        }
        return null;
    }
    
    @Override
    public boolean findcheck(int cashierID) {
        ArrayList<Cashier> cashierList = getAll();
        for (Cashier cashier : cashierList) {
            if (cashier.getCashierID() == cashierID) {
                return true;
            }
        }
        return false;
    }

    @Override
    public ArrayList<Cashier> getAll() {
        try {
            Scanner sc = new Scanner(file);
            ArrayList<Cashier> cashierList = new ArrayList<>();
            while (sc.hasNextLine()) {
                String line = sc.nextLine();

                String[] arr = line.split(":");
                int cashierID = Integer.valueOf(arr[0]);
                String cashierUsername = arr[1];
                String cashierPassword = arr[2];
                Cashier cashier = new Cashier(cashierID, cashierUsername, cashierPassword);
                cashierList.add(cashier);
            }
            return cashierList;
        } catch (FileNotFoundException ex) {
            Logger.getLogger(CashierDB.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }

    }



}
