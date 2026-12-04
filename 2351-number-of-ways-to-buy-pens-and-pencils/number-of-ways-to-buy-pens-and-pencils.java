class Solution {
    public long waysToBuyPensPencils(int total, int cost1, int cost2) {
        int pen = 0;
        int pencil = 0;
        long count = 0;
        if(cost1>total && cost2>total){
            return 1;
        }
        int x=total/cost1;
        int y=total/cost2;

        for(pen = 0; pen<=x; pen++){
            pencil = (total - (pen*cost1))/cost2 + 1;
            count += pencil;
        }

        return count;
    }
}