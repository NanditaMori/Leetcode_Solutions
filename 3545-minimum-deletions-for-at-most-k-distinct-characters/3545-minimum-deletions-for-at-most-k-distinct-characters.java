class Solution {
    public int minDeletion(String s, int k) {

        int[] frequency = new int[26];

        for(int i = 0; i < s.length(); i++)
        {
            frequency[s.charAt(i) - 'a']++;
        }

        // Count distinct characters
        int distinct = 0;

        for(int i = 0; i < 26; i++)
        {
            if(frequency[i] > 0)
            {
                distinct++;
            }
        }

        int count = 0;

        // Delete least frequent characters
        while(distinct > k)
        {
            int min = Integer.MAX_VALUE;
            int index = -1;

            for(int j = 0; j < frequency.length; j++)
            {
                if(frequency[j] > 0 && frequency[j] < min)
                {
                    min = frequency[j];
                    index = j;
                }
            }

            count += frequency[index];
            frequency[index] = 0;

            distinct--;
        }

        return count;
    }
}