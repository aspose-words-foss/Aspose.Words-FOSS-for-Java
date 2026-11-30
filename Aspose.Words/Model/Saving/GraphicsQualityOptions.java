// Copyright (c) 2001-2022 Aspose Pty Ltd. All Rights Reserved.

package com.aspose.words;


import java.awt.*;

/**
 * Allows to specify additional <b>java.awt.RenderingHints</b>.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/save-a-document/">
 * Save a Document
 * </a>
 *  documentation article.
 * </p>
 * <javaMember type="method">
 * Gets current <b>java.awt.RenderingHints</b> to view or to add new hints.
 * </javaMember>
 * <javaMember type="method">
 * Overwrites current <b>java.awt.RenderingHints</b>.
 * </javaMember>
 */
// [JavaManual("Platform-specific implementation.")]
public class GraphicsQualityOptions
{

    /// <summary>
    /// Gets the preferences for the rendering algorithms.
    /// </summary>
    public RenderingHints getRenderingHints()
    {
        if (mRenderingHints == null)
            mRenderingHints = new RenderingHints(null);

        return mRenderingHints;
    }

    /// <summary>
    /// Sets the value of a single preference for the rendering algorithms.
    /// </summary>
    public void setRenderingHints(RenderingHints renderingHints)
    {
        mRenderingHints = renderingHints;
    }

    private RenderingHints mRenderingHints;

    /**
     * Gets a flag indicating whether WrapMode is TileFlipXY.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     *  The {@link WrapMode} specifies how a texture or gradient is tiled when it is smaller than the area being filled.
     * </p>
     * <p>
     * By default uses {@link WrapMode#TILE} (specifies tiling without flipping). This causes inaccurate rendering of the scaled image(with high resolution).
     * </p>
     * <p>
     * This property allows to switch WrapMode to {@link WrapMode#TILE_FLIP_XY} (specifies that tiles are flipped horizontally as you move along a row and flipped vertically as you move along a column).
     * </p>
     * </p>
     *
     * @return A flag indicating whether WrapMode is TileFlipXY.
     */
    public boolean getUseTileFlipMode() { return mUseTileFlipMode; };
    /**
     * Sets a flag indicating whether WrapMode is TileFlipXY.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     *  The {@link WrapMode} specifies how a texture or gradient is tiled when it is smaller than the area being filled.
     * </p>
     * <p>
     * By default uses {@link WrapMode#TILE} (specifies tiling without flipping). This causes inaccurate rendering of the scaled image(with high resolution).
     * </p>
     * <p>
     * This property allows to switch WrapMode to {@link WrapMode#TILE_FLIP_XY} (specifies that tiles are flipped horizontally as you move along a row and flipped vertically as you move along a column).
     * </p>
     * </p>
     *
     * @param value A flag indicating whether WrapMode is TileFlipXY.
     */
    public void setUseTileFlipMode(boolean value) { mUseTileFlipMode = value; };

    private boolean mUseTileFlipMode;
}

