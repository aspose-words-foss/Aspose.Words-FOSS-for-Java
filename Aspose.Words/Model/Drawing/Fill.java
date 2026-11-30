// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 28/11/2019 by Ilya Navrotskiy

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.awt.Color;
import com.aspose.ms.System.IO.File;
import com.aspose.ms.System.IO.Stream;
import com.aspose.StreamUtil;
import com.aspose.ArgumentUtil;


/**
 * Represents fill formatting for an object.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-graphic-elements/">
 * Working with Graphic Elements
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
 * Use the {@link com.aspose.words.ShapeBase#getFill()} or {@link com.aspose.words.Font#getFill()} property to access fill properties of an object. You do not create instances of the {@link com.aspose.words.Fill} class directly.
 * </p>
 * </p>
 */
public class Fill
{
    /// <summary>
    /// Creates FillFormat object with a specified parent.
    /// </summary>
    Fill(IFillable parent)
    {
        mParent = parent;
    }

    /**
     * Sets the fill to a uniform color.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Use this method to convert any of the fills back to solid fill.
     * </p>
     */
    public void solid()
    {
        mParent.solid();
    }

    /**
     * Sets the fill to a specified uniform color.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Use this method to convert any of the fills back to solid fill.
     * </p>
     */
    public void solid(Color color)
    {
        mParent.solid();
        mParent.setFillableForeColor(color);
    }

    /**
     * Sets the fill to a preset texture.
     *
     * @param presetTexture {@link com.aspose.words.PresetTexture} The value must be one of {@link com.aspose.words.PresetTexture} constants.
     */
    public void presetTextured(/*PresetTexture*/int presetTexture)
    {
        if (presetTexture == PresetTexture.NONE)
            throw new IllegalArgumentException("PresetTexture.None cannot be applied directly.");
        mParent.presetTextured(presetTexture);
    }

    /**
     * Sets the specified fill to a pattern.
     *
     * @param patternType {@link com.aspose.words.PatternType} The value must be one of {@link com.aspose.words.PatternType} constants.
     */
    public void patterned(/*PatternType*/int patternType)
    {
        if (patternType == PatternType.NONE)
            throw new IllegalArgumentException(ERROR_PATTERNED);

        mParent.patterned(patternType);
    }

    /**
     * Sets the specified fill to a pattern.
     *
     * @param patternType {@link com.aspose.words.PatternType} The value must be one of {@link com.aspose.words.PatternType} constants.
     * @param foreColor The color of the foreground fill.
     * @param backColor The color of the background fill.
     */
    public void patterned(/*PatternType*/int patternType, Color foreColor, Color backColor)
    {
        patterned(patternType);
        mParent.setFillableForeColor(foreColor);
        mParent.setFillableBackColor(backColor);
    }

    /**
     * Sets the specified fill to a one-color gradient.
     *
     * @param style The gradient style {@link com.aspose.words.GradientStyle} The value must be one of {@link com.aspose.words.GradientStyle} constants.
     * @param variant The gradient variant {@link com.aspose.words.GradientVariant} The value must be one of {@link com.aspose.words.GradientVariant} constants.
     * @param degree The gradient degree. Can be a value from 0.0 (dark) to 1.0 (light).
     */
    public void oneColorGradient(/*GradientStyle*/int style, /*GradientVariant*/int variant, double degree)
    {
        mParent.oneColorGradient(style, variant, degree);
    }

    /**
     * Sets the specified fill to a one-color gradient using the specified color.
     *
     * @param color The color to build the gradient.
     * @param style The gradient style {@link com.aspose.words.GradientStyle} The value must be one of {@link com.aspose.words.GradientStyle} constants.
     * @param variant The gradient variant {@link com.aspose.words.GradientVariant} The value must be one of {@link com.aspose.words.GradientVariant} constants.
     * @param degree The gradient degree. Can be a value from 0.0 (dark) to 1.0 (light).
     */
    public void oneColorGradient(Color color, /*GradientStyle*/int style, /*GradientVariant*/int variant, double degree)
    {
        // Generate a simple gradient so that the mParent.FillableForeColor property can be set. Otherwise its value
        // may be not stored.
        mParent.oneColorGradient(style, GradientVariant.VARIANT_1, degree);

        mParent.setFillableForeColor(color);

        // Generate the final gradient.
        mParent.oneColorGradient(style, variant, degree);
    }

    /**
     * Sets the specified fill to a two-color gradient.
     *
     * @param style The gradient style {@link com.aspose.words.GradientStyle}. The value must be one of {@link com.aspose.words.GradientStyle} constants.
     * @param variant The gradient variant {@link com.aspose.words.GradientVariant} The value must be one of {@link com.aspose.words.GradientVariant} constants.
     */
    public void twoColorGradient(/*GradientStyle*/int style, /*GradientVariant*/int variant)
    {
        mParent.twoColorGradient(style, variant);
    }

    /**
     * Sets the specified fill to a two-color gradient.
     *
     * @param color1 The first color to build the gradient.
     * @param color2 The second color to build the gradient.
     * @param style The gradient style {@link com.aspose.words.GradientStyle}. The value must be one of {@link com.aspose.words.GradientStyle} constants.
     * @param variant The gradient variant {@link com.aspose.words.GradientVariant} The value must be one of {@link com.aspose.words.GradientVariant} constants.
     */
    public void twoColorGradient(Color color1, Color color2, /*GradientStyle*/int style, /*GradientVariant*/int variant)
    {
        // Generate a simple gradient so that the mParent.FillableForeColor and mParent.FillableBackColor properties
        // can be set. Otherwise their values may be not stored.
        mParent.twoColorGradient(style, GradientVariant.VARIANT_1);

        mParent.setFillableForeColor(color1);
        mParent.setFillableBackColor(color2);

        // Generate the final gradient.
        mParent.twoColorGradient(style, variant);
    }

    /**
     * Changes the fill type to single image.
     *
     * @param fileName The path to the image file.
     */
    public void setImage(String fileName) throws Exception
    {
        byte[] imageBytes = File.readAllBytes(fileName);
        mParent.setImage(imageBytes);
    }

    /// <summary>
    /// Changes the fill type to single image.
    /// </summary>
    /// <param name="stream">The stream that contains the image bytes.</param>
    /// <javaName>void setImage(java.io.InputStream stream)</javaName>
    //JAVA: method is internalized
	void setImageInternal(Stream stream) throws Exception
    {
        byte[] imageBytes = new byte[(int)stream.getLength()];
        StreamUtil.read(stream, imageBytes, 0, (int)stream.getLength());
        mParent.setImage(imageBytes);
    }

	//JAVA-added public wrapper for internalized method
	/**
	 * Changes the fill type to single image.
	 *
	 * @param stream The stream that contains the image bytes.
	 */
	public void setImage(java.io.InputStream stream) throws Exception
	{
		setImageInternal(Stream.fromJavaInputStream(stream));
	}

    /**
     * Changes the fill type to single image.
     *
     * @param imageBytes The image bytes array.
     */
    public void setImage(byte[] imageBytes)
    {
        mParent.setImage(imageBytes);
    }

    /**
     * Gets a {@link com.aspose.words.PresetTexture} for the fill.
     *
     * @return A {@link com.aspose.words.PresetTexture} for the fill. The returned value is one of {@link com.aspose.words.PresetTexture} constants.
     */
    public /*PresetTexture*/int getPresetTexture() throws Exception { return mParent.getPresetTexture(); }

    /**
     * Gets a {@link com.aspose.words.PatternType} for the fill.
     *
     * @return A {@link com.aspose.words.PatternType} for the fill. The returned value is one of {@link com.aspose.words.PatternType} constants.
     */
    public /*PatternType*/int getPattern() throws Exception { return mParent.getPatternType(); }

    /**
     * Gets the alignment for tile texture fill.
     *
     * @return The alignment for tile texture fill. The returned value is one of {@link com.aspose.words.TextureAlignment} constants.
     */
    public /*TextureAlignment*/int getTextureAlignment() { return mParent.getTextureAlignment(); }
    /**
     * Sets the alignment for tile texture fill.
     *
     * @param value The alignment for tile texture fill. The value must be one of {@link com.aspose.words.TextureAlignment} constants.
     */
    public void setTextureAlignment(/*TextureAlignment*/int value) { mParent.setTextureAlignment(value); }

