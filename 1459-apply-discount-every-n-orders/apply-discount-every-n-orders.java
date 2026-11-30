class Cashier {
    private final int n;
    private final double dis;
    private final Map<Integer,Integer> map;
    private int cus;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.dis=(100.0-discount)/100.0;
        this.map=new HashMap<>(products.length);
        this.cus=0;
        for(int i=0;i<products.length;i++){
            map.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        cus++;
        double total=0;
        for(int i=0;i<product.length;i++){
            total+=map.get(product[i])*amount[i];
        }
        if(cus%n==0){
            total*=dis;
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */