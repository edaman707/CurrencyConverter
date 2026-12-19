package view;
import java.util.Scanner;

public class CurrencyView 
{
	private Scanner input;
	
	public CurrencyView() 
	{
		input = new Scanner(System.in);
	}
	
	public String ask(String question) 
	{
		System.out.println(question);
		return input.nextLine();
	}
	
	public void show(String message) 
	{
		System.out.println(message);
	}

}
