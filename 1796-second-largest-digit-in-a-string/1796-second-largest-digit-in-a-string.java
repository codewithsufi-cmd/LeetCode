class Solution {
    public int secondHighest(String s) {
        int lar=Integer.MIN_VALUE;
        int sec_lar=Integer.MIN_VALUE;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int num = Character.getNumericValue(ch);
                if(num>lar){
                    lar=num;
                }
            }
        }
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int num = Character.getNumericValue(ch);
                if(num>sec_lar && num!=lar){
                    sec_lar=num;
                }
            }
        }
        return (sec_lar==Integer.MIN_VALUE)?-1:sec_lar;
    }
}