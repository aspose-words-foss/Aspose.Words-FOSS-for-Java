// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 24/05/2022 by Vadim Saltykov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.awt.Color;


/**
 * Represents shadow formatting for an object.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-graphic-elements/">
 * Working with Graphic Elements
 * </a>
 *  documentation article.
 * </p>
 */
public class ShadowFormat
{
    /// <summary>
    /// Creates ShadowFormat object with a specified parent.
    /// </summary>
    ShadowFormat(IShadow parent)
    {
        mParent = parent;
    }

    /**
     * Clears shadow format.
     */
    public void clear()
    {
        mParent.removeShadow();
    }

    /**
     * Gets the specified {@link com.aspose.words.ShadowType} for ShadowFormat.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Setting a new shadow type will reset Color and Transparency values to their default ones. Therefore, it makes sense to first set the desired shadow type and only then Color and Transparency values.
     * </p>
     *
     * @return The specified {@link com.aspose.words.ShadowType} for ShadowFormat. The returned value is one of {@link com.aspose.words.ShadowType} constants.
     */
    public /*ShadowType*/int getType() { return mParent.getShadowType(); }
    /**
     * Sets the specified {@link com.aspose.words.ShadowType} for ShadowFormat.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Setting a new shadow type will reset Color and Transparency values to their default ones. Therefore, it makes sense to first set the desired shadow type and only then Color and Transparency values.
     * </p>
     *
     * @param value The specified {@link com.aspose.words.ShadowType} for ShadowFormat. The value must be one of {@link com.aspose.words.ShadowType} constants.
     */
    public void setType(/*ShadowType*/int value)
    {
        if (mParent.getShadowType() != value )
            mParent.setShadowType(value);
    }

    /**
     * Returns {@code true} if the formatting applied to this instance is visible.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Unlike {@link com.aspose.words.ShadowFormat#clear()}, assigning {@code false} to Visible does not clear the formatting, it only hides the shape effect.
     * </p>
     *
     * @return {@code true} if the formatting applied to this instance is visible.
     */
    public boolean getVisible() { return mParent.getVisible(); }
    void setVisible(boolean value) { throw new UnsupportedOperationException(); }

    /**
     * Gets a {@link java.awt.Color} object that represents the color for the shadow. The default value is {@link java.awt.Color#getBlack()}.
     *
     * @return A {@link java.awt.Color} object that represents the color for the shadow.
     */
    public Color getColor() { return mParent.getShadowColors(); }
    /**
     * Sets a {@link java.awt.Color} object that represents the color for the shadow. The default value is {@link java.awt.Color#getBlack()}.
     *
     * @param value A {@link java.awt.Color} object that represents the color for the shadow.
     */
    public void setColor(Color value) { mParent.setShadowColors(value); }

    /**
     * Gets the degree of transparency for the shadow effect as a value between 0.0 (opaque) and 1.0 (clear). The default value is 0.0.
     *
     * @return The degree of transparency for the shadow effect as a value between 0.0 (opaque) and 1.0 (clear).
     */
    public double getTransparency() { return mParent.getShadowTransparency(); }
    /**
     * Sets the degree of transparency for the shadow effect as a value between 0.0 (opaque) and 1.0 (clear). The default value is 0.0.
     *
     * @param value The degree of transparency for the shadow effect as a value between 0.0 (opaque) and 1.0 (clear).
     */
    public void setTransparency(double value) { mParent.setShadowTransparency(value); }

    /// <summary>
    /// The parent object.
    /// </summary>
    private /*final*/ IShadow mParent;
}

