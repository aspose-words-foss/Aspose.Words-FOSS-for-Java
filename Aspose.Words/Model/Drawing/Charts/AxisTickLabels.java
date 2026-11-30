// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 20/12/2023 by Alexander Zhiltsov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;
import com.aspose.ms.System.msMath;
import com.aspose.ConvertUtilCore;


/**
 * Represents properties of axis tick mark labels.
 */
public class AxisTickLabels implements IChartItemTextProperties
{
    AxisTickLabels(ChartAxis parentAxis)
    {
        mAxis = parentAxis;
    }

    /**
     * Gets the position of the tick labels on the axis.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The property is not supported by MS Office 2016 new charts.
     * </p>
     *
     * @return The position of the tick labels on the axis. The returned value is one of {@link com.aspose.words.AxisTickLabelPosition} constants.
     */
    public /*AxisTickLabelPosition*/int getPosition() { return (/*AxisTickLabelPosition*/Integer)getChartAxisPr().getProperty(DmlChartAxisAttrs.TICK_LBL_POS); }
    /**
     * Sets the position of the tick labels on the axis.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The property is not supported by MS Office 2016 new charts.
     * </p>
     *
     * @param value The position of the tick labels on the axis. The value must be one of {@link com.aspose.words.AxisTickLabelPosition} constants.
     */
    public void setPosition(/*AxisTickLabelPosition*/int value) { getChartAxisPr().setProperty(DmlChartAxisAttrs.TICK_LBL_POS, value); }

    /**
     * Gets the distance of the tick labels from the axis.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The property represents a percentage of the default label offset.
     * </p>
     * <p>
     * Valid range is from 0 to 1000 percent inclusive. The default value is 100%.
     * </p>
     * <p>
     * The property has effect only for category axes. It is not supported by MS Office 2016 new charts.
     * </p>
     * </p>
     *
     * @return The distance of the tick labels from the axis.
     */
    public int getOffset() { return (/*int*/Integer)getChartAxisPr().getProperty(DmlChartAxisAttrs.TICK_LABEL_OFFSET); }
    /**
     * Sets the distance of the tick labels from the axis.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The property represents a percentage of the default label offset.
     * </p>
     * <p>
     * Valid range is from 0 to 1000 percent inclusive. The default value is 100%.
     * </p>
     * <p>
     * The property has effect only for category axes. It is not supported by MS Office 2016 new charts.
     * </p>
     * </p>
     *
     * @param value The distance of the tick labels from the axis.
     */
    public void setOffset(int value)
    {
        ArgumentUtil.checkRangeInclusive(value, 0, 1000, "value");
        getChartAxisPr().setProperty(DmlChartAxisAttrs.TICK_LABEL_OFFSET, value);
    }

    /**
     * Gets the interval at which the tick labels are drawn.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The property has effect for text category and series axes. It is not supported by MS Office 2016 new charts. Valid range of a value is greater than or equal to 1.
     * </p>
     * <p>
     * Setting this property sets the {@link com.aspose.words.AxisTickLabels#isAutoSpacing()} / {@link com.aspose.words.AxisTickLabels#isAutoSpacing(boolean)} property to {@code false}.
     * </p>
     * </p>
     *
     * @return The interval at which the tick labels are drawn.
     */
    public int getSpacing() { return (/*int*/Integer)getChartAxisPr().getProperty(DmlChartAxisAttrs.TICK_LABEL_SPACING); }
    /**
     * Sets the interval at which the tick labels are drawn.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The property has effect for text category and series axes. It is not supported by MS Office 2016 new charts. Valid range of a value is greater than or equal to 1.
     * </p>
     * <p>
     * Setting this property sets the {@link com.aspose.words.AxisTickLabels#isAutoSpacing()} / {@link com.aspose.words.AxisTickLabels#isAutoSpacing(boolean)} property to {@code false}.
     * </p>
     * </p>
     *
     * @param value The interval at which the tick labels are drawn.
     */
    public void setSpacing(int value)
    {
        ArgumentUtil.checkPositive(value, "value");
        getChartAxisPr().setProperty(DmlChartAxisAttrs.TICK_LABEL_SPACING, value);
        isAutoSpacing(false);
    }

    /**
     * Gets a flag indicating whether to use automatic interval for drawing the tick labels.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code true}.
     * </p>
     * <p>
     * The property has effect for text category and series axes. It is not supported by MS Office 2016 new charts.
     * </p>
     * </p>
     *
     * @return A flag indicating whether to use automatic interval for drawing the tick labels.
     */
    public boolean isAutoSpacing() { return (/*boolean*/Boolean)getChartAxisPr().getProperty(DmlChartAxisAttrs.TICK_LABEL_SPACING_IS_AUTO); }
    /**
     * Sets a flag indicating whether to use automatic interval for drawing the tick labels.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code true}.
     * </p>
     * <p>
     * The property has effect for text category and series axes. It is not supported by MS Office 2016 new charts.
     * </p>
     * </p>
     *
     * @param value A flag indicating whether to use automatic interval for drawing the tick labels.
     */
    public void isAutoSpacing(boolean value) { getChartAxisPr().setProperty(DmlChartAxisAttrs.TICK_LABEL_SPACING_IS_AUTO, value); }

    /**
     * Gets text alignment of the axis tick labels.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property has effect only for multi-line labels.
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.ParagraphAlignment#CENTER}.
     * </p>
     * .
     * </p>
     *
     * @return Text alignment of the axis tick labels. The returned value is one of {@link com.aspose.words.ParagraphAlignment} constants.
     */
    public /*ParagraphAlignment*/int getAlignment() { return getTxPr().getFirstParagraph().getProperties().getAlignment(); }
    /**
     * Sets text alignment of the axis tick labels.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property has effect only for multi-line labels.
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.ParagraphAlignment#CENTER}.
     * </p>
     * .
     * </p>
     *
     * @param value Text alignment of the axis tick labels. The value must be one of {@link com.aspose.words.ParagraphAlignment} constants.
     */
    public void setAlignment(/*ParagraphAlignment*/int value) { getTxPr().getFirstParagraph().getProperties().setAlignment(value); }

