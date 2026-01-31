import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;
class Main {
    public static int SubstringKProblem(String s,int k){
        if(k==0 || s.length()==0)
        return 0;
        Map<Character,Integer> CharSet=new HashMap<>();
        int maxLen=0;
        int left=0;
        int i=0;
        for(int right=0;right<s.length();right++){
            //System.out.println(i++ + "------"+s.substring(left,right+1));
            char ch=s.charAt(right);
            CharSet.put(ch, CharSet.getOrDefault(ch, 0) + 1);
            while(CharSet.size()>k){
                char leftChar=s.charAt(left);
                left++;
                if(CharSet.get(leftChar)-1 == 0){
                    CharSet.remove(leftChar);
                }else{
                    CharSet.put(leftChar,CharSet.get(leftChar)-1);
                }
            }
           
            //CharSet.forEach((key,value)->System.out.println("("+key+","+value+")"));
            //System.out.println("l-"+left+" - r-"+right+"----------------");
            maxLen=Math.max(maxLen,right-left+1);
        }
        return maxLen;
    }
    public static void main(String[] args) {
        System.out.println("Enter the string");
        Scanner s=new Scanner(System.in);
        String str=s.next();
        System.out.println("Enter K");
        int K= s.nextInt();
        System.out.println(SubstringKProblem(str,K));
        
    }
}