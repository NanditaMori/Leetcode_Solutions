class Solution {
    public int secondHighest(String s) {
        int secondLargest = -1;
        int largest = -1;
        
        for(int i=0 ; i<s.length() ; i++)
        {
            if(s.charAt(i)>='0' && s.charAt(i)<='9')
            {
                int num = (int)s.charAt(i)-'0';
                if(num > largest)
                {
                    secondLargest = largest;
                    largest = num;
                }
                if(num < largest && num > secondLargest)
                {
                    secondLargest = num;
                }
            }
        }
        return secondLargest;
    }
}