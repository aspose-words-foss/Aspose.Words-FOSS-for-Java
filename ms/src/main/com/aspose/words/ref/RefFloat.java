//asi 6/02/2018

package com.aspose.words.ref;

/**
 * Holds a <code>float</code> value for an out or ref parameter.
 */
public class RefFloat
{
	/**
	 * Creates the holder with an initial value.
	 * Pass the holder to a method that has an out or ref parameter.
	 */
	public RefFloat(float value)
	{
		this.value = value;
	}

	/**
	 * Returns the value.
	 * After the method returns, this is the value it stored.
	 */
	public float get()
	{
		return value;
	}

	/**
	 * Replaces the value and returns the new value.
	 * The method that receives the holder calls this to store its result.
	 */
	public float set(float anotherValue)
	{
		value = anotherValue;
		return value;
	}

	@Override
	public String toString()
	{
		return Float.toString(value);
	}

	private float value;
}

