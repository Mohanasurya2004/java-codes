import java.util.*;
    public class longsubstr {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String s = sc.nextLine();
            int start=0,maxLen=0,maxStart=0;
            LinkedHashMap<Character,Integer> seen = new LinkedHashMap<>();
            for(int end=0;end<s.length();end++){
                char ch = s.charAt(end);
                if(seen.containsKey(ch)&&seen.get(ch)>=start){
                    start = seen.get(ch)+1;
                }
                seen.put(ch, end);
                if(end-start+1>maxLen){
                    maxLen = end-start+1;
                    maxStart = start;
                }
            }
            String longestSubString = s.substring(maxStart,maxStart+maxLen);
            System.out.println("Longest substring : "+longestSubString);
            System.out.println("Length: "+maxLen);
        }
    }

