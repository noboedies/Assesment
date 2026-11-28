import java.util.*;
public class Parenthesis {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int max = 0;
		Stack<Integer> ch = new Stack<>();
		ch.push(-1);
		
		String s = sc.next();
		
		System.out.println(valid(s, ch, max));
	}
	
	static int valid(String s, Stack<Integer> ch, int max) {
		
		for(int i = 0; i < s.length(); i++) {
			
			if(s.charAt(i) == '(') {
				ch.push(i);
			}else {
				ch.pop();
				
				if(ch.isEmpty()) {
					ch.push(i);
				}else {
					int length = i - ch.peek();
					
					max = Math.max(max, length);
				}
			}
			
		}
		
		return max;
	}

}
