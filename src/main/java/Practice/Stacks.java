package Practice;

import java.util.Stack;

public class Stacks {
public static void main(String[] args) {
	Stack<String> books=new Stack();
	books.add("red");
	books.add("blue");
	books.add("orange");
	
	System.out.println(books.search("blue"));
	System.out.println(books);
}

}
