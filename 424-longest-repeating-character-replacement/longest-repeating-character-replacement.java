class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left=0;
        int right=0;
        int maxwin=0;
        int maxfreq=0;

        for(right=0;right<s.length();right++){
            freq[s.charAt(right)-'A']++;
            maxfreq = Math.max(maxfreq,freq[s.charAt(right)-'A']);
            int winlen = right-left+1;


            if(winlen-maxfreq>k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            winlen = right-left+1;
            maxwin = Math.max(maxwin,winlen);



        }
        
    return maxwin;
    }
}