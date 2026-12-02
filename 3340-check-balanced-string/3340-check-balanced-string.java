class Solution {
    public boolean isBalanced(String num) {

        char[] ch=num.toCharArray();
        int n=ch.length;
        int[] nums=new int[n];
        for(int i=0;i<n;i++)
        {
            nums[i]=ch[i]-'0';
        }
        int sum1=0;
        int sum2=0;
        for(int i=0;i<=n-1;i+=2)
        {
            sum1+=nums[i];
        }
        for(int i=1;i<n;i+=2)
        {
            sum2+=nums[i];
        }
        return sum1==sum2;
    }
}