// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 16/10/2006 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ImageSizeCore;
import com.aspose.ConvertUtilCore;



/**
 * Contains information about image size and resolution.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-images/">
 * Working with Images
 * </a>
 *  documentation article.
 * </p>
 *
 * @see com.aspose.words.ImageData#getImageSize()
 */
public class ImageSize
{
    /**
     * Initializes width and height to the given values in pixels. Initializes resolution to 96 dpi.
     *
     * @param widthPixels Width in pixels.
     * @param heightPixels Height in pixels.
     */
    public ImageSize(int widthPixels, int heightPixels)
    {
    	this(widthPixels, heightPixels, 96.0, 96.0);
	
    }

    /**
     * Initializes width, height and resolution to the given values.
     *
     * @param widthPixels Width in pixels.
     * @param heightPixels Height in pixels.
     * @param horizontalResolution Horizontal resolution in DPI.
     * @param verticalResolution Vertical resolution in DPI.
     */
    public ImageSize(int widthPixels, int heightPixels, double horizontalResolution, double verticalResolution)
    {
        mWidthPixels = widthPixels;
        mHeightPixels = heightPixels;
        mHorizontalResolution = horizontalResolution;
        mVerticalResolution = verticalResolution;
    }

    /// <summary>
    /// Creates an object from an internal image size object.
    /// </summary>
    ImageSize(ImageSizeCore core)
    {
        mWidthPixels = core.getWidth();
        mHeightPixels = core.getHeight();
        mHorizontalResolution = core.getHorizontalResolution();
        mVerticalResolution = core.getVerticalResolution();
    }

    /// <summary>
    /// Returns <c>true</c> if width and height are greater than zero.
    /// </summary>
    boolean isValid() { return (getWidthPixels() > 0) && (getHeightPixels() > 0); }


    /**
     * Gets the width of the image in pixels.
     *
     * @return The width of the image in pixels.
     */
    public int getWidthPixels() { return mWidthPixels; }

    /**
     * Gets the height of the image in pixels.
     *
     * @return The height of the image in pixels.
     */
    public int getHeightPixels() { return mHeightPixels; }

    /**
     * Gets the horizontal resolution in DPI.
     *
     * @return The horizontal resolution in DPI.
     */
    public double getHorizontalResolution() { return mHorizontalResolution; }

    /**
     * Gets the vertical resolution in DPI.
     *
     * @return The vertical resolution in DPI.
     */
    public double getVerticalResolution() { return mVerticalResolution; }
    
    /**
     * Gets the width of the image in points. 1 point is 1/72 inch.
     *
     * @return The width of the image in points.
     */
    public double getWidthPoints() { return ConvertUtil.pixelToPoint(mWidthPixels, mHorizontalResolution); }

    /**
     * Gets the height of the image in points. 1 point is 1/72 inch.
     *
     * @return The height of the image in points.
     */
    public double getHeightPoints() { return ConvertUtil.pixelToPoint(mHeightPixels, mVerticalResolution); }

    int getWidthTwips() { return ConvertUtilCore.pixelToTwip(mWidthPixels, mHorizontalResolution); }

    int getHeightTwips() { return ConvertUtilCore.pixelToTwip(mHeightPixels, mVerticalResolution); }

    private /*final*/ int mWidthPixels;
    private /*final*/ int mHeightPixels;
    private /*final*/ double mHorizontalResolution;
    private /*final*/ double mVerticalResolution;
}

