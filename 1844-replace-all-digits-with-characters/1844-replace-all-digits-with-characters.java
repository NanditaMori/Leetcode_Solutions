class Solution {
    public String replaceDigits(String s) {
        String ans = "";
        for(int i=0 ; i<s.length() ; i++)
        {
            if(i%2 == 0)
            {
                ans = ans + s.charAt(i);
            }
            else{
                int num = s.charAt(i) - '0';
                ans = ans + (char)(s.charAt(i-1)+num);
            }
        }
        return ans;
    }
}