import java.util.ArrayList;
import java.util.Stack;
import java.util.*;

public class ReviewTask{
	ArrayList<Integer> taskOne = new ArrayList<Integer>();
	int[][] twoDArray;
	Stack<Integer> stack = new Stack<Integer>();
	HashSet<Integer> set=new HashSet<Integer>();

	public ReviewTask(){
		fillArrayList();
		fillTwoD();
		fillStack();
		printHashSet();
	}

	public void fillArrayList(){
		int size = (int)(Math.random()*100)+50;

		for(int i = 0; i < size; i++){
			int number = (int)(Math.random()*100)+1;
			taskOne.add(number);
		}

		//Printing
		System.out.println("ArrayList Print(" + taskOne.size() + "):\t" + taskOne + "\n\n\n");
	}

	public void fillTwoD(){
		//Setting Size
		int size = taskOne.size();
		if(Math.sqrt(size)>((int)Math.sqrt(size))){
			twoDArray = new int[((int)Math.sqrt(size))+1][((int)Math.sqrt(size))+1];
		}

		int arrInd = 0;
		for(int row = 0; row < twoDArray.length; row++){
			for(int col = 0; col < twoDArray[row].length; col++){
				try{
					twoDArray[row][col] = taskOne.get(arrInd);
				}catch(IndexOutOfBoundsException e){
					break;
				}
				arrInd++;
			}
		}

		//Printing
		System.out.println("2D Array Print:");
		for (int[] x : twoDArray)
		{
		   for (int y : x)
		   {
		        System.out.print(y + " ");
		   }
		   System.out.println();
		}
	}

	public void fillStack(){
		for(int col = 0; col < twoDArray[0].length; col++){
			for(int row = 0; row < twoDArray.length; row++){
				stack.push(twoDArray[row][col]);
			}
		}

		//Printing Stack and Shifting to HashSet
		System.out.println("\n\n\nStack Print: ");
		while(!stack.empty()){
			int pop = stack.pop();
			System.out.print(pop + " ");
			set.add(pop);
		}

		System.out.println("\n\n\n");
	}

	public void printHashSet(){
		System.out.println("Print HashSet: \n" + set);
	}


	public static void main(String[]args){
		ReviewTask rT = new ReviewTask();
	}
}
