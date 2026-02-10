package LoopControlStatement;

public class For_Each_Loop_String {
	public static void main(String[] args) {
		String[] names = {"Java", "C++", "C", "Selenum", "JavaScript"};
		System.out.println("Printing the content of the array names: \n");
		for(String name: names) 
		{
			System.out.println(name);
		}
	}
}
