// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 25/04/2024 by Ilya Navrotskiy

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Represents the soft edge formatting for an object.
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * <p>
 * Use the {@link com.aspose.words.ShapeBase#getSoftEdge()} property to access soft edge properties of an object. You do not create instances of the {@link com.aspose.words.SoftEdgeFormat} class directly.
 * </p>
 * </p>
 */
public class SoftEdgeFormat
{
    /// <summary>
    /// Creates an instance of the <see cref="SoftEdgeFormat"/> class.
    /// </summary>
    SoftEdgeFormat(ISoftEdge parent)
    {
        mParent = parent;
    }

    /**
     * Removes {@link com.aspose.words.SoftEdgeFormat} from the parent object.
     */
    public void remove()
    {
        mParent.removeSoftEdge();
    }

    /**
     * Gets a double value that represents the length of the radius for a soft edge effect in points (pt). The default value is 0.0.
     *
     * @return A double value that represents the length of the radius for a soft edge effect in points (pt).
     */
    public double getRadius() { return mParent.getEdgeRadius(); }
    /**
     * Sets a double value that represents the length of the radius for a soft edge effect in points (pt). The default value is 0.0.
     *
     * @param value A double value that represents the length of the radius for a soft edge effect in points (pt).
     */
    public void setRadius(double value) { mParent.setEdgeRadius(value); }

    /// <summary>
    /// The parent object.
    /// </summary>
    private /*final*/ ISoftEdge mParent;
}

