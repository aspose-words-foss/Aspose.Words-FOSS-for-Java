// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 26/06/2012 by Alexey Noskov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.NoSuchElementException;
import java.util.Iterator;
import com.aspose.ms.System.Collections.SortedList;
import com.aspose.DictionaryExtension;
import java.util.ArrayList;
import com.aspose.ms.System.Collections.msArrayList;
import com.aspose.ms.System.msMath;
import com.aspose.ArgumentUtil;
import com.aspose.IntList;


/**
 * Represents a collection of {@link com.aspose.words.ChartDataLabel}.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-charts/">
 * Working with Charts
 * </a>
 *  documentation article.
 * </p>
 */
public class ChartDataLabelCollection implements Iterable<ChartDataLabel>, INumberFormatProvider, IChartFormatSource
{
    // Represents 5.7.2.49 dLbls (Data Labels) element
    // that specifies the settings for the data labels for an entire series or the entire chart.

    ChartDataLabelCollection(DmlChart chart, ChartSeries series)
    {
        mChart = chart;
        mSeries = series;
        mLabelPr = new DmlChartDataLabelPr(chart);
    }

    ChartDataLabelCollection deepClone()
    {
        ChartDataLabelCollection lhs = new ChartDataLabelCollection(mChart, mSeries);

        if (getLabelPr() != null)
            lhs.setLabelPr(getLabelPr().deepClone());

        for (ChartDataLabel label : getMaterializedDataLabels())
        {
            if (label.hasNonDefaultFormatting())
            {
                ChartDataLabel cloned = label.deepClone();
                lhs.addLabel(cloned);
            }
        }

        return lhs;
    }

    /// <summary>
    /// Sets the parent chart of this collection.
    /// </summary>
    void setChart(DmlChart chart, ChartSeries series)
    {
        mChart = chart;
        mSeries = series;

        for (ChartDataLabel label : getMaterializedDataLabels())
            label.setSeries(series);
    }

    /**
     * Returns {@link com.aspose.words.ChartDataLabel} for the specified index.
     *
     * @return {@link com.aspose.words.ChartDataLabel} for the specified index.
     */
    public ChartDataLabel get(int index) { return materializeItem(index); }

