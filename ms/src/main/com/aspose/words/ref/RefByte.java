//asi 6/02/2018

package com.aspose.words.ref;

/**
 * Holds a <code>byte</code> value for an out or ref parameter.
 */
public class RefByte
{
	/**
	 * Creates the holder with an initial value.
	 * Pass the holder to a method that has an out or ref parameter.
	 */
	public RefByte(byte value)
	{
		this.value = value;
	}

	/**
	 * Returns the value.
	 * After the method returns, this is the value it stored.
	 */
	public byte get()
	{
		return value;
	}

	/**
	 * Replaces the value and returns the new value.
	 * The method that receives the holder calls this to store its result.
	 */
	public byte set(byte anotherValue)
	{
		value = anotherValue;
		return value;
	}

	@Override
	public String toString()
	{
		return Integer.toString(value);
	}

	private byte value;
}

