class Solution {
    public int lengthOfLastWord(String s) {
        String []arr=s.trim().split(" ");
        int temp=0;
        for(int i=arr.length-1;i>arr.length-2;i--)
        {
          if(!arr[i].isEmpty()) {
                temp = arr[i].length();
            }
        }
        return temp;
    }
}