    /**
     * Gets the orientation of the tick label text.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ShapeTextOrientation#HORIZONTAL}.
     * </p>
     * <p>
     * Note that some {@link com.aspose.words.ShapeTextOrientation} values do not affect the orientation of tick label text in value axes.
     * </p>
     * </p>
     *
     * @return The orientation of the tick label text. The returned value is one of {@link com.aspose.words.ShapeTextOrientation} constants.
     */
    public /*ShapeTextOrientation*/int getOrientation() { return getBodyPr().getTextOrientation(); }
    /**
     * Sets the orientation of the tick label text.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ShapeTextOrientation#HORIZONTAL}.
     * </p>
     * <p>
     * Note that some {@link com.aspose.words.ShapeTextOrientation} values do not affect the orientation of tick label text in value axes.
     * </p>
     * </p>
     *
     * @param value The orientation of the tick label text. The value must be one of {@link com.aspose.words.ShapeTextOrientation} constants.
     */
    public void setOrientation(/*ShapeTextOrientation*/int value) { getBodyPrForUpdate().setTextOrientation(value); }

    /**
     * Gets the rotation of the tick labels in degrees.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The range of acceptable values is from -180 to 180 inclusive. The default value is 0.
     * </p>
     *
     * @return The rotation of the tick labels in degrees.
     */
    public int getRotation() { return (int)msMath.round(getBodyPr().getRotation().getValueInDegrees()); }
    /**
     * Sets the rotation of the tick labels in degrees.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The range of acceptable values is from -180 to 180 inclusive. The default value is 0.
     * </p>
     *
     * @param value The rotation of the tick labels in degrees.
     */
    public void setRotation(int value)
    {
        ArgumentUtil.checkRangeInclusive(value, -180, 180, "value");
        getBodyPrForUpdate().setRotation(DmlAngle.fromDegrees(value));
    }

    /**
     * Provides access to font formatting of the tick labels.
     *
     * @return The corresponding {@link com.aspose.words.Font} value.
     */
    public Font getFont()
    {
        if (mFont == null)
            mFont = new Font(getFontRunPropertiesSource(), mAxis.getDocument());

        return mFont;
    }

    /// <summary>
    /// Gets a <see cref="ChartItemDmlRunPropertiesSource"/> instance that is the source of the tick labels
    /// font properties.
    /// </summary>
    private ChartItemDmlRunPropertiesSource getFontRunPropertiesSource()
    {
        if (mFontRunPropertiesSource == null)
            mFontRunPropertiesSource = new ChartItemDmlRunPropertiesSource(this, mAxis.getChart().getChartSpace());

        return mFontRunPropertiesSource;
    }

    /// <summary>
    /// Specifies text formatting.
    /// </summary>
    private DmlChartTxPr getTxPr() { return (DmlChartTxPr)getChartAxisPr().getProperty(DmlChartAxisAttrs.TX_PR); }
    private void setTxPr(DmlChartTxPr value) { getChartAxisPr().setProperty(DmlChartAxisAttrs.TX_PR, value); }

    /// <summary>
    /// Gets a <see cref="DmlTextBodyProperties"/> instance to get text properties of the tick labels.
    /// </summary>
    private DmlTextBodyProperties getBodyPr() { return getTxPr().getBodyPr(); }

    /// <summary>
    /// Gets a <see cref="DmlTextBodyProperties"/> instance to set text properties of the tick labels.
    /// </summary>
    private DmlTextBodyProperties getBodyPrForUpdate()
    {
        getTxPr().ensureBodyPrExists();
        return getTxPr().getBodyPr();
    }

    /// <summary>
    /// Specifies the formatting for the parent chart element.
    /// </summary>
    private DmlChartSpPr getSpPr() { return (DmlChartSpPr)getChartAxisPr().getProperty(DmlChartAxisAttrs.SP_PR); }

    /// <summary>
    /// Gets the axis properties collection.
    /// </summary>
    private DmlChartAxisPr getChartAxisPr() { return mAxis.getChartAxisPr(); }

    //>>>>>>>> #region  IChartItemTextProperties members

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public String /*IChartItemTextProperties.*/generateItemText()
    {
        return null; // Not used for tick labels.
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IChartItemTextProperties.*/fetchSpecialDefaultRunPropertyValue(int key)
    {
        if (key == FontAttr.SIZE)
            return ConvertUtilCore.pointToHalfPoint(mAxis.getDefaultFontSizeInternal());

        return null;
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IChartItemTextProperties.*/getRelativePropertyValue(int key, Object value)
    {
        return value;
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public DmlChartTx /*IChartItemTextProperties.*/getItemTx() { return null; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public DmlChartTxPr /*IChartItemTextProperties.*/getItemTxPr() { return getTxPr(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IChartItemTextProperties.*/setItemTxPr(DmlChartTxPr value) { setTxPr(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public DmlChartSpPr /*IChartItemTextProperties.*/getItemSpPr() { return getSpPr(); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public DmlChartTxPr /*IChartItemTextProperties.*/getCollectionTxPr() { return null; }

    //<<<<<<<< #endregion 

    private /*final*/ ChartAxis mAxis;
    private Font mFont;
    private ChartItemDmlRunPropertiesSource mFontRunPropertiesSource;
}

