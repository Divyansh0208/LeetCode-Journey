class Cashier {
    private int billCount = 0;
    private int n;
    private int discount;
    private int[] prices = new int[201];
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        for(int i=0; i<products.length; i++) this.prices[products[i]] = prices[i]; 
    }
    public double getBill(int[] product, int[] amount) {
        double total = 0.0;
        for(int i=0; i<product.length; i++) total += amount[i] * prices[product[i]];
        billCount++;
        if(billCount%n==0) total = total * ((100 - discount)/100.0);
        return total;

    }
}