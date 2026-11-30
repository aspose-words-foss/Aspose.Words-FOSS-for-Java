// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 25/04/2005 by Roman Korchagin
package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ConvertUtilCore;


/**
 * A collection of {@link com.aspose.words.TextColumn} objects that represent all the columns of text in a section of a document.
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
 * Use {@link com.aspose.words.TextColumnCollection#setCount(int)} to set the number of text columns.
 * </p>
 * <p>
 * To make all columns equal width and spaced evenly, set {@link com.aspose.words.TextColumnCollection#getEvenlySpaced()} / {@link com.aspose.words.TextColumnCollection#setEvenlySpaced(boolean)} to {@code true} and specify the amount of space between the columns in {@link com.aspose.words.TextColumnCollection#getSpacing()} / {@link com.aspose.words.TextColumnCollection#setSpacing(double)}. MS Word will automatically calculate column widths.
 * </p>
 * <p>
 * If you have {@link com.aspose.words.TextColumnCollection#getEvenlySpaced()} / {@link com.aspose.words.TextColumnCollection#setEvenlySpaced(boolean)} set to {@code false}, you need to specify width and spacing for each column individually. Use the indexer to access individual {@link com.aspose.words.TextColumn} objects.
 * </p>
 * <p>
 * When using custom column widths, make sure the sum of all column widths and spacings between them equals page width minus left and right page margins.
 * </p>
 * </p>
 *
 * @see com.aspose.words.PageSetup
 * @see com.aspose.words.Section
 */
public class TextColumnCollection
{
    /// <summary>
    /// Ctor.
    /// </summary>
    /// <param name="pageSetup">Essentially we just need an attribute source,
    /// but we use page width and margins in some calculations here so it is just convenient
    /// to know the page setup object and we can obtain attribute source from it too.</param>
    TextColumnCollection(PageSetup pageSetup)
    {
        mPageSetup = pageSetup;
    }

    /**
     * Arranges text into the specified number of text columns.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@link com.aspose.words.TextColumnCollection#getEvenlySpaced()} / {@link com.aspose.words.TextColumnCollection#setEvenlySpaced(boolean)} is {@code false} and you increase the number of columns, new {@link com.aspose.words.TextColumn} objects are created with zero width and spacing. You need to set width and spacing for the new columns.
     * </p>
     * </p>
     *
     * @param newCount The number of columns the text is to be arranged into.
     */
    public void setCount(int newCount)
    {
        if ((newCount < MIN_COLUMNS) || (newCount > MAX_COLUMNS))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "newCount");

        setAttr(SectAttr.COLUMNS_COUNT, newCount);
    }

    /**
     * True if text columns are of equal width and evenly spaced.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getEvenlySpaced() { return (/*boolean*/Boolean)fetchAttr(SectAttr.COLUMNS_EVENLY_SPACED); }
    /**
     * True if text columns are of equal width and evenly spaced.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setEvenlySpaced(boolean value) { setAttr(SectAttr.COLUMNS_EVENLY_SPACED, value); }

    /**
     * When columns are evenly spaced, gets or sets the amount of space between each column in points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Has effect only when {@link com.aspose.words.TextColumnCollection#getEvenlySpaced()} / {@link com.aspose.words.TextColumnCollection#setEvenlySpaced(boolean)} is set to {@code true}.
     * </p>
     *
     * @return The corresponding {@code double} value.
     */
    public double getSpacing() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(SectAttr.COLUMNS_SPACING)); }
    /**
     * When columns are evenly spaced, gets or sets the amount of space between each column in points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Has effect only when {@link com.aspose.words.TextColumnCollection#getEvenlySpaced()} / {@link com.aspose.words.TextColumnCollection#setEvenlySpaced(boolean)} is set to {@code true}.
     * </p>
     *
     * @param value The corresponding {@code double} value.
     */
    public void setSpacing(double value) { setAttr(SectAttr.COLUMNS_SPACING, ConvertUtilCore.pointToTwip(value)); }

    /**
     * When columns are evenly spaced, gets the width of the columns.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Has effect only when {@link com.aspose.words.TextColumnCollection#getEvenlySpaced()} / {@link com.aspose.words.TextColumnCollection#setEvenlySpaced(boolean)} is set to {@code true}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code double} value.
     */
    public double getWidth()
    {
        double totalColumnsWidth = mPageSetup.getContentWidthInTextDirection() - getSpacing() * (getCount() - 1);
        return totalColumnsWidth / getCount();
    }

    /**
     * When {@code true}, adds a vertical line between columns.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getLineBetween() { return (/*boolean*/Boolean)fetchAttr(SectAttr.COLUMNS_LINE_BETWEEN); }
    /**
     * When {@code true}, adds a vertical line between columns.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setLineBetween(boolean value) { mPageSetup.getParent().setSectionAttr(SectAttr.COLUMNS_LINE_BETWEEN, value); }

    /**
     * Gets the number of columns in the section of a document.
     *
     * @return The number of columns in the section of a document.
     */
    public int getCount() { return getColumnsCount(); }

    /**
     * Returns a text column at the specified index.
     *
     * @return A text column at the specified index.
     */
    public TextColumn get(int index) { return getColumns().get(index); }

    /// <summary>
    /// Gets the attribute from the collection or from default attributes, throws if cannot get it.
    /// </summary>
    private Object fetchAttr(int key)
    {
        return mPageSetup.getParent().fetchSectionAttr(key);
    }

    /// <summary>
    /// Gets or sets "SectAttr.ColumnsCount".
    /// </summary>
    private int getColumnsCount() { return (/*int*/Integer)fetchAttr(SectAttr.COLUMNS_COUNT); }
    private void setColumnsCount(int value) { mPageSetup.getParent().setSectionAttr(SectAttr.COLUMNS_COUNT, value); }

    /// <summary>
    /// Gets or sets the model data that represents custom column widths.
    /// Automatically creates the columns in the model if they are not yet there.
    /// If the custom columns were automatically created, their width and spacing will be all zeroes.
    /// </summary>
    /// <remarks>This method creates column attribute automatically.</remarks>
    private TextColumnCollectionInternal getColumns()
    {
        //<<GetOrCreateComplexAttr>> pattern
        TextColumnCollectionInternal columns = (TextColumnCollectionInternal)mPageSetup.getParent().getDirectSectionAttr(SectAttr.COLUMNS);
        if (null == columns)
        {
            columns = new TextColumnCollectionInternal();
            columns.setCount(getColumnsCount());
            mPageSetup.getParent().setSectionAttr(SectAttr.COLUMNS, columns);
        }
        return columns;
    }

    static final int MIN_COLUMNS = 1;
    static final int MAX_COLUMNS = 45;      // As per Word 2003.

    private /*final*/ PageSetup mPageSetup;

    /// <summary>
    /// This method is compiled in Aspose.Words.
    /// Sets value of an attribute.
    /// </summary>
    private void setAttr(int key, Object value)
    {
        if (key == SectAttr.COLUMNS_COUNT)
        {
            int newCount = (/*int*/Integer)value;

            // Keep the column counter and the actual number of columns in sync.
            setColumnsCount(newCount);
            getColumns().setCount(newCount);
        }
        else
        {
            mPageSetup.getParent().setSectionAttr(key, value);
        }
    }
}

