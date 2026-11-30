// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 26/08/2020 by Dmitry Burov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.Iterator;


/**
 * Describes a random set of pages.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/programming-with-documents/">
 * Programming with Documents
 * </a>
 *  documentation article.
 * </p>
 */
public final class PageSet implements Iterable<Integer>
{
    /**
     * Gets a set with all the pages of the document in their original order.
     *
     * @return A set with all the pages of the document in their original order.
     */
    public static PageSet getAll() { return new PageSet(PageParity.ANY, new PageRange(0, Integer.MAX_VALUE)); }

    /**
     * Gets a set with all the even pages of the document in their original order.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Even pages have odd indices since page indices are zero-based.
     * </p>
     *
     * @return A set with all the even pages of the document in their original order.
     */
    public static PageSet getEven() { return new PageSet(PageParity.EVEN, new PageRange(0, Integer.MAX_VALUE)); }

    /**
     * Gets a set with all the odd pages of the document in their original order.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Odd pages have even indices since page indices are zero-based.
     * </p>
     *
     * @return A set with all the odd pages of the document in their original order.
     */
    public static PageSet getOdd() { return new PageSet(PageParity.ODD, new PageRange(0, Integer.MAX_VALUE)); }

    /**
     * Creates an one-page set based on exact page index.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If a page is encountered that is not in the document, an exception will be thrown during rendering. <b>Integer.MAX_VALUE</b> means the last page in the document.
     * </p>
     *
     * @param page Zero-based index of the page.
     */
    public PageSet(int page)
    {
        mSet = new PageSetOnPages(new int[] { page });
    }

    /**
     * Creates a page set based on exact page indices.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If a page is encountered that is not in the document, an exception will be thrown during rendering. <b>Integer.MAX_VALUE</b> means the last page in the document.
     * </p>
     *
     * @param pages Zero-based indices of pages.
     */
    public PageSet(/*params*/ int... pages)
    {
        mSet = new PageSetOnPages(pages);
    }

    /**
     * Creates a page set based on ranges.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If a range is encountered that starts after the last page in the document, an exception will be thrown during rendering. All ranges that end after the last page are truncated to fit in the document.
     * </p>
     *
     * @param ranges Array of page ranges.
     */
    public PageSet(/*params*/ PageRange... ranges)
    {
    	this(PageParity.ANY, ranges);
	
    }

    public Iterator<Integer> iterator()
    {
        return mSet.iterator(Integer.MAX_VALUE - 1);
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /// <summary>
    /// Creates a page set based on the page numbers and page ranges, separated by commas.
    /// For example, "3, 5-8" includes page 3 and pages 5 through 8.
    /// </summary>
    /// <param name="pages">String description of pages and page ranges</param>
    /// <remarks>
    /// If a range or a page is encountered that starts after the last page in the document, 
    /// an exception will be thrown during rendering.
    /// All ranges that end after the last page are truncated to fit in the document.
    /// </remarks>
    PageSet(String pages)
    {
        mSet = pages.contains("-")
            ? new PageSetOnRanges(pages)
            : (PageSetBase)new PageSetOnPages(pages);
    }

    /// <summary>
    /// Creates a page set based on ranges.
    /// </summary>
    /// <param name="parity">Parity of pages to select.</param>
    /// <param name="ranges">Array of page ranges</param>
    /// <remarks>
    /// Even pages have odd indices and vice versa, since page indices are zero-based.
    /// </remarks>
    PageSet(/*PageParity*/int parity, /*params*/ PageRange... ranges)
    {
        mSet = new PageSetOnRanges(parity, ranges);
    }

    /// <summary>
    /// Internal implementation of page set.
    /// </summary>
    /// <remarks>
    /// Using this wrapping since we decided to hide all the methods,
    /// including enumerator interface, from the public API.
    /// </remarks>
    PageSetBase getCore() { return mSet; }

    private /*final*/ PageSetBase mSet;
}

