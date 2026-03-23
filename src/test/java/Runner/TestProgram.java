package Runner;
import java.util.Map;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class TestProgram {
	public static void main(String[] args) {
		String str ="Rakshak is a qa engineer";
		char [] ch =str.toLowerCase().toCharArray();
		java.util.Map <Character,Integer> hashmap = new LinkedHashMap<>();
		for(int i=0;i<ch.length;i++) {
			if(ch[i]!= ' ') {
				hashmap.put(ch[i],hashmap.getOrDefault(ch[i],0)+1);
			}
			
		}
		System.out.println(hashmap);
	int maxCount=0;
			char maxChar= 'a';
			
		for(Map.Entry<Character,Integer> entry : hashmap.entrySet())
		{
			if(entry.getValue()>maxCount)
			{
				maxCount=entry.getValue();
				maxChar=entry.getKey();
				
			}
			else
			{
				System.out.println("No character found");
			}
			
			
			
		}
		
		System.out.println(maxChar+ " "+maxCount);
	}
	
	

}
