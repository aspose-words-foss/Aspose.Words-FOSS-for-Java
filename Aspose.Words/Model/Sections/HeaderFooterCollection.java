// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 19/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Collections.msArrayList;


/**
 * Provides typed access to {@link com.aspose.words.HeaderFooter} nodes of a {@link com.aspose.words.Section}.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-headers-and-footers/">
 * Working with Headers and Footers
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
 * There can be maximum of one {@link com.aspose.words.HeaderFooter}
 * </p>
 *  of each {@link com.aspose.words.HeaderFooterType} per {@link com.aspose.words.Section}.
 * <p>
 * {@link com.aspose.words.HeaderFooter} objects can occur in any order in the collection.
 * </p>
 * </p>
 */
public class HeaderFooterCollection extends NodeCollection<HeaderFooter>
{
    HeaderFooterCollection(CompositeNode parent)
    {
    	super(parent, NodeType.HEADER_FOOTER, false);
	
        setParentSection((Section)parent);
    }

    /**
     * Retrieves a {@link com.aspose.words.HeaderFooter} at the given index.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The index is zero-based.
     * </p>
     * <p>
     * Negative indexes are allowed and indicate access from the back of the collection. For example -1 means the last item, -2 means the second before last and so on.
     * </p>
     * <p>
     * If index is greater than or equal to the number of items in the list, this returns a null reference.
     * </p>
     * <p>
     * If index is negative and its absolute value is greater than the number of items in the list, this returns a null reference.
     * </p>
     * </p>
     *
     * @param index An index into the collection.
     * @return The corresponding {@link com.aspose.words.HeaderFooter} value.
     */
    public /*new*/ HeaderFooter get(int index) { return (HeaderFooter)super.get(index); }

    /**
     * Retrieves a {@link com.aspose.words.HeaderFooter} of the specified type.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Returns {@code null} if the header/footer of the specified type is not found.
     * </p>
     *
     * @param headerFooterType A {@link com.aspose.words.HeaderFooterType} value that specifies the type of the header/footer to retrieve. The value must be one of {@link com.aspose.words.HeaderFooterType} constants.
     * @return The corresponding {@link com.aspose.words.HeaderFooter} value.
     */
    public HeaderFooter getByHeaderFooterType(/*HeaderFooterType*/int headerFooterType)
    {
        for (HeaderFooter headerFooter : (Iterable<HeaderFooter>) this)
        {
            if (headerFooter.getHeaderFooterType() == headerFooterType)
                return headerFooter;
        }
        return null;
    }


    /**
     * Links or unlinks all headers and footers to the corresponding headers and footers in the previous section.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If any of the headers or footers do not exist, creates them automatically.
     * </p>
     * </p>
     *
     * @param isLinkToPrevious {@code true} to link the headers and footers to the previous section; {@code false} to unlink them.
     */
    public void linkToPrevious(boolean isLinkToPrevious)
    {
        linkToPrevious(HeaderFooterType.HEADER_PRIMARY, isLinkToPrevious);
        linkToPrevious(HeaderFooterType.HEADER_FIRST, isLinkToPrevious);
        linkToPrevious(HeaderFooterType.HEADER_EVEN, isLinkToPrevious);
        linkToPrevious(HeaderFooterType.FOOTER_PRIMARY, isLinkToPrevious);
        linkToPrevious(HeaderFooterType.FOOTER_FIRST, isLinkToPrevious);
        linkToPrevious(HeaderFooterType.FOOTER_EVEN, isLinkToPrevious);
    }

    /**
     * Links or unlinks the specified header or footer to the corresponding header or footer in the previous section.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If the header or footer of the specified type does not exist, creates it automatically.
     * </p>
     * </p>
     *
     * @param headerFooterType A {@link com.aspose.words.HeaderFooterType} value that specifies the header or footer to link/unlink. The value must be one of {@link com.aspose.words.HeaderFooterType} constants.
     * @param isLinkToPrevious {@code true} to link the header or footer to the previous section; {@code false} to unlink.
     */
    public void linkToPrevious(/*HeaderFooterType*/int headerFooterType, boolean isLinkToPrevious)
    {
        HeaderFooter headerFooter = this.getByHeaderFooterType(headerFooterType);
        if (headerFooter == null)
        {
            headerFooter = new HeaderFooter(((INodeCollection)this).getContainer().getDocument(), headerFooterType);
            add(headerFooter);
        }

        headerFooter.isLinkedToPrevious(isLinkToPrevious);
    }

    /**
     * Copies all {@code HeaderFooter} s from the collection to a new array of {@code HeaderFooter} s.
     *
     * @return An array of {@code HeaderFooter} s.
     */
    public /*new*/ HeaderFooter[] toArray()
    {
        return msArrayList.toArray(this.<HeaderFooter>toList(), new HeaderFooter[0]);
    }

    /// <summary>
    /// Returns true, if collection has any of the Headers.
    /// </summary>
    boolean hasHeaders()
    {
        for (HeaderFooter headerFooter : (Iterable<HeaderFooter>) this)
        {
            if (headerFooter.isHeader())
                return true;
        }

        return false;
    }

    /// <summary>
    /// Returns true, if collection has any of the Footers.
    /// </summary>
    boolean hasFooters()
    {
        for (HeaderFooter headerFooter : (Iterable<HeaderFooter>) this)
        {
            if (!headerFooter.isHeader())
                return true;
        }

        return false;
    }

    /// <summary>
    /// Gets a parent section.
    /// </summary>
    Section getParentSection() { return mParentSection; }; private void setParentSection(Section value) { mParentSection = value; };

    private Section mParentSection;
}

