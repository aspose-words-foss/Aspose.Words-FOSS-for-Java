// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 22/08/2022 by Alexander Zhiltsov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Allows to specify type of an Y value of a chart series.
 */
public /*enum*/ final class ChartYValueType
{
    private ChartYValueType(){}
    
    /**
     * Specifies that an Y value is a double-precision floating-point number.
     */
    public static final int DOUBLE = 0;

    /**
     * Specifies that an Y value is a date and time of day.
     */
    public static final int DATE_TIME = 1;

    /**
     * Specifies that an X value is a time of day.
     */
    public static final int TIME = 2;
    
    /// <summary>
    /// Returns JAVA_STYLE string representation of integer ChartYValueType value.
    /// </summary>
    public static String getName(/*ChartYValueType*/int chartYValueType)
    {
    	switch (chartYValueType)
    	{
    		case DOUBLE: return "DOUBLE";
    		case DATE_TIME: return "DATE_TIME";
    		case TIME: return "TIME";
    		default: return "Unknown ChartYValueType value.";
    	}
    }
    
    /// <summary>
    /// Returns DotNetStyle string representation of integer ChartYValueType value.
    /// </summary>
    public static String toString(/*ChartYValueType*/int chartYValueType)
    {
    	switch (chartYValueType)
    	{
    		case DOUBLE: return "Double";
    		case DATE_TIME: return "DateTime";
    		case TIME: return "Time";
    		default: return "Unknown ChartYValueType value.";
    	}
    }
    
    /// <summary>
    /// Returns integer representation by ChartYValueType name.
    /// </summary>
    public static /*ChartYValueType*/int fromName(String chartYValueTypeName)
    {
    	if ("DOUBLE".equals(chartYValueTypeName)) return DOUBLE;
    	if ("DATE_TIME".equals(chartYValueTypeName)) return DATE_TIME;
    	if ("TIME".equals(chartYValueTypeName)) return TIME;
    	throw new IllegalArgumentException("Unknown ChartYValueType name.");
    }
    
    /// <summary>
    /// Returns array of ChartYValueType values.
    /// </summary>
    public static int[] getValues()
    {
    	return new int[]
    	{
    		DOUBLE,
    		DATE_TIME,
    		TIME,
    	};
    }

    public static final int length = 3;
}

