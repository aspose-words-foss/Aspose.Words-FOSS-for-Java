// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 03/13/2015 by Andrey Noskov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Provides access to the chart shape properties.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-charts/">
 * Working with Charts
 * </a>
 *  documentation article.
 * </p>
 */
public class Chart implements IChartFormatSource
{
    Chart(DmlChartSpace dmlChartSpace)
    {
        mChartSpace = dmlChartSpace;
    }

    /**
     * Provides access to series collection.
     *
     * @return The corresponding {@link com.aspose.words.ChartSeriesCollection} value.
     */
    public ChartSeriesCollection getSeries()
    {
        if (mSeriesCollection == null)
            mSeriesCollection = new ChartSeriesCollection(getPlotArea());

        return mSeriesCollection;
    }

    /**
     * Provides access to a series group collection of this chart.
     *
     * @return The corresponding {@link com.aspose.words.ChartSeriesGroupCollection} value.
     */
    public ChartSeriesGroupCollection getSeriesGroups()
    {
        if (mSeriesGroups == null)
            mSeriesGroups = new ChartSeriesGroupCollection(mChartSpace);

        return mSeriesGroups;
    }

    /**
     * Provides access to the chart title properties.
     *
     * @return The corresponding {@link com.aspose.words.ChartTitle} value.
     */
    public ChartTitle getTitle()
    {
        if (mTitle == null)
            mTitle = new ChartTitle(getChartFormat());

        return mTitle;
    }

    /**
     * Provides access to the chart legend properties.
     *
     * @return The corresponding {@link com.aspose.words.ChartLegend} value.
     */
    public ChartLegend getLegend()
    {
        if (getChartFormat().getLegend() == null)
            getChartFormat().setLegend(new ChartLegend(getChartFormat()));

        return getChartFormat().getLegend();
    }

    /**
     * Provides access to properties of a data table of this chart. The data table can be shown using the {@link com.aspose.words.ChartDataTable#getShow()} / {@link com.aspose.words.ChartDataTable#setShow(boolean)} property.
     *
     * @return The corresponding {@link com.aspose.words.ChartDataTable} value.
     */
    public ChartDataTable getDataTable()
    {
        if (getPlotArea().getDataTable() == null)
            getPlotArea().setDataTable(ChartDataTable.createDataTableWithDefaultFormat(getPlotArea()));

        return getPlotArea().getDataTable();
    }

    /**
     * Provides access to properties of the primary X axis of the chart.
     *
     * @return The corresponding {@link com.aspose.words.ChartAxis} value.
     */
    public ChartAxis getAxisX() { return getPlotArea().getPrimaryXAxis(); }

    /**
     * Provides access to properties of the primary Y axis of the chart.
     *
     * @return The corresponding {@link com.aspose.words.ChartAxis} value.
     */
    public ChartAxis getAxisY() { return getPlotArea().getPrimaryYAxis(); }

    /**
     * Provides access to properties of the Z axis of the chart.
     *
     * @return The corresponding {@link com.aspose.words.ChartAxis} value.
     */
    public ChartAxis getAxisZ() { return getPlotArea().getZAxis(); }

    /**
     * Gets a collection of all axes of this chart.
     *
     * @return A collection of all axes of this chart.
     */
    public ChartAxisCollection getAxes()
    {
        if (mAxes == null)
            mAxes = new ChartAxisCollection(mChartSpace);

        return mAxes;
    }

    /**
     * Gets the path and name of an xls/xlsx file this chart is linked to.
     *
     * @return The path and name of an xls/xlsx file this chart is linked to.
     */
    public String getSourceFullName() { return mChartSpace.getLinkedData(); }
    /**
     * Gets the path and name of an xls/xlsx file this chart is linked to.
     *
     * @param value The path and name of an xls/xlsx file this chart is linked to.
     */
    public void setSourceFullName(String value) { mChartSpace.setLinkedData(value); }

    /**
     * Provides access to fill and line formatting of the chart.
     *
     * @return The corresponding {@link com.aspose.words.ChartFormat} value.
     */
    public ChartFormat getFormat()
    {
        if (mFormat == null)
            mFormat = new ChartFormat(this);

        return mFormat;
    }

    /**
     * Gets the style of the chart.
     *
     * @return The style of the chart. The returned value is one of {@link com.aspose.words.ChartStyle} constants.
     */
    public /*ChartStyle*/int getStyle()
    {
        return (getChartSpace().getDmlChartStyle() != null)
            ? ChartStyleResolver.getChartStyle(getChartSpace().getDmlChartStyle().getIntId())
            : ChartStyle.NORMAL;
    }
    /**
     * Sets the style of the chart.
     *
     * @param value The style of the chart. The value must be one of {@link com.aspose.words.ChartStyle} constants.
     */
    public void setStyle(/*ChartStyle*/int value) throws Exception { getChartSpace().setChartStyle(value); }

    /// <summary>
    /// Returns the document to which this chart belongs.
    /// </summary>
    DocumentBase getDocument() { return mChartSpace.getDml().getDocument(); }

    /// <summary>
    /// Returns a chart space instance that contains all information about the chart.
    /// </summary>
    DmlChartSpace getChartSpace() { return mChartSpace; }

    /// <summary>
    /// Returns a chart format instance that contains chart properties.
    /// </summary>
    private DmlChartFormat getChartFormat() { return mChartSpace.getChartFormat(); }

    /// <summary>
    /// Returns a plot area of this chart.
    /// </summary>
    private DmlChartPlotArea getPlotArea() { return getChartFormat().getPlotArea(); }

    //>>>>>>>> #region  IChartFormatSource implementation

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IChartFormatSource.*/materializeSpPr()
    {
        // Do nothing for a chart.
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public boolean /*IChartFormatSource.*/isFillSupported() { return true; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public DmlFill /*IChartFormatSource.*/getFill() { return getChartSpace().getSpPr().getFill(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IChartFormatSource.*/setFill(DmlFill value) { getChartSpace().getSpPr().setFill(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public DmlOutline /*IChartFormatSource.*/getOutline() { return getChartSpace().getSpPr().getOutline(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IChartFormatSource.*/setOutline(DmlOutline value) { getChartSpace().getSpPr().setOutline(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*ChartShapeType*/int /*IChartFormatSource.*/getShapeType()
    {
        // Not supported by a chart.
        return ChartShapeType.DEFAULT;
    }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IChartFormatSource.*/setShapeType(/*ChartShapeType*/int value)
    {
        // Not supported by a chart.
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public IThemeProvider /*IChartFormatSource.*/getThemeProvider() { return getDocument().getThemeInternal(); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public boolean /*IChartFormatSource.*/isFormatDefined() { return !getChartSpace().getSpPr().isEmpty(); }

    //<<<<<<<< #endregion 

    private ChartSeriesCollection mSeriesCollection;
    private /*final*/ DmlChartSpace mChartSpace;
    private ChartAxisCollection mAxes;
    private ChartTitle mTitle;
    private ChartFormat mFormat;
    private ChartSeriesGroupCollection mSeriesGroups;
}

