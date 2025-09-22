
public class buySellStocks {
    public static int stocks(int prices[]){
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for(int i=0;i<prices.length;i++){
            
            if(buyPrice < prices[i]){ // if we can buy at lower price
                int profit = prices[i] - buyPrice; // calculate profit
                            maxProfit = Math.max(profit, maxProfit); // update maxProfit
            }else{
                buyPrice = prices[i]; // if we can't buy at lower price, update buyPrice
            }

        }
        return maxProfit;
    }
    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};
        System.out.println(stocks(prices));
    }
}
