class Solution {
    public boolean isPalindrome(String s) {
        // StringBuilder sb = new StringBuilder();
        // for(int i = 0 ; i < s.length() ;i++ ) {
        //     char a = s.charAt(i);
        //     if(Character.isLetterOrDigit(a)) {
                
        //         sb.append(Character.toLowerCase(a));
        //     }
        // }
        // String sbts = sb.toString();
        // int left = 0;
        // int right =sbts.length()-1;
        // while(left <right) {
        //     if(sbts.charAt(left) != sbts.charAt(right)) {
        //         return false;
        //     }
        //     left++;
        //     right--;
        // }
        // return true;

        
        int left = 0;
        int right = s.length()-1;
        while(left < right) {
            while(left < right  && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while(left < right  && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            if( Character.toLowerCase( s.charAt(left) ) != Character.toLowerCase( s.charAt(right) ) ) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