    /**
     * Returns an enumerator object.
     */
    public Iterator<ChartDataLabel> iterator()
    {
        return new Enumerator(this);
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /**
     * Clears format of all {@link com.aspose.words.ChartDataLabel} in this collection.
     */
    public void clearFormat()
    {
        // Let's keep currently stored label objects.
        for (ChartDataLabel label : getMaterializedDataLabels())
            label.clearFormat();
    }

    void addLabel(ChartDataLabel label)
    {
        mDataLabels.add(label.getIndex(), label);
    }

    /// <summary>
    /// Inserts a data label with default formatting at the specified index. The indexes of the labels following
    /// the inserted one are incremented by 1.
    /// </summary>
    void insert(int index)
    {
        if (mDataLabels.getCount() == 0)
            return;

        SortedList<Integer, ChartDataLabel> dataLabels = new SortedList<Integer, ChartDataLabel>(mDataLabels.getCount());

        for (ChartDataLabel label : mDataLabels.getValues())
        {
            if (label.getIndex() >= index)
                label.setIndex(label.getIndex() + 1);

            dataLabels.add(label.getIndex(), label);
        }

        mDataLabels = dataLabels;
    }

    /// <summary>
    /// Removes the data label at the specified index. The indexes of the labels following the removed one are
    /// decremented by 1.
    /// </summary>
    void remove(int index)
    {
        if (mDataLabels.getCount() == 0)
            return;

        SortedList<Integer, ChartDataLabel> dataLabels = new SortedList<Integer, ChartDataLabel>(mDataLabels.getCount());

        for (ChartDataLabel label : mDataLabels.getValues())
        {
            if (label.getIndex() == index)
                continue;

            if (label.getIndex() > index)
                label.setIndex(label.getIndex() - 1);

            dataLabels.add(label.getIndex(), label);
        }

        mDataLabels = dataLabels;
    }

    /// <summary>
    /// Returns <c>true</c> if the label at the specified index has non-default formatting.
    /// </summary>
    boolean hasNonDefaultItemFormatting(int index)
    {
        ChartDataLabel label = DictionaryExtension.getValueOrNull(mDataLabels, index);
        return (label != null) && label.hasNonDefaultFormatting();
    }

    /// <summary>
    /// Gets data labels with necessary formatting to write in form required by MS Word.
    /// </summary>
    /// <remarks>
    /// When displaying a data label with non-default formatting, MS Word does not take inherited values of ShowXXX
    /// and DLblPos properties from a data label collection. So, these properties should be always written to data
    /// label markup.
    /// And when the property <see cref="ShowDataLabelsRange"/> is set, MS Word writes all data labels with ShowXXX
    /// and Tx properties included into output XML file even if the labels have default formatting only.
    /// </remarks>
    ArrayList<ChartDataLabel> getLabelsToWrite()
    {
        ArrayList<ChartDataLabel> labels = new ArrayList<ChartDataLabel>();

        boolean needAllLabelsExplicitly = getShowDataLabelsRange();

        // Default values of ShowXXX properties depend on document version, so, they may be different from AW default
        // values: need to write the properties. And MS Word does the same.
        getLabelPr().expandParentProperties(G_PROPERTIES_WITH_VERSION_DEPENDENT_DEFAULTS);

        if (needAllLabelsExplicitly)
        {
            // Mimic MS Word in generating output XML.

            for (ChartDataLabel label : this)
            {
                ChartDataLabel clonedLabel = label.deepClone();

                if (clonedLabel.getShowDataLabelsRange())
                {
                    // Make the ShowDataLabelsRange property to be explicitly defined.
                    clonedLabel.setShowDataLabelsRange(true);

                    if (mSeries.hasDataLabelsRangeData())
                        generateTx(clonedLabel);
                }

                expandNonInheritedParentProperties(clonedLabel.getLabelPr());

                if (!label.hasNonDefaultFormatting())
                    clonedLabel.getLabelPr().setExtensionProperty(DmlChartDataLabelAttrs.X_FOR_SAVE, true);

                msArrayList.add(labels, clonedLabel);
            }
        }
        else
        {
            for (ChartDataLabel label : getMaterializedDataLabels())
            {
                if (!label.hasNonDefaultFormatting())
                    continue;

                // Mimic MS Word in generating output XML.

                ChartDataLabel clonedLabel = label.deepClone();

                if (mSeries.hasDataLabelsRangeData())
                    generateTx(clonedLabel);

                expandNonInheritedParentProperties(clonedLabel.getLabelPr());

                msArrayList.add(labels, clonedLabel);
            }
        }

        return labels;
    }

    /// <summary>
    /// Expand data label properties that do not inherit their value from the parent collection.
    /// </summary>
    /// <param name="labelPr">Properties of the individual data label.</param>
    private void expandNonInheritedParentProperties(DmlChartDataLabelPr labelPr)
    {
        // These properties are always not inherited.
        labelPr.expandParentProperties(G_NON_INHERITED_PROPERTIES);

        DmlChartNumFormat numFmt = (DmlChartNumFormat)labelPr.getDirectProperty(DmlChartDataLabelAttrs.NUM_FMT);
        Object txPr = labelPr.getDirectProperty(DmlChartDataLabelAttrs.TX_PR);
        Object spPr = labelPr.getDirectProperty(DmlChartDataLabelAttrs.SP_PR);
        DmlChartShapeProperties shapePr =
            (DmlChartShapeProperties)labelPr.getExtensionProperty(DmlChartDataLabelAttrs.SHAPE_PR);

        // If any of these properties are defined: txPr, spPr, numFmt, they are not taken from the parent collection,
        // need to expand missing ones.
        // If ShapePr is defined but all the properties mentioned above are null, MS Word ignores it: need to
        // expand the properties.
        if ((numFmt != null) || (txPr != null) || (spPr != null) || (shapePr != null))
        {
            labelPr.expandParentProperties(new /*DmlChartDataLabelAttrs*/int[] { DmlChartDataLabelAttrs.NUM_FMT,
                DmlChartDataLabelAttrs.TX_PR, DmlChartDataLabelAttrs.SP_PR });
            labelPr.expandParentExtensionProperties(new /*DmlChartDataLabelAttrs*/int[] { DmlChartDataLabelAttrs.SHAPE_PR });

            if (numFmt != null)
            {
                boolean hasSpPrOrTxPr = (txPr != null) || (spPr != null);

                // If a data label has either spPr or txPr element, and value is not defined, global default
                // (source-linked) is used: no need to write this value.
                // If a label has neither spPr nor txPr, it inherits number format from the parent collection:
                // can skip writing at this case too.
                if ((hasSpPrOrTxPr && numFmt.getSourceLinked()) ||
                    (!hasSpPrOrTxPr && numFmt.equals(getNumFmt())))
                {
                    labelPr.removeProperty(DmlChartDataLabelAttrs.NUM_FMT);
                }
            }
        }
    }

    /// <summary>
    /// Generates default value for the <see cref="DmlChartDataLabelAttrs.Tx"/> property, if it is not defined yet,
    /// to display information specified by the ShowXXX properties. MS Word needs this property written when the
    /// <see cref="ShowDataLabelsRange"/> property is set to On.
    /// </summary>
    private void generateTx(ChartDataLabel label)
    {
        /*DmlChartValueType*/int pointType = mSeries.getX().getValueType();
        boolean isCategory = (pointType == DmlChartValueType.STRING) || (pointType == DmlChartValueType.MULTI_LVL_STRING);
        label.getLabelPr().generateTx(isCategory);
    }

    /// <summary>
    /// Calculates real values of <see cref="NumberFormat"/> and ShowXXX properties of child labels. Collapses
    /// values of the properties if they have the same values as this parent collection. Removes labels that have
    /// default formatting.
    /// </summary>
    /// <remarks>
    /// The method is executed after loading the chart from the document file.
    /// Real values of the <see cref="NumberFormat"/> and ShowXXX properties of labels depend on the other properties
    /// and document version. This method calculates them.
    /// And we need to normalize label objects after loading, otherwise setting properties of the entire collection
    /// will not have effect for such non-normalized labels.
    /// </remarks>
    void normalizeAfterLoad()
    {
        // When ShowDataLabelRange property is set, all attributes from gNonInheritedProperties are explicitly
        // written, we need collapse them.
        // Also XForSave attribute indicates that a label has default formatting and its properties were explicitly
        // filled for writing purposes only: need to clear format at this case.

        for (ChartDataLabel label : getMaterializedDataLabels())
        {
            // When xForSave flag is set, it means that a label has default formatting, and it was saved to document
            // markup by MS Word for internal purposes only.
            if (label.getXForSave())
            {
                label.clearFormat();
                continue;
            }

            fixPropertyInheritance(label.getLabelPr());

            collapsePropertiesExpandedForSaving(label);
        }
    }

    /// <summary>
    /// Returns <b>true</b> if the specified data label is contained in this collection.
    /// </summary>
    boolean contains(ChartDataLabel label)
    {
        return mDataLabels.containsValue(label);
    }

    /// <summary>
    /// If any of the following attributes are defined in a data label: <see cref="DmlChartDataLabelAttrs.TxPr"/>,
    /// <see cref="DmlChartDataLabelAttrs.SpPr"/>, <see cref="DmlChartDataLabelAttrs.NumFmt"/>, and some of them is
    /// missing, it is not taken from the parent data label collection, but the default value is used. This method
    /// sets the missing properties to the default values.
    /// </summary>
    private void fixPropertyInheritance(DmlChartDataLabelPr labelPr)
    {
        Object labelTxPr = labelPr.getDirectProperty(DmlChartDataLabelAttrs.TX_PR);
        Object labelSpPr = labelPr.getDirectProperty(DmlChartDataLabelAttrs.SP_PR);
        Object labelNumFmt = labelPr.getDirectProperty(DmlChartDataLabelAttrs.NUM_FMT);

        // Return if none of the properties are defined.
        if ((labelTxPr == null) && (labelSpPr == null) && (labelNumFmt == null))
        {
            // MS Word ignores ShapePr if no of these elements are defined.
            labelPr.removeExtensionProperty(DmlChartDataLabelAttrs.SHAPE_PR);
            return;
        }

        // Set the default values to the missing properties.

        if ((labelTxPr == null) && (getLabelPr().getDirectProperty(DmlChartDataLabelAttrs.TX_PR) != null))
            labelPr.setProperty(DmlChartDataLabelAttrs.TX_PR, new DmlChartTxPr());

        if ((labelSpPr == null) && (getLabelPr().getDirectProperty(DmlChartDataLabelAttrs.SP_PR) != null))
            labelPr.setProperty(DmlChartDataLabelAttrs.SP_PR, new DmlChartSpPr());

        if ((labelNumFmt == null) && (getLabelPr().getDirectProperty(DmlChartDataLabelAttrs.NUM_FMT) != null))
        {
            DmlChartNumFormat numberFormat = new DmlChartNumFormat();
            numberFormat.setSourceLinked(true);
            labelPr.setProperty(DmlChartDataLabelAttrs.NUM_FMT, numberFormat);
        }

        // The similar is with ShapePr, but in difference, it does not affect the other properties.
        if ((((IChartFormatSource)this).getShapeType() != ChartShapeType.DEFAULT) &&
            (labelPr.getExtensionProperty(DmlChartDataLabelAttrs.SHAPE_PR) == null))
        {
            labelPr.setExtensionProperty(DmlChartDataLabelAttrs.SHAPE_PR, new DmlChartShapeProperties());
        }
    }

    /// <summary>
    /// Collapses label properties that MS Word and AW expand for saving.
    /// </summary>
    private void collapsePropertiesExpandedForSaving(ChartDataLabel label)
    {
        if (!label.hasNonDefaultFormatting())
            return;

        // When the ShowDataLabelsRange property is set in a label or in a collection, MS Word writes
        // label(s) with ShowXXX and Tx properties included in output XML file even if the properties
        // have default values only.
        boolean needCollapse = getShowDataLabelsRange() || label.getShowDataLabelsRange();
        if (!needCollapse)
            return;

        label.getLabelPr().collapseParentProperties(G_NON_INHERITED_PROPERTIES);
        if (label.getShowDataLabelsRange() == getShowDataLabelsRange())
            label.getLabelPr().removeExtensionProperty(DmlChartDataLabelAttrs.SHOW_DATA_LABELS_RANGE);
    }

    /// <summary>
    /// If the collection does not contain a data label at the specified index yet, this method creates it and puts
    /// into the collection.
    /// </summary>
    private ChartDataLabel materializeItem(int index)
    {
        // The index is not compared with Count now since we cannot calculate Count exactly for some chart types
        // of MS Word 2016.
        if ((index < 0) ||
            ((mSeries != null) && !mSeries.hasDataLabels()))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "index");

        ChartDataLabel label = DictionaryExtension.getValueOrNull(mDataLabels, index);
        if (label == null)
        {
            label = new ChartDataLabel(mLabelPr, mSeries);
            label.setIndex(index);

            addLabel(label);
        }

        return label;
    }

