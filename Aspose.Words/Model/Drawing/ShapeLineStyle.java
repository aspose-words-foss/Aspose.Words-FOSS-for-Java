// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 22/04/2011 by Roman Korchagin


package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Specifies the compound line style of a {@link com.aspose.words.Shape}.
 *
 * @see com.aspose.words.Stroke#getLineStyle()
 * @see com.aspose.words.Stroke#setLineStyle(int)
 */
public /*enum*/ final class ShapeLineStyle
{
    private ShapeLineStyle(){}
    
    /**
     * Single line.
     */
    public static final int SINGLE = 0;
    /**
     * Double lines of equal width.
     */
    public static final int DOUBLE = 1;
    /**
     * Double lines, one thick, one thin.
     */
    public static final int THICK_THIN = 2;
    /**
     * Double lines, one thin, one thick.
     */
    public static final int THIN_THICK = 3;
    /**
     * Three lines, thin, thick, thin.
     */
    public static final int TRIPLE = 4;
    /**
     * Default value is {@link com.aspose.words.ShapeLineStyle#SINGLE}.
     */
    public static final int DEFAULT = SINGLE;
    
    /// <summary>
    /// Returns JAVA_STYLE string representation of integer ShapeLineStyle value.
    /// </summary>
    public static String getName(/*ShapeLineStyle*/int shapeLineStyle)
    {
    	switch (shapeLineStyle)
    	{
    		case SINGLE:
    		/*case DEFAULT:*/
    			return "SINGLE" + " | " + "DEFAULT";
    		case DOUBLE: return "DOUBLE";
    		case THICK_THIN: return "THICK_THIN";
    		case THIN_THICK: return "THIN_THICK";
    		case TRIPLE: return "TRIPLE";
    		default: return "Unknown ShapeLineStyle value.";
    	}
    }
    
    /// <summary>
    /// Returns DotNetStyle string representation of integer ShapeLineStyle value.
    /// </summary>
    public static String toString(/*ShapeLineStyle*/int shapeLineStyle)
    {
    	switch (shapeLineStyle)
    	{
    		case SINGLE:
    		/*case DEFAULT:*/
    			return "Single" + " | " + "Default";
    		case DOUBLE: return "Double";
    		case THICK_THIN: return "ThickThin";
    		case THIN_THICK: return "ThinThick";
    		case TRIPLE: return "Triple";
    		default: return "Unknown ShapeLineStyle value.";
    	}
    }
    
    /// <summary>
    /// Returns integer representation by ShapeLineStyle name.
    /// </summary>
    public static /*ShapeLineStyle*/int fromName(String shapeLineStyleName)
    {
    	if ("SINGLE".equals(shapeLineStyleName)) return SINGLE;
    	if ("DOUBLE".equals(shapeLineStyleName)) return DOUBLE;
    	if ("THICK_THIN".equals(shapeLineStyleName)) return THICK_THIN;
    	if ("THIN_THICK".equals(shapeLineStyleName)) return THIN_THICK;
    	if ("TRIPLE".equals(shapeLineStyleName)) return TRIPLE;
    	if ("DEFAULT".equals(shapeLineStyleName)) return DEFAULT;
    	throw new IllegalArgumentException("Unknown ShapeLineStyle name.");
    }
    
    /// <summary>
    /// Returns array of ShapeLineStyle values.
    /// </summary>
    public static int[] getValues()
    {
    	return new int[]
    	{
    		SINGLE,
    		DOUBLE,
    		THICK_THIN,
    		THIN_THICK,
    		TRIPLE,
    		DEFAULT,
    	};
    }

    public static final int length = 6;
}

