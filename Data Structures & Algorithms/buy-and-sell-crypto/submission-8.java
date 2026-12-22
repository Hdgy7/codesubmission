class Solution {
    public int maxProfit(int[] prices) {

        int n=prices.length;
        if(n<=1)return 0;
        int min=0;
        int max=1;
        int temp=0;
        for(int i=1;i<n;i++){
            if(min!=temp)temp=min;
            if(prices[min]>prices[i]){
            min=i;
            }
            if(prices[max]<prices[i])max=i;
            //if(min>max) min = temp;
        }
        
if(min>max)min=temp;
System.out.println(min+" "+max);
        if(min<max)return prices[max]-prices[min];
        else return 0;
    }
}
