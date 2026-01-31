import java.util.HashMap;
import java.util.Map;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> LastIndex=new HashMap<>();
        int left=0;
        int maxLen=0;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            if(LastIndex.containsKey(ch)&&LastIndex.get(ch)>=left){
                left=LastIndex.get(ch)+1;
            }
            LastIndex.put(ch,right);
            maxLen=Math.max(maxLen,right-left+1);
        }
        return maxLen;
    }
    public static void main(String[] args) {
        System.out.println("Enter the string");
        Scanner s=new Scanner(System.in);
        String str=s.next();
        System.out.println(lengthOfLongestSubstring(str));
        
    }
}