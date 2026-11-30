// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 10/09/2011 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Determines how Aspose.Words resizes the table when you invoke the {@link com.aspose.words.Table#autoFit(int)} method.
 */
public /*enum*/ final class AutoFitBehavior
{
    private AutoFitBehavior(){}
    
    /**
     * <p>
     * Aspose.Words enables the AutoFit option, removes the preferred width from the table and all cells and then updates the table layout.
     * </p>
     * <p>
     * In the resulting table, cell widths are updated to fit the table contents. Most likely, the table will shrink.
     * </p>
     */
    public static final int AUTO_FIT_TO_CONTENTS = 0;

    /**
     * <p>
     * When you use this value, Aspose.Words enables the AutoFit option, sets the preferred width for the table to 100%, removes preferred widths from all cells and then updates the table layout.
     * </p>
     * <p>
     * As a result, the table occupies all available width and the cell widths are updated to fit table contents.
     * </p>
     */
    public static final int AUTO_FIT_TO_WINDOW = 1;

    /**
     * <p>
     * Aspose.Words disables the AutoFit option and removes the preferred with from the table.
     * </p>
     * <p>
     * The widths of the cells remain as they are specified by their {@link com.aspose.words.CellFormat#getWidth()} / {@link com.aspose.words.CellFormat#setWidth(double)} properties.
     * </p>
     */
    public static final int FIXED_COLUMN_WIDTHS = 2;
    
    /// <summary>
    /// Returns JAVA_STYLE string representation of integer AutoFitBehavior value.
    /// </summary>
    public static String getName(/*AutoFitBehavior*/int autoFitBehavior)
    {
    	switch (autoFitBehavior)
    	{
    		case AUTO_FIT_TO_CONTENTS: return "AUTO_FIT_TO_CONTENTS";
    		case AUTO_FIT_TO_WINDOW: return "AUTO_FIT_TO_WINDOW";
    		case FIXED_COLUMN_WIDTHS: return "FIXED_COLUMN_WIDTHS";
    		default: return "Unknown AutoFitBehavior value.";
    	}
    }
    
    /// <summary>
    /// Returns DotNetStyle string representation of integer AutoFitBehavior value.
    /// </summary>
    public static String toString(/*AutoFitBehavior*/int autoFitBehavior)
    {
    	switch (autoFitBehavior)
    	{
    		case AUTO_FIT_TO_CONTENTS: return "AutoFitToContents";
    		case AUTO_FIT_TO_WINDOW: return "AutoFitToWindow";
    		case FIXED_COLUMN_WIDTHS: return "FixedColumnWidths";
    		default: return "Unknown AutoFitBehavior value.";
    	}
    }
    
    /// <summary>
    /// Returns integer representation by AutoFitBehavior name.
    /// </summary>
    public static /*AutoFitBehavior*/int fromName(String autoFitBehaviorName)
    {
    	if ("AUTO_FIT_TO_CONTENTS".equals(autoFitBehaviorName)) return AUTO_FIT_TO_CONTENTS;
    	if ("AUTO_FIT_TO_WINDOW".equals(autoFitBehaviorName)) return AUTO_FIT_TO_WINDOW;
    	if ("FIXED_COLUMN_WIDTHS".equals(autoFitBehaviorName)) return FIXED_COLUMN_WIDTHS;
    	throw new IllegalArgumentException("Unknown AutoFitBehavior name.");
    }
    
    /// <summary>
    /// Returns array of AutoFitBehavior values.
    /// </summary>
    public static int[] getValues()
    {
    	return new int[]
    	{
    		AUTO_FIT_TO_CONTENTS,
    		AUTO_FIT_TO_WINDOW,
    		FIXED_COLUMN_WIDTHS,
    	};
    }

    public static final int length = 3;
}

