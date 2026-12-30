class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        for(int row=0;row<numRows;row++){
            List<Integer> CurrentRow = new ArrayList<>();
            for(int col=0;col<=row;col++){
                    if(col==0 || col==row){
                        CurrentRow.add(1);
                    } else{
                        List<Integer> PrevRow = res.get(row-1);
                        CurrentRow.add(PrevRow.get(col)+PrevRow.get(col-1));
                    }
                }
                res.add(CurrentRow);
            }
        return res;
    }
}