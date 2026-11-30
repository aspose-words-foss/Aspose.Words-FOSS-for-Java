//asi 6/02/2018

package com.aspose.words.ref;

/**
 * Holds a <code>boolean</code> value for an out or ref parameter.
 */
public class RefBoolean
{
	/**
	 * Creates the holder with an initial value.
	 * Pass the holder to a method that has an out or ref parameter.
	 */
	public RefBoolean(boolean value)
	{
		this.value = value;
	}

	/**
	 * Returns the value.
	 * After the method returns, this is the value it stored.
	 */
	public boolean get()
	{
		return value;
	}

	/**
	 * Replaces the value and returns the new value.
	 * The method that receives the holder calls this to store its result.
	 */
	public boolean set(boolean anotherValue)
	{
		value = anotherValue;
		return value;
	}

	@Override
	public String toString()
	{
		return Boolean.toString(value);
	}

	private boolean value;
}

