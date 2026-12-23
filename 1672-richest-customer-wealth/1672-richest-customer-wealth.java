class Solution {
    public int maximumWealth(int[][] accounts) {
        int rich = 0;
        for(int i=0;i<accounts.length;i++){
            int cust = 0;
            for(int j=0;j<accounts[i].length;j++){
                cust += accounts[i][j];
            }
            rich =  Math.max(rich,cust);
        }
        return rich;
    }
}