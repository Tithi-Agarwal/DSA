//1357. Apply Discount Every n Orders
import java.util.*;

class Cashier {
    int num, dis;
    HashMap<Integer, Integer> record = new HashMap<>();
    int counter = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        num = n;
        dis = discount;
        int i = 0;
        for(int p: prices)
        {
            record.put(products[i++], p);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double total = 0;
        int ind = 0;
        counter++;
        for(int pid: product)
        {
            int cost = record.get(pid);
            total += (double)(cost * amount[ind++]);
        }
        if(counter % num == 0)
        return total * ((100-dis) / 100.0);

        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */