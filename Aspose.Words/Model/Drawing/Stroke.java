// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 08/07/2006 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.ms;
import java.awt.Color;
import com.aspose.DrColor;
import com.aspose.ArgumentUtil;
import com.aspose.MathUtil;
import com.aspose.ms.System.Collections.msArrayList;
import com.aspose.ms.System.Drawing.msColor;


/**
 * Defines a stroke for a shape.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-shapes/">
 * Working with Shapes
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * <p>
 * Use the {@link com.aspose.words.Shape#getStroke()} property to access stroke properties of a shape. You do not create instances of the {@link com.aspose.words.Stroke} class directly.
 * </p>
 * </p>
 *
 * @see com.aspose.words.Shape#getStroke()
 */
public class Stroke implements IFillable
{
    /// <summary>
    /// Ctor.
    /// </summary>
    Stroke(IStrokable parent)
    {
        mParent = parent;
    }

    //>>>>>>>> #region  Properties of the old Stroke API for compatibility.

    /**
     * Defines whether the path will be stroked.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is {@code true}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getOn() { return getVisible(); }
    /**
     * Defines whether the path will be stroked.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is {@code true}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setOn(boolean value) { setVisible(value); }

    /**
     * Defines the color of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is {@link java.awt.Color#getBlack()}.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.awt.Color} value.
     */
    public Color getColor() { return getForeColor(); }
    /**
     * Defines the color of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is {@link java.awt.Color#getBlack()}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.awt.Color} value.
     */
    public void setColor(Color value) { setForeColor(value); }

    /**
     * Defines a second color for a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is {@link java.awt.Color#getWhite()}.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.awt.Color} value.
     */
    public Color getColor2() { return getBackColor(); }
    /**
     * Defines a second color for a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is {@link java.awt.Color#getWhite()}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.awt.Color} value.
     */
    public void setColor2(Color value) { setBackColor(value); }

    //<<<<<<<< #endregion 

    /**
     * Gets the foreground color of the stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is {@link java.awt.Color#getBlack()}.
     * </p>
     *
     * @return The foreground color of the stroke.
     */
    public Color getForeColor() { return getColorInternal().toNativeColor(); }
    /**
     * Sets the foreground color of the stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is {@link java.awt.Color#getBlack()}.
     * </p>
     *
     * @param value The foreground color of the stroke.
     */
    public void setForeColor(Color value) { setColorInternal(DrColor.fromNativeColor(value)); }

    /**
     * Gets the base foreground color of the stroke without any modifiers.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is {@link java.awt.Color#getBlack()}.
     * </p>
     *
     * @return The base foreground color of the stroke without any modifiers.
     */
    public Color getBaseForeColor() { return mParent.getStrokeBaseForeColor().toNativeColor(); }

    /**
     * Gets the background color of the stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is {@link java.awt.Color#getWhite()}.
     * </p>
     *
     * @return The background color of the stroke.
     */
    public Color getBackColor() { return getColor2Internal().toNativeColor(); }
    /**
     * Sets the background color of the stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is {@link java.awt.Color#getWhite()}.
     * </p>
     *
     * @param value The background color of the stroke.
     */
    public void setBackColor(Color value) { setColor2Internal(DrColor.fromNativeColor(value)); }

    /**
     * Gets a ThemeColor object that represents the stroke foreground color.
     *
     * @return A ThemeColor object that represents the stroke foreground color. The returned value is one of {@link com.aspose.words.ThemeColor} constants.
     */
    public /*ThemeColor*/int getForeThemeColor() throws Exception { return ((IFillable)this).getFillableForeThemeColor(); }
    /**
     * Sets a ThemeColor object that represents the stroke foreground color.
     *
     * @param value A ThemeColor object that represents the stroke foreground color. The value must be one of {@link com.aspose.words.ThemeColor} constants.
     */
    public void setForeThemeColor(/*ThemeColor*/int value) throws Exception { ((IFillable)this).setFillableForeThemeColor(value); }

