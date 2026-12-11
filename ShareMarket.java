
class Stock {
    int shares = 10;

    synchronized void buyShares(String name, int qty) {
        if (shares >= qty) {
            System.out.println(name + " bought " + qty + " shares");
            shares -= qty;
            System.out.println("Remaining shares: " + shares);
        } else {
            System.out.println(name + " - Shares not available");
        }
    }
}

class Buyer extends Thread {
    Stock s;
    String name;
    int qty;

    Buyer(Stock s, String name, int qty) {
        this.s = s;
        this.name = name;
        this.qty = qty;
    }

    public void run() {
        s.buyShares(name, qty);
    }
}

public class ShareMarket {
    public static void main(String[] args) {
        Stock s = new Stock();

        Buyer b1 = new Buyer(s, "Buyer 1", 5);
        Buyer b2 = new Buyer(s, "Buyer 2", 4);
        Buyer b3 = new Buyer(s, "Buyer 3", 3);

        b1.start();
        b2.start();
        b3.start();
    }
}
