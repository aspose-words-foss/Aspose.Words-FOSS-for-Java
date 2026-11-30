//asi 6/02/2018

package com.aspose.words.ref;

import com.aspose.ms.System.Drawing.msPointF;

/**
 * Holds a <code>PointF</code> value for an out or ref parameter.
 */
public class RefPointF
{
	/**
	 * Creates the holder with an initial value.
	 * Pass the holder to a method that has an out or ref parameter.
	 */
	public RefPointF(long value)
	{
		this.value = value;
	}

	/**
	 * Returns the value.
	 * After the method returns, this is the value it stored.
	 */
	public long get()
	{
		return value;
	}

	/**
	 * Replaces the value and returns the new value.
	 * The method that receives the holder calls this to store its result.
	 */
	public long set(long anotherValue)
	{
		value = anotherValue;
		return value;
	}

	@Override
	public String toString()
	{
		return msPointF.toJava(value).toString();
	}

	private long value;
}

