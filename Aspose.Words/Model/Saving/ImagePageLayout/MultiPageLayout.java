// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 26/05/2025 by Dmitry Burov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Drawing.msColor;
import java.awt.Color;
import com.aspose.DrColor;


/**
 * Defines a layout for rendering multiple pages into a single output.
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * Use one of the static factory methods to create a layout configuration.
 * </p>
 */
public final class MultiPageLayout
{
    /// <summary>
    /// Private ctor.
    /// </summary>
    private MultiPageLayout(/*MultiPageLayoutMode*/int mode, int columns, float horizontalGap, float verticalGap)
    {
        if (horizontalGap < 0)
            throw new IllegalArgumentException("Horizontal gap must be non-negative." + "\r\nParameter name: " + "horizontalGap");

        if (verticalGap < 0)
            throw new IllegalArgumentException("Vertical gap must be non-negative." + "\r\nParameter name: " + "verticalGap");

        mMode = mode;
        mColumns = columns;
        mHorizontalGap = horizontalGap;
        mVerticalGap = verticalGap;

        // Set the default values.
        setBorderWidth(0f);
        setBorderColor(msColor.Empty);
        setBackColor(msColor.Empty);
    }

    /**
     * Creates a layout where all specified pages are rendered vertically one below the other in a single output.
     *
     * @param verticalGap The vertical gap between pages in points.
     */
    public static MultiPageLayout vertical(float verticalGap)
    {
        return new MultiPageLayout(MultiPageLayoutMode.VERTICAL, 1, 0f, verticalGap);
    }

    /**
     * Creates a layout in which all specified pages are rendered horizontally side by side, left to right, in a single output.
     *
     * @param horizontalGap The horizontal gap between pages in points.
     */
    public static MultiPageLayout horizontal(float horizontalGap)
    {
        return new MultiPageLayout(MultiPageLayoutMode.HORIZONTAL, Integer.MAX_VALUE, horizontalGap, 0f);
    }

    /**
     * Creates a layout in which pages are rendered left-to-right, top-to-bottom, in a grid with the specified number of columns.
     *
     * @throws java.lang.IllegalArgumentException Thrown if {@code columns} is less than or equal to zero.
     * @param columns The number of columns in the layout. Must be greater than zero.
     * @param horizontalGap The horizontal gap between columns in points.
     * @param verticalGap The vertical gap between rows in points.
     */
    public static MultiPageLayout grid(int columns, float horizontalGap, float verticalGap)
    {
        if (columns <= 0)
            throw new IllegalArgumentException("Columns must be greater than zero." + "\r\nParameter name: " + "columns");

        return new MultiPageLayout(MultiPageLayoutMode.GRID, columns, horizontalGap, verticalGap);
    }

    /**
     * Creates a layout where each page is rendered as a separate frame in a multi-frame TIFF image. Applicable only to TIFF image formats.
     */
    public static MultiPageLayout tiffFrames()
    {
        return new MultiPageLayout(MultiPageLayoutMode.TIFF_FRAMES, 0, 0f, 0f);
    }

    /**
     * Creates a layout that renders only the first of specified pages.
     */
    public static MultiPageLayout singlePage()
    {
        return new MultiPageLayout(MultiPageLayoutMode.SINGLE_PAGE, 0, 0f, 0f);
    }

    /**
     * Gets the background color of the output. The default is {@link java.awt.Color#EMPTY}.
     *
     * @return The background color of the output.
     */
    public Color getBackColor() { return mBackColor.toNativeColor(); }
    /**
     * Sets the background color of the output. The default is {@link java.awt.Color#EMPTY}.
     *
     * @param value The background color of the output.
     */
    public void setBackColor(Color value) { mBackColor = DrColor.fromNativeColor(value); }

    /**
     * Gets the color of the pages border. The default is {@link java.awt.Color#EMPTY}.
     *
     * @return The color of the pages border.
     */
    public Color getBorderColor() { return mBorderColor.toNativeColor(); }
    /**
     * Sets the color of the pages border. The default is {@link java.awt.Color#EMPTY}.
     *
     * @param value The color of the pages border.
     */
    public void setBorderColor(Color value) { mBorderColor = DrColor.fromNativeColor(value); }

    /**
     * Gets the width of the pages border. The default is 0.
     *
     * @return The width of the pages border.
     */
    public float getBorderWidth() { return mBorderWidth; }
    /**
     * Sets the width of the pages border. The default is 0.
     *
     * @param value The width of the pages border.
     */
    public void setBorderWidth(float value)
    {
        if (value < 0)
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "Border width must be non-negative.");

        mBorderWidth = value;
    }

    /// <summary>
    /// Gets a layout mode for rendering multiple pages into a single output.
    /// </summary>
    /*MultiPageLayoutMode*/int getMode() { return mMode; }

    /// <summary>
    /// Gets the number of columns in a grid layout.
    /// </summary>
    /// <remarks>
    /// This property is used only if the layout mode is <c>Grid</c>.
    /// </remarks>
    int getColumns() { return mColumns; }

    /// <summary>
    /// Gets the horizontal gap between pages in points.
    /// </summary>
    float getHorizontalGap() { return mHorizontalGap; }

    /// <summary>
    /// Gets the vertical gap between pages in points.
    /// </summary>
    float getVerticalGap() { return mVerticalGap; }

    DrColor getBackColorCore() { return mBackColor; }

    DrColor getBorderColorCore() { return mBorderColor; }

    boolean hasBorder() { return (!DrColor.equals(mBorderColor, DrColor.EMPTY)) && (mBorderWidth > 0); }

    private float mBorderWidth;
    private DrColor mBorderColor;
    private DrColor mBackColor;
    private /*final*/ float mVerticalGap;
    private /*final*/ float mHorizontalGap;
    private /*final*/ int mColumns;
    private /*final*/ /*MultiPageLayoutMode*/int mMode;
}

