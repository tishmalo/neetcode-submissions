class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if(s1.length()>s2.length())return false;

        int[] s1Count=new int[26];
        int[] s2Count=new int[26];

        for(int i=0; i<s1.length(); i++){

            s1Count[s1.charAt(i)-'a']++;
            s2Count[s2.charAt(i)-'a']++;
        }

        for(int left=0, right=s1.length(); right<s2.length(); left++, right++){

            if(matches(s1Count,s2Count))return true;

            s2Count[s2.charAt(left)-'a']--;
            s2Count[s2.charAt(right)-'a']++;

        }
        return matches(s1Count, s2Count);

    }

    private boolean matches(int[] s1Freq, int[] s2Freq){

        for(int i=0; i<26; i++){
            if(s1Freq[i]!=s2Freq[i]){
                return false;
            }
        }

        return true;
    }
}
