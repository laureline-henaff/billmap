package main;

import java.io.Serializable;

public class Billboard implements Serializable {
    private int available;
    private double price;

    public Billboard(double price) {
        this.price = price;
        available = 1;
    }

    public int getAvailable() {
        return available;
    }

    public void setAvailable(int available) {
        //1: ok, 2: almost ok, 3: not ok
        if (available == 1 || available == 0 || available == -1)
            this.available = available;
        else
            System.out.println("Erreur"); //TODO: see what to do here
    }

    @Override
    public String toString() {
        return "Billboard with price : " + price;
    }

    public double getPrice() {
        return price;
    }
}
