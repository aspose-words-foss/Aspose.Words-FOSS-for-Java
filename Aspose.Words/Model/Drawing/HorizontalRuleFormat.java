// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 29/09/2019 by Artem Ptitsin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;
import java.awt.Color;


/**
 * Represents horizontal rule formatting.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-shapes/">
 * Working with Shapes
 * </a>
 *  documentation article.
 * </p>
 */
public class HorizontalRuleFormat
{
    HorizontalRuleFormat(Shape shape)
    {
        mShape = shape;
    }

    /// <summary>
    /// Sets width percent value to the horizontal rule.
    /// </summary>
    private void setWidthPercentInternal(double value)
    {
        value = ArgumentUtil.validateRange(value, 1.0, 1.0, 100.0, 100.0, true, "WidthPercent");
        mShape.getHorizontalRule().setPercent(value);
    }

    /// <summary>
    /// Sets height value to the horizontal rule.
    /// </summary>
    private void setHeightInternal(double value) throws Exception
    {
        value = ArgumentUtil.validateRange(value, 0.0, 0.0, 1584.0, 1584.0, true, "Height");
        mShape.setHeight(value);
    }

    /**
     * Gets the length of the specified horizontal rule expressed as a percentage of the window width.
     *
     * @throws java.lang.IllegalArgumentException Throws when argument was out of the range of valid values.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Valid values ​​range from 1 to 100 inclusive.
     * </p>
     * <p>
     * The default value is 100.
     * </p>
     * </p>
     * @return The length of the specified horizontal rule expressed as a percentage of the window width.
     */
    public double getWidthPercent() { return mShape.getHorizontalRule().getPercent(); }
    /**
     * Sets the length of the specified horizontal rule expressed as a percentage of the window width.
     *
     * @throws java.lang.IllegalArgumentException Throws when argument was out of the range of valid values.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Valid values ​​range from 1 to 100 inclusive.
     * </p>
     * <p>
     * The default value is 100.
     * </p>
     * </p>
     * @param value The length of the specified horizontal rule expressed as a percentage of the window width.
     */
    public void setWidthPercent(double value) { setWidthPercentInternal(value); }

    /**
     * Gets the height of the horizontal rule.
     *
     * @throws java.lang.IllegalArgumentException Throws when argument was out of the range of valid values.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This is a shortcut to the {@link com.aspose.words.ShapeBase#getHeight()} / {@link com.aspose.words.ShapeBase#setHeight(double)} property.
     * </p>
     * <p>
     * Valid values ​​range from 0 to 1584 inclusive.
     * </p>
     * <p>
     * The default value is 1.5.
     * </p>
     * </p>
     * @return The height of the horizontal rule.
     */
    public double getHeight() { return mShape.getHeight(); }
    /**
     * Sets the height of the horizontal rule.
     *
     * @throws java.lang.IllegalArgumentException Throws when argument was out of the range of valid values.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This is a shortcut to the {@link com.aspose.words.ShapeBase#getHeight()} / {@link com.aspose.words.ShapeBase#setHeight(double)} property.
     * </p>
     * <p>
     * Valid values ​​range from 0 to 1584 inclusive.
     * </p>
     * <p>
     * The default value is 1.5.
     * </p>
     * </p>
     * @param value The height of the horizontal rule.
     */
    public void setHeight(double value) throws Exception { setHeightInternal(value); }

    /**
     * Indicates the presence of 3D shading for the horizontal rule. If {@code true}, then the horizontal rule is without 3D shading and solid color is used.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getNoShade() { return mShape.getHorizontalRule().getNoShade(); }
    /**
     * Indicates the presence of 3D shading for the horizontal rule. If {@code true}, then the horizontal rule is without 3D shading and solid color is used.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setNoShade(boolean value) { mShape.getHorizontalRule().setNoShade(value); }

    /**
     * Gets the brush color that fills the horizontal rule.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This is a shortcut to the {@link com.aspose.words.Fill#getColor()} / {@link com.aspose.words.Fill#setColor(java.awt.Color)} property.
     * </p>
     * <p>
     * The default value is {@link java.awt.Color#getGray()}.
     * </p>
     * </p>
     *
     * @return The brush color that fills the horizontal rule.
     */
    public Color getColor() { return mShape.getFillColor(); }
    /**
     * Sets the brush color that fills the horizontal rule.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This is a shortcut to the {@link com.aspose.words.Fill#getColor()} / {@link com.aspose.words.Fill#setColor(java.awt.Color)} property.
     * </p>
     * <p>
     * The default value is {@link java.awt.Color#getGray()}.
     * </p>
     * </p>
     *
     * @param value The brush color that fills the horizontal rule.
     */
    public void setColor(Color value) { mShape.setFillColor(value); }

    /**
     * Gets the alignment of the horizontal rule.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.HorizontalRuleAlignment#LEFT}.
     * </p>
     * </p>
     *
     * @return The alignment of the horizontal rule. The returned value is one of {@link com.aspose.words.HorizontalRuleAlignment} constants.
     */
    public /*HorizontalRuleAlignment*/int getAlignment() { return mShape.getHorizontalRule().getAlign(); }
    /**
     * Sets the alignment of the horizontal rule.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.HorizontalRuleAlignment#LEFT}.
     * </p>
     * </p>
     *
     * @param value The alignment of the horizontal rule. The value must be one of {@link com.aspose.words.HorizontalRuleAlignment} constants.
     */
    public void setAlignment(/*HorizontalRuleAlignment*/int value) { mShape.getHorizontalRule().setAlign(value); }

    private /*final*/ Shape mShape;
}

