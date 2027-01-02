class Solution {
    public int longestPalindrome(String s) {
        int []count=new int[128];
        for(int i=0;i<s.length();i++)
        {
            count[s.charAt(i)]++;
        }
        int sum=0;
        for(int i=0;i<count.length;i++)
        {
            sum=sum+(count[i]/2)*2;
        }

        if(sum < s.length()) {
            sum++;
        }

        return sum;
    }
}