// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 24/05/2018 by Alexander Zhiltsov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.DateTime;
import com.aspose.ms.System.msObject;
import com.aspose.ms.System.msNumber;
import com.aspose.FormatterPal;


/**
 * Represents minimum or maximum bound of axis values.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-charts/">
 * Working with Charts
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * <p>
 * Bound can be specified as a numeric, datetime or a special "auto" value.
 * </p>
 * <p>
 * The instances of this class are immutable.
 * </p>
 * </p>
 *
 * @see com.aspose.words.AxisScaling#getMinimum()
 * @see com.aspose.words.AxisScaling#setMinimum(com.aspose.words.AxisBound)
 * @see com.aspose.words.AxisScaling#getMaximum()
 * @see com.aspose.words.AxisScaling#setMaximum(com.aspose.words.AxisBound)
 */
public final class AxisBound
{
    /**
     * Creates a new instance indicating that axis bound should be determined automatically by a word-processing application.
     */
    public AxisBound()
    {
        mIsAuto = true;
    }

    /**
     * Creates an axis bound represented as a number.
     */
    public AxisBound(double value)
    {
        mValue = value;
    }

    /// <summary>
    /// Creates an axis bound represented as datetime value.
    /// </summary>
    //JAVA: ctor is internalized
	AxisBound(DateTime datetime)
    {
        if ((DateTime.lessOrEqual(datetime, MIN_EXCLUSIVE_DATE)) || (DateTime.greater(datetime, MAX_DATE)))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "datetime");

        mValue = datetime.toOADate();
    }

	//JAVA-added public wrapper for internalized ctor
	/**
	 * Creates an axis bound represented as datetime value.
	 */
	public AxisBound(java.util.Date datetime)
	{
		this(DateTime.fromJava(datetime));
	}

    /**
     * Determines whether the specified object is equal in value to the current object.
     */
    public /*override*/ boolean equals(Object obj)
    {
        if (msObject.referenceEquals(null, obj))
            return false;
        if (msObject.referenceEquals(this, obj))
            return true;
        if (obj.getClass() != AxisBound.class)
            return false;

        AxisBound other = (AxisBound)obj;
        return (mIsAuto == other.mIsAuto) && (mIsAuto || (mValue == other.mValue));
    }

    /**
     * Serves as a hash function for this type.
     */
    public /*override*/ int hashCode()
    {
        /*unchecked*/
        {
            return (msNumber.booleanHashCode(mIsAuto) * 397) ^ msNumber.doubleHashCode(mValue);
        }
    }

    /**
     * Returns a user-friendly string that displays the value of this object.
     */
    public /*override*/ String toString()
    {
        return mIsAuto
            ? "Auto"
            : (mValue > MIN_EXCLUSIVE_DATE_VALUE) && (mValue < MAX_EXCLUSIVE_DATE_VALUE)
                ? mValue + " (" + DateTime.fromOADate(mValue) + ")"
                : FormatterPal.doubleToStr(mValue);
    }

    /**
     * Returns a flag indicating that axis bound should be determined automatically.
     *
     * @return A flag indicating that axis bound should be determined automatically.
     */
    public boolean isAuto() { return mIsAuto; }

    /**
     * Returns numeric value of axis bound.
     *
     * @return Numeric value of axis bound.
     */
    public double getValue() { return mValue; }

    /// <summary>
    /// Returns value of axis bound represented as datetime.
    /// </summary>
    //JAVA: property accessor is internalized
	DateTime getValueAsDateInternal()
    {
        try
        {
            return DateTime.fromOADate(mValue);
        }
        catch (IllegalArgumentException e)
        {
            // The instance contains value that cannot be represented as date: return predetermined value.
            return DateTime.MinValue;
        }
    }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Returns value of axis bound represented as datetime.
	 *
	 * @return Value of axis bound represented as datetime.
	 */
	public java.util.Date getValueAsDate() { return DateTime.toJava(getValueAsDateInternal()); }

    private /*final*/ double mValue;
    private /*final*/ boolean mIsAuto;

    private static /*final*/ DateTime MIN_EXCLUSIVE_DATE = new DateTime(100, 1, 1);
    private static /*final*/ DateTime MAX_DATE = DateTime.MaxValue;
    private static final double MIN_EXCLUSIVE_DATE_VALUE = -657435d;
    private static final double MAX_EXCLUSIVE_DATE_VALUE = 2958466d;

    /// <summary>
    /// Returns a static instance indicating that axis bound should be determined automatically by a word-processing
    /// application.
    /// </summary>
    static /*final*/ AxisBound AUTO = new AxisBound();
}

