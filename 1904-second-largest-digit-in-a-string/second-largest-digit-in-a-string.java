class Solution {
    public int secondHighest(String s) {
        char[] arr=s.toCharArray();
        int f=-1;
        int sec=-1;
        /*
        for(int i=0;i<n;i++){
            if(arr[i].isDigit()){
                ans[i]=arr[i]
            }
        }*/
        for(char ch:arr){
            if(Character.isDigit(ch)){
                int d=ch-'0';
                if(d>f){
                sec=f;
                f=d;
            }else if(d!=f && d>sec){
                sec=d;
            }
        }
        }
        return sec;
    }
}