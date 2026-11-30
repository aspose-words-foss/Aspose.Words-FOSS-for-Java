// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 18/06/2024 by Vadim Saltykov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Allows to specify additional options for the document building process.
 */
public class DocumentBuilderOptions
{
    private boolean mContextTableFormatting = true;

    /**
     * True if the formatting applied to table content does not affect the formatting of the content that follows it. Default value is {@code true}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getContextTableFormatting() { return mContextTableFormatting; }
    /**
     * True if the formatting applied to table content does not affect the formatting of the content that follows it. Default value is {@code true}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setContextTableFormatting(boolean value) { mContextTableFormatting = value; }

    /**
     * Corresponds to Design Mode in Microsoft Word.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getDesignMode() { return mDesignMode; };
    /**
     * Corresponds to Design Mode in Microsoft Word.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setDesignMode(boolean value) { mDesignMode = value; };

    private boolean mDesignMode;
}