    //>>>>>>>> #region  The public properties of old Fill object for compatibility.
    /**
     * Gets a Color object that represents the foreground color for the fill.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * This property preserves the alpha component of the {@link java.awt.Color}, unlike the {@link com.aspose.words.Fill#getForeColor()} / {@link com.aspose.words.Fill#setForeColor(java.awt.Color)} property, which resets it to fully opaque color.
     * </p>
     *
     * @return A Color object that represents the foreground color for the fill.
     */
    public Color getColor() { return mParent.getFilledColor(); }
    /**
     * Sets a Color object that represents the foreground color for the fill.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * This property preserves the alpha component of the {@link java.awt.Color}, unlike the {@link com.aspose.words.Fill#getForeColor()} / {@link com.aspose.words.Fill#setForeColor(java.awt.Color)} property, which resets it to fully opaque color.
     * </p>
     *
     * @param value A Color object that represents the foreground color for the fill.
     */
    public void setColor(Color value) { mParent.setFilledColor(value); }

    /**
     * Gets the degree of opacity of the specified fill as a value between 0.0 (clear) and 1.0 (opaque).
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * This property is the opposite of property {@link com.aspose.words.Fill#getTransparency()} / {@link com.aspose.words.Fill#setTransparency(double)}.
     * </p>
     *
     * @return The degree of opacity of the specified fill as a value between 0.0 (clear) and 1.0 (opaque).
     */
    public double getOpacity() { return mParent.getOldOpacity(); }
    /**
     * Sets the degree of opacity of the specified fill as a value between 0.0 (clear) and 1.0 (opaque).
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * This property is the opposite of property {@link com.aspose.words.Fill#getTransparency()} / {@link com.aspose.words.Fill#setTransparency(double)}.
     * </p>
     *
     * @param value The degree of opacity of the specified fill as a value between 0.0 (clear) and 1.0 (opaque).
     */
    public void setOpacity(double value)
    {
        ArgumentUtil.checkRangeInclusive(value, 0.0, 1.0, "Opacity");
        mParent.setOldOpacity(value);
    }

    /**
     * Gets the raw bytes of the fill texture or pattern.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code null}.
     * </p>
     * </p>
     *
     * @return The raw bytes of the fill texture or pattern.
     */
    public byte[] getImageBytes() throws Exception { return mParent.getFillableImageBytes(); }

    //<<<<<<<< #endregion 

    /**
     * Gets a Color object that represents the foreground color for the fill.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     *  This property resets the alpha component of the {@link java.awt.Color} to fully opaque color unlike the {@link com.aspose.words.Fill#getColor()} / {@link com.aspose.words.Fill#setColor(java.awt.Color)} property, which preserves it.
     * </p>
     *
     * @return A Color object that represents the foreground color for the fill.
     */
    public Color getForeColor() { return mParent.getFillableForeColor(); }
    /**
     * Sets a Color object that represents the foreground color for the fill.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     *  This property resets the alpha component of the {@link java.awt.Color} to fully opaque color unlike the {@link com.aspose.words.Fill#getColor()} / {@link com.aspose.words.Fill#setColor(java.awt.Color)} property, which preserves it.
     * </p>
     *
     * @param value A Color object that represents the foreground color for the fill.
     */
    public void setForeColor(Color value) { mParent.setFillableForeColor(value); }

    /**
     * Gets a Color object that represents the base foreground color for the fill without any modifiers.
     *
     * @return A Color object that represents the base foreground color for the fill without any modifiers.
     */
    public Color getBaseForeColor() { return mParent.getFillableBaseForeColor(); }

    /**
     * Gets a Color object that represents the background color for the fill.
     *
     * @return A Color object that represents the background color for the fill.
     */
    public Color getBackColor() { return mParent.getFillableBackColor(); }
    /**
     * Sets a Color object that represents the background color for the fill.
     *
     * @param value A Color object that represents the background color for the fill.
     */
    public void setBackColor(Color value) { mParent.setFillableBackColor(value); }

