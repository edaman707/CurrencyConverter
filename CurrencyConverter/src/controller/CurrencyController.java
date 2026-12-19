package controller;
import model.Converter;
import view.CurrencyView;
import model.UnknownCurrencyException;
import model.ConversionRecord;

public class CurrencyController 
{
	private Converter scale;
	private CurrencyView view;
	
	public CurrencyController() 
	{
		scale = new Converter();
		view = new CurrencyView();
	}
	
	public void run()
	{
		boolean running = true;
		while(running) 
		{
			String choice = view.ask("1) Convert 2) History 3) Quit 4) Undo");
			if(choice.equals("1")) 
			{
				convert();
			}
			else if(choice.equals("2"))
			{
				showHistory();
			}
			else if(choice.equals("3"))
			{
				running = false;
			}
			else if(choice.equals("4")) 
			{
				undoLast();
			}
			else 
			{
				view.show("Pick 1, 2, 3, or 4");
			}
				
		}
	}
	
	public void convert() 
	{
		String fromCurrency = view.ask("From which Currency?");
		String toCurrency = view.ask("Convert to what?");
		String amountText = view.ask("How much money?");
	
		
		try
		{
			double amount = Double.parseDouble(amountText);
			double result = scale.scaleConversion(amount, fromCurrency, toCurrency);
			view.show("Result: " + result);
		}
		catch(UnknownCurrencyException e)
		{
			view.show("Error: " + e.getMessage());
		}
		catch(NumberFormatException e)
		{
			view.show("Thats not a valid number: " + amountText);
		}
	}
	
	public void showHistory() 
	{
		showFrom(0);
	}
	public void showFrom(int i ) 
	{
		if(i >= scale.getHistory().size()) 
		{
			return;
		}
		view.show(scale.getHistory().get(i).toString());
		showFrom(i + 1);
	}
	
	public void undoLast() 
	{
		ConversionRecord removed = scale.undo();
		if(removed == null) 
		{
			view.show("Nothing to undo");
		}
		else 
		{
			view.show("Undid: " + removed);
		}
	}

}
