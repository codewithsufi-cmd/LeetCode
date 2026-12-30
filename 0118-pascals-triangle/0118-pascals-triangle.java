class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>(Arrays.asList(1)));
        for(int row=1;row<numRows;row++){
            List<Integer> NewRow = new ArrayList<>();
            NewRow.add(1);
            List<Integer> PrevRow = new ArrayList<>();
            PrevRow.addAll(res.get(row-1));
            for(int i=1;i<row;i++){
                NewRow.add(PrevRow.get(i)+PrevRow.get(i-1));
            }
            NewRow.add(1);
            res.add(NewRow);
        }

        return res;
    }
}