    /**
     * Gets a ThemeColor object that represents the foreground color for the fill.
     *
     * @return A ThemeColor object that represents the foreground color for the fill. The returned value is one of {@link com.aspose.words.ThemeColor} constants.
     */
    public /*ThemeColor*/int getForeThemeColor() throws Exception { return mParent.getFillableForeThemeColor(); }
    /**
     * Sets a ThemeColor object that represents the foreground color for the fill.
     *
     * @param value A ThemeColor object that represents the foreground color for the fill. The value must be one of {@link com.aspose.words.ThemeColor} constants.
     */
    public void setForeThemeColor(/*ThemeColor*/int value) throws Exception { mParent.setFillableForeThemeColor(value); }

    /**
     * Gets a ThemeColor object that represents the background color for the fill.
     *
     * @return A ThemeColor object that represents the background color for the fill. The returned value is one of {@link com.aspose.words.ThemeColor} constants.
     */
    public /*ThemeColor*/int getBackThemeColor() throws Exception { return mParent.getFillableBackThemeColor(); }
    /**
     * Sets a ThemeColor object that represents the background color for the fill.
     *
     * @param value A ThemeColor object that represents the background color for the fill. The value must be one of {@link com.aspose.words.ThemeColor} constants.
     */
    public void setBackThemeColor(/*ThemeColor*/int value) throws Exception { mParent.setFillableBackThemeColor(value); }

    /**
     * Gets a double value that lightens or darkens the foreground color.
     *
     * @throws java.lang.IllegalArgumentException Throw if set this property to a value less than -1 or more than 1.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The allowed values are in the range from -1 (the darkest) to 1 (the lightest) for this property.
     * </p>
     * <p>
     * Zero (0) is neutral.
     * </p>
     * </p>
     * @return A double value that lightens or darkens the foreground color.
     */
    public double getForeTintAndShade() { return mParent.getFillableForeTintAndShade(); }
    /**
     * Sets a double value that lightens or darkens the foreground color.
     *
     * @throws java.lang.IllegalArgumentException Throw if set this property to a value less than -1 or more than 1.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The allowed values are in the range from -1 (the darkest) to 1 (the lightest) for this property.
     * </p>
     * <p>
     * Zero (0) is neutral.
     * </p>
     * </p>
     * @param value A double value that lightens or darkens the foreground color.
     */
    public void setForeTintAndShade(double value) { mParent.setFillableForeTintAndShade(value); }

    /**
     * Gets a double value that lightens or darkens the background color.
     *
     * @throws java.lang.IllegalArgumentException Throw if set this property to a value less than -1 or more than 1.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The allowed values are in the range from -1 (the darkest) to 1 (the lightest) for this property.
     * </p>
     * <p>
     * Zero (0) is neutral.
     * </p>
     * </p>
     * @return A double value that lightens or darkens the background color.
     */
    public double getBackTintAndShade() { return mParent.getFillableBackTintAndShade(); }
    /**
     * Sets a double value that lightens or darkens the background color.
     *
     * @throws java.lang.IllegalArgumentException Throw if set this property to a value less than -1 or more than 1.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The allowed values are in the range from -1 (the darkest) to 1 (the lightest) for this property.
     * </p>
     * <p>
     * Zero (0) is neutral.
     * </p>
     * </p>
     * @param value A double value that lightens or darkens the background color.
     */
    public void setBackTintAndShade(double value) { mParent.setFillableBackTintAndShade(value); }

    /**
     * Gets value that is {@code true} if the formatting applied to this instance, is visible.
     *
     * @return Value that is {@code true} if the formatting applied to this instance, is visible.
     */
    public boolean getVisible() { return mParent.getFillableVisible(); }
    /**
     * Sets value that is {@code true} if the formatting applied to this instance, is visible.
     *
     * @param value Value that is {@code true} if the formatting applied to this instance, is visible.
     */
    public void setVisible(boolean value) { mParent.setFillableVisible(value); }

