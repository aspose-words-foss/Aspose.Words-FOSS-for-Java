// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 22/04/2011 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Width of the arrow at the end of a line.
 *
 * @see com.aspose.words.Stroke#getStartArrowWidth()
 * @see com.aspose.words.Stroke#setStartArrowWidth(int)
 * @see com.aspose.words.Stroke#getEndArrowWidth()
 * @see com.aspose.words.Stroke#setEndArrowWidth(int)
 */
public /*enum*/ final class ArrowWidth
{
    private ArrowWidth(){}
    
    /**
     */
    public static final int NARROW = 0;
    /**
     */
    public static final int MEDIUM = 1;
    /**
     */
    public static final int WIDE = 2;

    /**
     * Same as {@link com.aspose.words.ArrowWidth#NARROW}.
     */
    public static final int DEFAULT = NARROW;
    
    /// <summary>
    /// Returns JAVA_STYLE string representation of integer ArrowWidth value.
    /// </summary>
    public static String getName(/*ArrowWidth*/int arrowWidth)
    {
    	switch (arrowWidth)
    	{
    		case NARROW:
    		/*case DEFAULT:*/
    			return "NARROW" + " | " + "DEFAULT";
    		case MEDIUM: return "MEDIUM";
    		case WIDE: return "WIDE";
    		default: return "Unknown ArrowWidth value.";
    	}
    }
    
    /// <summary>
    /// Returns DotNetStyle string representation of integer ArrowWidth value.
    /// </summary>
    public static String toString(/*ArrowWidth*/int arrowWidth)
    {
    	switch (arrowWidth)
    	{
    		case NARROW:
    		/*case DEFAULT:*/
    			return "Narrow" + " | " + "Default";
    		case MEDIUM: return "Medium";
    		case WIDE: return "Wide";
    		default: return "Unknown ArrowWidth value.";
    	}
    }
    
    /// <summary>
    /// Returns integer representation by ArrowWidth name.
    /// </summary>
    public static /*ArrowWidth*/int fromName(String arrowWidthName)
    {
    	if ("NARROW".equals(arrowWidthName)) return NARROW;
    	if ("MEDIUM".equals(arrowWidthName)) return MEDIUM;
    	if ("WIDE".equals(arrowWidthName)) return WIDE;
    	if ("DEFAULT".equals(arrowWidthName)) return DEFAULT;
    	throw new IllegalArgumentException("Unknown ArrowWidth name.");
    }
    
    /// <summary>
    /// Returns array of ArrowWidth values.
    /// </summary>
    public static int[] getValues()
    {
    	return new int[]
    	{
    		NARROW,
    		MEDIUM,
    		WIDE,
    		DEFAULT,
    	};
    }

    public static final int length = 4;
}

