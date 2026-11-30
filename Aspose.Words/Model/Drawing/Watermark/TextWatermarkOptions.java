// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 04/22/2020 by Artem Ptitsin.

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.awt.Color;
import com.aspose.ArgumentUtil;
import com.aspose.ms.System.Drawing.msColor;


/**
 * Contains options that can be specified when adding a watermark with text.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-watermark/">
 * Working with Watermark
 * </a>
 *  documentation article.
 * </p>
 */
public class TextWatermarkOptions
{
    /**
     * Gets font family name. The default value is "Calibri".
     *
     * @return Font family name.
     */
    public String getFontFamily() { return mFontFamily; }
    /**
     * Sets font family name. The default value is "Calibri".
     *
     * @param value Font family name.
     */
    public void setFontFamily(String value) { mFontFamily = value; }

    /**
     * Gets font color. The default value is {@link java.awt.Color#getSilver()}.
     *
     * @return Font color.
     */
    public Color getColor() { return mColor; }
    /**
     * Sets font color. The default value is {@link java.awt.Color#getSilver()}.
     *
     * @param value Font color.
     */
    public void setColor(Color value) { mColor = value; }

    /**
     * Gets a font size. The default value is 0 - auto.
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
     *  Auto font size means that the watermark will be scaled to its max width and max height relative to the page margins.
     * </p>
     * </p>
     * @return A font size.
     */
    public float getFontSize() { return mFontSize; }
    /**
     * Sets a font size. The default value is 0 - auto.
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
     *  Auto font size means that the watermark will be scaled to its max width and max height relative to the page margins.
     * </p>
     * </p>
     * @param value A font size.
     */
    public void setFontSize(float value) { setFontSizeInternal(value); }

    /**
     * Gets a boolean value which is responsible for opacity of the watermark. The default value is {@code true}.
     *
     * @return A boolean value which is responsible for opacity of the watermark.
     */
    public boolean isSemitrasparent() { return mIsSemitransparent; }
    /**
     * Sets a boolean value which is responsible for opacity of the watermark. The default value is {@code true}.
     *
     * @param value A boolean value which is responsible for opacity of the watermark.
     */
    public void isSemitrasparent(boolean value) { mIsSemitransparent = value; }

    /**
     * Gets layout of the watermark. The default value is {@link com.aspose.words.WatermarkLayout#DIAGONAL}.
     *
     * @return Layout of the watermark. The returned value is one of {@link com.aspose.words.WatermarkLayout} constants.
     */
    public /*WatermarkLayout*/int getLayout() { return mLayout; }
    /**
     * Sets layout of the watermark. The default value is {@link com.aspose.words.WatermarkLayout#DIAGONAL}.
     *
     * @param value Layout of the watermark. The value must be one of {@link com.aspose.words.WatermarkLayout} constants.
     */
    public void setLayout(/*WatermarkLayout*/int value) { mLayout = value; }

    boolean isAutoSize() { return mFontSize == AUTO_SIZE; }

    private void setFontSizeInternal(double value)
    {
        mFontSize = (float)ArgumentUtil.validateRange(value, AUTO_SIZE, AUTO_SIZE, WordUtil.MAX_FONT_SIZE,
            WordUtil.MAX_FONT_SIZE, true, "Size");
    }

    private String mFontFamily = "Calibri";
    private Color mColor = msColor.getSilver();
    private boolean mIsSemitransparent = true;
    private float mFontSize = AUTO_SIZE;
    private /*WatermarkLayout*/int mLayout = WatermarkLayout.DIAGONAL;
    private static final float AUTO_SIZE = 0f;
}

