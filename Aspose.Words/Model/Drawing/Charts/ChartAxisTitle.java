// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 05/06/2023 by Alexander Zhiltsov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;


/**
 * Provides access to the axis title properties.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-charts/">
 * Working with Charts
 * </a>
 *  documentation article.
 * </p>
 */
public class ChartAxisTitle
{
    /// <summary>
    /// Customers cannot create instances of this class.
    /// </summary>
    ChartAxisTitle(IDmlChartTitleHolder chartTitleHolder)
    {
        mTitleHolder = chartTitleHolder;
    }

    /**
     * Gets the text of the axis title. If {@code null} or empty value is specified, auto generated title will be shown.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Use {@link com.aspose.words.ChartAxisTitle#getShow()} / {@link com.aspose.words.ChartAxisTitle#setShow(boolean)} option if you need to show the title.
     * </p>
     *
     * @return The text of the axis title.
     */
    public String getText() { return getDmlTitle().getText(); }
    /**
     * Sets the text of the axis title. If {@code null} or empty value is specified, auto generated title will be shown.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Use {@link com.aspose.words.ChartAxisTitle#getShow()} / {@link com.aspose.words.ChartAxisTitle#setShow(boolean)} option if you need to show the title.
     * </p>
     *
     * @param value The text of the axis title.
     */
    public void setText(String value) { getDmlTitle().setText(value); }

    /**
     * Determines whether other chart elements shall be allowed to overlap the title. The default value is {@code false}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getOverlay() { return getDmlTitle().getOverlay(); }
    /**
     * Determines whether other chart elements shall be allowed to overlap the title. The default value is {@code false}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setOverlay(boolean value) { getDmlTitle().setOverlay(value); }

    /**
     * Determines whether the title shall be shown for the axis. The default value is {@code false}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getShow() { return !mTitleHolder.getTitleDeleted(); }
    /**
     * Determines whether the title shall be shown for the axis. The default value is {@code false}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setShow(boolean value)
    {
        if (getShow() == value)
            return;

        // It is needed to create a title instance when showing the title, otherwise it will become invisible when
        // calling DmlTitle.get.
        if (value && (mTitleHolder.getDCTitle() == null))
            mTitleHolder.setDCTitle(new DmlChartTitle(mTitleHolder));

        // Sets default text format for the showing title.
        if (value)
            getDmlTitle().ensureInitialized();

        mTitleHolder.setTitleDeleted(!value);
    }

    /**
     * Provides access to the font formatting of the axis title.
     *
     * @return The corresponding {@link com.aspose.words.Font} value.
     */
    public Font getFont() { return getDmlTitle().getFont(); }

    /**
     * Provides access to fill and line formatting of the axis title.
     *
     * @return The corresponding {@link com.aspose.words.ChartFormat} value.
     */
    public ChartFormat getFormat() { return getDmlTitle().getFormat(); }

    /**
     * Gets the orientation of the axis title text.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.ShapeTextOrientation#HORIZONTAL}.
     * </p>
     *
     * @return The orientation of the axis title text. The returned value is one of {@link com.aspose.words.ShapeTextOrientation} constants.
     */
    public /*ShapeTextOrientation*/int getOrientation() { return getDmlTitle().getOrientation(); }
    /**
     * Sets the orientation of the axis title text.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.ShapeTextOrientation#HORIZONTAL}.
     * </p>
     *
     * @param value The orientation of the axis title text. The value must be one of {@link com.aspose.words.ShapeTextOrientation} constants.
     */
    public void setOrientation(/*ShapeTextOrientation*/int value)
    {
        if (isChartEx())
            throw new IllegalStateException(DmlChartUtil.CHART_EX_UNSUPPORTED_PROPERTY);

        getDmlTitle().setOrientation(value);
    }

    /**
     * Gets the rotation of the axis title in degrees.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The range of acceptable values is from -180 to 180 inclusive.
     * </p>
     *
     * @return The rotation of the axis title in degrees.
     */
    public int getRotation() { return getDmlTitle().getRotation(); }
    /**
     * Sets the rotation of the axis title in degrees.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The range of acceptable values is from -180 to 180 inclusive.
     * </p>
     *
     * @param value The rotation of the axis title in degrees.
     */
    public void setRotation(int value)
    {
        if (isChartEx())
            throw new IllegalStateException(DmlChartUtil.CHART_EX_UNSUPPORTED_PROPERTY);

        ArgumentUtil.checkRangeInclusive(value, -180, 180, "value");
        getDmlTitle().setRotation(value);
    }

    /// <summary>
    /// Gets or creates the internal <see cref="DmlChartTitle"/> instance to get/set property values.
    /// </summary>
    private DmlChartTitle getDmlTitle()
    {
        if (mTitleHolder.getDCTitle() == null)
        {
            mTitleHolder.setDCTitle(new DmlChartTitle(mTitleHolder));
            // The title is hidden by default.
            setShow(false);
        }

        return mTitleHolder.getDCTitle();
    }

    /// <summary>
    /// Indicates that this chart is an extension of the ISO/IEC 29000 format that is defined by
    /// the http://schemas.microsoft.com/office/drawing/2015/9/8/chartex schema of [MS-ODRAWXML].
    /// The extension is introduced in MS Word 2016.
    /// </summary>
    private boolean isChartEx() { return mTitleHolder.getChartSpace().isChartEx(); }

    private /*final*/ IDmlChartTitleHolder mTitleHolder;
}

