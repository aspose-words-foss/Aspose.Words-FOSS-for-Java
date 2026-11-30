//asi 6/02/2018

package com.aspose.words.ref;

/**
 * Holds an <code>int</code> value for an out or ref parameter.
 */
public class RefInt
{
	/**
	 * Creates the holder with an initial value.
	 * Pass the holder to a method that has an out or ref parameter.
	 */
	public RefInt(int value)
	{
		this.value = value;
	}

	/**
	 * Creates the holder with an initial value.
	 * Pass the holder to a method that has an out or ref parameter.
	 */
	public RefInt(long value)
	{
		this.value = (int) value;
	}

	/**
	 * Returns the value.
	 * After the method returns, this is the value it stored.
	 */
	public int get()
	{
		return value;
	}

	/**
	 * Replaces the value and returns the new value.
	 * The method that receives the holder calls this to store its result.
	 */
	public int set(int anotherValue)
	{
		value = anotherValue;
		return value;
	}

	/**
	 * Replaces the value and returns the new value.
	 * The method that receives the holder calls this to store its result.
	 */
	public int set(long anotherValue)
	{
		return set((int)anotherValue);
	}

	@Override
	public String toString()
	{
		return Integer.toString(value);
	}

	private int value;
}

