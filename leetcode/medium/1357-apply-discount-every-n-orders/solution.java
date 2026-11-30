class Cashier {
    int pro[];
    int price[];
    int disco,n,count=0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        disco=discount;
        pro=products;
        price=prices;
        this.n=n;
    }
    
    public double getBill(int[] product, int[] amount) {
     count++;
     double bill=0;
     for(int i=0;i<product.length;i++){
        int index=0;
        for(int j=0;j<pro.length;j++){
            if(pro[j]==product[i]){
                index=j;
                break;
            }
        }
        bill+=price[index]*amount[i];
     }
     if(count==n){
        count=0;
        bill*=(100.0-disco)/100;
     }
     return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */