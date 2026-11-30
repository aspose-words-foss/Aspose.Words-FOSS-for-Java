//asi 6/02/2018

package com.aspose.words.ref;

/**
 * Holds a <code>double</code> value for an out or ref parameter.
 */
public class RefDouble
{
	/**
	 * Creates the holder with an initial value.
	 * Pass the holder to a method that has an out or ref parameter.
	 */
	public RefDouble(double value)
	{
		this.value = value;
	}

	/**
	 * Returns the value.
	 * After the method returns, this is the value it stored.
	 */
	public double get()
	{
		return value;
	}

	/**
	 * Replaces the value and returns the new value.
	 * The method that receives the holder calls this to store its result.
	 */
	public double set(double anotherValue)
	{
		value = anotherValue;
		return value;
	}

	@Override
	public String toString()
	{
		return Double.toString(value);
	}

	private double value;
}

