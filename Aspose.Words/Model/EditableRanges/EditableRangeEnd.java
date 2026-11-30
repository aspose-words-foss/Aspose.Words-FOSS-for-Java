// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 31/05/2013 by Andrey Noskov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Represents an end of an editable range in a Word document.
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
 * A complete editable range in a Word document consists of a {@link com.aspose.words.EditableRangeEnd#getEditableRangeStart()} and a matching {@link com.aspose.words.EditableRangeEnd} with the same Id.
 * </p>
 * <p>
 * {@link com.aspose.words.EditableRangeEnd#getEditableRangeStart()} and {@link com.aspose.words.EditableRangeEnd} are just markers inside a document that specify where the editable range starts and ends.
 * </p>
 * <p>
 * Use the {@link com.aspose.words.EditableRange} class as a "facade" to work with an editable range as a single object.
 * </p>
 * <note>
 * Currently editable ranges are supported only at the inline-level, that is inside {@link com.aspose.words.Paragraph}, but editable range start and editable range end can be in different paragraphs.
 * </note>
 * </p>
 */
public final class EditableRangeEnd extends Node implements IDisplaceableByCustomXml, INodeWithAnnotationId
{
    EditableRangeEnd(DocumentBase doc)
    {
    	super(doc);
	
    }

    EditableRangeEnd(DocumentBase doc, int id)
    {
    	super(doc);
	
        mId = id;
    }

    /**
     * Corresponding {@link com.aspose.words.EditableRangeStart}, received by ID.
     *
     * @return The corresponding {@link com.aspose.words.EditableRangeStart} value.
     */
    public EditableRangeStart getEditableRangeStart() throws Exception { return EditableRangeFinder.findEditableRangeStart(this.getDocument(), getId()); }

    /**
     * Accepts a visitor.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Calls {@link com.aspose.words.DocumentVisitor#visitEditableRangeEnd(com.aspose.words.EditableRangeEnd)}.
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
        return visitorActionToBool(visitor.visitEditableRangeEnd(this));
    }

    /**
     * Specifies the identifier of the editable range.
     *
     * @return The corresponding {@code int} value.
     */
    public int getId() { return mId; }
    /**
     * Specifies the identifier of the editable range.
     *
     * @param value The corresponding {@code int} value.
     */
    public void setId(int value) { mId = value; }

    /**
     * Returns {@link com.aspose.words.NodeType#EDITABLE_RANGE_END}.
     *
     * @return {@link com.aspose.words.NodeType#EDITABLE_RANGE_END}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.EDITABLE_RANGE_END; }

    /// <summary>
    /// Specifies that placement of the editable range node is directly linked with the location of the physical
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

    private int mId;
    private /*DisplacedByType*/int mDisplacedBy = DisplacedByType.UNSPECIFIED;
}

