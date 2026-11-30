// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Represents a container for the main text of a section.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/aspose-words-document-object-model/">
 * Aspose.Words Document Object Model (DOM)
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
 * {@link com.aspose.words.Body} can contain {@link com.aspose.words.Paragraph} and {@link com.aspose.words.Table} child nodes.
 * </p>
 * <p>
 * {@link com.aspose.words.Body} is a section-level node and can only be a child of {@link com.aspose.words.Section}. There can only be one {@link com.aspose.words.Body} in a {@link com.aspose.words.Section}.
 * </p>
 * <p>
 * A minimal valid {@link com.aspose.words.Body} needs to contain at least one {@link com.aspose.words.Paragraph}.
 * </p>
 * </p>
 */
public class Body extends Story
{
    /**
     * Initializes a new instance of the {@link com.aspose.words.Body} class.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@link com.aspose.words.Body} is created, it belongs to the specified document, but is not yet part of the document and {@link com.aspose.words.Node#getParentNode()} is {@code null}.
     * </p>
     * <p>
     * To append {@link com.aspose.words.Body} to a {@link com.aspose.words.Section} use {@link com.aspose.words.CompositeNode#appendChild(com.aspose.words.Node)} {@link com.aspose.words.CompositeNode#insertAfter(com.aspose.words.Node, com.aspose.words.Node)} or {@link com.aspose.words.CompositeNode#insertBefore(com.aspose.words.Node, com.aspose.words.Node)} methods.
     * </p>
     * </p>
     *
     * @param doc The owner document.
     */
    public Body(DocumentBase doc)
    {
    	super(doc, StoryType.MAIN_TEXT);
	
    }

    /**
     * Returns {@link com.aspose.words.NodeType#BODY}.
     *
     * @return {@link com.aspose.words.NodeType#BODY}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.BODY; }

    /**
     * Gets the parent section of this story.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * {@link com.aspose.words.Body#getParentSection()} is equivalent to {@link com.aspose.words.Node#getParentNode()} casted to {@link com.aspose.words.Section}.
     * </p>
     * </p>
     *
     * @return The parent section of this story.
     */
    public Section getParentSection() { return (Section)getParentNode(); }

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
     * Calls {@link com.aspose.words.DocumentVisitor#visitBodyStart(com.aspose.words.Body)}, then calls {@link com.aspose.words.Node#accept(com.aspose.words.DocumentVisitor)} for all child nodes of the section and calls {@link com.aspose.words.DocumentVisitor#visitBodyEnd(com.aspose.words.Body)} at the end.
     * </p>
     *
     * @param visitor The visitor that will visit the nodes.
     * @return True if all nodes were visited; false if {@link com.aspose.words.DocumentVisitor} stopped the operation before visiting all nodes.
     */
    public /*override*/ boolean accept(DocumentVisitor visitor) throws Exception
    {
        return acceptCore(visitor);
    }

    /// <summary>
    /// StructuredDocumentTag range nodes additionally can be inserted into Body.
    /// </summary>
    /*override*/ boolean canInsert(Node newChild)
    {
        if ((newChild.getNodeType() == NodeType.STRUCTURED_DOCUMENT_TAG_RANGE_START) ||
            (newChild.getNodeType() == NodeType.STRUCTURED_DOCUMENT_TAG_RANGE_END))
            return true;

        return super.canInsert(newChild);
    }

    /**
     * Accepts a visitor for visiting the start of the document's body.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptStart(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitBodyStart(this);
    }

    /**
     * Accepts a visitor for visiting the end of the document's body.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptEnd(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitBodyEnd(this);
    }

    /**
     * If the last child is not a paragraph, creates and appends one empty paragraph.
     */
    public void ensureMinimum()
    {
        // FIX 897 - A table cannot be a last element in a body.
        WordUtil.ensureNonEmptyStory(this);
    }
}

