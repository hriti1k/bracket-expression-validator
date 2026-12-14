import java.util.*;
public class Main {

static boolean balanced(String s){
 Deque<Character> stack=new ArrayDeque<>();
 for(char c:s.toCharArray()){
  if("([{ ".trim().indexOf(c)>=0)stack.push(c);
  else if(")] }".replace(" ","").indexOf(c)>=0){if(stack.isEmpty())return false;char open=stack.pop();if((open=='('&&c!=')')||(open=='['&&c!=']')||(open=='{'&&c!='}'))return false;}
 }
 return stack.isEmpty();
}
static void check(boolean ok){if(!ok)throw new AssertionError();}
public static void main(String[] args){

check(balanced("{a+[b*(c)]}"));check(!balanced("([)]"));check(!balanced(")"));check(!balanced("["));check(balanced(""));check(balanced("x+y"));
System.out.println("Expression valid: "+balanced("a*(b+c)"));
System.out.println("All checks passed");
}
}
