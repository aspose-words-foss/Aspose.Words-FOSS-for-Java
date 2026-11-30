// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 17/03/2015 by Vadim Polienko

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.IO.Stream;

import java.awt.image.BufferedImage;


/**
 * Public interface for barcode custom generator. Implementation should be provided by user.
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * Generator instance should be passed through the {@link com.aspose.words.FieldOptions#getBarcodeGenerator()} / {@link com.aspose.words.FieldOptions#setBarcodeGenerator(com.aspose.words.IBarcodeGenerator)} property.
 * </p>
 */
public interface IBarcodeGenerator
{
    /**
     * Generate barcode image using the set of parameters (for DisplayBarcode field).
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Supported image formats are Bmp, Emf, Gif, Jpeg, Png, Tiff, Wmf, Pict, Ico, WebP, Svg.
     * </p>
     *
     * @param parameters The set of parameters
     * @return Stream with image data representing generated barcode.
     */
    public BufferedImage getBarcodeImage(BarcodeParameters parameters) throws Exception;

    /**
     * Generate barcode image using the set of parameters (for old-fashioned Barcode field).
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Supported image formats are Bmp, Emf, Gif, Jpeg, Png, Tiff, Wmf, Pict, Ico, WebP, Svg.
     * </p>
     *
     * @param parameters The set of parameters
     * @return Stream with image data representing generated barcode.
     */
    public BufferedImage getOldBarcodeImage(BarcodeParameters parameters) throws Exception;
}

