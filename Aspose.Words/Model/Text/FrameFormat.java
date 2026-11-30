// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 23/12/2016 by Alexey Morozov
package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ConvertUtilCore;


/**
 * Represents frame related formatting for a paragraph.
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * <p>
 * This object is always created. If a paragraph is a frame, then all properties will contain respective values, otherwise all properties are set to their defaults.
 * </p>
 * <p>
 * Use {@link com.aspose.words.FrameFormat#isFrame()} to check whether paragraph is a frame.
 * </p>
 * </p>
 */
public class FrameFormat
{
    FrameFormat(IParaAttrSource parent)
    {
        mParent = parent;
    }

    /**
     * Gets the rule for determining the height of the specified frame.
     *
     * @return The rule for determining the height of the specified frame. The returned value is one of {@link com.aspose.words.HeightRule} constants.
     */
    public /*HeightRule*/int getHeightRule()
    {
        Height height = (Height)mParent.fetchParaAttr(ParaAttr.FRAME_HEIGHT);
        return height.getRule();
    }

    /**
     * Gets the height of the specified frame.
     *
     * @return The height of the specified frame.
     */
    public double getHeight()
    {
        Height height = (Height)mParent.fetchParaAttr(ParaAttr.FRAME_HEIGHT);
        return ConvertUtilCore.twipToPoint(height.getValue());
    }

