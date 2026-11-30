// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 04/22/2020 by Artem Ptitsin.

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;


/**
 * Contains options that can be specified when adding a watermark with image.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-watermark/">
 * Working with Watermark
 * </a>
 *  documentation article.
 * </p>
 */
public class ImageWatermarkOptions
{
    /**
     * Gets the scale factor expressed as a fraction of the image. The default value is 0 - auto.
     *
     * @throws java.lang.IllegalArgumentException Throws when argument was out of the range of valid values.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Valid values range from 0 to 65.5 inclusive.
     * </p>
     * <p>
     * Auto scale means that the watermark will be scaled to its max width and max height relative to the page margins.
     * </p>
     * </p>
     * @return The scale factor expressed as a fraction of the image.
     */
    public double getScale() { return mScale; }
    /**
     * Sets the scale factor expressed as a fraction of the image. The default value is 0 - auto.
     *
     * @throws java.lang.IllegalArgumentException Throws when argument was out of the range of valid values.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Valid values range from 0 to 65.5 inclusive.
     * </p>
     * <p>
     * Auto scale means that the watermark will be scaled to its max width and max height relative to the page margins.
     * </p>
     * </p>
     * @param value The scale factor expressed as a fraction of the image.
     */
    public void setScale(double value) { setScaleInternal(value); }

    /**
     * Gets a boolean value which is responsible for washout effect of the watermark. The default value is {@code true}.
     *
     * @return A boolean value which is responsible for washout effect of the watermark.
     */
    public boolean isWashout() { return mIsWashout; }
    /**
     * Sets a boolean value which is responsible for washout effect of the watermark. The default value is {@code true}.
     *
     * @param value A boolean value which is responsible for washout effect of the watermark.
     */
    public void isWashout(boolean value) { mIsWashout = value; }

    boolean isScaleAuto() { return mScale == AUTO_SCALE; }

    private void setScaleInternal(double value)
    {
        mScale = ArgumentUtil.validateRange(value, 0.0, 0.0, MAX_VALUE, MAX_VALUE, true, "Scale");
    }

    private static final double AUTO_SCALE = 0.0;
    private double mScale = AUTO_SCALE;
    private boolean mIsWashout = true;
    private static final double MAX_VALUE = 65.5;
}

