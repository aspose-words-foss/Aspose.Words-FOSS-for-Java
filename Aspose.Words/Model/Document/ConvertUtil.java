// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 05/04/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ConvertUtilCore;

/**
 * Provides helper functions to convert between various measurement units.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/convert-between-measurement-units/">
 * Convert Between Measurement Units
 * </a>
 *  documentation article.
 * </p>
 */
public /*static*/ class ConvertUtil
{
	/* Simulation of static class by using private constructor */
	private ConvertUtil()
	{}

    /**
     * <overloads>
     * Converts points to pixels.
     * </overloads>
     * Converts points to pixels at 96 dpi.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * 1 inch equals 72 points.
     * </p>
     *
     * @param points The value to convert.
     */
    public static double pointToPixel(double points)
    {
        return ConvertUtilCore.pointToPixel(points);
    }

    /**
     * Converts points to pixels at the specified pixel resolution.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * 1 inch equals 72 points.
     * </p>
     *
     * @param points The value to convert.
     * @param resolution The dpi (dots per inch) resolution.
     */
    public static double pointToPixel(double points, double resolution)
    {
        return ConvertUtilCore.pointToPixel(points, resolution);
    }
    
    /**
     * <overloads>
     * Converts pixels to points.
     * </overloads>
     * Converts pixels to points at 96 dpi.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * 1 inch equals 72 points.
     * </p>
     *
     * @param pixels The value to convert.
     */
    public static double pixelToPoint(double pixels)
    {
        return ConvertUtilCore.pixelToPoint(pixels);
    }

    /**
     * Converts pixels to points at the specified pixel resolution.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * 1 inch equals 72 points.
     * </p>
     *
     * @param pixels The value to convert.
     * @param resolution The dpi (dots per inch) resolution.
     */
    public static double pixelToPoint(double pixels, double resolution)
    {
        return ConvertUtilCore.pixelToPoint(pixels, resolution);
    }

    /**
     * Converts pixels from one resolution to another.
     *
     * @param pixels The value to convert.
     * @param oldDpi The current dpi (dots per inch) resolution.
     * @param newDpi The new dpi (dots per inch) resolution.
     */
    public static int pixelToNewDpi(double pixels, double oldDpi, double newDpi)
    {
        return ConvertUtilCore.pixelToNewDpi(pixels, oldDpi, newDpi);
    }

    /**
     * Converts inches to points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * 1 inch equals 72 points.
     * </p>
     *
     * @param inches The value to convert.
     */
    public static double inchToPoint(double inches)
    {
        return ConvertUtilCore.inchToPoint(inches);
    }

    /**
     * Converts points to inches.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * 1 inch equals 72 points.
     * </p>
     *
     * @param points The value to convert.
     */
    public static double pointToInch(double points)
    {
        return ConvertUtilCore.pointToInch(points);
    }

    /**
     * Converts millimeters to points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * 1 inch equals 25.4 millimeters. 1 inch equals 72 points.
     * </p>
     *
     * @param millimeters The value to convert.
     */
    public static double millimeterToPoint(double millimeters)
    {
        return ConvertUtilCore.mmToPoint(millimeters);
    }
}