    /**
     * Gets horizontal distance between a frame and the surrounding text, in points.
     *
     * @return Horizontal distance between a frame and the surrounding text, in points.
     */
    public double getHorizontalDistanceFromText() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_HORIZONTAL_DISTANCE_FROM_TEXT)); }

    /**
     * Gets horizontal distance between the edge of the frame and the item specified by the {@link com.aspose.words.FrameFormat#getRelativeHorizontalPosition()} property.
     *
     * @return Horizontal distance between the edge of the frame and the item specified by the {@link com.aspose.words.FrameFormat#getRelativeHorizontalPosition()} property.
     */
    public double getHorizontalPosition() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_LEFT)); }

    /**
     * Gets the relative horizontal position of a frame.
     *
     * @return The relative horizontal position of a frame. The returned value is one of {@link com.aspose.words.RelativeHorizontalPosition} constants.
     */
    public /*RelativeHorizontalPosition*/int getRelativeHorizontalPosition() { return (/*RelativeHorizontalPosition*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_RELATIVE_HORIZONTAL_POSITION); }

    /**
     * Gets the relative vertical position of a frame.
     *
     * @return The relative vertical position of a frame. The returned value is one of {@link com.aspose.words.RelativeVerticalPosition} constants.
     */
    public /*RelativeVerticalPosition*/int getRelativeVerticalPosition() { return (/*RelativeVerticalPosition*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_RELATIVE_VERTICAL_POSITION); }

    /**
     * Specifies vertical distance (in points) between a frame and the surrounding text.
     *
     * @return The corresponding {@code double} value.
     */
    public double getVerticalDistanceFromText() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_VERTICAL_DISTANCE_FROM_TEXT)); }

    /**
     * Gets vertical distance between the edge of the frame and the item specified by the {@link com.aspose.words.FrameFormat#getRelativeVerticalPosition()} property.
     *
     * @return Vertical distance between the edge of the frame and the item specified by the {@link com.aspose.words.FrameFormat#getRelativeVerticalPosition()} property.
     */
    public double getVerticalPosition() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_TOP)); }

    /**
     * Gets the width of the specified frame, in points.
     *
     * @return The width of the specified frame, in points.
     */
    public double getWidth() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_WIDTH)); }

    /**
     * Gets vertical alignment of the specified frame.
     *
     * @return Vertical alignment of the specified frame. The returned value is one of {@link com.aspose.words.VerticalAlignment} constants.
     */
    public /*VerticalAlignment*/int getVerticalAlignment() { return (/*VerticalAlignment*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_VERTICAL_ALIGNMENT); }

    /**
     * Gets horizontal alignment of the specified frame.
     *
     * @return Horizontal alignment of the specified frame. The returned value is one of {@link com.aspose.words.HorizontalAlignment} constants.
     */
    public /*HorizontalAlignment*/int getHorizontalAlignment() { return (/*HorizontalAlignment*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_HORIZONTAL_ALIGNMENT); }

    /**
     * Returns {@code true} if the paragraph is a frame.
     *
     * @return {@code true} if the paragraph is a frame.
     */
    public boolean isFrame() { return isFloatingCore(mParent); }

    static boolean isFloatingCore(IParaAttrSource attrs)
    {
        if (hasHorizontalRule(attrs) || hasVerticalRule(attrs))
            return true;

        Height height = (Height)attrs.fetchParaAttr(ParaAttr.FRAME_HEIGHT);
        if (height.getValue() > 0)
            return true;

        int frameWidth = (/*int*/Integer)attrs.fetchParaAttr(ParaAttr.FRAME_WIDTH);
        if (frameWidth > 0)
            return true;

        // Also it seems that FrameWrapType other than Inline makes floater as well.
        // DM FIX 6396: Always treat drop capitals as frames.
        /*WrapType*/int wrapType = (/*WrapType*/Integer)attrs.fetchParaAttr(ParaAttr.FRAME_WRAP_TYPE);
        /*DropCapPosition*/int dropCapPosition = (/*DropCapPosition*/Integer)attrs.fetchParaAttr(ParaAttr.DROP_CAP_POSITION);

        return !((wrapType == WrapType.INLINE) && (dropCapPosition == DropCapPosition.NONE));
    }

    private static boolean hasHorizontalRule(IParaAttrSource attrs)
    {
        int frameLeft = (/*int*/Integer) attrs.fetchParaAttr(ParaAttr.FRAME_LEFT);
        if (frameLeft > 0)
            return true;

        /*HorizontalAlignment*/int horizontalAlignment =
            (/*HorizontalAlignment*/Integer) attrs.fetchParaAttr(ParaAttr.FRAME_HORIZONTAL_ALIGNMENT);
            // According to tests these both values are defaults.
            if ((horizontalAlignment != HorizontalAlignment.NONE) &&
                (horizontalAlignment != HorizontalAlignment.LEFT))
                return true;

        /*RelativeHorizontalPosition*/int relativeHorizontalPosition = 
            (/*RelativeHorizontalPosition*/Integer) attrs.fetchParaAttr(ParaAttr.FRAME_RELATIVE_HORIZONTAL_POSITION);

        return relativeHorizontalPosition != RelativeHorizontalPosition.COLUMN;
    }

    private static boolean hasVerticalRule(IParaAttrSource attrs)
    {
        int frameTop = (/*int*/Integer) attrs.fetchParaAttr(ParaAttr.FRAME_TOP);
        if (frameTop > 0)
            return true;

        /*VerticalAlignment*/int verticalAlignment =
            (/*VerticalAlignment*/Integer) attrs.fetchParaAttr(ParaAttr.FRAME_VERTICAL_ALIGNMENT);

        // According to tests these both values are defaults.
        if ((verticalAlignment != VerticalAlignment.NONE) &&
            (verticalAlignment != VerticalAlignment.INLINE))
                return true;

        /*RelativeVerticalPosition*/int relativeVerticalPosition = 
            (/*RelativeVerticalPosition*/Integer) attrs.fetchParaAttr(ParaAttr.FRAME_RELATIVE_VERTICAL_POSITION);

        // According to tests these both values are default.
        if ((relativeVerticalPosition != RelativeVerticalPosition.MARGIN) &&
            (relativeVerticalPosition != RelativeVerticalPosition.PAGE))
                return true;

        return false;
    }

    private /*final*/ IParaAttrSource mParent;
}

