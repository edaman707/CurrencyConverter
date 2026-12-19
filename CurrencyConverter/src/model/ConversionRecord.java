package model;

public class ConversionRecord 
{
	private String fromCode;
	private String toCode;
	private double amount;
	private double result;
	
	public ConversionRecord(String fromCode, String toCode, double amount, double result) 
	{
		this.fromCode =  fromCode;
		this.toCode = toCode;
		this.amount = amount;
		this.result = result;
	}
	
	public String toString() 
	{
		return amount + " " + fromCode + " = " + result + " " + toCode;
	} 
	
	

}
