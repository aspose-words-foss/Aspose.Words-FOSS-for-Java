// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 24/01/2020 by Alexey Noskov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Allows to specify additional options when loading Pdf document into a {@link com.aspose.words.Document} object.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/specify-load-options/">
 * Specify Load Options
 * </a>
 *  documentation article.
 * </p>
 */
public class PdfLoadOptions extends LoadOptions
{
    /**
     * Gets the 0-based index of the first page to read. Default is 0.
     *
     * @return The 0-based index of the first page to read.
     */
    public int getPageIndex() { return mPageIndex; }
    /**
     * Sets the 0-based index of the first page to read. Default is 0.
     *
     * @param value The 0-based index of the first page to read.
     */
    public void setPageIndex(int value) { mPageIndex = value; }

    /**
     * Gets the number of pages to read. Default is MaxValue which means all pages of the document will be read.
     *
     * @return The number of pages to read.
     */
    public int getPageCount() { return mPageCount; }
    /**
     * Sets the number of pages to read. Default is MaxValue which means all pages of the document will be read.
     *
     * @param value The number of pages to read.
     */
    public void setPageCount(int value) { mPageCount = value; }

    /**
     * Gets the flag indicating whether images must be skipped while loading PDF document. Default is {@code false}.
     *
     * @return The flag indicating whether images must be skipped while loading PDF document.
     */
    public boolean getSkipPdfImages() { return mSkipPdfImages; }
    /**
     * Sets the flag indicating whether images must be skipped while loading PDF document. Default is {@code false}.
     *
     * @param value The flag indicating whether images must be skipped while loading PDF document.
     */
    public void setSkipPdfImages(boolean value) { mSkipPdfImages = value; }

    private int mPageCount = Integer.MAX_VALUE;
    private int mPageIndex;
    private boolean mSkipPdfImages;
}

