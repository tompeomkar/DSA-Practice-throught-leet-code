import java.util.*;

class MaxSubStringLength
{
	public static void main(String[] args) 
	{
		String str = "abcabcbb";
		
		
		
		int len = lengthOfLongestSubstring(str);
		
		System.out.println("\nstr:" + str);
		
		System.out.println("\n\nmax substring lenght:" + len);
	}
	
	static public int lengthOfLongestSubstring(String s) {
		
		int start = 0;
		int end = 0;
		int maxLength = 0;
		
		List <Character> list = new ArrayList<Character>();
		
		while(end<s.length())
		{
			if(!list.contains(s.charAt(end)))
			{
				list.add(s.charAt(end));
				
				maxLength = Math.max(maxLength,list.size());
				
				end++;
			}
			else
			{
				list.remove(Character.valueOf(s.charAt(start)));
				start++;
			}
		}

       return maxLength;
    }
}