// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 31/05/2013 by Andrey Noskov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Represents a start of an editable range in a Word document.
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
 * A complete editable range in a Word document consists of a {@link com.aspose.words.EditableRangeStart} and a matching {@link com.aspose.words.EditableRangeEnd} with the same Id.
 * </p>
 * <p>
 * {@link com.aspose.words.EditableRangeStart} and {@link com.aspose.words.EditableRangeEnd} are just markers inside a document that specify where the editable range starts and ends.
 * </p>
 * <p>
 * Use the {@link com.aspose.words.EditableRangeStart#getEditableRange()} class as a "facade" to work with an editable range as a single object.
 * </p>
 * <note>
 * Currently editable ranges are supported only at the inline-level, that is inside {@link com.aspose.words.Paragraph}, but editable range start and editable range end can be in different paragraphs.
 * </note>
 * </p>
 */
public final class EditableRangeStart extends Node implements IDisplaceableByCustomXml, INodeWithAnnotationId
{
    EditableRangeStart(DocumentBase doc)
    {
    	this(doc, doc.getNextAnnotationId());
	
    }

    EditableRangeStart(DocumentBase doc, int id)
    {
    	super(doc);
	
        mId = id;
    }

    EditableRangeStart(DocumentBase doc, int id, String ed, /*EditorType*/int edGrp)
    {
    	this (doc, id, ed, edGrp, 0);
	
    }

    EditableRangeStart(DocumentBase doc, int id, String ed, /*EditorType*/int edGrp, int flags)
    {
    	super(doc);
	
        mId = id;
        mEd = ed;
        mEdGrp = edGrp;
        mFlags = flags;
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
     * Calls {@link com.aspose.words.DocumentVisitor#visitEditableRangeStart(com.aspose.words.EditableRangeStart)}.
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
        return visitorActionToBool(visitor.visitEditableRangeStart(this));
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
     * Gets the facade object that encapsulates this editable range start and end.
     *
     * @return The facade object that encapsulates this editable range start and end.
     */
    public EditableRange getEditableRange() { return new EditableRange(this); }

    /**
     * Returns {@link com.aspose.words.NodeType#EDITABLE_RANGE_START}.
     *
     * @return {@link com.aspose.words.NodeType#EDITABLE_RANGE_START}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.EDITABLE_RANGE_START; }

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

    /// <summary>
    /// Returns original MS Word editable range flags that sometimes specify if its a table column editable range.
    /// </summary>
    int getFlags() { return mFlags; }

    /// <summary>
    /// Specifies the single user for editable range.
    /// </summary>
    String getSingleUser() { return mEd; }
    void setSingleUser(String value) { mEd = value; }

    /// <summary>
    /// Specifies the editor group for editable range.
    /// </summary>
    /*EditorType*/int getEditorGroup() { return mEdGrp; }
    void setEditorGroup(/*EditorType*/int value) { mEdGrp = value; }

    /// <summary>
    /// Returns true if this EditableRange is a table column range.
    /// </summary>
    boolean isColumn() { return ((mFlags & 0x8000) == 0x8000); }

    /// <summary>
    /// Gets or sets the index of the first column in editable range. Only valid if <see cref="IsColumn"/> is true.
    /// </summary>
    int getFirstColumn() { return (mFlags & 0x007F); }
    void setFirstColumn(int value)
    {
        int newValue = mFlags;

        newValue &= ~0x007F;
        newValue |= (value & 0x007F);

        // Sets the flag indicating this is a table column editable range.
        newValue |= 0x8000;
        mFlags = newValue;
    }

    /// <summary>
    /// Gets or sets the index of the last column in editable range. Only valid if <see cref="IsColumn"/> is true.
    /// </summary>
    int getLastColumn()
    {
        // The flags contains the zero-based index of the first column beyond the end of the table column range
        // associated with the editable range.
        return (((mFlags & 0x7F00) >> 8) - 1);
    }
    void setLastColumn(int value)
    {
        int newValue = mFlags;

        newValue &= ~0x7F00;
        // Put value + 1, i.e. index of a column beyond the last column of the column range associated with
        // the editable range.
        newValue |= (((value + 1) & 0x007F) << 8);

        // Sets the flag indicating this is a table column editable range.
        newValue |= 0x8000;
        mFlags = newValue;
    }

    private int mId;
    private int mFlags;
    private String mEd = "";
    private /*EditorType*/int mEdGrp;
    private /*DisplacedByType*/int mDisplacedBy = DisplacedByType.UNSPECIFIED;
}

