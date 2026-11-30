// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 20/06/2012 by Alexey Noskov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;
import com.aspose.StringToObjDictionary;


/**
 * Represents the scaling options of the axis.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-charts/">
 * Working with Charts
 * </a>
 *  documentation article.
 * </p>
 */
public class AxisScaling implements IDmlExtensionListSource, Cloneable
{
    /// <summary>
    /// Creates a clone of this object.
    /// </summary>
    AxisScaling deepClone()
    {
        AxisScaling lhs = (AxisScaling)memberwiseClone();
        lhs.mGapWidth = mGapWidth.deepClone();
        lhs.mExtensions = DmlExtensionListSource.cloneExtensions(mExtensions);
        return lhs;
    }

    /// <summary>
    /// Sets the <see cref="LogBase"/> property without checking input value.
    /// <see cref="Type"/> of the scale is changed to <see cref="AxisScaleType.Logarithmic"/>.
    /// </summary>
    void setLogBaseWithoutCheck(double value)
    {
        mLogBase = value;
        mType = AxisScaleType.LOGARITHMIC;
    }

    /**
     * Gets scaling type of the axis.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The {@link com.aspose.words.AxisScaleType#LINEAR} value is the only that is allowed in MS Office 2016 new charts.
     * </p>
     *
     * @return Scaling type of the axis. The returned value is one of {@link com.aspose.words.AxisScaleType} constants.
     */
    public /*AxisScaleType*/int getType() { return mType; }
    /**
     * Sets scaling type of the axis.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The {@link com.aspose.words.AxisScaleType#LINEAR} value is the only that is allowed in MS Office 2016 new charts.
     * </p>
     *
     * @param value Scaling type of the axis. The value must be one of {@link com.aspose.words.AxisScaleType} constants.
     */
    public void setType(/*AxisScaleType*/int value) { mType = value; }

    /**
     * Gets the logarithmic base for a logarithmic axis.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The property is not supported by MS Office 2016 new charts.
     * </p>
     * <p>
     * Valid range of a floating point value is greater than or equal to 2 and less than or equal to 1000. The property has effect only if {@link com.aspose.words.AxisScaling#getType()} / {@link com.aspose.words.AxisScaling#setType(int)} is set to {@link com.aspose.words.AxisScaleType#LOGARITHMIC}.
     * </p>
     * <p>
     * Setting this property sets the {@link com.aspose.words.AxisScaling#getType()} / {@link com.aspose.words.AxisScaling#setType(int)} property to {@link com.aspose.words.AxisScaleType#LOGARITHMIC}.
     * </p>
     * </p>
     *
     * @return The logarithmic base for a logarithmic axis.
     */
    public double getLogBase() { return mLogBase; }
    /**
     * Sets the logarithmic base for a logarithmic axis.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The property is not supported by MS Office 2016 new charts.
     * </p>
     * <p>
     * Valid range of a floating point value is greater than or equal to 2 and less than or equal to 1000. The property has effect only if {@link com.aspose.words.AxisScaling#getType()} / {@link com.aspose.words.AxisScaling#setType(int)} is set to {@link com.aspose.words.AxisScaleType#LOGARITHMIC}.
     * </p>
     * <p>
     * Setting this property sets the {@link com.aspose.words.AxisScaling#getType()} / {@link com.aspose.words.AxisScaling#setType(int)} property to {@link com.aspose.words.AxisScaleType#LOGARITHMIC}.
     * </p>
     * </p>
     *
     * @param value The logarithmic base for a logarithmic axis.
     */
    public void setLogBase(double value)
    {
        ArgumentUtil.checkRangeInclusive(value, 2.0, 1000.0, "value");
        mLogBase = value;
        mType = AxisScaleType.LOGARITHMIC;
    }

    /**
     * Gets minimum value of the axis.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is "auto".
     * </p>
     *
     * @return Minimum value of the axis.
     */
    public AxisBound getMinimum() { return mMinimum != null ? mMinimum : AxisBound.AUTO; }
    /**
     * Sets minimum value of the axis.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is "auto".
     * </p>
     *
     * @param value Minimum value of the axis.
     */
    public void setMinimum(AxisBound value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mMinimum = value;
    }

    /**
     * Gets the maximum value of the axis.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is "auto".
     * </p>
     *
     * @return The maximum value of the axis.
     */
    public AxisBound getMaximum() { return mMaximum != null ? mMaximum : AxisBound.AUTO; }
    /**
     * Sets the maximum value of the axis.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is "auto".
     * </p>
     *
     * @param value The maximum value of the axis.
     */
    public void setMaximum(AxisBound value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mMaximum = value;
    }

    /// <summary>
    /// Gets a flag indicating whether minimum value of the axis is defined explicitly.
    /// </summary>
    boolean getMinimumIsDefined() { return mMinimum != null; }

    /// <summary>
    /// Gets a flag indicating whether maximum value of the axis is defined explicitly.
    /// </summary>
    boolean getMaximumIsDefined() { return mMaximum != null; }

    /// <summary>
    /// Gets or sets the space between data points as a ratio of gap width over category width.
    /// Valid range of a value is greater than or equal to zero.
    /// </summary>
    /// <dev>
    /// Related to category axis only.
    /// Supported by charts of the schema http://schemas.microsoft.com/office/drawing/2014/chartex.
    /// </dev>
    DoubleOrAutomatic getGapWidth() { return mGapWidth; }
    void setGapWidth(DoubleOrAutomatic value) { mGapWidth = value; }

    /*AxisOrientation*/int getOrientation() { return mOrientation; }
    void setOrientation(/*AxisOrientation*/int value) { mOrientation = value; }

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

    private /*AxisScaleType*/int mType = AxisScaleType.LINEAR;
    private double mLogBase = 10.0;
    private AxisBound mMinimum;
    private AxisBound mMaximum;
    private DoubleOrAutomatic mGapWidth = DoubleOrAutomatic.asNull(0.0);
    private /*AxisOrientation*/int mOrientation = AxisOrientation.MIN_MAX;
    private StringToObjDictionary<DmlExtension> mExtensions;

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

