class Solution {
    public String minWindow(String s, String t) {

        if(s==null || t==null || t.length()>s.length())return "";

        Map<Character, Integer> need=new HashMap<>();
        for(int i=0; i<t.length(); i++){
            Character c=t.charAt(i);
            need.put(c, need.getOrDefault(c, 0)+1);
        }

        int required=need.size();
        int formed=0;

        Map<Character, Integer> window=new HashMap<>();
        int left=0, right=0;
        int minLen=Integer.MAX_VALUE;
        int minLeft=0;

        while(right<s.length()){

            Character c=s.charAt(right);
            window.put(c, window.getOrDefault(c, 0)+1);

            //fill the formed
            if(need.containsKey(c) && window.get(c).intValue()==need.get(c).intValue()){
                formed++;
            }

            while(left<=right && formed==required){

                Character leftChar=s.charAt(left);

                //determine the minLen and minLeft

                if(right-left+1 <minLen){
                    minLen=right-left+1;
                    minLeft=left;
                }

                //shrink the windows as long as is valid
                window.put(leftChar, window.get(leftChar)-1);
                if(need.containsKey(leftChar)&& window.get(leftChar)<need.get(leftChar)){
                    formed--;
                }

                left++;

            }

            right++;

        }
        return minLen==Integer.MAX_VALUE?"":s.substring(minLeft, minLen+minLeft);




       
        
        
       

    }
}
       
