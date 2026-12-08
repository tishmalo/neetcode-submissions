class Solution {
    public int characterReplacement(String s, int k) {
        /**
        s = "A AAB A B B"
         k = 1
        XXXX
        YYYY
         4
        */

        int left=0, maxFreq=0, maxLen=0;
        HashMap<Character, Integer> count=new HashMap<>();

        for(int right=0; right<s.length(); right++){

            char c=s.charAt(right);

            count.put(c, count.getOrDefault(c, 0)+1);

            maxFreq=Math.max(maxFreq, count.get(c));

            int windowSize=right-left+1;
            if(windowSize-maxFreq>k){

                char leftChar=s.charAt(left);

                count.put(leftChar, count.get(leftChar)-1);
                left++;


            }else{

                maxLen=Math.max(maxLen, windowSize);

            }

        }
        return maxLen;



        
    
        


        
    }
}
