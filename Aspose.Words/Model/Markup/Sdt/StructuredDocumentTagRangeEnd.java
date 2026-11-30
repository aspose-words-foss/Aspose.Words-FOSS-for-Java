// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 20/08/2019 by Alexey Morozov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Represents an end of <b>ranged</b> structured document tag which accepts multi-sections content. See also {@link com.aspose.words.StructuredDocumentTagRangeStart} node.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-content-control-sdt/">
 * Structured Document Tags or Content Control
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * Can be immediate child of {@link com.aspose.words.Body} node <b>only</b>.
 * </p>
 */
public class StructuredDocumentTagRangeEnd extends Node
{
    /**
     * Initializes a new instance of the <b>Structured document tag range end</b> class.
     *
     * @param doc The owner document.
     * @param id Identifier of the corresponding structured document tag range start.
     */
    public StructuredDocumentTagRangeEnd(DocumentBase doc, int id)
    {
    	super(doc);
	
        setId(id);
    }

    /**
     * Returns {@link com.aspose.words.NodeType#STRUCTURED_DOCUMENT_TAG_RANGE_END}.
     *
     * @return {@link com.aspose.words.NodeType#STRUCTURED_DOCUMENT_TAG_RANGE_END}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.STRUCTURED_DOCUMENT_TAG_RANGE_END; }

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
     *
     * @param visitor The visitor that will visit the nodes.
     * @return True if all nodes were visited; false if {@link com.aspose.words.DocumentVisitor} stopped the operation before visiting all nodes.
     */
    public /*override*/ boolean accept(DocumentVisitor visitor) throws Exception
    {
        return visitorActionToBool(visitor.visitStructuredDocumentTagRangeEnd(this));
    }

    /**
     * Specifies a unique read-only persistent numerical Id for this <b>StructuredDocumentTagRange</b> node. Corresponding {@link com.aspose.words.StructuredDocumentTagRangeStart} node has the same {@link com.aspose.words.StructuredDocumentTagRangeStart#getId()}.
     *
     * @return The corresponding {@code int} value.
     */
    public int getId() { return mId; }; private void setId(int value) { mId = value; };

    private int mId;

    void setIdInternal(int id)
    {
        setId(id);
    }
}

