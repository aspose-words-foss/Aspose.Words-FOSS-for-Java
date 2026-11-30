// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.ms;


/**
 * Represents a table cell.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-tables/">
 * Working with Tables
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
 * {@link com.aspose.words.Cell} can only be a child of a {@link com.aspose.words.Row}.
 * </p>
 * <p>
 * {@link com.aspose.words.Cell} can contain block-level nodes {@link com.aspose.words.Paragraph} and {@link com.aspose.words.Table}.
 * </p>
 * <p>
 * A minimal valid cell needs to have at least one {@link com.aspose.words.Paragraph}.
 * </p>
 * </p>
 */
public class Cell extends CompositeNode<Node> implements ICellAttrSource, ITrackableNode
{
    /**
     * Initializes a new instance of the {@link com.aspose.words.Cell} class.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@link com.aspose.words.Cell} is created, it belongs to the specified document, but is not yet part of the document and {@link com.aspose.words.Node#getParentNode()} is {@code null}.
     * </p>
     * <p>
     * To append {@link com.aspose.words.Cell} to the document use {@link com.aspose.words.CompositeNode#insertAfter(com.aspose.words.Node, com.aspose.words.Node)} or {@link com.aspose.words.CompositeNode#insertBefore(com.aspose.words.Node, com.aspose.words.Node)} on the row where you want the cell inserted.
     * </p>
     * </p>
     *
     * @param doc The owner document.
     */
    public Cell(DocumentBase doc)
    {
    	this(doc, new CellPr());
	
    }

    Cell(DocumentBase doc, CellPr cellPr)
    {
    	super(doc);
	
        mCellPr = cellPr;
    }

    /**
     * Returns {@link com.aspose.words.NodeType#CELL}.
     *
     * @return {@link com.aspose.words.NodeType#CELL}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.CELL; }

    /// <summary>
    /// Returns a table this cell belongs to.
    /// </summary>
    Table getParentTable() { return getParentRow().getParentTable(); }

    /**
     * Gets the next {@link com.aspose.words.Cell} node.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The method can be used when you need to have typed access to cells of a {@link com.aspose.words.Row}. If a {@link com.aspose.words.StructuredDocumentTag} node is found in a row instead of a cell, it is automatically traversed to get a cell contained within.
     * </p>
     *
     * @return The next {@link com.aspose.words.Cell} node.
     */
    public Cell getNextCell() { return (Cell)getNextNonMarkupCompositeLimited(); }

    /**
     * Gets the previous {@link com.aspose.words.Cell} node.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The method can be used when you need to have typed access to cells of a {@link com.aspose.words.Row}. If a {@link com.aspose.words.StructuredDocumentTag} node is found in a row instead of a cell, it is automatically traversed to get a cell contained within.
     * </p>
     *
     * @return The previous {@link com.aspose.words.Cell} node.
     */
    public Cell getPreviousCell() { return (Cell)getPreviousNonMarkupCompositeLimited(); }

    /**
     * Returns the parent row of the cell.
     *
     * @return The parent row of the cell.
     */
    public Row getParentRow() { return (Row)getFirstNonMarkupParentNode(); }

    /**
     * Gets the first paragraph among the immediate children.
     *
     * @return The first paragraph among the immediate children.
     */
    public Paragraph getFirstParagraph() { return (Paragraph)getChild(NodeType.PARAGRAPH, 0, false); }

    /**
     * Gets the last paragraph among the immediate children.
     *
     * @return The last paragraph among the immediate children.
     */
    public Paragraph getLastParagraph() { return (Paragraph)getChild(NodeType.PARAGRAPH, -1, false); }

    /**
     * True if this is the first cell inside a row; false otherwise.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isFirstCell() { return ((getParentRow() != null) && (this == getParentRow().getFirstCell())); }

    /**
     * True if this is the last cell inside a row; false otherwise.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isLastCell() { return ((getParentRow() != null) && (this == getParentRow().getLastCell())); }

    /// <summary>
    /// Gets the column index of this cell or -1 if this cell has no parent row.
    /// </summary>
    /// <remarks>
    /// Considers markup parent nodes.
    /// </remarks>
    int getColumnIndex()
    {
        Row parentRow = getParentRow();
        return (parentRow != null) ? parentRow.indexOfChildByDescendant(this, true) : -1;
    }
    
    /// <summary>
    /// Gets the row index of this cell or -1 if this cell has no parent row.
    /// </summary>
    int getRowIndex() { return (getParentRow() != null) ? getParentRow().getRowIndex() : -1; }

    /**
     * Provides access to the formatting properties of the cell.
     *
     * @return The corresponding {@link com.aspose.words.CellFormat} value.
     */
    public CellFormat getCellFormat()
    {
        if (mCellFormat == null)
            mCellFormat = new CellFormat(this);
        return mCellFormat;
    }

