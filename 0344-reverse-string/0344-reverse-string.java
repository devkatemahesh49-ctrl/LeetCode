class Solution {
    public void reverseString(char[] s) {
        int k=0;
        char[] res=new char[s.length];
        for(int i=s.length-1;i>=0;i--)
        {
            res[k++]=s[i];
        }
        for(int i=0;i<res.length;i++)
        {
            s[i]=res[i];
        }
        
    }
}