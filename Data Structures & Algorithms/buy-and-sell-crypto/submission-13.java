class Solution {
    public int maxProfit(int[] prices) {
        int l = 0;
        int r = 1;
        int max = 0;

        while(r<prices.length){ //while r is less than the whole length and not l so it not otu of index
            if(prices[l]>prices[r]){ // if price l is bigger than price right, then price right is a whole new low which should allow for maximum profit
                 l = r;
                
            }
            if((prices[r] - prices[l]) > max){ //if prices l = r is more than max then max have a new maximum
                max = (prices[r] - prices[l]);
            }
            r++;


        }

        return max;


        
    }
}
