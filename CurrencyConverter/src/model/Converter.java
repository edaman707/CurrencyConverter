package model;


import java.util.ArrayList;
import java.util.Stack;

public class Converter
{
	private Currency[] currencies;
	private double[][] rates;
	private ArrayList<ConversionRecord> history;
	private Stack<ConversionRecord> undoPile;
	
	
	public Converter()
	{
		currencies = new Currency[6];
		rates = new double[6][6];
		history = new ArrayList<ConversionRecord>();
		undoPile = new Stack<ConversionRecord>();
		
		currencies[0] = new Currency("USD", "US Dollar");
		currencies[1] = new Currency("EUR", "Euro");
		currencies[2] = new Currency("GBP", "British Pound");
		currencies[3] = new Currency("MXN", "Mexican Peso");
		currencies[4] = new Currency("CAD", "Canadian Dollar");
		currencies[5] = new Currency("JPY", "Japanese Yen");
		
		rates[0][0] = 1;
		rates[1][1] = 1;
		rates[2][2] = 1;
		rates[3][3] = 1;
		rates[4][4] = 1; 
		rates[5][5] = 1; 
		
		rates[0][1] = .91;
		rates[1][0] = 1 / .91;
		rates[0][2] = .76;
		rates[2][0] = 1 / .76;
		rates[0][3] = 19.69;
		rates[3][0] = 1 / 19.69;
		rates[0][4] = 1.40;
		rates[4][0] = 1 / 1.40;
		rates[0][5] =  160.0;
		rates[5][0] = 1 / 160.0;
		
		rates[2][1] = rates[2][0] * rates[0][1];
		rates[1][2] = rates[1][0] * rates[0][2];
		rates[1][3] = rates[1][0] * rates[0][3];
		rates[3][1] = rates[3][0] * rates[0][1];
		rates[1][4] = rates[1][0] * rates[0][4];
		rates[4][1] = rates[4][0] * rates[0][1];
		rates[1][5] = rates[1][0] * rates[0][5];
		rates[5][1] = rates[5][0] * rates[0][1];
		rates[2][3] = rates[2][0] * rates[0][3];
		rates[3][2] = rates[3][0] * rates[0][2];
		rates[2][4] = rates[2][0] * rates[0][4];
		rates[4][2] = rates[4][0] * rates[0][2];
		rates[2][5] = rates[2][0] * rates[0][5];
		rates[5][2] = rates[5][0] * rates[0][2];
		rates[3][4] = rates[3][0] * rates[0][4];
		rates[4][3] = rates[4][0] * rates[0][3];
		rates[3][5] = rates[3][0] * rates[0][5];
		rates[5][3] = rates[5][0] * rates[0][3];
		rates[4][5] = rates[4][0] * rates[0][5];
		rates[5][4] = rates[5][0] * rates[0][4];
	}	
	
	public int findCurrency(String currencyFind) throws UnknownCurrencyException
	{
		for(int i = 0; i < currencies.length; i ++)
		{
			if(currencies[i].getCode().equals(currencyFind)) 
			{
				return i;
			}
		}
		throw new UnknownCurrencyException("Invalid Currency: " + currencyFind);
	}
	
	public double scaleConversion(double amount, String fromCurrency, String toCurrency) throws UnknownCurrencyException
	{
		int row = findCurrency(fromCurrency);
		int col = findCurrency(toCurrency);
		double answer = amount * rates[row][col];
		ConversionRecord record = new ConversionRecord(fromCurrency, toCurrency, amount, answer);
		history.add(record);
		undoPile.push(record);
		return answer;
	}
	public ArrayList<ConversionRecord> getHistory()
	{
		return history;
	}
	public ConversionRecord undo() 
	{
		if(undoPile.isEmpty()) 
		{
			return null;
		}
		ConversionRecord last = undoPile.pop();
		history.remove(last);
		return last;
	}
	
	public static void main(String[] args)
	{
	    Converter s = new Converter();
	    try 
	    {
	    	System.out.println(s.scaleConversion(100, "EUR", "ABC"));
	    }
	    catch(UnknownCurrencyException e) 
	    {
	    	System.out.println("Oops: " + e.getMessage());
	    }
	}
	
	
	
	
	
	
}
