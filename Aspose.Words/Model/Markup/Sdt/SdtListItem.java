// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 03/07/2010 by Denis Darkin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;

/**
 * This element specifies a single list item within a parent {@link com.aspose.words.SdtType#COMBO_BOX} or {@link com.aspose.words.SdtType#DROP_DOWN_LIST} structured document tag.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-content-control-sdt/">
 * Structured Document Tags or Content Control
 * </a>
 *  documentation article.
 * </p>
 */
public class SdtListItem implements Cloneable
{
    /**
     * Initializes a new instance of this class.
     */
    public SdtListItem(String displayText, String value)
    {
        mDisplayText = displayText;

        ArgumentUtil.checkHasChars(value, "value");
        mValue = value;
    }

    /**
     * Initializes a new instance of this class.
     */
    public SdtListItem(String value)
    {
    	this(value, value);
	
    }

    /// <summary>
    /// Initializes a new instance of this class.
    /// </summary>
    /// <remarks>
    /// FIX 24793. Allows to create list item with empty value string.
    /// Don't want to make this public for a while, used for roundtrip only.
    /// </remarks>
    SdtListItem()
    {
    }

    SdtListItem deepClone()
    {
        return (SdtListItem)memberwiseClone();
    }

    /**
     * Gets the text to display in the run content in place of the {@link com.aspose.words.SdtListItem#getValue()} attribute contents for this list item.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null} and cannot be an empty string.
     * </p>
     * </p>
     *
     * @return The text to display in the run content in place of the {@link com.aspose.words.SdtListItem#getValue()} attribute contents for this list item.
     */
    public String getDisplayText() { return mDisplayText; }
    void setDisplayText(String value) { mDisplayText = value; }

    /**
     * Gets the value of this list item.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null} and cannot be an empty string.
     * </p>
     * </p>
     *
     * @return The value of this list item.
     */
    public String getValue() { return mValue; }

    private /*final*/ String mValue;
    private String mDisplayText;

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

