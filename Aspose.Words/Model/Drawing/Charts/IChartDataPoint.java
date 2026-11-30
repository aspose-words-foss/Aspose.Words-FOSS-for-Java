// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 26/05/2015 by Andrey Noskov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Contains properties of a single data point on the chart.
 */
public interface IChartDataPoint
{
    /**
     * Specifies the amount the data point shall be moved from the center of the pie. Can be negative, negative means that property is not set and no explosion should be applied. Applies only to Pie charts.
     *
     * @return The corresponding {@code int} value.
     */
    public int getExplosion();
    /**
     * Specifies the amount the data point shall be moved from the center of the pie. Can be negative, negative means that property is not set and no explosion should be applied. Applies only to Pie charts.
     *
     * @param value The corresponding {@code int} value.
     */
    public void setExplosion(int value);

    /**
     * Specifies whether the parent element shall inverts its colors if the value is negative.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getInvertIfNegative();
    /**
     * Specifies whether the parent element shall inverts its colors if the value is negative.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setInvertIfNegative(boolean value);

    /**
     * Specifies a data marker. Marker is automatically created when requested.
     *
     * @return The corresponding {@link com.aspose.words.ChartMarker} value.
     */
    public ChartMarker getMarker();

    /**
     * Specifies whether the bubbles in Bubble chart should have a 3-D effect applied to them.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getBubble3D();
    /**
     * Specifies whether the bubbles in Bubble chart should have a 3-D effect applied to them.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setBubble3D(boolean value);
}

