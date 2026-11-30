//asi 6/12/2017

package com.aspose.words.ref;

/**
 * Holds a value for an out or ref parameter.
 */
public class Ref<T>
{
	/**
	 * Creates the holder with an initial value.
	 * Pass the holder to a method that has an out or ref parameter.
	 */
	public Ref(T value)
	{
		this.value = value;
	}

	/**
	 * Returns the value.
	 * After the method returns, this is the value it stored.
	 */
	public T get()
	{
		return value;
	}

	/**
	 * Replaces the value and returns the new value.
	 * The method that receives the holder calls this to store its result.
	 */
	public T set(T anotherValue)
	{
		value = anotherValue;
		return value;
	}

	@Override
	public String toString()
	{
		return value.toString();
	}

	private T value;
}