    /**
     * Gets a ThemeColor object that represents the stroke background color.
     *
     * @return A ThemeColor object that represents the stroke background color. The returned value is one of {@link com.aspose.words.ThemeColor} constants.
     */
    public /*ThemeColor*/int getBackThemeColor() throws Exception { return ((IFillable)this).getFillableBackThemeColor(); }
    /**
     * Sets a ThemeColor object that represents the stroke background color.
     *
     * @param value A ThemeColor object that represents the stroke background color. The value must be one of {@link com.aspose.words.ThemeColor} constants.
     */
    public void setBackThemeColor(/*ThemeColor*/int value) throws Exception { ((IFillable)this).setFillableBackThemeColor(value); }

    /**
     * Gets a double value that lightens or darkens the stroke foreground color.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     *  The allowed values are within the range from -1 (the darkest) to 1 (the lightest) for this property. Zero (0) is neutral. Attempting to set this property to a value less than -1 or more than 1 results in {@link java.lang.IllegalArgumentException}.
     * </p>
     * </p>
     *
     * @return A double value that lightens or darkens the stroke foreground color.
     */
    public double getForeTintAndShade() { return ((IFillable)this).getFillableForeTintAndShade(); }
    /**
     * Sets a double value that lightens or darkens the stroke foreground color.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     *  The allowed values are within the range from -1 (the darkest) to 1 (the lightest) for this property. Zero (0) is neutral. Attempting to set this property to a value less than -1 or more than 1 results in {@link java.lang.IllegalArgumentException}.
     * </p>
     * </p>
     *
     * @param value A double value that lightens or darkens the stroke foreground color.
     */
    public void setForeTintAndShade(double value) { ((IFillable)this).setFillableForeTintAndShade(value); }

    /**
     * Gets a double value that lightens or darkens the stroke background color.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     *  The allowed values are within the range from -1 (the darkest) to 1 (the lightest) for this property. Zero (0) is neutral. Attempting to set this property to a value less than -1 or more than 1 results in {@link java.lang.IllegalArgumentException}.
     * </p>
     * </p>
     *
     * @return A double value that lightens or darkens the stroke background color.
     */
    public double getBackTintAndShade() { return ((IFillable)this).getFillableBackTintAndShade(); }
    /**
     * Sets a double value that lightens or darkens the stroke background color.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     *  The allowed values are within the range from -1 (the darkest) to 1 (the lightest) for this property. Zero (0) is neutral. Attempting to set this property to a value less than -1 or more than 1 results in {@link java.lang.IllegalArgumentException}.
     * </p>
     * </p>
     *
     * @param value A double value that lightens or darkens the stroke background color.
     */
    public void setBackTintAndShade(double value) { ((IFillable)this).setFillableBackTintAndShade(value); }

    /**
     * Gets a flag indicating whether the stroke is visible.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is {@code true}.
     * </p>
     *
     * @return A flag indicating whether the stroke is visible.
     */
    public boolean getVisible() { return mParent.getStrokeVisible(); }
    /**
     * Sets a flag indicating whether the stroke is visible.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is {@code true}.
     * </p>
     *
     * @param value A flag indicating whether the stroke is visible.
     */
    public void setVisible(boolean value) { mParent.setStrokeVisible(value); }

    /**
     * Gets a value between 0.0 (opaque) and 1.0 (clear) representing the degree of transparency of the stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is 0.
     * </p>
     *
     * @return A value between 0.0 (opaque) and 1.0 (clear) representing the degree of transparency of the stroke.
     */
    public double getTransparency() { return mParent.getStrokeTransparency(); }
    /**
     * Sets a value between 0.0 (opaque) and 1.0 (clear) representing the degree of transparency of the stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is 0.
     * </p>
     *
     * @param value A value between 0.0 (opaque) and 1.0 (clear) representing the degree of transparency of the stroke.
     */
    public void setTransparency(double value)
    {
        ArgumentUtil.checkRangeInclusive(value, 0.0, 1.0, "Transparency");
        mParent.setStrokeTransparency(value);
    }

    /**
     * Defines the brush thickness that strokes the path of a shape in points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is 0.75.
     * </p>
     * </p>
     *
     * @return The corresponding {@code double} value.
     */
    public double getWeight() { return mParent.getWeight(); }
    /**
     * Defines the brush thickness that strokes the path of a shape in points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value for a {@link com.aspose.words.Shape} is 0.75.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code double} value.
     */
    public void setWeight(double value) { mParent.setWeight(value); }

