// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 25/04/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ConvertUtilCore;


/**
 * Represents a single text column. {@link com.aspose.words.TextColumn} is a member of the {@link com.aspose.words.TextColumnCollection} collection. The {@link com.aspose.words.TextColumn} collection includes all the columns in a section of a document.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-sections/">
 * Working with Sections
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
 * {@link com.aspose.words.TextColumn} objects are only used to specify columns with custom width and spacing. If you want the columns in the document to be of equal width, set TextColumns. {@link com.aspose.words.TextColumnCollection#getEvenlySpaced()} / {@link com.aspose.words.TextColumnCollection#setEvenlySpaced(boolean)} to {@code true}.
 * </p>
 * <p>
 * When a new {@link com.aspose.words.TextColumn} is created it has its width and spacing set to zero.
 * </p>
 * </p>
 *
 * @see com.aspose.words.TextColumnCollection
 * @see com.aspose.words.PageSetup
 * @see com.aspose.words.Section
 */
public class TextColumn implements Cloneable
{
    /// <summary>
    /// Creates a column with zero width and space after.
    /// </summary>
    TextColumn()
    {
    }

    /**
     * Gets the width of the text column in points.
     *
     * @return The width of the text column in points.
     */
    public double getWidth() { return ConvertUtilCore.twipToPoint(mWidth); }
    /**
     * Sets the width of the text column in points.
     *
     * @param value The width of the text column in points.
     */
    public void setWidth(double value)
    {
        if (0 > value)
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        int twipValue = ConvertUtilCore.pointToTwip(value);
        mWidth = twipValue;
    }

    /**
     * Gets the space between this column and the next column in points. Not required for the last column.
     *
     * @return The space between this column and the next column in points.
     */
    public double getSpaceAfter() { return ConvertUtilCore.twipToPoint(mSpaceAfter); }
    /**
     * Sets the space between this column and the next column in points. Not required for the last column.
     *
     * @param value The space between this column and the next column in points.
     */
    public void setSpaceAfter(double value) 
    {
        if (0 > value)
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        int twipValue = ConvertUtilCore.pointToTwip(value);
        mSpaceAfter = twipValue;
    }

    /// <summary>
    /// Creates a new object that is a copy of the current instance.
    /// </summary>
    TextColumn deepClone()
    {
        TextColumn clone = (TextColumn)memberwiseClone();
        return clone;
    }

    /// <summary>
    /// Width of the column in twips. This is used by codecs.
    /// </summary>
    int getRawWidth() { return mWidth; }
    void setRawWidth(int value) { mWidth = value; }

    /// <summary>
    /// Space after the column in twips. This is used by codecs.
    /// </summary>
    int getRawSpaceAfter() { return mSpaceAfter; }
    void setRawSpaceAfter(int value) { mSpaceAfter = value; }

    /// <summary>
    /// Returns <b>true</b> if the column has non-empty width or space after.
    /// </summary>
    boolean hasData() { return (mWidth > 0) || (mSpaceAfter > 0); }

    private int mWidth;
    private int mSpaceAfter;

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

