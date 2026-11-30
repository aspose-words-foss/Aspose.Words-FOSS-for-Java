// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/05/2004 by Roman Korchagin
package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ConvertUtilCore;
import com.aspose.ms.System.Collections.SortedList;


/**
 * Represents all formatting for a table row.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-tables/">
 * Working with Tables
 * </a>
 *  documentation article.
 * </p>
 */
public class RowFormat implements IBorderAttrSource
{
    RowFormat(IRowAttrSource parent)
    {
        mParent = parent;
    }

    /**
     * Resets to default row formatting.
     */
    public void clearFormatting() throws Exception
    {
        mParent.resetToDefaultAttrs();
    }

    /**
     * Gets the collection of default cell borders for the row.
     *
     * @return The collection of default cell borders for the row.
     */
    public BorderCollection getBorders()
    {
        if (mBorders == null)
            mBorders = new BorderCollection(this);
        return mBorders;
    }

    /**
     * Gets the height of the table row in points.
     *
     * @return The height of the table row in points.
     */
    public double getHeight()
    {
        Height height = (Height)mParent.fetchRowAttr(TableAttr.ROW_HEIGHT);
        return ConvertUtilCore.twipToPoint(height.getValue());
    }
    /**
     * Sets the height of the table row in points.
     *
     * @param value The height of the table row in points.
     */
    public void setHeight(double value)
    {
        Height height = (Height)fetchOrCreateComplexRowAttr(TableAttr.ROW_HEIGHT);
        height.setValue(ConvertUtilCore.pointToTwip(value));
    }

    /**
     * Gets the rule for determining the height of the table row.
     *
     * @return The rule for determining the height of the table row. The returned value is one of {@link com.aspose.words.HeightRule} constants.
     */
    public /*HeightRule*/int getHeightRule()
    {
        Height height = (Height)mParent.fetchRowAttr(TableAttr.ROW_HEIGHT);
        return height.getRule();
    }
    /**
     * Sets the rule for determining the height of the table row.
     *
     * @param value The rule for determining the height of the table row. The value must be one of {@link com.aspose.words.HeightRule} constants.
     */
    public void setHeightRule(/*HeightRule*/int value)
    {
        Height height = (Height)fetchOrCreateComplexRowAttr(TableAttr.ROW_HEIGHT);
        height.setRule(value);
    }

    /**
     * True if the text in a table row is allowed to split across a page break.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getAllowBreakAcrossPages() { return (/*boolean*/Boolean)fetchAttr(TableAttr.ALLOW_BREAK_ACROSS_PAGES); }
    /**
     * True if the text in a table row is allowed to split across a page break.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setAllowBreakAcrossPages(boolean value) { mParent.setRowAttr(TableAttr.ALLOW_BREAK_ACROSS_PAGES, value); }

    /**
     * True if the row is repeated as a table heading on every page when the table spans more than one page.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getHeadingFormat() { return (/*boolean*/Boolean)fetchAttr(TableAttr.HEADING_FORMAT); }
    /**
     * True if the row is repeated as a table heading on every page when the table spans more than one page.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setHeadingFormat(boolean value) { mParent.setRowAttr(TableAttr.HEADING_FORMAT, value); }

    private Object fetchAttr(int key)
    {
        return mParent.fetchRowAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IBorderAttrSource.*/getDirectBorderAttr(int key)
    {
        return mParent.getDirectRowAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IBorderAttrSource.*/fetchInheritedBorderAttr(int key)
    {
        return mParent.fetchInheritedRowAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IBorderAttrSource.*/setBorderAttr(int key, Object value)
    {
        mParent.setRowAttr(key, value);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public SortedList<Integer, Integer> /*IBorderAttrSource.*/getPossibleBorderKeys() { return TablePr.POSSIBLE_BORDER_KEYS; }

    private Object fetchOrCreateComplexRowAttr(int key)
    {
        Object directValue = mParent.getDirectRowAttr(key);

        if (directValue != null)
            return directValue;

        Object defaultValue = TablePr.fetchDefaultAttr(key);

        Object clonedValue = ((IComplexAttr)defaultValue).deepCloneComplexAttr();
        mParent.setRowAttr(key, clonedValue);

        return clonedValue;
    }

    private /*final*/ IRowAttrSource mParent;
    private BorderCollection mBorders;
}

