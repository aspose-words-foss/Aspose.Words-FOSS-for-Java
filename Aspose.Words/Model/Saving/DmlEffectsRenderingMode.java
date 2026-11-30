// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/26/2013 by Alexey Noskov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Specifies how DrawingML effects are rendered to fixed page formats.
 */
public /*enum*/ final class DmlEffectsRenderingMode
{
    private DmlEffectsRenderingMode(){}
    
    /**
     * Rendering of DrawingML effects are simplified.
     */
    public static final int SIMPLIFIED = 0;
    /**
     * No DrawingML effects are rendered.
     */
    public static final int NONE = 1;
    /**
     * DrawingML effects are rendered in fine mode which involves advanced processing. In this mode rendering of effects gives better results but at a higher performance cost than {@link com.aspose.words.DmlEffectsRenderingMode#SIMPLIFIED} mode.
     */
    public static final int FINE = 2;
    
    /// <summary>
    /// Returns JAVA_STYLE string representation of integer DmlEffectsRenderingMode value.
    /// </summary>
    public static String getName(/*DmlEffectsRenderingMode*/int dmlEffectsRenderingMode)
    {
    	switch (dmlEffectsRenderingMode)
    	{
    		case SIMPLIFIED: return "SIMPLIFIED";
    		case NONE: return "NONE";
    		case FINE: return "FINE";
    		default: return "Unknown DmlEffectsRenderingMode value.";
    	}
    }
    
    /// <summary>
    /// Returns DotNetStyle string representation of integer DmlEffectsRenderingMode value.
    /// </summary>
    public static String toString(/*DmlEffectsRenderingMode*/int dmlEffectsRenderingMode)
    {
    	switch (dmlEffectsRenderingMode)
    	{
    		case SIMPLIFIED: return "Simplified";
    		case NONE: return "None";
    		case FINE: return "Fine";
    		default: return "Unknown DmlEffectsRenderingMode value.";
    	}
    }
    
    /// <summary>
    /// Returns integer representation by DmlEffectsRenderingMode name.
    /// </summary>
    public static /*DmlEffectsRenderingMode*/int fromName(String dmlEffectsRenderingModeName)
    {
    	if ("SIMPLIFIED".equals(dmlEffectsRenderingModeName)) return SIMPLIFIED;
    	if ("NONE".equals(dmlEffectsRenderingModeName)) return NONE;
    	if ("FINE".equals(dmlEffectsRenderingModeName)) return FINE;
    	throw new IllegalArgumentException("Unknown DmlEffectsRenderingMode name.");
    }
    
    /// <summary>
    /// Returns array of DmlEffectsRenderingMode values.
    /// </summary>
    public static int[] getValues()
    {
    	return new int[]
    	{
    		SIMPLIFIED,
    		NONE,
    		FINE,
    	};
    }

    public static final int length = 3;
}

