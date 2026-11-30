class Cashier {
    private final int n;
    private final double discountMultiplier;
    private final int[] priceMap;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
     
        this.discountMultiplier = (100.0 - discount) / 100.0;
        this.priceMap = new int[201];
        this.customerCount = 0;

        for (int i = 0; i < products.length; i++) {
            priceMap[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        long subtotal = 0;
        for (int i = 0; i < product.length; i++) {
            subtotal += (long) priceMap[product[i]] * amount[i];
        }

        customerCount++;
        if (customerCount == n) {
            customerCount = 0;
            return subtotal * discountMultiplier;
        }

        return subtotal;
    }
}