    /**
     * Gets the degree of transparency of the specified fill as a value between 0.0 (opaque) and 1.0 (clear).
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * This property is the opposite of property {@link com.aspose.words.Fill#getOpacity()} / {@link com.aspose.words.Fill#setOpacity(double)}.
     * </p>
     *
     * @return The degree of transparency of the specified fill as a value between 0.0 (opaque) and 1.0 (clear).
     */
    public double getTransparency() { return mParent.getFillableTransparency(); }
    /**
     * Sets the degree of transparency of the specified fill as a value between 0.0 (opaque) and 1.0 (clear).
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * This property is the opposite of property {@link com.aspose.words.Fill#getOpacity()} / {@link com.aspose.words.Fill#setOpacity(double)}.
     * </p>
     *
     * @param value The degree of transparency of the specified fill as a value between 0.0 (opaque) and 1.0 (clear).
     */
    public void setTransparency(double value)
    {
        ArgumentUtil.checkRangeInclusive(value, 0.0, 1.0, "Transparency");
        mParent.setFillableTransparency(value);
    }

    /**
     * Gets whether the fill rotates with the specified object.
     *
     * @return Whether the fill rotates with the specified object.
     */
    public boolean getRotateWithObject() { return mParent.getRotateWithObject(); }
    /**
     * Sets whether the fill rotates with the specified object.
     *
     * @param value Whether the fill rotates with the specified object.
     */
    public void setRotateWithObject(boolean value) { mParent.setRotateWithObject(value); }

    /**
     * Gets a fill type.
     *
     * @return A fill type. The returned value is one of {@link com.aspose.words.FillType} constants.
     */
    public /*FillType*/int getFillType()
    {
        if (!mParent.getFillableVisible())
            return FillType.SOLID;

        switch (mParent.getFillType())
        {
            case FillTypeCore.SOLID:
                return FillType.SOLID;
            case FillTypeCore.PATTERN:
                return FillType.PATTERNED;
            case FillTypeCore.TEXTURE:
                return FillType.TEXTURED;
            case FillTypeCore.PICTURE:
                return FillType.PICTURE;
            case FillTypeCore.SHADE:
            case FillTypeCore.SHADE_CENTER:
            case FillTypeCore.SHADE_SHAPE:
            case FillTypeCore.SHADE_SCALE:
            case FillTypeCore.SHADE_TITLE:
            case FillTypeCore.SHADE_UNSCALE:
                return FillType.GRADIENT;
            case FillTypeCore.BACKGROUND:
                return FillType.BACKGROUND;
            default:
                throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "FillType");
        }
    }

    /**
     * Gets the angle of the gradient fill.
     *
     * @return The angle of the gradient fill.
     */
    public double getGradientAngle()
    { return mParent.getGradientAngle(); }
    /**
     * Sets the angle of the gradient fill.
     *
     * @param value The angle of the gradient fill.
     */
    public void setGradientAngle(double value) { mParent.setGradientAngle(value); }

    /**
     * Gets the gradient variant {@link com.aspose.words.GradientVariant} for the fill.
     *
     * @return The gradient variant {@link com.aspose.words.GradientVariant} for the fill. The returned value is one of {@link com.aspose.words.GradientVariant} constants.
     */
    public /*GradientVariant*/int getGradientVariant() { return mParent.getGradientVariant(); }

    /**
     * Gets the gradient style {@link com.aspose.words.GradientStyle} for the fill.
     *
     * @return The gradient style {@link com.aspose.words.GradientStyle} for the fill. The returned value is one of {@link com.aspose.words.GradientStyle} constants.
     */
    public /*GradientStyle*/int getGradientStyle() { return mParent.getGradientStyle(); }

    /**
     * Gets a collection of {@link com.aspose.words.GradientStop} objects for the fill.
     *
     * @return A collection of {@link com.aspose.words.GradientStop} objects for the fill.
     */
    public GradientStopCollection getGradientStops() { return mParent.getGradientStops(); }

    /// <summary>
    /// The parent object.
    /// </summary>
    private /*final*/ IFillable mParent;

    private static final String ERROR_PATTERNED = "PatternType.None cannot be applied directly.";
}

