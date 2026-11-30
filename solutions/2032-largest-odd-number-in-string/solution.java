class Solution {
    public String largestOddNumber(String num) {
        int left = 0;
        while(left < num.length() && num.charAt(left) == '0' ){
            left++;
        }
        int right = 0;
        for(right =num.length()-1;right>=left ;right--){
            if(num.charAt(right) %2 != 0){
                return num.substring(left,right+1);
            }
        }
        return "";
    
    }
}
