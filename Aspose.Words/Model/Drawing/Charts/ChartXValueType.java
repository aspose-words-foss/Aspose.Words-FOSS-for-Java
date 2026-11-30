// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 22/08/2022 by Alexander Zhiltsov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Allows to specify type of an X value of a chart series.
 */
public /*enum*/ final class ChartXValueType
{
    private ChartXValueType(){}
    
    /**
     * Specifies that an X value is a string category.
     */
    public static final int STRING = 0;

    /**
     * Specifies that an X value is a double-precision floating-point number.
     */
    public static final int DOUBLE = 1;

    /**
     * Specifies that an X value is a date and time of day.
     */
    public static final int DATE_TIME = 2;

    /**
     * Specifies that an X value is a time of day.
     */
    public static final int TIME = 3;

    /**
     * Specifies that an X value is a multilevel value.
     *
     * @see com.aspose.words.ChartMultilevelValue
     */
    public static final int MULTILEVEL = 4;
    
    /// <summary>
    /// Returns JAVA_STYLE string representation of integer ChartXValueType value.
    /// </summary>
    public static String getName(/*ChartXValueType*/int chartXValueType)
    {
    	switch (chartXValueType)
    	{
    		case STRING: return "STRING";
    		case DOUBLE: return "DOUBLE";
    		case DATE_TIME: return "DATE_TIME";
    		case TIME: return "TIME";
    		case MULTILEVEL: return "MULTILEVEL";
    		default: return "Unknown ChartXValueType value.";
    	}
    }
    
    /// <summary>
    /// Returns DotNetStyle string representation of integer ChartXValueType value.
    /// </summary>
    public static String toString(/*ChartXValueType*/int chartXValueType)
    {
    	switch (chartXValueType)
    	{
    		case STRING: return "String";
    		case DOUBLE: return "Double";
    		case DATE_TIME: return "DateTime";
    		case TIME: return "Time";
    		case MULTILEVEL: return "Multilevel";
    		default: return "Unknown ChartXValueType value.";
    	}
    }
    
    /// <summary>
    /// Returns integer representation by ChartXValueType name.
    /// </summary>
    public static /*ChartXValueType*/int fromName(String chartXValueTypeName)
    {
    	if ("STRING".equals(chartXValueTypeName)) return STRING;
    	if ("DOUBLE".equals(chartXValueTypeName)) return DOUBLE;
    	if ("DATE_TIME".equals(chartXValueTypeName)) return DATE_TIME;
    	if ("TIME".equals(chartXValueTypeName)) return TIME;
    	if ("MULTILEVEL".equals(chartXValueTypeName)) return MULTILEVEL;
    	throw new IllegalArgumentException("Unknown ChartXValueType name.");
    }
    
    /// <summary>
    /// Returns array of ChartXValueType values.
    /// </summary>
    public static int[] getValues()
    {
    	return new int[]
    	{
    		STRING,
    		DOUBLE,
    		DATE_TIME,
    		TIME,
    		MULTILEVEL,
    	};
    }

    public static final int length = 5;
}

