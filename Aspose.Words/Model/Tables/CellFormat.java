// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/05/2004 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ConvertUtilCore;
import com.aspose.ms.System.Collections.SortedList;


/**
 * Represents all formatting for a table cell.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-tables/">
 * Working with Tables
 * </a>
 *  documentation article.
 * </p>
 */
public class CellFormat implements IBorderAttrSource, IShadingAttrSource
{
    CellFormat(ICellAttrSource parent)
    {
        mParent = parent;
    }

    /**
     * Resets to default cell formatting. Does not change the width of the cell.
     */
    public void clearFormatting()
    {
        // FIX 1277 - Clearing cell format should not really change the cell width.
        Object savedWidth = mParent.getDirectCellAttr(CellAttr.WIDTH);
        Object savedPreferredWidth = mParent.getDirectCellAttr(CellAttr.PREFERRED_WIDTH);

        mParent.clearCellAttrs();

        if (savedWidth != null)
            mParent.setCellAttr(CellAttr.WIDTH, savedWidth);
        if (savedPreferredWidth != null)
            mParent.setCellAttr(CellAttr.PREFERRED_WIDTH, savedPreferredWidth);
    }

    /// <summary>
    /// Resets to default cell formatting. Note, this includes clearing cell width too.
    /// </summary>
    void clearAllFormatting()
    {
        mParent.clearCellAttrs();
    }

    /**
     * Sets the amount of space (in points) to add to the left/top/right/bottom of the contents of cell.
     */
    public void setPaddings(double leftPadding, double topPadding, double rightPadding, double bottomPadding)
    {
        setLeftPadding(leftPadding);
        setTopPadding(topPadding);
        setRightPadding(rightPadding);
        setBottomPadding(bottomPadding);
    }

