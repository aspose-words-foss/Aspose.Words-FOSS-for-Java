// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 14/03/2024 by Ilya Navrotskiy

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Represents the reflection formatting for an object.
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * <p>
 * Use the {@link com.aspose.words.ShapeBase#getReflection()} property to access reflection properties of an object. You do not create instances of the {@link com.aspose.words.ReflectionFormat} class directly.
 * </p>
 * </p>
 */
public class ReflectionFormat
{
    /// <summary>
    /// Creates an instance of the <see cref="ReflectionFormat"/> class.
    /// </summary>
    ReflectionFormat(IReflection parent)
    {
        mParent = parent;
    }

    /**
     * Removes {@link com.aspose.words.ReflectionFormat} from the parent object.
     */
    public void remove()
    {
        mParent.removeReflection();
    }

    /**
     * Gets a double value that specifies the degree of blur effect applied to the reflection effect in points. The default value is 0.0.
     *
     * @return A double value that specifies the degree of blur effect applied to the reflection effect in points.
     */
    public double getBlur() { return mParent.getBlur(); }
    /**
     * Sets a double value that specifies the degree of blur effect applied to the reflection effect in points. The default value is 0.0.
     *
     * @param value A double value that specifies the degree of blur effect applied to the reflection effect in points.
     */
    public void setBlur(double value) { mParent.setBlur(value); }

    /**
     * Gets a double value that specifies the amount of separation of the reflected image from the object in points. The default value is 0.0.
     *
     * @return A double value that specifies the amount of separation of the reflected image from the object in points.
     */
    public double getDistance() { return mParent.getDistance(); }
    /**
     * Sets a double value that specifies the amount of separation of the reflected image from the object in points. The default value is 0.0.
     *
     * @param value A double value that specifies the amount of separation of the reflected image from the object in points.
     */
    public void setDistance(double value) { mParent.setDistance(value); }

    /**
     * Gets a double value between 0.0 and 1.0 representing the size of the reflection as a percentage of the reflected object. The default value is 0.0.
     *
     * @return A double value between 0.0 and 1.0 representing the size of the reflection as a percentage of the reflected object.
     */
    public double getSize() { return mParent.getReflectionSize(); }
    /**
     * Sets a double value between 0.0 and 1.0 representing the size of the reflection as a percentage of the reflected object. The default value is 0.0.
     *
     * @param value A double value between 0.0 and 1.0 representing the size of the reflection as a percentage of the reflected object.
     */
    public void setSize(double value) { mParent.setReflectionSize(value); }

    /**
     * Gets a double value between 0.0 (opaque) and 1.0 (clear) representing the degree of transparency for the reflection effect. The default value is 0.0.
     *
     * @return A double value between 0.0 (opaque) and 1.0 (clear) representing the degree of transparency for the reflection effect.
     */
    public double getTransparency() { return mParent.getReflectionTransparency(); }
    /**
     * Sets a double value between 0.0 (opaque) and 1.0 (clear) representing the degree of transparency for the reflection effect. The default value is 0.0.
     *
     * @param value A double value between 0.0 (opaque) and 1.0 (clear) representing the degree of transparency for the reflection effect.
     */
    public void setTransparency(double value) { mParent.setReflectionTransparency(value); }

    /// <summary>
    /// The parent object.
    /// </summary>
    private /*final*/ IReflection mParent;
}