    /**
     * Specifies the dot and dash pattern for a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.DashStyle#SOLID}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.DashStyle} constants.
     */
    public /*DashStyle*/int getDashStyle() { return mParent.getDashStyle(); }
    /**
     * Specifies the dot and dash pattern for a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.DashStyle#SOLID}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.DashStyle} constants.
     */
    public void setDashStyle(/*DashStyle*/int value) { mParent.setDashStyle(value); }

    /**
     * Defines the join style of a polyline.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.JoinStyle#ROUND}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.JoinStyle} constants.
     */
    public /*JoinStyle*/int getJoinStyle() { return mParent.getJoinStyle(); }
    /**
     * Defines the join style of a polyline.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.JoinStyle#ROUND}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.JoinStyle} constants.
     */
    public void setJoinStyle(/*JoinStyle*/int value) { mParent.setJoinStyle(value); }

    /**
     * Defines the cap style for the end of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.EndCap#FLAT}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.EndCap} constants.
     */
    public /*EndCap*/int getEndCap() { return mParent.getEndCap(); }
    /**
     * Defines the cap style for the end of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.EndCap#FLAT}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.EndCap} constants.
     */
    public void setEndCap(/*EndCap*/int value) { mParent.setEndCap(value); }

    /**
     * Defines the line style of the stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ShapeLineStyle#SINGLE}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.ShapeLineStyle} constants.
     */
    public /*ShapeLineStyle*/int getLineStyle() { return mParent.getLineStyle(); }
    /**
     * Defines the line style of the stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ShapeLineStyle#SINGLE}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.ShapeLineStyle} constants.
     */
    public void setLineStyle(/*ShapeLineStyle*/int value) { mParent.setLineStyle(value); }

    /**
     * Defines the arrowhead for the start of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ArrowType#NONE}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.ArrowType} constants.
     */
    public /*ArrowType*/int getStartArrowType() { return mParent.getStartArrowType(); }
    /**
     * Defines the arrowhead for the start of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ArrowType#NONE}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.ArrowType} constants.
     */
    public void setStartArrowType(/*ArrowType*/int value) { mParent.setStartArrowType(value); }

    /**
     * Defines the arrowhead for the end of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ArrowType#NONE}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.ArrowType} constants.
     */
    public /*ArrowType*/int getEndArrowType() { return mParent.getEndArrowType(); }
    /**
     * Defines the arrowhead for the end of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ArrowType#NONE}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.ArrowType} constants.
     */
    public void setEndArrowType(/*ArrowType*/int value) { mParent.setEndArrowType(value); }

    /**
     * Defines the arrowhead width for the start of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ArrowWidth#MEDIUM}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.ArrowWidth} constants.
     */
    public /*ArrowWidth*/int getStartArrowWidth() { return mParent.getStartArrowWidth(); }
    /**
     * Defines the arrowhead width for the start of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ArrowWidth#MEDIUM}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.ArrowWidth} constants.
     */
    public void setStartArrowWidth(/*ArrowWidth*/int value) { mParent.setStartArrowWidth(value); }

    /**
     * Defines the arrowhead length for the start of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ArrowLength#MEDIUM}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.ArrowLength} constants.
     */
    public /*ArrowLength*/int getStartArrowLength() { return mParent.getStartArrowLength(); }
    /**
     * Defines the arrowhead length for the start of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ArrowLength#MEDIUM}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.ArrowLength} constants.
     */
    public void setStartArrowLength(/*ArrowLength*/int value) { mParent.setStartArrowLength(value); }

    /**
     * Defines the arrowhead width for the end of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ArrowWidth#MEDIUM}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.ArrowWidth} constants.
     */
    public /*ArrowWidth*/int getEndArrowWidth() { return mParent.getEndArrowWidth(); }
    /**
     * Defines the arrowhead width for the end of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ArrowWidth#MEDIUM}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.ArrowWidth} constants.
     */
    public void setEndArrowWidth(/*ArrowWidth*/int value) { mParent.setEndArrowWidth(value); }

