// Given an array arr[] denoting the cost of stock on each day, the task is to find the maximum total profit if we can buy and sell the stocks any number of times.

// Note: We can only sell a stock which we have bought earlier and only one instance of stock can be traded.

// Examples:

// Input: arr[] = [100, 180, 260, 310, 40, 535, 695]
// Output: 865
// Explanation: Buy the stock on day 0 and sell it on day 3 => 310 – 100 = 210 Buy the stock on day 4 and sell it on day 6 => 695 – 40 = 655 Maximum Profit  = 210 + 655 = 865

class Solution {
    public int maximumProfit(int prices[]) {
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            maxProfit += Math.max(0, prices[i] - prices[i - 1]);
        }

        return maxProfit;
    }
}

// Input: {100, 695, 180, 260, 310}
// here prices[i] is the sell price and price[i-1] is the buy price
// Day	Price	Action	Profit
// 0	  100	    Buy	    0
// 1	  695	    Sell	  595
// 2	  180	    Buy	    0
// 3	  260	    Sell	  80
// 4	  310	    Sell	  50
// Total maximum profit = 595 + 80 + 50 = 725
