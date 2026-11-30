// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 21/02/2010 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Denotes the start of a region of text that has a comment associated with it.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-comments/">
 * Working with Comments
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
 * To create a comment anchored to a region of text, you need to create a {@link com.aspose.words.Comment} and then create {@link com.aspose.words.CommentRangeStart} and {@link com.aspose.words.CommentRangeEnd} and set their identifiers to the same {@link com.aspose.words.Comment#getId()} / {@link com.aspose.words.Comment#setId(int)} value.
 * </p>
 * <p>
 * {@link com.aspose.words.CommentRangeStart} is an inline-level node and can only be a child of {@link com.aspose.words.Paragraph}.
 * </p>
 * </p>
 *
 * @see com.aspose.words.Comment
 * @see com.aspose.words.CommentRangeEnd
 */
public final class CommentRangeStart extends Node implements IDisplaceableByCustomXml, INodeWithAnnotationId
{
    /**
     * Initializes a new instance of this class.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@link com.aspose.words.CommentRangeStart} is created, it belongs to the specified document, but is not yet part of the document and {@link com.aspose.words.Node#getParentNode()} is {@code null}.
     * </p>
     * <p>
     * To append a {@link com.aspose.words.CommentRangeStart} to the document use InsertAfter or InsertBefore on the paragraph where you want the comment inserted.
     * </p>
     * </p>
     *
     * @param doc The owner document.
     * @param id The comment identifier to which this object is linked.
     */
    public CommentRangeStart(DocumentBase doc, int id)
    {
    	super(doc);
	
        mId = id;
    }

    /**
     * Specifies the identifier of the comment to which this region is linked.
     *
     * @return The corresponding {@code int} value.
     */
    public int getId() { return mId; }
    /**
     * Specifies the identifier of the comment to which this region is linked.
     *
     * @param value The corresponding {@code int} value.
     */
    public void setId(int value) { mId = value; }

    /// <summary>
    /// Specifies that placement of the comment range node is directly linked with the location of the physical
    /// presentation of a custom XML element in the document.
    /// </summary>
    /*DisplacedByType*/int getDisplacedBy() { return mDisplacedBy; }
    void setDisplacedBy(/*DisplacedByType*/int value) { mDisplacedBy = value; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*DisplacedByType*/int /*IDisplaceableByCustomXml.*/getDisplacedByCustomXml() { return mDisplacedBy; }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IDisplaceableByCustomXml.*/setDisplacedByCustomXml(/*DisplacedByType*/int value) { mDisplacedBy = value; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public int /*INodeWithAnnotationId.*/getIdInternal() { return getId(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*INodeWithAnnotationId.*/setIdInternal(int value) { mId = value; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public int /*INodeWithAnnotationId.*/getParentIdInternal() { return Comment.NO_PARENT; }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*INodeWithAnnotationId.*/setParentIdInternal(int value) { }

    /**
     * Returns {@link com.aspose.words.NodeType#COMMENT_RANGE_START}.
     *
     * @return {@link com.aspose.words.NodeType#COMMENT_RANGE_START}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.COMMENT_RANGE_START; }

    /**
     * Accepts a visitor.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Calls {@link com.aspose.words.DocumentVisitor#visitCommentRangeStart(com.aspose.words.CommentRangeStart)}.
     * </p>
     * <p>
     * For more info see the Visitor design pattern.
     * </p>
     * </p>
     *
     * @param visitor The visitor that will visit the node.
     * @return {@code false} if the visitor requested the enumeration to stop.
     */
    public /*override*/ boolean accept(DocumentVisitor visitor) throws Exception
    {
        return visitorActionToBool(visitor.visitCommentRangeStart(this));
    }


    private int mId;
    private /*DisplacedByType*/int mDisplacedBy = DisplacedByType.UNSPECIFIED;
}