    /**
     * Defines the arrowhead length for the end of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ArrowLength#MEDIUM}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.ArrowLength} constants.
     */
    public /*ArrowLength*/int getEndArrowLength() { return mParent.getEndArrowLength(); }
    /**
     * Defines the arrowhead length for the end of a stroke.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ArrowLength#MEDIUM}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.ArrowLength} constants.
     */
    public void setEndArrowLength(/*ArrowLength*/int value) { mParent.setEndArrowLength(value); }

    /**
     * Defines the amount of transparency of a stroke. Valid range is from 0 to 1.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is 1.
     * </p>
     * </p>
     *
     * @return The corresponding {@code double} value.
     */
    public double getOpacity() { return 1.0 - getTransparency(); }
    /**
     * Defines the amount of transparency of a stroke. Valid range is from 0 to 1.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is 1.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code double} value.
     */
    public void setOpacity(double value)
    {
        ArgumentUtil.checkRangeInclusive(value, 0.0, 1.0, "Opacity");
        setTransparency(1.0 - value);
    }

    /**
     * Defines the image for a stroke image or pattern fill.
     *
     * @return The corresponding {@link byte[]} value.
     */
    
    public byte[] getImageBytes() throws Exception { return mParent.getStrokeImageBytes(); }

    /**
     * Gets fill formatting for the {@link com.aspose.words.Stroke}.
     *
     * @return Fill formatting for the {@link com.aspose.words.Stroke}.
     */
    public Fill getFill()
    {
        if (mFill == null)
            mFill = new Fill(this);

        return mFill;
    }

