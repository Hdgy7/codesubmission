class Solution {
    public int maxProfit(int[] prices) {

        int n=prices.length;
        if(n<=1)return 0;
        int min=0;
        int max=1;
        int mintemp=0;
        for(int i=1;i<n;i++){
            if(prices[min]>prices[i]){
            mintemp=i;
            }
            if(prices[max]<prices[i])max=i;
            if(mintemp<=max) min = mintemp;
        }
        System.out.println(min+" "+max);
        if(min<max)return prices[max]-prices[min];
        else return 0;
    }
}
