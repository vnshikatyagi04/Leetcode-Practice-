class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int a:nums){
            set.add(a);
        }
        for(int num:nums){
            int rev=reve(num);
            if(!set.contains(rev)){
                return num;
            }
        }
        return -1;
        
    }
    public static int reve(int a){
        int rev=0;
        while(a>0){
            rev=rev*10+a%10;
            a/=10;
        }
        return rev;
    }
}