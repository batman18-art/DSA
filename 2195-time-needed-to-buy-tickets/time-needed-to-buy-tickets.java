class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<tickets.length;i++){
            if(i==k){
                q.add(Integer.MIN_VALUE);
            }
            else{
            q.add(tickets[i]);
            }
        }
        int count=0;
        while(q.size()>0){
            int bac=q.remove();
            if(bac==0) continue;
            if(bac==Integer.MIN_VALUE){
                int sBac=tickets[k];
                tickets[k]=tickets[k]-1;
                if(sBac==1) 
                {
                    // count++;
                    break;
                }
                q.add(Integer.MIN_VALUE);
            }else{
            q.add(bac-1);
            }
            count++;
        }
        return count+1;
    }
}