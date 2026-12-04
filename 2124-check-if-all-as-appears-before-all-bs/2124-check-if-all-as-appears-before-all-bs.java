class Solution {
    public boolean checkString(String s) {
        boolean foundB = false;
        for(int i=0 ; i<s.length() ; i++)
        {
            if(foundB == true && s.charAt(i)=='a')
            {
                return false;
            }
            if(s.charAt(i) != 'a')
            {
                foundB = true;
            }
        }
        return true;
    }
}