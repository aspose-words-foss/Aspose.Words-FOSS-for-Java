// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 05/03/2024 by Ilya Navrotskiy

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.awt.Color;


/**
 * Represents the glow formatting for an object.
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * <p>
 * Use the {@link com.aspose.words.ShapeBase#getGlow()} property to access glow properties of an object. You do not create instances of the {@link com.aspose.words.GlowFormat} class directly.
 * </p>
 * </p>
 */
public class GlowFormat
{
    /// <summary>
    /// Creates an instance of the <see cref="GlowFormat"/> class.
    /// </summary>
    GlowFormat(IGlow parent)
    {
        mParent = parent;
    }

    /**
     * Removes {@link com.aspose.words.GlowFormat} from the parent object.
     */
    public void remove()
    {
        mParent.removeGlow();
    }

    /**
     * Gets a {@link java.awt.Color} object that represents the color for a glow effect. The default value is {@link java.awt.Color#getBlack()}.
     *
     * @return A {@link java.awt.Color} object that represents the color for a glow effect.
     */
    public Color getColor() { return mParent.getColor(); }
    /**
     * Sets a {@link java.awt.Color} object that represents the color for a glow effect. The default value is {@link java.awt.Color#getBlack()}.
     *
     * @param value A {@link java.awt.Color} object that represents the color for a glow effect.
     */
    public void setColor(Color value) { mParent.setColor(value); }

    /**
     * Gets the degree of transparency for the glow effect as a value between 0.0 (opaque) and 1.0 (clear). The default value is 0.0.
     *
     * @return The degree of transparency for the glow effect as a value between 0.0 (opaque) and 1.0 (clear).
     */
    public double getTransparency() { return mParent.getTransparency(); }
    /**
     * Sets the degree of transparency for the glow effect as a value between 0.0 (opaque) and 1.0 (clear). The default value is 0.0.
     *
     * @param value The degree of transparency for the glow effect as a value between 0.0 (opaque) and 1.0 (clear).
     */
    public void setTransparency(double value) { mParent.setTransparency(value); }

    /**
     * Gets a double value that represents the length of the radius for a glow effect in points (pt). The default value is 0.0.
     *
     * @return A double value that represents the length of the radius for a glow effect in points (pt).
     */
    public double getRadius() { return mParent.getRadius(); }
    /**
     * Sets a double value that represents the length of the radius for a glow effect in points (pt). The default value is 0.0.
     *
     * @param value A double value that represents the length of the radius for a glow effect in points (pt).
     */
    public void setRadius(double value) { mParent.setRadius(value); }

    /// <summary>
    /// The parent object.
    /// </summary>
    private /*final*/ IGlow mParent;
}

