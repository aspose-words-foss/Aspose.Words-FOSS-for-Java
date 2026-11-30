// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 18/01/2008 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;


/**
 * This element specifies the presence of a smart tag around one or more inline structures (runs, images, fields,etc.) within a paragraph.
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
 * <p>
 * Smart tags is a kind of custom XML markup. Smart tags provide a facility for embedding customer-defined semantics into the document via the ability to provide a basic namespace/name for a run or set of runs within a document.
 * </p>
 * <p>
 * {@link com.aspose.words.SmartTag} can be a child of a {@link com.aspose.words.Paragraph} or another {@link com.aspose.words.SmartTag} node.
 * </p>
 * <p>
 * The complete list of child nodes that can occur inside a smart tag consists of {@link com.aspose.words.BookmarkStart}, {@link com.aspose.words.BookmarkEnd}, {@link com.aspose.words.FieldStart}, {@link com.aspose.words.FieldSeparator}, {@link com.aspose.words.FieldEnd}, {@link com.aspose.words.FormField}, {@link com.aspose.words.Comment}, {@link com.aspose.words.Footnote}, {@link com.aspose.words.Run}, {@link com.aspose.words.SpecialChar}, {@link com.aspose.words.Shape}, {@link com.aspose.words.GroupShape}, {@link com.aspose.words.CommentRangeStart}, {@link com.aspose.words.CommentRangeEnd}, {@link com.aspose.words.SmartTag}.
 * </p>
 * </p>
 */
public class SmartTag extends CompositeNode<Node> implements IMarkupNode
{
    /**
     * Initializes a new instance of the {@link com.aspose.words.SmartTag} class.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you create a new node, you need to specify a document to which the node belongs. A node cannot exist without a document because it depends on the document-wide structures such as lists and styles. Although a node always belongs to a document, a node might or might not be a part of the document tree.
     * </p>
     * <p>
     * When a node is created, it belongs to a document, but is not yet part of the document tree and {@link com.aspose.words.Node#getParentNode()} is null. To insert a node into the document, use the {@link com.aspose.words.CompositeNode#insertAfter(com.aspose.words.Node, com.aspose.words.Node)} or {@link com.aspose.words.CompositeNode#insertBefore(com.aspose.words.Node, com.aspose.words.Node)} methods on the parent node.
     * </p>
     * </p>
     *
     * @param doc The owner document.
     */
    public SmartTag(DocumentBase doc)
    {
    	super(doc);
	
        mProperties = new CustomXmlPropertyCollection();
    }

    /**
     * Returns {@link com.aspose.words.NodeType#SMART_TAG}.
     *
     * @return {@link com.aspose.words.NodeType#SMART_TAG}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.SMART_TAG; }

    /// <summary>
    /// Swaps all data (excluding child nodes) of this smart tag with another smart tag.
    /// </summary>
    void swap(SmartTag rhs)
    {
        String tempElement = mElement;
        mElement = rhs.mElement;
        rhs.mElement = tempElement;

        String tempUri = mUri;
        mUri = rhs.mUri;
        rhs.mUri = tempUri;

        CustomXmlPropertyCollection tempProperties = mProperties;
        mProperties = rhs.mProperties;
        rhs.mProperties = tempProperties;
    }

    /*override*/ Node deepClone(boolean isCloneChildren, INodeCloningListener cloningListener)
    {
        SmartTag lhs = (SmartTag)super.deepClone(isCloneChildren, cloningListener);
        lhs.mProperties = mProperties.deepClone();

        // Don't need to clone name and uri because they are strings (immutable).

        return lhs;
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
     * Calls {@link com.aspose.words.DocumentVisitor#visitSmartTagStart(com.aspose.words.SmartTag)}, then calls {@link com.aspose.words.Node#accept(com.aspose.words.DocumentVisitor)} for all child nodes of the smart tag and calls {@link com.aspose.words.DocumentVisitor#visitSmartTagEnd(com.aspose.words.SmartTag)} at the end.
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
     * Accepts a visitor for visiting the start of the SmartTag.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptStart(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitSmartTagStart(this);
    }

    /**
     * Accepts a visitor for visiting the end of the SmartTag.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptEnd(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitSmartTagEnd(this);
    }

    /// <summary>
    /// Allows to insert inline-level elements or bookmarks.
    /// </summary>
    /*override*/ boolean canInsert(Node newChild)
    {
        return NodeUtil.isInlineLevelNode(newChild);
    }

    /**
     * Specifies the name of the smart tag within the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * <p>
     * Default is empty string.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getElement() { return mElement; }
    /**
     * Specifies the name of the smart tag within the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * <p>
     * Default is empty string.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setElement(String value)
    {
        ArgumentUtil.checkNotNull(value, "Element");
        mElement = value;
    }

    /**
     * Specifies the namespace URI of the smart tag.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * <p>
     * Default is empty string.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getUri() { return mUri; }
    /**
     * Specifies the namespace URI of the smart tag.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * <p>
     * Default is empty string.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setUri(String value)
    {
        ArgumentUtil.checkNotNull(value, "Uri");
        mUri = value;
    }

    /**
     * A collection of the smart tag properties.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * </p>
     *
     * @return The corresponding {@link com.aspose.words.CustomXmlPropertyCollection} value.
     */
    public CustomXmlPropertyCollection getProperties() { return mProperties; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*MarkupLevel*/int /*IMarkupNode.*/getLevel_IMarkupNode() { return MarkupLevel.INLINE; }


    private String mElement = "";
    private String mUri = "";
    private CustomXmlPropertyCollection mProperties;

}

