public class BuySellstocks {
    public static int buysell(int prices[]){
        int buyPrice = Integer.MAX_VALUE; // Initialize buy price as infinity
        int maxProfit = 0; // Maximum profit that could be achieved
        for(int i=0; i<prices.length;i++){
            if(buyPrice < prices[i]){ // If the current price is greater than the buy price
                int profit = prices[i] - buyPrice; // Calculate profit
                maxProfit = Math.max(maxProfit, profit); // Update maxProfit if profit is greater than maxProfit
            }else{
                buyPrice = prices[i];
            }
        }
        return maxProfit;
    }
    public static void main(String[] args) {
        int prices[] = {7,1,5,3,6,4};
        //int prices[] = {7,6,4,3,1};
        System.out.println(buysell(prices)); // Output: 5
    }
}
