// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 04/07/2006 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.ms;
import com.aspose.Debug;


/**
 * Represents a group of shapes in a document.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/how-to-add-group-shape-into-a-word-document/">
 * How to Add Group Shape into a Word Document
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
 * A {@link com.aspose.words.GroupShape} is a composite node and can have {@link com.aspose.words.Shape} and {@link com.aspose.words.GroupShape} nodes as children.
 * </p>
 * <p>
 * Each {@link com.aspose.words.GroupShape} defines a new coordinate system for its child shapes. The coordinate system is defined using the {@link com.aspose.words.ShapeBase#getCoordSize()} / {@link com.aspose.words.ShapeBase#setCoordSize(java.awt.Dimension)} and {@link com.aspose.words.ShapeBase#getCoordOrigin()} / {@link com.aspose.words.ShapeBase#setCoordOrigin(java.awt.Point)} properties.
 * </p>
 * </p>
 *
 * @see com.aspose.words.ShapeBase
 * @see com.aspose.words.Shape
 */
public class GroupShape extends ShapeBase
{
    /**
     * Creates a new group shape.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * By default, the shape is floating and has default location and size.
     * </p>
     * <p>
     * You should specify desired shape properties after you created a shape.
     * </p>
     * </p>
     *
     * @param doc The owner document.
     */
    public GroupShape(DocumentBase doc)
    {
    	this(doc, ShapeMarkupLanguage.VML);
	
    }

    /// <summary>
    /// Creates a new group shape.
    /// </summary>
    /// <param name="doc">The owner document.</param>
    /// <param name="markupLanguage">Shape markup language: DrawingML or Vml</param>
    /// <remarks>
    /// <p>By default, the shape is floating and has default location and size.</p>
    /// <p>You should specify desired shape properties after you created a shape.</p>
    /// </remarks>
    GroupShape(DocumentBase doc, /*ShapeMarkupLanguage*/byte markupLanguage)
    {
    	super(doc, markupLanguage);
	
        setShapeType(ShapeType.GROUP);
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
     * Calls {@link com.aspose.words.DocumentVisitor#visitGroupShapeStart(com.aspose.words.GroupShape)}, then calls {@link com.aspose.words.Node#accept(com.aspose.words.DocumentVisitor)} for all child shapes of this group shape and calls {@link com.aspose.words.DocumentVisitor#visitGroupShapeEnd(com.aspose.words.GroupShape)} at the end.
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
     * Accepts a visitor for visiting the start of the GroupShape.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptStart(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitGroupShapeStart(this);
    }

    /**
     * Accepts a visitor for visiting the end of the GroupShape.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptEnd(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitGroupShapeEnd(this);
    }

    /// <summary>
    /// Can only insert other shapes and group shapes into this node.
    /// </summary>
    /*override*/ boolean canInsert(Node newChild)
    {
        Debug.assertTrue(newChild != null);

        ShapeBase newChildShape = ms.as(newChild, ShapeBase.class);

        if (newChildShape == null)
            return false;

        if (getMarkupLanguage() != newChildShape.getMarkupLanguage())
        {
            throw new IllegalArgumentException(
                "Cannot insert a Shape into a GroupShape with a different markup language"
                );
        }

        if (getMarkupLanguage() == ShapeMarkupLanguage.VML)
            return canInsertBase(newChild);

        /*DmlNodeType*/int nodeType = getDmlNode().getDmlNodeType();
        /*DmlNodeType*/int newNodeType = newChildShape.getDmlNode().getDmlNodeType();

        if ((nodeType != DmlNodeType.GRAPHIC_FRAME) && (newNodeType != DmlNodeType.GRAPHIC_FRAME))
            return canInsertBase(newChild);

        // According to spec graphic frame can be child element of the group or canvas.
        // But actually MSW does not allow insert graphic frame into canvas.
        // Chart can contain graphic frame among user shapes. Although DML chart is initialized
        // as DML node of the Shape type and DML node property has not any restrictions,
        // so for group shape DML node can be assigned with "Chart" type.
        if (newNodeType == DmlNodeType.GRAPHIC_FRAME)
            return (nodeType == DmlNodeType.WORDPROCESSING_GROUP_SHAPE) ||
                   (nodeType == DmlNodeType.GROUP_SHAPE) ||
                   (nodeType == DmlNodeType.LOCKED_CANVAS) ||
                   (nodeType == DmlNodeType.CHART) ||
                   (nodeType == DmlNodeType.CHART_EX);

        // Generally content of the graphic frame expected object which is serialized out as xml.
        return (newNodeType == DmlNodeType.CHART) || (newNodeType == DmlNodeType.CHART_EX) ||
            (newNodeType == DmlNodeType.DIAGRAM);                       
    }

    /// <summary>
    /// Checks ability to insert node into group shape for all types of nodes
    /// exclude graphic frame shape.
    /// </summary>
    /// <param name="newChild">Node to insert.</param>
    /// <returns>True, when specified node can be inserted.</returns>
    private static boolean canInsertBase(Node newChild)
    {
        Debug.assertTrue(newChild != null);

        switch (newChild.getNodeType())
        {
            case NodeType.GROUP_SHAPE:
            case NodeType.SHAPE:
                return true;
            default:
                return false;
        }
    }

    /**
     * Returns {@link com.aspose.words.NodeType#GROUP_SHAPE}.
     *
     * @return {@link com.aspose.words.NodeType#GROUP_SHAPE}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.GROUP_SHAPE; }

    /// <summary>
    /// Specifies how the group shape should be edited in Microsoft Word.
    /// </summary>
    /*EditAs*/int getEditAs() { return (/*EditAs*/Integer)fetchShapeAttrInternal(ShapeAttr.EDIT_AS); }
    void setEditAs(/*EditAs*/int value) { setShapeAttrInternal(ShapeAttr.EDIT_AS, value); }

    /*override*/ boolean isPercentWidthInapplicable() { return isInline() && (getMarkupLanguage() != ShapeMarkupLanguage.VML); }
}

