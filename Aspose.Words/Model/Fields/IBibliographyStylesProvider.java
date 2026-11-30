// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 08/06/2023 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.IO.Stream;


/**
 * Implement this interface to provide bibliography style for the {@link com.aspose.words.FieldBibliography} and {@link com.aspose.words.FieldCitation} fields when they're updated.
 */
public interface IBibliographyStylesProvider
{
    /**
     * Returns bibliography style.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The implementation should return {@code null} to indicate that the MS Word version of specified style should be used.
     * </p>
     *
     * @param styleFileName The bibliography style file name.
     * @return The {@link java.io.InputStream} with bibliography style XSLT stylesheet.
     */
    public java.io.InputStream getStyle(String styleFileName) throws Exception;
}