    /// <summary>
    /// Counts labels that have non-default formatting starting with the specified label index.
    /// </summary>
    private int countLabelsFrom(int labelIndex)
    {
        int count = 0;

        for (int i = mDataLabels.getCount() - 1; i >= 0; i--)
        {
            if (mDataLabels.getKeys().get(i) < labelIndex)
                break;

            if (mDataLabels.getValues().get(i).hasNonDefaultFormatting())
                count++;
        }

        return count;
    }

    /// <summary>
    /// Sets the data label defaults property. If data labels are not visible yet, they are displayed.
    /// </summary>
    private void setProperty(/*DmlChartDataLabelAttrs*/int attr, Object value)
    {
        mLabelPr.setProperty(attr, value);

        if (mSeries != null)
            mSeries.setHasDataLabels(true);
    }

    //>>>>>>>> #region  IChartFormatSource implementation

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IChartFormatSource.*/materializeSpPr()
    {
        // Do nothing.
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
    public DmlFill /*IChartFormatSource.*/getFill() { return getSpPr().getFill(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IChartFormatSource.*/setFill(DmlFill value) { getSpPr().setFill(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public DmlOutline /*IChartFormatSource.*/getOutline() { return getSpPr().getOutline(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IChartFormatSource.*/setOutline(DmlOutline value) { getSpPr().setOutline(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*ChartShapeType*/int /*IChartFormatSource.*/getShapeType()
    {
        DmlChartShapeProperties shapePr =
            (DmlChartShapeProperties)mLabelPr.getProperty(DmlChartDataLabelAttrs.SHAPE_PR);

        return ((shapePr != null) && (shapePr.getGeometry() != null))
            ? ChartShapeTypeUtil.presetGeometryToChartShapeType(shapePr.getGeometry().getPresetName())
            : ChartShapeType.DEFAULT;
    }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IChartFormatSource.*/setShapeType(/*ChartShapeType*/int value)
    {
        if (((IChartFormatSource)this).getShapeType() == value)
            return;

        if (value == ChartShapeType.DEFAULT)
        {
            mLabelPr.removeExtensionProperty(DmlChartDataLabelAttrs.SHAPE_PR);
            return;
        }

        DmlChartShapeProperties shapePr =
            (DmlChartShapeProperties)mLabelPr.getExtensionProperty(DmlChartDataLabelAttrs.SHAPE_PR);
        if (shapePr == null)
        {
            shapePr = new DmlChartShapeProperties();
            mLabelPr.setExtensionProperty(DmlChartDataLabelAttrs.SHAPE_PR, shapePr);
        }

        if (shapePr.getGeometry() == null)
            shapePr.setGeometry(new DmlGeometry());

        shapePr.getGeometry().setPresetName(ChartShapeTypeUtil.chartShapeTypeToDmlPresetGeom(value));
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public IThemeProvider /*IChartFormatSource.*/getThemeProvider() { return mChart.getDocument().getThemeInternal(); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public boolean /*IChartFormatSource.*/isFormatDefined() { return mLabelPr.isPropertySpecified(DmlChartDataLabelAttrs.SP_PR) && !getSpPr().isEmpty(); }

    //<<<<<<<< #endregion 

    /**
     * Returns the number of {@link com.aspose.words.ChartDataLabel} in this collection.
     *
     * @return The number of {@link com.aspose.words.ChartDataLabel} in this collection.
     */
    public int getCount()
    {
        ChartSeriesHelper helper = new ChartSeriesHelper(mSeries);
        ChartSeriesHelper.ItemCountInfo countInfo = helper.getDataLabelCount();

        return
            countInfo.getCount() +
            // Count labels with indexes larger than the last label index possible to display if such labels
            // have non-default formatting.
            countLabelsFrom(countInfo.getLastUsedIndex() + 1);
    }

    /**
     * Allows to specify whether category name is to be displayed for the data labels of the entire series. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowCategoryName()} / {@link com.aspose.words.ChartDataLabel#setShowCategoryName(boolean)} property.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getShowCategoryName() { return (/*boolean*/Boolean)mLabelPr.getProperty(DmlChartDataLabelAttrs.SHOW_CAT_NAME); }
    /**
     * Allows to specify whether category name is to be displayed for the data labels of the entire series. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowCategoryName()} / {@link com.aspose.words.ChartDataLabel#setShowCategoryName(boolean)} property.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setShowCategoryName(boolean value) { setProperty(DmlChartDataLabelAttrs.SHOW_CAT_NAME, value); }

    /**
     * Allows to specify whether bubble size is to be displayed for the data labels of the entire series. Applies only to Bubble charts. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowBubbleSize()} / {@link com.aspose.words.ChartDataLabel#setShowBubbleSize(boolean)} property.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getShowBubbleSize() { return (/*boolean*/Boolean)mLabelPr.getProperty(DmlChartDataLabelAttrs.SHOW_BUBBLE_SIZE); }
    /**
     * Allows to specify whether bubble size is to be displayed for the data labels of the entire series. Applies only to Bubble charts. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowBubbleSize()} / {@link com.aspose.words.ChartDataLabel#setShowBubbleSize(boolean)} property.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setShowBubbleSize(boolean value)
    {
        if (getChart().isBubbleChart())
            setProperty(DmlChartDataLabelAttrs.SHOW_BUBBLE_SIZE, value);
        else
            mChart.warn(WarningType.MINOR_FORMATTING_LOSS,
                "ShowBubbleSize is not supported by this type of chart, value will not be set.");
    }

    /**
     * Allows to specify whether legend key is to be displayed for the data labels of the entire series. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowLegendKey()} / {@link com.aspose.words.ChartDataLabel#setShowLegendKey(boolean)} property.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getShowLegendKey() { return (/*boolean*/Boolean)mLabelPr.getProperty(DmlChartDataLabelAttrs.SHOW_LEGEND_KEY); }
    /**
     * Allows to specify whether legend key is to be displayed for the data labels of the entire series. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowLegendKey()} / {@link com.aspose.words.ChartDataLabel#setShowLegendKey(boolean)} property.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setShowLegendKey(boolean value) { setProperty(DmlChartDataLabelAttrs.SHOW_LEGEND_KEY, value); }

    /**
     * Allows to specify whether percentage value is to be displayed for the data labels of the entire series. Default value is {@code false}. Applies only to Pie charts.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowPercentage()} / {@link com.aspose.words.ChartDataLabel#setShowPercentage(boolean)} property.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getShowPercentage() { return (/*boolean*/Boolean)mLabelPr.getProperty(DmlChartDataLabelAttrs.SHOW_PERCENT); }
    /**
     * Allows to specify whether percentage value is to be displayed for the data labels of the entire series. Default value is {@code false}. Applies only to Pie charts.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowPercentage()} / {@link com.aspose.words.ChartDataLabel#setShowPercentage(boolean)} property.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setShowPercentage(boolean value) { setProperty(DmlChartDataLabelAttrs.SHOW_PERCENT, value); }

    /**
     * Gets a Boolean to indicate the series name display behavior for the data labels of the entire series. {@code true} to show the series name; {@code false} to hide. By default {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowSeriesName()} / {@link com.aspose.words.ChartDataLabel#setShowSeriesName(boolean)} property.
     * </p>
     *
     * @return A Boolean to indicate the series name display behavior for the data labels of the entire series.
     */
    public boolean getShowSeriesName() { return (/*boolean*/Boolean)mLabelPr.getProperty(DmlChartDataLabelAttrs.SHOW_SER_NAME); }
    /**
     * Sets a Boolean to indicate the series name display behavior for the data labels of the entire series. {@code true} to show the series name; {@code false} to hide. By default {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowSeriesName()} / {@link com.aspose.words.ChartDataLabel#setShowSeriesName(boolean)} property.
     * </p>
     *
     * @param value A Boolean to indicate the series name display behavior for the data labels of the entire series.
     */
    public void setShowSeriesName(boolean value) { setProperty(DmlChartDataLabelAttrs.SHOW_SER_NAME, value); }

    /**
     * Allows to specify whether values are to be displayed in the data labels of the entire series. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowValue()} / {@link com.aspose.words.ChartDataLabel#setShowValue(boolean)} property.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getShowValue() { return (/*boolean*/Boolean)mLabelPr.getProperty(DmlChartDataLabelAttrs.SHOW_VAL); }
    /**
     * Allows to specify whether values are to be displayed in the data labels of the entire series. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowValue()} / {@link com.aspose.words.ChartDataLabel#setShowValue(boolean)} property.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setShowValue(boolean value) { setProperty(DmlChartDataLabelAttrs.SHOW_VAL, value); }

    /**
     * Allows to specify whether data label leader lines need be shown for the data labels of the entire series. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Applies to Pie charts only. Leader lines create a visual connection between a data label and its corresponding data point.
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowLeaderLines()} / {@link com.aspose.words.ChartDataLabel#setShowLeaderLines(boolean)} property.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getShowLeaderLines() { return (/*boolean*/Boolean)mLabelPr.getProperty(DmlChartDataLabelAttrs.SHOW_LEADER_LINES); }
    /**
     * Allows to specify whether data label leader lines need be shown for the data labels of the entire series. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Applies to Pie charts only. Leader lines create a visual connection between a data label and its corresponding data point.
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowLeaderLines()} / {@link com.aspose.words.ChartDataLabel#setShowLeaderLines(boolean)} property.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setShowLeaderLines(boolean value) { setProperty(DmlChartDataLabelAttrs.SHOW_LEADER_LINES, value); }

    /**
     * Allows to specify whether values from data labels range to be displayed in the data labels of the entire series. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowDataLabelsRange()} / {@link com.aspose.words.ChartDataLabel#setShowDataLabelsRange(boolean)} property.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getShowDataLabelsRange() { return (/*boolean*/Boolean)mLabelPr.getProperty(DmlChartDataLabelAttrs.SHOW_DATA_LABELS_RANGE); }
    /**
     * Allows to specify whether values from data labels range to be displayed in the data labels of the entire series. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getShowDataLabelsRange()} / {@link com.aspose.words.ChartDataLabel#setShowDataLabelsRange(boolean)} property.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setShowDataLabelsRange(boolean value) { mLabelPr.setExtensionProperty(DmlChartDataLabelAttrs.SHOW_DATA_LABELS_RANGE, value); }

    /**
     * Gets string separator used for the data labels of the entire series. The default is a comma, except for pie charts showing only category name and percentage, when a line break shall be used instead.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getSeparator()} / {@link com.aspose.words.ChartDataLabel#setSeparator(java.lang.String)} property.
     * </p>
     *
     * @return String separator used for the data labels of the entire series.
     */
    public String getSeparator() { return mLabelPr.getSeparator(getChart().isPieChart()); }
    /**
     * Sets string separator used for the data labels of the entire series. The default is a comma, except for pie charts showing only category name and percentage, when a line break shall be used instead.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getSeparator()} / {@link com.aspose.words.ChartDataLabel#setSeparator(java.lang.String)} property.
     * </p>
     *
     * @param value String separator used for the data labels of the entire series.
     */
    public void setSeparator(String value) { setProperty(DmlChartDataLabelAttrs.SEPARATOR, value); }

    /**
     * Gets the text orientation of the data labels of the entire series.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.ShapeTextOrientation#HORIZONTAL}.
     * </p>
     *
     * @return The text orientation of the data labels of the entire series. The returned value is one of {@link com.aspose.words.ShapeTextOrientation} constants.
     */
    public /*ShapeTextOrientation*/int getOrientation() { return getTxPr().getBodyPr().getTextOrientation(); }
    /**
     * Sets the text orientation of the data labels of the entire series.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.ShapeTextOrientation#HORIZONTAL}.
     * </p>
     *
     * @param value The text orientation of the data labels of the entire series. The value must be one of {@link com.aspose.words.ShapeTextOrientation} constants.
     */
    public void setOrientation(/*ShapeTextOrientation*/int value)
    {
        getTxPr().ensureBodyPrExists();
        getTxPr().getBodyPr().setTextOrientation(value);
    }

    /**
     * Gets the rotation of the data labels of the entire series in degrees.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The range of acceptable values is from -180 to 180 inclusive. The default value is 0.
     * </p>
     * <p>
     * If the {@link com.aspose.words.ChartDataLabelCollection#getOrientation()} / {@link com.aspose.words.ChartDataLabelCollection#setOrientation(int)} value is {@link com.aspose.words.ShapeTextOrientation#HORIZONTAL}, label shapes, if they exist, are rotated along with the label text. Otherwise, only the label text is rotated.
     * </p>
     * </p>
     *
     * @return The rotation of the data labels of the entire series in degrees.
     */
    public int getRotation() { return (int)msMath.round(getTxPr().getBodyPr().getRotation().getValueInDegrees()); }
    /**
     * Sets the rotation of the data labels of the entire series in degrees.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The range of acceptable values is from -180 to 180 inclusive. The default value is 0.
     * </p>
     * <p>
     * If the {@link com.aspose.words.ChartDataLabelCollection#getOrientation()} / {@link com.aspose.words.ChartDataLabelCollection#setOrientation(int)} value is {@link com.aspose.words.ShapeTextOrientation#HORIZONTAL}, label shapes, if they exist, are rotated along with the label text. Otherwise, only the label text is rotated.
     * </p>
     * </p>
     *
     * @param value The rotation of the data labels of the entire series in degrees.
     */
    public void setRotation(int value)
    {
        ArgumentUtil.checkRangeInclusive(value, -180, 180, "value");
        getTxPr().ensureBodyPrExists();
        getTxPr().getBodyPr().setRotation(DmlAngle.fromDegrees(value));
    }

    /**
     * Gets an {@link com.aspose.words.ChartNumberFormat} instance allowing to set number format for the data labels of the entire series.
     *
     * @return An {@link com.aspose.words.ChartNumberFormat} instance allowing to set number format for the data labels of the entire series.
     */
    public ChartNumberFormat getNumberFormat()
    {
        if (mNumberFormat == null)
            mNumberFormat = new ChartNumberFormat(this, mChart);

        return mNumberFormat;
    }

    /**
     * Provides access to the font formatting of the data labels of the entire series.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Value defined for this property can be overridden for an individual data label with using the {@link com.aspose.words.ChartDataLabel#getFont()} property.
     * </p>
     *
     * @return The corresponding {@link com.aspose.words.Font} value.
     */
    public Font getFont()
    {
        if (mFont == null)
        {
            IRunAttrSource attrSource = new ChartCollectionDmlRunPropertiesSource(getTxPr(), getChart().getChartSpace());
            mFont = Font.makeFont(attrSource, getChart().getDocument());
        }

        return mFont;
    }

    /**
     * Provides access to fill and line formatting of the data labels.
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
     * Gets the position of the data labels.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The position can be set for data labels of the following chart series types:
     * </p>
     * <p>
     * - {@link com.aspose.words.ChartSeriesType#BAR}, {@link com.aspose.words.ChartSeriesType#COLUMN}, {@link com.aspose.words.ChartSeriesType#HISTOGRAM}, {@link com.aspose.words.ChartSeriesType#PARETO}, {@link com.aspose.words.ChartSeriesType#WATERFALL}; allowed values: {@link com.aspose.words.ChartDataLabelPosition#CENTER}, {@link com.aspose.words.ChartDataLabelPosition#INSIDE_BASE}, {@link com.aspose.words.ChartDataLabelPosition#INSIDE_END} and {@link com.aspose.words.ChartDataLabelPosition#OUTSIDE_END};
     * </p>
     * <p>
     * - {@link com.aspose.words.ChartSeriesType#BAR_STACKED}, {@link com.aspose.words.ChartSeriesType#BAR_PERCENT_STACKED}, {@link com.aspose.words.ChartSeriesType#COLUMN_STACKED}, {@link com.aspose.words.ChartSeriesType#COLUMN_PERCENT_STACKED}; allowed values: {@link com.aspose.words.ChartDataLabelPosition#CENTER}, {@link com.aspose.words.ChartDataLabelPosition#INSIDE_BASE} and {@link com.aspose.words.ChartDataLabelPosition#INSIDE_END};
     * </p>
     * <p>
     * - {@link com.aspose.words.ChartSeriesType#BUBBLE}, {@link com.aspose.words.ChartSeriesType#BUBBLE_3_D}, {@link com.aspose.words.ChartSeriesType#LINE}, {@link com.aspose.words.ChartSeriesType#LINE_STACKED}, {@link com.aspose.words.ChartSeriesType#LINE_PERCENT_STACKED}, {@link com.aspose.words.ChartSeriesType#SCATTER}, {@link com.aspose.words.ChartSeriesType#STOCK}; allowed values: {@link com.aspose.words.ChartDataLabelPosition#CENTER}, {@link com.aspose.words.ChartDataLabelPosition#LEFT}, {@link com.aspose.words.ChartDataLabelPosition#RIGHT}, {@link com.aspose.words.ChartDataLabelPosition#ABOVE} and {@link com.aspose.words.ChartDataLabelPosition#BELOW};
     * </p>
     * <p>
     * - {@link com.aspose.words.ChartSeriesType#PIE}, {@link com.aspose.words.ChartSeriesType#PIE_3_D}, {@link com.aspose.words.ChartSeriesType#PIE_OF_BAR}, {@link com.aspose.words.ChartSeriesType#PIE_OF_PIE}; allowed values: {@link com.aspose.words.ChartDataLabelPosition#CENTER}, {@link com.aspose.words.ChartDataLabelPosition#INSIDE_END}, {@link com.aspose.words.ChartDataLabelPosition#OUTSIDE_END} and {@link com.aspose.words.ChartDataLabelPosition#BEST_FIT};
     * </p>
     * <p>
     * - {@link com.aspose.words.ChartSeriesType#BOX_AND_WHISKER}; allowed values: {@link com.aspose.words.ChartDataLabelPosition#LEFT}, {@link com.aspose.words.ChartDataLabelPosition#RIGHT}, {@link com.aspose.words.ChartDataLabelPosition#ABOVE} and {@link com.aspose.words.ChartDataLabelPosition#BELOW}.
     * </p>
     * </p>
     *
     * @return The position of the data labels. The returned value is one of {@link com.aspose.words.ChartDataLabelPosition} constants.
     */
    public /*ChartDataLabelPosition*/int getPosition()
    {
        /*ChartDataLabelPosition*/int position =
            (/*ChartDataLabelPosition*/Integer)mLabelPr.getProperty(DmlChartDataLabelAttrs.D_LBL_POS);

        return (position != DmlChartDataLabelPr.DEFAULT_POSITION)
            ? position
            : DmlChartUtil.getDataLabelDefaultPosition(mSeries.getSeriesType());
    }
    /**
     * Sets the position of the data labels.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The position can be set for data labels of the following chart series types:
     * </p>
     * <p>
     * - {@link com.aspose.words.ChartSeriesType#BAR}, {@link com.aspose.words.ChartSeriesType#COLUMN}, {@link com.aspose.words.ChartSeriesType#HISTOGRAM}, {@link com.aspose.words.ChartSeriesType#PARETO}, {@link com.aspose.words.ChartSeriesType#WATERFALL}; allowed values: {@link com.aspose.words.ChartDataLabelPosition#CENTER}, {@link com.aspose.words.ChartDataLabelPosition#INSIDE_BASE}, {@link com.aspose.words.ChartDataLabelPosition#INSIDE_END} and {@link com.aspose.words.ChartDataLabelPosition#OUTSIDE_END};
     * </p>
     * <p>
     * - {@link com.aspose.words.ChartSeriesType#BAR_STACKED}, {@link com.aspose.words.ChartSeriesType#BAR_PERCENT_STACKED}, {@link com.aspose.words.ChartSeriesType#COLUMN_STACKED}, {@link com.aspose.words.ChartSeriesType#COLUMN_PERCENT_STACKED}; allowed values: {@link com.aspose.words.ChartDataLabelPosition#CENTER}, {@link com.aspose.words.ChartDataLabelPosition#INSIDE_BASE} and {@link com.aspose.words.ChartDataLabelPosition#INSIDE_END};
     * </p>
     * <p>
     * - {@link com.aspose.words.ChartSeriesType#BUBBLE}, {@link com.aspose.words.ChartSeriesType#BUBBLE_3_D}, {@link com.aspose.words.ChartSeriesType#LINE}, {@link com.aspose.words.ChartSeriesType#LINE_STACKED}, {@link com.aspose.words.ChartSeriesType#LINE_PERCENT_STACKED}, {@link com.aspose.words.ChartSeriesType#SCATTER}, {@link com.aspose.words.ChartSeriesType#STOCK}; allowed values: {@link com.aspose.words.ChartDataLabelPosition#CENTER}, {@link com.aspose.words.ChartDataLabelPosition#LEFT}, {@link com.aspose.words.ChartDataLabelPosition#RIGHT}, {@link com.aspose.words.ChartDataLabelPosition#ABOVE} and {@link com.aspose.words.ChartDataLabelPosition#BELOW};
     * </p>
     * <p>
     * - {@link com.aspose.words.ChartSeriesType#PIE}, {@link com.aspose.words.ChartSeriesType#PIE_3_D}, {@link com.aspose.words.ChartSeriesType#PIE_OF_BAR}, {@link com.aspose.words.ChartSeriesType#PIE_OF_PIE}; allowed values: {@link com.aspose.words.ChartDataLabelPosition#CENTER}, {@link com.aspose.words.ChartDataLabelPosition#INSIDE_END}, {@link com.aspose.words.ChartDataLabelPosition#OUTSIDE_END} and {@link com.aspose.words.ChartDataLabelPosition#BEST_FIT};
     * </p>
     * <p>
     * - {@link com.aspose.words.ChartSeriesType#BOX_AND_WHISKER}; allowed values: {@link com.aspose.words.ChartDataLabelPosition#LEFT}, {@link com.aspose.words.ChartDataLabelPosition#RIGHT}, {@link com.aspose.words.ChartDataLabelPosition#ABOVE} and {@link com.aspose.words.ChartDataLabelPosition#BELOW}.
     * </p>
     * </p>
     *
     * @param value The position of the data labels. The value must be one of {@link com.aspose.words.ChartDataLabelPosition} constants.
     */
    public void setPosition(/*ChartDataLabelPosition*/int value)
    {
        if (value == (/*ChartDataLabelPosition*/Integer)mLabelPr.getProperty(DmlChartDataLabelAttrs.D_LBL_POS))
            return;

        if (!DmlChartUtil.isDataLabelPositionSupported(mSeries.getSeriesType(), value))
        {
            throw new IllegalStateException(
                "This series type doesn't support setting the position of data labels.");
        }

        mLabelPr.setProperty(DmlChartDataLabelAttrs.D_LBL_POS, value);
    }

    DmlChartDataLabelPr getLabelPr() { return mLabelPr; }
    void setLabelPr(DmlChartDataLabelPr value) { mLabelPr = value; }

    /// <summary>
    /// Gets the parent chart of this data label collection.
    /// </summary>
    DmlChart getChart() { return mChart; }

    /// <summary>
    /// Specifies number formatting for the parent element.
    /// </summary>
    DmlChartNumFormat getNumFmt() { return (DmlChartNumFormat)mLabelPr.getProperty(DmlChartDataLabelAttrs.NUM_FMT); }
    void setNumFmt(DmlChartNumFormat value) { setProperty(DmlChartDataLabelAttrs.NUM_FMT, value); }

    /// <summary>
    /// Returns <c>true</c> if this collection contains at least one explicitly-defined label.
    /// </summary>
    boolean hasItems() { return mDataLabels.getCount() > 0; }

    /// <summary>
    /// Returns <c>true</c> if any properties of this collection have non-default values.
    /// </summary>
    boolean hasNonDefaultFormatting()
    {
        return mLabelPr.hasNonDefaultFormatting() || (mSeries != null && mSeries.hasDataLabels()) ||
            (mSeries == null && mChart != null && mChart.getChartPr().isPropertySpecified(DmlChartAttrs.D_LBLS));
    }

    //>>>>>>>> #region  INumberFormatProvider members

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public DmlChartNumFormat /*INumberFormatProvider.*/getNumFmt_INumberFormatProvider() { return getNumFmt(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*INumberFormatProvider.*/setNumFmt_INumberFormatProvider(DmlChartNumFormat value) { setNumFmt(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public boolean /*INumberFormatProvider.*/isInherited() { return false; }

    //<<<<<<<< #endregion 

    /// <summary>
    /// Gets an enumerable over all materialized data labels.
    /// </summary>
    Iterable<ChartDataLabel> getMaterializedDataLabels() { return mDataLabels.getValues(); }

    /// <summary>
    /// Specifies text formatting.
    /// </summary>
    DmlChartTxPr getTxPr()
    {
        DmlChartTxPr txPr = (DmlChartTxPr)mLabelPr.getProperty(DmlChartDataLabelAttrs.TX_PR);
        if (txPr == null)
        {
            txPr = new DmlChartTxPr();
            mLabelPr.setProperty(DmlChartDataLabelAttrs.TX_PR, txPr);
        }

        return txPr;
    }

    /// <summary>
    /// Specifies the formatting for the data labels.
    /// </summary>
    DmlChartSpPr getSpPr()
    {
        if (mSpPr == null)
        {
            mSpPr = (DmlChartSpPr)mLabelPr.getProperty(DmlChartDataLabelAttrs.SP_PR);
            if (mSpPr == null)
            {
                mSpPr = new DmlChartSpPr();
                mLabelPr.setProperty(DmlChartDataLabelAttrs.SP_PR, mSpPr);
            }
        }

        return mSpPr;
    }

    /// <summary>
    /// Gets the parent series of the data labels.
    /// </summary>
    ChartSeries getSeries() { return mSeries; }

    private DmlChartDataLabelPr mLabelPr;
    private SortedList<Integer, ChartDataLabel> mDataLabels = new SortedList<Integer, ChartDataLabel>();

    private DmlChart mChart;
    private ChartSeries mSeries;
    private ChartNumberFormat mNumberFormat;
    private Font mFont;
    private ChartFormat mFormat;
    private DmlChartSpPr mSpPr;

    /// <summary>
    /// For these properties, when displaying a data label with non-default formatting, MS Word does not take
    /// inherited value from a data label collection. So, these properties should be always written to data label
    /// markup.
    /// </summary>
    private static /*final*/ /*DmlChartDataLabelAttrs*/int[] G_NON_INHERITED_PROPERTIES =
        { DmlChartDataLabelAttrs.SHOW_SER_NAME, DmlChartDataLabelAttrs.SHOW_BUBBLE_SIZE, DmlChartDataLabelAttrs.SHOW_CAT_NAME,
            DmlChartDataLabelAttrs.SHOW_LEGEND_KEY, DmlChartDataLabelAttrs.SHOW_PERCENT, DmlChartDataLabelAttrs.SHOW_VAL,
            DmlChartDataLabelAttrs.D_LBL_POS };

    private static /*final*/ /*DmlChartDataLabelAttrs*/int[] G_PROPERTIES_WITH_VERSION_DEPENDENT_DEFAULTS =
    { DmlChartDataLabelAttrs.SHOW_SER_NAME, DmlChartDataLabelAttrs.SHOW_BUBBLE_SIZE, DmlChartDataLabelAttrs.SHOW_CAT_NAME,
        DmlChartDataLabelAttrs.SHOW_LEGEND_KEY, DmlChartDataLabelAttrs.SHOW_PERCENT, DmlChartDataLabelAttrs.SHOW_VAL };

    /// <summary>
    /// Enumerator over data labels that are included in a value returned by the <see cref="Count"/> property.
    /// </summary>
    /// <remarks>
    /// The following are included in the enumeration: 1) labels that are displayed by default by MS Word for the
    /// current series data and series options even if they have the same formatting as this collection has;
    /// hidden/deleted labels are included too; 2) labels that are not displayed with the current data, but which have
    /// non-default formatting.
    /// </remarks>
    private final static class Enumerator implements Iterator<ChartDataLabel>
    {
        Enumerator(ChartDataLabelCollection collection)
        {
            ChartSeriesHelper helper = new ChartSeriesHelper(collection.mSeries);
            mCollection = collection;
            mLabelIndexes = helper.getLabelIndexesDeterminedByData();
            mLastUsedIndex = (mLabelIndexes != null)
                ? mLabelIndexes.get(mLabelIndexes.getCount() - 1)
                : helper.getDataLabelCount().getCount() - 1;
        }

        public boolean hasNext()
        {
            if (mCollection.mSeries == null)
                return false;

            if (!mCollection.mSeries.hasDataLabels())
                return false;

            mCurrentIndex++;

            if (mLabelIndexes != null)
            {
                // All labels with indexes in mLabelIndexes and labels with non-default formatting, which exists in
                // the collection, are enumerated.
                while ((mCurrentIndex <= mLastUsedIndex) &&
                       (mLabelIndexes.binarySearch(mCurrentIndex) < 0) &&
                       !mCollection.hasNonDefaultItemFormatting(mCurrentIndex))
                {
                    mCurrentIndex++;
                }
            }

            if (mCurrentIndex <= mLastUsedIndex)
                return true;

            SortedList<Integer, ChartDataLabel> dataLabels = mCollection.mDataLabels;

            // Check for labels after the last visible label. If the collection contains such invisible labels with
            // non-default formatting, include them into enumeration too.
            int maxExistingIndex = (dataLabels.getCount() > 0) ? dataLabels.getKeys().get(dataLabels.getCount() - 1) : -1;
            while (mCurrentIndex <= maxExistingIndex)
            {
                if (mCollection.hasNonDefaultItemFormatting(mCurrentIndex))
                    return true;

                mCurrentIndex++;
            }

            return false;
        }

        public void reset()
        {
            mCurrentIndex = -1;
        }

        public void dispose()
        {
            // Nothing to dispose.
        }

        //JAVA-deleted Namesake Explicit Interface Implementation property:
        //Object IEnumerator.Current

        public ChartDataLabel next() { return mCollection.get(mCurrentIndex); }

        private /*final*/ ChartDataLabelCollection mCollection;
        private /*final*/ IntList mLabelIndexes;
        private /*final*/ int mLastUsedIndex;
        private int mCurrentIndex = -1;

    //JAVA-added for IEnumerator emulation
    public void remove() 
    {
        throw new UnsupportedOperationException();
    }
    }
}

