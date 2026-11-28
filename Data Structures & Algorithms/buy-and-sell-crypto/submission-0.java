class Solution {
    public int maxProfit(int[] prices) {
        /**
        [10,1,5,6,7,1]

        */

        int minPrice=Integer.MAX_VALUE;
        int maxProfit=0;

        for(int price: prices){
            int profit=price-minPrice;

            if(price<minPrice){
                minPrice=price;
            }else if(profit>maxProfit){
                maxProfit=profit;
            }


        }
        return maxProfit;

      
       

    
    }
}