    /**
     * Gets the amount of space (in points) to add to the left of the contents of cell.
     *
     * @return The amount of space (in points) to add to the left of the contents of cell.
     */
    public double getLeftPadding() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(CellAttr.LEFT_PADDING)); }
    /**
     * Sets the amount of space (in points) to add to the left of the contents of cell.
     *
     * @param value The amount of space (in points) to add to the left of the contents of cell.
     */
    public void setLeftPadding(double value) { mParent.setCellAttr(CellAttr.LEFT_PADDING, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets the amount of space (in points) to add to the right of the contents of cell.
     *
     * @return The amount of space (in points) to add to the right of the contents of cell.
     */
    public double getRightPadding() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(CellAttr.RIGHT_PADDING)); }
    /**
     * Sets the amount of space (in points) to add to the right of the contents of cell.
     *
     * @param value The amount of space (in points) to add to the right of the contents of cell.
     */
    public void setRightPadding(double value) { mParent.setCellAttr(CellAttr.RIGHT_PADDING, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets the amount of space (in points) to add above the contents of cell.
     *
     * @return The amount of space (in points) to add above the contents of cell.
     */
    public double getTopPadding() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(CellAttr.TOP_PADDING)); }
    /**
     * Sets the amount of space (in points) to add above the contents of cell.
     *
     * @param value The amount of space (in points) to add above the contents of cell.
     */
    public void setTopPadding(double value) { mParent.setCellAttr(CellAttr.TOP_PADDING, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets the amount of space (in points) to add below the contents of cell.
     *
     * @return The amount of space (in points) to add below the contents of cell.
     */
    public double getBottomPadding() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(CellAttr.BOTTOM_PADDING)); }
    /**
     * Sets the amount of space (in points) to add below the contents of cell.
     *
     * @param value The amount of space (in points) to add below the contents of cell.
     */
    public void setBottomPadding(double value) { mParent.setCellAttr(CellAttr.BOTTOM_PADDING, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets collection of borders of the cell.
     *
     * @return Collection of borders of the cell.
     */
    public BorderCollection getBorders()
    {
        if (mBorders == null)
            mBorders = new BorderCollection(this);
        return mBorders;
    }

    /**
     * Returns a {@link com.aspose.words.Shading} object that refers to the shading formatting for the cell.
     *
     * @return A {@link com.aspose.words.Shading} object that refers to the shading formatting for the cell.
     */
    public Shading getShading()
    {
        //<<GetOrCreateComplexAttr>> pattern
        Shading shading = (Shading)mParent.getDirectCellAttr(CellAttr.SHADING);
        if (shading == null)
        {
            CellFormat parent = this;
            shading = new Shading(parent, CellAttr.SHADING);
            shading = shading;
            mParent.setCellAttr(CellAttr.SHADING, shading);
        }
        return shading;
    }

    /**
     * Gets the vertical alignment of text in the cell.
     *
     * @return The vertical alignment of text in the cell. The returned value is one of {@link com.aspose.words.CellVerticalAlignment} constants.
     */
    public /*CellVerticalAlignment*/int getVerticalAlignment() { return (/*CellVerticalAlignment*/Integer)fetchAttr(CellAttr.VERTICAL_ALIGNMENT); }
    /**
     * Sets the vertical alignment of text in the cell.
     *
     * @param value The vertical alignment of text in the cell. The value must be one of {@link com.aspose.words.CellVerticalAlignment} constants.
     */
    public void setVerticalAlignment(/*CellVerticalAlignment*/int value) { mParent.setCellAttr(CellAttr.VERTICAL_ALIGNMENT, value); }

    /**
     * Gets visibility of cell mark.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Specifies that table cell content is rendered with no height if all cells in the row are empty; however, cells have a visible height if they have nonzero cell borders, cell margins, or cell spacing.
     * </p>
     *
     * @return Visibility of cell mark.
     */
    public boolean getHideMark() { return (/*boolean*/Boolean)fetchAttr(CellAttr.HIDE_MARK); }
    /**
     * Sets visibility of cell mark.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Specifies that table cell content is rendered with no height if all cells in the row are empty; however, cells have a visible height if they have nonzero cell borders, cell margins, or cell spacing.
     * </p>
     *
     * @param value Visibility of cell mark.
     */
    public void setHideMark(boolean value) { mParent.setCellAttr(CellAttr.HIDE_MARK, value); }

    /**
     * Gets the width of the cell in points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The width is calculated by Aspose.Words on document loading and saving. Currently, not every combination of table, cell and document properties is supported. The returned value may not be accurate for some documents. It may not exactly match the cell width as calculated by MS Word when the document is opened in MS Word.
     * </p>
     * <p>
     * Setting this property is not recommended. There is no guarantee that the cell will actually have the set width. The width may be adjusted to accommodate cell contents in an auto-fit table layout. Cells in other rows may have conflicting width settings. The table may be resized to fit into the container or to meet table width settings. Consider using {@link com.aspose.words.CellFormat#getPreferredWidth()} / {@link com.aspose.words.CellFormat#setPreferredWidth(com.aspose.words.PreferredWidth)} for setting the cell width. Setting this property sets {@link com.aspose.words.CellFormat#getPreferredWidth()} / {@link com.aspose.words.CellFormat#setPreferredWidth(com.aspose.words.PreferredWidth)} implicitly since version 15.8.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CellFormat#getPreferredWidth()
     * @see com.aspose.words.CellFormat#setPreferredWidth(com.aspose.words.PreferredWidth)
     * @return The width of the cell in points.
     */
    public double getWidth() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(CellAttr.WIDTH)); }
    /**
     * Gets the width of the cell in points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The width is calculated by Aspose.Words on document loading and saving. Currently, not every combination of table, cell and document properties is supported. The returned value may not be accurate for some documents. It may not exactly match the cell width as calculated by MS Word when the document is opened in MS Word.
     * </p>
     * <p>
     * Setting this property is not recommended. There is no guarantee that the cell will actually have the set width. The width may be adjusted to accommodate cell contents in an auto-fit table layout. Cells in other rows may have conflicting width settings. The table may be resized to fit into the container or to meet table width settings. Consider using {@link com.aspose.words.CellFormat#getPreferredWidth()} / {@link com.aspose.words.CellFormat#setPreferredWidth(com.aspose.words.PreferredWidth)} for setting the cell width. Setting this property sets {@link com.aspose.words.CellFormat#getPreferredWidth()} / {@link com.aspose.words.CellFormat#setPreferredWidth(com.aspose.words.PreferredWidth)} implicitly since version 15.8.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CellFormat#getPreferredWidth()
     * @see com.aspose.words.CellFormat#setPreferredWidth(com.aspose.words.PreferredWidth)
     * @param value The width of the cell in points.
     */
    public void setWidth(double value)
    {
        int valueTwips = ConvertUtilCore.pointToTwip(value);
        mParent.setCellAttr(CellAttr.WIDTH, valueTwips);

        PreferredWidth preferred = PreferredWidth.fromTwipsSafe(valueTwips);
        mParent.setCellAttr(CellAttr.PREFERRED_WIDTH, preferred);
    }

    /**
     * Gets the preferred width of the cell.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The preferred width (along with the table's Auto Fit option) determines how the actual width of the cell is calculated by the table layout algorithm. Table layout can be performed by Aspose.Words when it saves the document or by Microsoft Word when it displays the document.
     * </p>
     * <p>
     * The preferred width can be specified in points or in percent. The preferred width can also be specified as "auto", which means no preferred width is specified.
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.PreferredWidth#AUTO}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CellFormat#getWidth()
     * @see com.aspose.words.CellFormat#setWidth(double)
     * @return The preferred width of the cell.
     */
    public PreferredWidth getPreferredWidth() { return (PreferredWidth)fetchAttr(CellAttr.PREFERRED_WIDTH); }
    /**
     * Sets the preferred width of the cell.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The preferred width (along with the table's Auto Fit option) determines how the actual width of the cell is calculated by the table layout algorithm. Table layout can be performed by Aspose.Words when it saves the document or by Microsoft Word when it displays the document.
     * </p>
     * <p>
     * The preferred width can be specified in points or in percent. The preferred width can also be specified as "auto", which means no preferred width is specified.
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.PreferredWidth#AUTO}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CellFormat#getWidth()
     * @see com.aspose.words.CellFormat#setWidth(double)
     * @param value The preferred width of the cell.
     */
    public void setPreferredWidth(PreferredWidth value) { mParent.setCellAttr(CellAttr.PREFERRED_WIDTH, value); }

    /**
     * Specifies how the cell is merged with other cells vertically.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cells can only be merged vertically if their left and right boundaries are identical.
     * </p>
     * <p>
     * When cells are vertically merged, the display areas of the merged cells are consolidated. The consolidated area is used to display the contents of the first vertically merged cell and all other vertically merged cells must be empty.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CellFormat#getHorizontalMerge()
     * @see com.aspose.words.CellFormat#setHorizontalMerge(int)
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.CellMerge} constants.
     */
    public /*CellMerge*/int getVerticalMerge() { return (/*CellMerge*/Integer)fetchAttr(CellAttr.VERTICAL_MERGE); }
    /**
     * Specifies how the cell is merged with other cells vertically.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cells can only be merged vertically if their left and right boundaries are identical.
     * </p>
     * <p>
     * When cells are vertically merged, the display areas of the merged cells are consolidated. The consolidated area is used to display the contents of the first vertically merged cell and all other vertically merged cells must be empty.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CellFormat#getHorizontalMerge()
     * @see com.aspose.words.CellFormat#setHorizontalMerge(int)
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.CellMerge} constants.
     */
    public void setVerticalMerge(/*CellMerge*/int value) { mParent.setCellAttr(CellAttr.VERTICAL_MERGE, value); }

    /**
     * Specifies how the cell is merged horizontally with other cells in the row.
     *
     * @see com.aspose.words.CellFormat#getVerticalMerge()
     * @see com.aspose.words.CellFormat#setVerticalMerge(int)
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.CellMerge} constants.
     */
    public /*CellMerge*/int getHorizontalMerge() { return (/*CellMerge*/Integer)fetchAttr(CellAttr.HORIZONTAL_MERGE); }
    /**
     * Specifies how the cell is merged horizontally with other cells in the row.
     *
     * @see com.aspose.words.CellFormat#getVerticalMerge()
     * @see com.aspose.words.CellFormat#setVerticalMerge(int)
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.CellMerge} constants.
     */
    public void setHorizontalMerge(/*CellMerge*/int value) { mParent.setCellAttr(CellAttr.HORIZONTAL_MERGE, value); }

    /**
     * Gets the orientation of text in a table cell.
     *
     * @return The orientation of text in a table cell. The returned value is one of {@link com.aspose.words.TextOrientation} constants.
     */
    public /*TextOrientation*/int getOrientation() { return (/*TextOrientation*/Integer)fetchAttr(CellAttr.ORIENTATION); }
    /**
     * Sets the orientation of text in a table cell.
     *
     * @param value The orientation of text in a table cell. The value must be one of {@link com.aspose.words.TextOrientation} constants.
     */
    public void setOrientation(/*TextOrientation*/int value) { mParent.setCellAttr(CellAttr.ORIENTATION, value); }

    /**
     * If {@code true}, fits text in the cell, compressing each paragraph to the width of the cell.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getFitText() { return (/*boolean*/Boolean)fetchAttr(CellAttr.FIT_TEXT); }
    /**
     * If {@code true}, fits text in the cell, compressing each paragraph to the width of the cell.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setFitText(boolean value) { mParent.setCellAttr(CellAttr.FIT_TEXT, value); }

    /**
     * If {@code true}, wrap text for the cell.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getWrapText() { return (/*boolean*/Boolean)fetchAttr(CellAttr.WRAP_TEXT); }
    /**
     * If {@code true}, wrap text for the cell.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setWrapText(boolean value) { mParent.setCellAttr(CellAttr.WRAP_TEXT, value); }

    private Object fetchAttr(int key)
    {
        Object value = mParent.getDirectCellAttr(key);
        return (value != null) ? value : mParent.fetchInheritedCellAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IBorderAttrSource.*/getDirectBorderAttr(int key)
    {
        return mParent.getDirectCellAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IBorderAttrSource.*/fetchInheritedBorderAttr(int key)
    {
        return mParent.fetchInheritedCellAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IBorderAttrSource.*/setBorderAttr(int key, Object value)
    {
        mParent.setCellAttr(key, value);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public SortedList<Integer, Integer> /*IBorderAttrSource.*/getPossibleBorderKeys() { return CellPr.POSSIBLE_BORDER_KEYS; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IShadingAttrSource.*/fetchInheritedShadingAttr(int key)
    {
        return mParent.fetchInheritedCellAttr(key);
    }

    private /*final*/ ICellAttrSource mParent;
    private BorderCollection mBorders;
}

