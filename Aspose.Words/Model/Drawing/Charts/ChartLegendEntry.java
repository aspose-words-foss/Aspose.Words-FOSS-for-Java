// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 03/07/2012 by Alexey Noskov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.StringToObjDictionary;


/**
 * Represents a chart legend entry.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-charts/">
 * Working with Charts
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
 * A legend entry corresponds to a specific chart series or trendline.
 * </p>
 * <p>
 * The text of the entry is the name of the series or trendline. The text cannot be changed.
 * </p>
 * </p>
 *
 * @see com.aspose.words.ChartSeries#getLegendEntry()
 */
public class ChartLegendEntry implements IDmlExtensionListSource, IChartItemTextProperties, Cloneable
{
    /// <summary>
    /// Ctor for internal use only.
    /// </summary>
    ChartLegendEntry()
    {
    }

    ChartLegendEntry deepClone()
    {
        ChartLegendEntry lhs = (ChartLegendEntry)memberwiseClone();
        if (mTxPr != null)
            lhs.mTxPr = mTxPr.deepClone();

        if (mExtensions != null)
            lhs.mExtensions = DmlExtensionListSource.cloneExtensions(mExtensions);

        lhs.mFont = null;

        return lhs;
    }

    /// <summary>
    /// Sets a <see cref="DmlChartFormat"/> instance that is a parent of this legend entry.
    /// </summary>
    void setParentDmlChartFormat(DmlChartFormat chartFormat)
    {
        mChartFormat = chartFormat;
    }

    /**
     * Gets a value indicating whether this entry is hidden in the chart legend. The default value is <b>false</b>.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * When a chart legend entry is hidden, it does not affect the corresponding chart series or trendline that is still displayed on the chart.
     * </p>
     *
     * @return A value indicating whether this entry is hidden in the chart legend.
     */
    public boolean isHidden() { return mIsHidden; }
    /**
     * Sets a value indicating whether this entry is hidden in the chart legend. The default value is <b>false</b>.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * When a chart legend entry is hidden, it does not affect the corresponding chart series or trendline that is still displayed on the chart.
     * </p>
     *
     * @param value A value indicating whether this entry is hidden in the chart legend.
     */
    public void isHidden(boolean value) { mIsHidden = value; }

    /**
     * Provides access to the font formatting of this legend entry.
     *
     * @return The corresponding {@link com.aspose.words.Font} value.
     */
    public Font getFont()
    {
        if (mFont == null)
        {
            IRunAttrSource runAttrSource = new ChartItemDmlRunPropertiesSource(this, mChartFormat.getDmlChartSpace());
            mFont = Font.makeFont(runAttrSource, mChartFormat.getDocument());
        }

        return mFont;
    }

    int getIndex() { return mIndex; }
    void setIndex(int value) { mIndex = value; }

    DmlChartTxPr getTxPr()
    {
        if (mTxPr == null)
            mTxPr = new DmlChartTxPr();

        return mTxPr;
    }

    /// <summary>
    /// Returns a flag indicating whether any properties of this legend entry have values ​​that differ from
    /// the corresponding properties of the parent collection.
    /// </summary>
    boolean hasNonDefaultFormatting()
    {
        return
            isHidden() ||
            ((mTxPr != null) && !mTxPr.isEmpty()) ||
            ((mExtensions != null) && (mExtensions.getCount() > 0));
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public StringToObjDictionary<DmlExtension> /*IDmlExtensionListSource.*/getExtensions() { return mExtensions; }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IDmlExtensionListSource.*/setExtensions(StringToObjDictionary<DmlExtension> value) { mExtensions = value; }

    //>>>>>>>> #region  IChartItemTextProperties members

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public String /*IChartItemTextProperties.*/generateItemText()
    {
        return null; // Not used for a legend entry.
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IChartItemTextProperties.*/fetchSpecialDefaultRunPropertyValue(int key)
    {
        return null; // No special default values.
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
    public void /*IChartItemTextProperties.*/setItemTxPr(DmlChartTxPr value) { mTxPr = value; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public DmlChartSpPr /*IChartItemTextProperties.*/getItemSpPr() { return null; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public DmlChartTxPr /*IChartItemTextProperties.*/getCollectionTxPr() { return mChartFormat.getLegend().getTxPr(); }

    //<<<<<<<< #endregion 

    private boolean mIsHidden;
    private int mIndex;
    private DmlChartTxPr mTxPr;
    private Font mFont;
    private StringToObjDictionary<DmlExtension> mExtensions;
    private DmlChartFormat mChartFormat;

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