    //>>>>>>>> #region  IFillable implementation

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/solid()
    {
        DmlFill fill = getFill(false);
        if (fill == null)
        {
            // Most probably, the fill is VmlOutline. Just set it visible.
            setVisible(true);
            return;
        }

        if (fill.getDmlFillType() == DmlFillType.SOLID_FILL)
            return;

        createSolidFill();
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*PresetTexture*/int /*IFillable.*/getPresetTexture()
    {
        throw new IllegalStateException(ERROR_PRESET_TEXTURED);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*PatternType*/int /*IFillable.*/getPatternType()
    {
        throw new IllegalStateException(ERROR_PATTERNED);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/presetTextured(/*PresetTexture*/int presetTexture)
    {
        throw new IllegalStateException(ERROR_PRESET_TEXTURED);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/patterned(/*PatternType*/int patternType)
    {
        throw new IllegalStateException(ERROR_PATTERNED);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/twoColorGradient(/*GradientStyle*/int style, /*GradientVariant*/int variant)
    {
        DmlFill curFill = getFill(false);
        DmlColor color1 = ((curFill != null) && (curFill.getDmlColorInternal() != null))
            ? curFill.getDmlColorInternal().deepClone()
            : DmlColor.createFromDrColor(DrColor.BLACK);

        DmlColor color2 = ((curFill != null) && (curFill.getDmlColor2Internal() != null))
            ? curFill.getDmlColor2Internal().deepClone()
            : DmlColor.createFromDrColor(DrColor.BLACK);

        DmlFill gradientFill = new DmlGradientFill(color1, color2, style, variant, mParent.getStrokeThemeProvider());
        ((IFillable)this).setFill(gradientFill);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/oneColorGradient(/*GradientStyle*/int style, /*GradientVariant*/int variant, double degree)
    {
        DmlFill curFill = getFill(false);
        DmlColor color1 = ((curFill != null) && (curFill.getDmlColorInternal() != null))
            ? curFill.getDmlColorInternal().deepClone()
            : DmlColor.createFromDrColor(DrColor.BLACK);

        DmlColor color2 = color1.deepClone();

        // Check either we need luminance modifier.
        if (!MathUtil.areEqual(degree, 0.5))
        {
            DmlLuminanceModulation lumMod = new DmlLuminanceModulation();
            DmlLuminanceOffset lumOff = new DmlLuminanceOffset();
            if (MathUtil.isLessOrEqual(degree, 0.5))
            {
                lumMod.setValue(degree * 2.0);
                lumOff.setValue(0.0);
            }
            else
            {
                lumMod.setValue((1.0 - degree) * 2.0);
                lumOff.setValue(1.0 - lumMod.getValue());
            }

            msArrayList.add(color2.getColorModifiers(), lumMod);
            msArrayList.add(color2.getColorModifiers(), lumOff);
        }

        DmlFill gradientFill = new DmlGradientFill(color1, color2, style, variant, mParent.getStrokeThemeProvider());
        ((IFillable)this).setFill(gradientFill);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setImage(byte[] imageBytes)
    {
        throw new IllegalStateException("SetImage cannot be applied to a fill of the Stroke.");
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setFill(IFill fill)
    {
        DmlFill dmlFill = ms.as(fill, DmlFill.class);
        if ((dmlFill == null) ||
            ((dmlFill.getDmlFillType() != DmlFillType.SOLID_FILL) &&
             (dmlFill.getDmlFillType() != DmlFillType.GRADIENT_FILL) &&
             (dmlFill.getDmlFillType() != DmlFillType.NO_FILL)))
            throw new IllegalStateException("Invalid fill type for this object.");

        dmlFill.setParent(this);
        mParent.setStrokeFill(dmlFill);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public double /*IFillable.*/getTransparency(DmlColor color)
    {
        if (color.getAlpha() == null)
            return 0.0;

        return (1.0 - color.getAlpha().getValue());
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setTransparency(DmlColor color, double value)
    {
        color.updateAlpha(1.0 - value);
    }

    //>>>>>>>> #region  The public properties of old Fill object for compatibility.

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Color /*IFillable.*/getFilledColor() { return ((IFillable)this).getFillableForeColor(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setFilledColor(Color value) { ((IFillable)this).setFillableForeColor(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public boolean /*IFillable.*/getOldOn() { return ((IFillable)this).getFillableVisible(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setOldOn(boolean value) { ((IFillable)this).setFillableVisible(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public double /*IFillable.*/getOldOpacity() { return 1.0 - ((IFillable)this).getFillableTransparency(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setOldOpacity(double value) { ((IFillable)this).setFillableTransparency(1.0 - value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public byte[] /*IFillable.*/getFillableImageBytes() { return null; }

    //<<<<<<<< #endregion 

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*TextureAlignment*/int /*IFillable.*/getTextureAlignment() { return TextureAlignment.NONE; }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setTextureAlignment(/*TextureAlignment*/int value) { throw new IllegalStateException(ERROR_TEXTURE_ALIGNMENT); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public double /*IFillable.*/getGradientAngle()
    {
        DmlFill fill = getFill(false);
        if (fill == null)
            return 0.0;

        return fill.getAngle();
    }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setGradientAngle(double value)
    {
        DmlFill fill = getFill(false);
        if (fill != null)
            fill.setAngle(value);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*GradientVariant*/int /*IFillable.*/getGradientVariant()
    {
        DmlFill fill = getFill(false);
        if (fill == null)
            return GradientVariant.NONE;

        return fill.getGradientVariant();
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*GradientStyle*/int /*IFillable.*/getGradientStyle()
    {
        DmlFill fill = getFill(false);
        if (fill == null)
            return GradientStyle.NONE;

        return fill.getGradientStyle();
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public GradientStopCollection /*IFillable.*/getGradientStops()
    {
        DmlGradientFill fill = ms.as(getFill(false), DmlGradientFill.class);
        if (fill == null)
            throw new IllegalStateException(INVALID_ACTION);

        return fill.getGradientStopCollection();
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Color /*IFillable.*/getFillableForeColor()
    {
        return ((IFillable)this).getFillableVisible()
            ? mParent.getStrokeForeColor().toColorFixAlpha().toNativeColor()
            : msColor.Empty;
    }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setFillableForeColor(Color value) { mParent.setStrokeForeColor(DrColor.fromNativeColor(value)); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Color /*IFillable.*/getFillableBaseForeColor()
    {
        return ((IFillable)this).getFillableVisible()
            ? mParent.getStrokeBaseForeColor().toColorFixAlpha().toNativeColor()
            : msColor.Empty;
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Color /*IFillable.*/getFillableBackColor()
    {
        return ((IFillable)this).getFillableVisible()
            ? mParent.getStrokeBackColor().toColorFixAlpha().toNativeColor()
            : msColor.Empty;
    }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setFillableBackColor(Color value) { mParent.setStrokeBackColor(DrColor.fromNativeColor(value)); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*ThemeColor*/int /*IFillable.*/getFillableForeThemeColor() throws Exception
    {
        return ((IFillable)this).getFillableVisible()
            ? mParent.getStrokeForeThemeColor()
            : ThemeColor.NONE;
    }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setFillableForeThemeColor(/*ThemeColor*/int value) throws Exception { mParent.setStrokeForeThemeColor(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*ThemeColor*/int /*IFillable.*/getFillableBackThemeColor() throws Exception
    {
        return ((IFillable)this).getFillableVisible()
            ? mParent.getStrokeBackThemeColor()
            : ThemeColor.NONE;
    }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setFillableBackThemeColor(/*ThemeColor*/int value) throws Exception { mParent.setStrokeBackThemeColor(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public double /*IFillable.*/getFillableForeTintAndShade()
    {
        return ((IFillable)this).getFillableVisible()
            ? mParent.getStrokeForeTintAndShade()
            : 0.0;
    }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setFillableForeTintAndShade(double value) { mParent.setStrokeForeTintAndShade(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public double /*IFillable.*/getFillableBackTintAndShade()
    {
        return ((IFillable)this).getFillableVisible()
            ? mParent.getStrokeBackTintAndShade()
            : 0.0;
    }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setFillableBackTintAndShade(double value) { mParent.setStrokeBackTintAndShade(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public boolean /*IFillable.*/getFillableVisible() { return mParent.getStrokeVisible(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setFillableVisible(boolean value) { mParent.setStrokeVisible(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public double /*IFillable.*/getFillableTransparency() { return mParent.getStrokeTransparency(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setFillableTransparency(double value) { mParent.setStrokeTransparency(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public boolean /*IFillable.*/getRotateWithObject() { throw new IllegalStateException(DmlFill.MSG_INVALID_ACTION); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFillable.*/setRotateWithObject(boolean value) { throw new IllegalStateException(DmlFill.MSG_INVALID_ACTION); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*FillTypeCore*/int /*IFillable.*/getFillType()
    {
        DmlFill fill = getFill(false);
        if (fill == null)
            return FillTypeCore.SOLID;

        return fill.getFillType();
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public IThemeProvider /*IFillable.*/getFillableThemeProvider() { return mParent.getStrokeThemeProvider(); }

//<<<<<<<< #endregion 

    /// <summary>
    /// Gets fill of this <see cref="Stroke"/> object.
    /// </summary>
    /// <param name="isAllowAutoCreate"> Indicates whether it is allowed to create
    /// default Solid fill when there is no fill set. </param>
    private DmlFill getFill(boolean isAllowAutoCreate)
    {
        DmlFill value = mParent.getStrokeFill();
        if (value == null)
            return (isAllowAutoCreate) ? createSolidFill() : null;

        value.setParent(this);
        return value;
    }

    /// <summary>
    /// Creates a new Solid fill in this <see cref="Stroke"/> object.
    /// </summary>
    private DmlFill createSolidFill()
    {
        DmlFill solidFill = new DmlSolidFill();
        mParent.setStrokeFill(solidFill);

        solidFill.setParent(this);

        return solidFill;
    }

    DrColor getColorInternal() { return mParent.getStrokeForeColor(); }
    void setColorInternal(DrColor value) { mParent.setStrokeForeColor(value); }

    DrColor getColor2Internal() { return mParent.getStrokeBackColor(); }
    void setColor2Internal(DrColor value) { mParent.setStrokeBackColor(value); }

    /// <summary>
    /// Defines the type of fill used for the background of a stroke.
    /// </summary>
    /// <remarks>
    /// <p>The default value is <see cref="Aspose.Words.Drawing.Core.LineFillType.Solid"/>.</p>
    /// </remarks>
    /*LineFillType*/int getLineFillType() { return mParent.getLineFillType(); }
    void setLineFillType(/*LineFillType*/int value) { mParent.setLineFillType(value); }

    private /*final*/ IStrokable mParent;

    private Fill mFill;

    private static final String ERROR_PRESET_TEXTURED = "Preset texture cannot be applied to Stroke.";
    private static final String ERROR_TEXTURE_ALIGNMENT = "TextureAlignment cannot be applied to Stroke.";
    private static final String ERROR_PATTERNED = "Pattern cannot be applied to Stroke.";
    private static final String INVALID_ACTION = "Object doesn't support this action.";
}