    /**
     * Gets a collection of paragraphs that are immediate children of the cell.
     *
     * @return A collection of paragraphs that are immediate children of the cell.
     */
    public ParagraphCollection getParagraphs()
    {
        if (mParagraphs == null)
            mParagraphs = new ParagraphCollection(this);
        return mParagraphs;
    }

    /**
     * Gets a collection of tables that are immediate children of the cell.
     *
     * @return A collection of tables that are immediate children of the cell.
     */
    public TableCollection getTables()
    {
        if (mTables == null)
            mTables = new TableCollection(this);
        return mTables;
    }

    /// <summary>
    /// Gets the collection of attributes specified on this cell directly.
    /// </summary>
    CellPr getCellPr() { return mCellPr; }
    void setCellPr(CellPr value)
    {
        mCellPr = value;
    }

    /*override*/ Node deepClone(boolean isCloneChildren, INodeCloningListener cloningListener)
    {
        Cell lhs = (Cell)super.deepClone(isCloneChildren, cloningListener);
        CellPr cellPr =  AttrCollectionExtension.deepClone(mCellPr);
        lhs.mCellPr = cellPr;
        lhs.mCellFormat = null;
        lhs.mParagraphs = null;
        lhs.mTables = null;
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
     * Calls {@link com.aspose.words.DocumentVisitor#visitCellStart(com.aspose.words.Cell)}, then calls {@link com.aspose.words.Node#accept(com.aspose.words.DocumentVisitor)} for all child nodes of the section and calls {@link com.aspose.words.DocumentVisitor#visitCellEnd(com.aspose.words.Cell)} at the end.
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
     * Accepts a visitor for visiting the start of the cell.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptStart(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitCellStart(this);
    }

    /**
     * Accepts a visitor for visiting the end of the cell.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptEnd(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitCellEnd(this);
    }
    
    /**
     * If the last child is not a paragraph, creates and appends one empty paragraph.
     */
    public void ensureMinimum()
    {
        // FIX 3381 Last node in a cell cannot be a table, it must be a paragraph.
        WordUtil.ensureNonEmptyStory(this);
    }

    /// <summary>
    /// Allows to insert block level elements.
    /// </summary>
    /*override*/ boolean canInsert(Node newChild)
    {
        return NodeUtil.isBlockLevelNode(newChild);
    }

    /// <summary>
    /// Gets the column index of this cell, ignoring cells with <see cref="CellMerge.Previous"/> merge state.
    /// </summary>
    int getMergedColumnIndex()
    {
        Row parentRow = getParentRow();
        if (parentRow == null)
            return -1;

        int index = -1;

        for (Cell cell = parentRow.getFirstCell(); cell != null; cell = cell.getNextCell())
        {
            if (cell.getCellFormat().getHorizontalMerge() != CellMerge.PREVIOUS)
                index++;

            if (cell == this)
                return index;
        }

        return -1;
    }

    //>>>>>>>> #region  ICellAttrSource

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*ICellAttrSource.*/getDirectCellAttr(int key)
    {
        return mCellPr.getDirectAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*ICellAttrSource.*/fetchCellAttr(int key)
    {
        // SPEED for export to formats that require fully calculated values.
        // Gets the fully calculated value of the attribute.
        // For example, the border could be defined on the cell or inherited from the table or defaults.
        // Note that if the border is inherited, this will return the parent value, so don't modify it.
        Object value = mCellPr.getDirectAttr(key);
        if (value == null)
        {
            // The attribute is not defined on the cell, return the inherited value.
            return ((ICellAttrSource)this).fetchInheritedCellAttr(key);
        }
        else
        {
            IComplexAttr complexAttr = ms.as(value, IComplexAttr.class);
            if ((complexAttr != null) && (complexAttr.isInheritedComplexAttr()))
            {
                // The attribute is complex and it is inherited, return the inherited value.
                return ((ICellAttrSource)this).fetchInheritedCellAttr(key);
            }
            else
            {
                return value;
            }
        }
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*ICellAttrSource.*/fetchInheritedCellAttr(int key)
    {
        Object value = getInheritedCellAttr(key);

        if (value != null)
            return value;

        // FIX 1348, ParentRow could be null if the cell is not added to a row.
        if (getParentRow() != null)
        {
            // When requesting a cell border or padding, retrieve them from the table row.
            // Interesting to note that while cell borders can inherit from the table,
            // shading does not inherit. If shading is not defined for the cell,
            // it means no shading, and we should not use the table default shading.
            IRowAttrSource rowAttrs = getParentRow();
            switch (key)
            {
                case CellAttr.TOP_PADDING:
                    return rowAttrs.fetchRowAttr(TableAttr.TOP_PADDING);
                case CellAttr.LEFT_PADDING:
                    return rowAttrs.fetchRowAttr(TableAttr.LEFT_PADDING);
                case CellAttr.BOTTOM_PADDING:
                    return rowAttrs.fetchRowAttr(TableAttr.BOTTOM_PADDING);
                case CellAttr.RIGHT_PADDING:
                    return rowAttrs.fetchRowAttr(TableAttr.RIGHT_PADDING);
                case CellAttr.BORDER_TOP:
                    return rowAttrs.fetchRowAttr(getParentRow().isFirstRow() ? TableAttr.BORDER_TOP : TableAttr.BORDER_HORIZONTAL);
                case CellAttr.BORDER_LEFT:
                    return rowAttrs.fetchRowAttr(isFirstCell() ? TableAttr.BORDER_LEFT : TableAttr.BORDER_VERTICAL);
                case CellAttr.BORDER_BOTTOM:
                    return rowAttrs.fetchRowAttr(getParentRow().isLastRow() ? TableAttr.BORDER_BOTTOM : TableAttr.BORDER_HORIZONTAL);
                case CellAttr.BORDER_RIGHT:
                    return rowAttrs.fetchRowAttr(isLastCell() ? TableAttr.BORDER_RIGHT : TableAttr.BORDER_VERTICAL);
                default:
                    break;
            }
        }

        // Return global default value.
        return CellPr.fetchDefaultAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*ICellAttrSource.*/setCellAttr(int key, Object value)
    {
        mCellPr.setAttr(key, value);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*ICellAttrSource.*/clearCellAttrs()
    {
        mCellPr.clear();
    }

    //<<<<<<<< #endregion 

    /// <summary>
    /// Gets inherited cell attribute. 
    /// Does not fetch global defaults.
    /// Does not inherit table borders or paddings.
    /// </summary>
    /// <remarks>
    /// AM. It seems that we need some flags for ICellAttrSource.FetchCellAttr similar to RunPrExpandFlags then 
    /// we can remove this method and replace it with FetchCellAttr.
    /// Lets postpone this for a while.
    /// </remarks>
    Object getInheritedCellAttr(int key)
    {
        // FIX 16039. For cloned rows ParentRow is not null, but ParentTable is null,
        // if row not yet added to table. Therefore, need to check both.
        if ((getParentRow() == null) || (getParentTable() == null))
            return null;

        TableStyle tableStyle = ms.as(getParentTable().getStyle(), TableStyle.class);
        return (tableStyle != null) ? tableStyle.getCellAttr(key, this) : null;
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public EditRevision /*ITrackableNode.*/getInsertRevision() { return getCellPr().getInsertRevision(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*ITrackableNode.*/setInsertRevision(EditRevision value) { getCellPr().setInsertRevision(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public EditRevision /*ITrackableNode.*/getDeleteRevision() { return getCellPr().getDeleteRevision(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*ITrackableNode.*/setDeleteRevision(EditRevision value) { getCellPr().setDeleteRevision(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public MoveRevision /*IMoveTrackableNode.*/getMoveFromRevision() { return getCellPr().getMoveFromRevision(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IMoveTrackableNode.*/setMoveFromRevision(MoveRevision value) { getCellPr().setMoveFromRevision(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public MoveRevision /*IMoveTrackableNode.*/getMoveToRevision() { return getCellPr().getMoveToRevision(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IMoveTrackableNode.*/setMoveToRevision(MoveRevision value) { getCellPr().setMoveToRevision(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IMoveTrackableNode.*/removeMoveRevisions()
    {
        getCellPr().remove(RevisionAttr.MOVE_FROM_REVISION);
        getCellPr().remove(RevisionAttr.MOVE_TO_REVISION);
    }

    /// <summary>
    /// Creates and returns a fully expanded collection of attributes for this cell.
    /// </summary>
    CellPr getExpandedCellPr(boolean expandTableStyle)
    {
        CellPr cellPr = new CellPr();

        // RK I think only borders and padding are inherited from the table.
        expandAttr(CellAttr.BORDER_LEFT, cellPr);
        expandAttr(CellAttr.BORDER_RIGHT, cellPr);
        expandAttr(CellAttr.BORDER_TOP, cellPr);
        expandAttr(CellAttr.BORDER_BOTTOM, cellPr);

        expandAttr(CellAttr.LEFT_PADDING, cellPr);
        expandAttr(CellAttr.RIGHT_PADDING, cellPr);
        expandAttr(CellAttr.TOP_PADDING, cellPr);
        expandAttr(CellAttr.BOTTOM_PADDING, cellPr);

        // Expand conditional formatting.
        if (expandTableStyle)
        {
            TableStyle tableStyle = ms.as(getParentTable().getStyle(), TableStyle.class);
            if (tableStyle != null)
                tableStyle.expandCellPr(this, cellPr);
        }

        mCellPr.expandTo(cellPr);

        return cellPr;
    }

    private void expandAttr(int key, CellPr dstCellPr)
    {
        dstCellPr.setAttr(key, ((ICellAttrSource)this).fetchInheritedCellAttr(key));
    }

    private CellPr mCellPr;
    private CellFormat mCellFormat;
    private ParagraphCollection mParagraphs;
    private TableCollection mTables;
}

