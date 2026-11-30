// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Represents a container for the header or footer text of a section.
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
 * {@link com.aspose.words.HeaderFooter} can contain {@link com.aspose.words.Paragraph} and {@link com.aspose.words.Table} child nodes.
 * </p>
 * <p>
 * {@link com.aspose.words.HeaderFooter} is a section-level node and can only be a child of {@link com.aspose.words.Section}. There can only be one {@link com.aspose.words.HeaderFooter} of each {@link com.aspose.words.HeaderFooter#getHeaderFooterType()} in a {@link com.aspose.words.Section}.
 * </p>
 * <p>
 * If {@link com.aspose.words.Section} does not have a {@link com.aspose.words.HeaderFooter} of a specific type or the {@link com.aspose.words.HeaderFooter} has no child nodes, this header/footer is considered linked to the header/footer of the same type of the previous section in Microsoft Word.
 * </p>
 * <p>
 * When {@link com.aspose.words.HeaderFooter} contains at least one {@link com.aspose.words.Paragraph}, it is no longer considered linked to previous in Microsoft Word.
 * </p>
 * </p>
 */
public class HeaderFooter extends Story
{
    /**
     * Creates a new header or footer of the specified type.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@link com.aspose.words.HeaderFooter} is created, it belongs to the specified document, but is not yet part of the document and {@link com.aspose.words.Node#getParentNode()} is {@code null}.
     * </p>
     * <p>
     * To append {@link com.aspose.words.HeaderFooter} to a {@link com.aspose.words.Section} use {@link com.aspose.words.CompositeNode#insertAfter(com.aspose.words.Node, com.aspose.words.Node)}, {@link com.aspose.words.CompositeNode#insertBefore(com.aspose.words.Node, com.aspose.words.Node)}, or {@link com.aspose.words.Section#getHeadersFooters()} property and methods {@link com.aspose.words.NodeCollection#add(com.aspose.words.Node)}, {@link com.aspose.words.NodeCollection#insert(int, com.aspose.words.Node)}.
     * </p>
     * </p>
     *
     * @param doc The owner document.
     * @param headerFooterType A {@link com.aspose.words.HeaderFooter#getHeaderFooterType()} value that specifies the type of the header or footer. The value must be one of {@link com.aspose.words.HeaderFooterType} constants.
     */
    public HeaderFooter(DocumentBase doc, /*HeaderFooterType*/int headerFooterType)
    {
    	super(doc, WordUtil.headerFooterTypeToStoryType(headerFooterType));
	
    }

    /**
     * Returns {@link com.aspose.words.NodeType#HEADER_FOOTER}.
     *
     * @return {@link com.aspose.words.NodeType#HEADER_FOOTER}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.HEADER_FOOTER; }

    /**
     * Gets the parent section of this story.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * {@link com.aspose.words.HeaderFooter#getParentSection()} is equivalent to {@link com.aspose.words.Node#getParentNode()} casted to {@link com.aspose.words.Section}.
     * </p>
     * </p>
     *
     * @return The parent section of this story.
     */
    public Section getParentSection() { return (Section)getParentNode(); }

    /**
     * Gets the type of this header/footer.
     *
     * @return The type of this header/footer. The returned value is one of {@link com.aspose.words.HeaderFooterType} constants.
     */
    public /*HeaderFooterType*/int getHeaderFooterType() { return WordUtil.storyTypeToHeaderFooterType(super.getStoryType()); }

    /**
     * True if this {@link com.aspose.words.HeaderFooter} object is a header.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isHeader()
    { return
          (getHeaderFooterType() == HeaderFooterType.HEADER_PRIMARY) ||
          (getHeaderFooterType() == HeaderFooterType.HEADER_FIRST) ||
          (getHeaderFooterType() == HeaderFooterType.HEADER_EVEN);
    }

    /**
     * True if this header or footer is linked to the corresponding header or footer in the previous section.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default is {@code true}.
     * </p>
     * <p>
     * Note, when your link a header or footer, its contents is cleared.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isLinkedToPrevious()
    {
        //Header footer is linked to previous when it has no child nodes (or when it does not exist).
        return (!hasChildNodes());
    }
    /**
     * True if this header or footer is linked to the corresponding header or footer in the previous section.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default is {@code true}.
     * </p>
     * <p>
     * Note, when your link a header or footer, its contents is cleared.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void isLinkedToPrevious(boolean value)
    {
        if (value)
        {
            //If want to link to previous, just clear this header footer.
            removeAllChildren();
        }
        else
        {
            //If want to unlink from previous, need to have at least one paragraph.
            if (!hasChildNodes())
                appendChild(new Paragraph(getDocument()));
        }
    }

    /**
     * Accepts a visitor.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Enumerates over this node and all of its children. Each node calls a corresponding method on {@link com.aspose.words.DocumentVisitor}.
     * </p>
     * <p>
     * For more info see the Visitor design pattern.
     * </p>
     * </p>
     * <p>
     * Calls {@link com.aspose.words.DocumentVisitor#visitHeaderFooterStart(com.aspose.words.HeaderFooter)}, then calls {@link com.aspose.words.Node#accept(com.aspose.words.DocumentVisitor)} for all child nodes of the section and calls {@link com.aspose.words.DocumentVisitor#visitHeaderFooterEnd(com.aspose.words.HeaderFooter)} at the end.
     * </p>
     *
     * @param visitor The visitor that will visit the nodes.
     * @return True if all nodes were visited; false if {@link com.aspose.words.DocumentVisitor} stopped the operation before visiting all nodes.
     */
    public /*override*/ boolean accept(DocumentVisitor visitor) throws Exception
    {
        return acceptCore(visitor);
    }

    /**
     * Accepts a visitor for visiting the start of the header.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptStart(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitHeaderFooterStart(this);
    }

    /**
     * Accepts a visitor for visiting the end of the header.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptEnd(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitHeaderFooterEnd(this);
    }
}

