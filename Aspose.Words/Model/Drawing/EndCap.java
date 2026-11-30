// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 22/04/2011 by Roman Korchagin


package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Specifies line cap style.
 *
 * @see com.aspose.words.Stroke#getEndCap()
 * @see com.aspose.words.Stroke#setEndCap(int)
 */
public /*enum*/ final class EndCap
{
    private EndCap(){}
    
    /**
     * Rounded ends.
     */
    public static final int ROUND = 0;
    /**
     * Square protrudes by half line width.
     */
    public static final int SQUARE = 1;
    /**
     * Line ends at end point.
     */
    public static final int FLAT = 2;
    /**
     * Default value is {@link com.aspose.words.EndCap#FLAT}.
     */
    public static final int DEFAULT = FLAT;
    
    /// <summary>
    /// Returns JAVA_STYLE string representation of integer EndCap value.
    /// </summary>
    public static String getName(/*EndCap*/int endCap)
    {
    	switch (endCap)
    	{
    		case ROUND: return "ROUND";
    		case SQUARE: return "SQUARE";
    		case FLAT:
    		/*case DEFAULT:*/
    			return "FLAT" + " | " + "DEFAULT";
    		default: return "Unknown EndCap value.";
    	}
    }
    
    /// <summary>
    /// Returns DotNetStyle string representation of integer EndCap value.
    /// </summary>
    public static String toString(/*EndCap*/int endCap)
    {
    	switch (endCap)
    	{
    		case ROUND: return "Round";
    		case SQUARE: return "Square";
    		case FLAT:
    		/*case DEFAULT:*/
    			return "Flat" + " | " + "Default";
    		default: return "Unknown EndCap value.";
    	}
    }
    
    /// <summary>
    /// Returns integer representation by EndCap name.
    /// </summary>
    public static /*EndCap*/int fromName(String endCapName)
    {
    	if ("ROUND".equals(endCapName)) return ROUND;
    	if ("SQUARE".equals(endCapName)) return SQUARE;
    	if ("FLAT".equals(endCapName)) return FLAT;
    	if ("DEFAULT".equals(endCapName)) return DEFAULT;
    	throw new IllegalArgumentException("Unknown EndCap name.");
    }
    
    /// <summary>
    /// Returns array of EndCap values.
    /// </summary>
    public static int[] getValues()
    {
    	return new int[]
    	{
    		ROUND,
    		SQUARE,
    		FLAT,
    		DEFAULT,
    	};
    }

    public static final int length = 4;
}

