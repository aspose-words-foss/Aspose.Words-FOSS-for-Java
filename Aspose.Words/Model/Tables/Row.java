// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.ms;
import com.aspose.ArgumentUtil;
import com.aspose.Debug;


/**
 * Represents a table row.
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
 * {@link com.aspose.words.Row} can only be a child of a {@link com.aspose.words.Table}.
 * </p>
 * <p>
 * {@link com.aspose.words.Row} can contain one or more {@link com.aspose.words.Cell} nodes.
 * </p>
 * <p>
 * A minimal valid row needs to have at least one {@link com.aspose.words.Cell}.
 * </p>
 * </p>
 */
public class Row extends CompositeNode<Cell> implements IRowAttrSource, ITrackableNode
{
    /**
     * Initializes a new instance of the {@link com.aspose.words.Row} class.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@link com.aspose.words.Row} is created, it belongs to the specified document, but is not yet part of the document and {@link com.aspose.words.Node#getParentNode()} is {@code null}.
     * </p>
     * <p>
     * To append {@link com.aspose.words.Row} to the document use {@link com.aspose.words.CompositeNode#insertAfter(com.aspose.words.Node, com.aspose.words.Node)} or {@link com.aspose.words.CompositeNode#insertBefore(com.aspose.words.Node, com.aspose.words.Node)} on the table where you want the row inserted.
     * </p>
     * </p>
     *
     * @param doc The owner document.
     */
    public Row(DocumentBase doc)  // It seems a good idea to make the table look like created in MS Word when user creates it via the public ctor.
    {  // It seems a good idea to make the table look like created in MS Word when user creates it via the public ctor.
    	this(
        doc,
        TablePr.createMSWordLooking());
	
    }

    Row(DocumentBase doc, TablePr rowPr)
    {
    	super(doc);
	
        mTablePr = rowPr;
    }

    /**
     * Returns {@link com.aspose.words.NodeType#ROW}.
     *
     * @return {@link com.aspose.words.NodeType#ROW}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.ROW; }

    /**
     * Returns the immediate parent table of the row.
     *
     * @return The immediate parent table of the row.
     */
    public Table getParentTable() { return (Table)getFirstNonMarkupParentNode(); }

    /**
     * True if this is the first row in a table; false otherwise.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isFirstRow() { return (this == getParentTable().getFirstRow()); }

    /**
     * True if this is the last row in a table; false otherwise.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isLastRow() { return (this == getParentTable().getLastRow()); }

    /// <summary>
    /// True if this is the heading row of a table; false otherwise.
    /// </summary>
    /// <remarks>
    /// The first N rows which contains TableAttr.HeadingFormat attribute, are treated as heading
    /// rows. A conditional style with TableStyleOverrideType.FirstRow applies to these N rows.
    /// </remarks>
    boolean isHeadingRow()
    {
        if (!getRowFormat().getHeadingFormat())
            return false;

        return isFirstRow() || getPreviousRow().isHeadingRow();
    }

    /**
     * Gets the next {@link com.aspose.words.Row} node.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The method can be used when you need to have typed access to table rows. If a {@link com.aspose.words.StructuredDocumentTag} node is found in a table instead of a row, it is automatically traversed to get a row contained within.
     * </p>
     *
     * @return The next {@link com.aspose.words.Row} node.
     */
    public Row getNextRow() { return (Row)getNextNonMarkupCompositeLimited(); }

    /**
     * Gets the previous {@link com.aspose.words.Row} node.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The method can be used when you need to have typed access to table rows. If a {@link com.aspose.words.StructuredDocumentTag} node is found in a table instead of a row, it is automatically traversed to get a row contained within.
     * </p>
     *
     * @return The previous {@link com.aspose.words.Row} node.
     */
    public Row getPreviousRow() { return (Row)getPreviousNonMarkupCompositeLimited(); }

    /// <summary>
    /// Gets the index of this row in the parent collection or -1 if this row has no parent table..
    /// </summary>
    /// <remarks>
    /// Considers markup parent nodes.
    /// </remarks>
    int getRowIndex()
    {
        Table parentTable = getParentTable();

        // WORDSNET-28406 Multiple markup nesting prevents proper RoweIndex calculation.
        if (parentTable != null)
        {
            for (int i = 0; i < parentTable.getRows().getCount(); i++)
                if (this == parentTable.getRows().get(i))
                    return i;
        }

        return -1;
    }

    /**
     * Returns the first {@link com.aspose.words.Cell} in the row.
     *
     * @return The first {@link com.aspose.words.Cell} in the row.
     */
    public Cell getFirstCell() { return (Cell)getFirstNonMarkupCompositeDescendant(); }

    /**
     * Returns the last {@link com.aspose.words.Cell} in the row.
     *
     * @return The last {@link com.aspose.words.Cell} in the row.
     */
    public Cell getLastCell() { return (Cell)getLastNonMarkupCompositeDescendant(); }

    /**
     * Provides typed access to the {@link com.aspose.words.Cell} child nodes of the row.
     *
     * @return The corresponding {@link com.aspose.words.CellCollection} value.
     */
    public CellCollection getCells()
    {
        if (mCells == null)
            mCells = new CellCollection(this);
        return mCells;
    }

    /**
     * Provides access to the formatting properties of the row.
     *
     * @return The corresponding {@link com.aspose.words.RowFormat} value.
     */
    public RowFormat getRowFormat()
    {
        if (mRowFormat == null)
            mRowFormat = new RowFormat(this);
        return mRowFormat;
    }

    /**
     * Gets a flag indicating whether this row is hidden or not.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Hidden row is not supported for WordML and ODT documents.
     * </p>
     *
     * @return A flag indicating whether this row is hidden or not.
     */
    public boolean getHidden() { return mTablePr.getHidden(); }
    /**
     * Sets a flag indicating whether this row is hidden or not.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Hidden row is not supported for WordML and ODT documents.
     * </p>
     *
     * @param value A flag indicating whether this row is hidden or not.
     */
    public void setHidden(boolean value)
    {
        mTablePr.setHidden(value);
        // MS Word hides table row only if the cells contents and end-of-paragraph mark are also hidden.
        setRowParagraphHidden(value);
    }

    /// <summary>
    /// Hide or unhide all content in a row including paragraph.
    /// </summary>
    private void setRowParagraphHidden(boolean isHidden)
    {
        for (Cell cell : (Iterable<Cell>) mCells)
        {
            for (Paragraph para : (Iterable<Paragraph>) cell.getParagraphs())
            {
                // Hide row paragraph.
                para.getParagraphBreakRunPr().setHidden(isHidden ? AttrBoolEx.TRUE : AttrBoolEx.FALSE);

                // Hide all content in the cell.
                for (Run run : (Iterable<Run>) para.getRuns())
                    run.getFont().setHidden(isHidden);
            }
        }
    }

    TablePr getTablePr() { return mTablePr; }
    void setTablePr(TablePr value)
    {
        mTablePr = value;
    }

    /// <summary>
    /// Indicates if the row has a valid cell spacing setting.
    /// </summary>
    /// <remarks>
    /// Spacing 0 and no spacing should be treated differently
    /// as tables with 0 spacing specified have layouts different from tables with no spacing.
    ///
    /// MS Word allows different spacing settings on the rows of the same tables.
    /// In the UI this can be the result of removing contents between tables with different spacing settings.
    ///
    /// Though spacing settings in oxml has type (similar to tcw),
    /// MS Word seems to disregard spacing settings with auto or pct types.
    /// This property reports false if such  spacing with a type other than Fixed is in the model.
    /// </remarks>
    boolean hasCellSpacing()
    {
        // Treat Auto and Pct spacing as no spacing.
        PreferredWidth spacingRaw = getCellSpacingRaw();
        return (spacingRaw != null) && spacingRaw.isFixed();
    }

    /// <summary>
    /// Gets cell spacing value specified for the row, in twips.
    /// </summary>
    /// <remarks>
    /// The value is actually half of the spacing reported by MS Word UI as both MS Word and AW
    /// store half of the spacing in the model.
    ///
    /// The property should be used in conjunction with <see cref="HasCellSpacing"/>,
    /// to proper interpret 0 value.
    ///
    /// Negative spacings are interpreted as 0 spacing is specified, mimicking MS Word behavior.
    /// </remarks>
    int getCellSpacing()
    {
        // Treat negative spacing as 0.
        return hasCellSpacing()
            ? Math.max(getCellSpacingRaw().getValueTwips(), 0)
            : 0;
    }

    /// <summary>
    /// Implements cell spacing attributes interpretation, the comments in <see cref="HasCellSpacing"/> and <see cref="CellSpacing"/>.
    /// </summary>
    private PreferredWidth getCellSpacingRaw()
    {
        // Do not use FetchRowAttr() or row, it reverts to defaults in absence of direct value,
        // and the defaults have 0 spacing defined for some reason (which is different from absence of the attribute).
        PreferredWidth spacingRaw = (PreferredWidth)((IRowAttrSource)this).getDirectRowAttr(TableAttr.CELL_SPACING);
        // TODO consider removing the default.

        if (spacingRaw == null)
        {
            TableStyle tableStyle = ms.as(getParentTable().getStyle(), TableStyle.class);
            while(tableStyle != null)
            {
                spacingRaw = (PreferredWidth)((IRowAttrSource)tableStyle).getDirectRowAttr(TableAttr.CELL_SPACING);
                if (spacingRaw != null)
                    break;

                tableStyle = ms.as(tableStyle.getBaseStyle(), TableStyle.class);
            }
        }

        return spacingRaw;
    }

    /// <summary>
    /// Attempts to fix invalid table style identifier.
    /// </summary>
    void ensureTableStyleIsValid()
    {
        if (getTablePr().contains(TableAttr.ISTD))
        {
            Style style = getDocument().getStyles().getByIstd(getTablePr().getIstd(), false);

            if ((style == null) || (style.getType() != StyleType.TABLE))
            {
                // Use default Istd.
                getTablePr().setIstd(StyleIndex.TABLE_NORMAL);
            }
        }
    }

    /*override*/ Node deepClone(boolean isCloneChildren, INodeCloningListener cloningListener)
    {
        Row lhs = (Row)super.deepClone(isCloneChildren, cloningListener);
        lhs.mTablePr = AttrCollectionExtension.deepClone(mTablePr);
        lhs.mRowFormat = null;
        lhs.mCells = null;
        return lhs;
    }

    /// <summary>
    /// Returns true if either row or inner paragraph properties have same absolute positioning for two rows.
    /// </summary>
    /// <remarks>
    /// AM. DOC spec says:
    /// 2.4.3 Overview of Tables
    /// If neither table row specifies nondefault values for the preceding table position and wrapping properties,
    /// then two adjacent table rows of the same table depth are considered different tables if the first paragraphs
    /// of the first cells of the rows differ in any of the paragraph frame properties.
    /// </remarks>
    boolean isSameRowFloatingPositioning(Row rhs)
    {
        if (!getTablePr().isSameFloatingPositioning(rhs.getTablePr()))
            return false;

        // FIX 21068. Do not compare floating of paragraphs in nested tables.
        if (!(getTablePr().isFloating() || getParentTable().isNested()))
        {
            Cell cell1 = getFirstCell();
            Cell cell2 = rhs.getFirstCell();

            if (ArgumentUtil.bothAreNotNull(cell1, cell2))
            {
                Paragraph para1 = (Paragraph) cell1.getChild(NodeType.PARAGRAPH, 0, true);
                Paragraph para2 = (Paragraph) cell2.getChild(NodeType.PARAGRAPH, 0, true);

                if (ArgumentUtil.bothAreNotNull(para1, para2))
                {
                    ParaPr expParaPr1 = para1.getExpandedParaPr(ParaPrExpandFlags.LAYOUT);
                    ParaPr expParaPr2 = para2.getExpandedParaPr(ParaPrExpandFlags.LAYOUT);

                    return expParaPr1.isSameFloatingPositioning(expParaPr2);
                }
            }
        }

        return true;
    }

    /// <summary>
    /// Breaks the table (that is the parent of the specified row) into two tables
    /// and moves all rows starting from the specified row into the new table.
    /// </summary>
    void breakTableBefore()
    {
        Table table = getParentTable();

        // Create a new table and insert it after the existing table.
        Table newTable = new Table(table.getDocument());
        table.insertNext(newTable);

        // Move all rows starting from the specified row to the new table.
        Node curRow = this;
        while (curRow != null)
        {
            Node nextRow = curRow.getNextSibling();
            curRow.remove();
            newTable.appendChildForLoad(curRow);
            curRow = nextRow;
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
     * Calls {@link com.aspose.words.DocumentVisitor#visitRowStart(com.aspose.words.Row)}, then calls {@link com.aspose.words.Node#accept(com.aspose.words.DocumentVisitor)} for all child nodes of the section and calls {@link com.aspose.words.DocumentVisitor#visitRowEnd(com.aspose.words.Row)} at the end.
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
     * Accepts a visitor for visiting the start of the row.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptStart(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitRowStart(this);
    }

    /**
     * Accepts a visitor for visiting the end of the row.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptEnd(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitRowEnd(this);
    }

    /**
     * Gets the text of all cells in this row including the end of row character.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Returns concatenated text of all child nodes with the end of row character {@link com.aspose.words.ControlChar#CELL} appended at the end.
     * </p>
     * <p>
     * The returned string includes all control and special characters as described in {@link com.aspose.words.ControlChar}.
     * </p>
     * </p>
     */
    public /*override*/ String getText()
    {
        //Overridden here only so I can provide detailed API documentation.
        return super.getText();
    }

    /**
     * If the {@link com.aspose.words.Row} has no cells, creates and appends one {@link com.aspose.words.Cell}.
     */
    public void ensureMinimum()
    {
        Cell cell = getFirstCell();
        if (cell == null)
            cell = (Cell)appendChild(new Cell(getDocument()));

        cell.ensureMinimum();
    }

    /// <summary>
    /// I decided to keep MS Word-like behavior and represent end of row as \x0007,
    /// but I don't bother using \r for nested cells (that's MS Word's own hack anyway).
    ///
    /// The main reason I add end of row character is to allow to position the cursor using a flat
    /// integer position. If the end of row did not have a char - it would be impossible to distinguish
    /// from cursor inside the row at the end of it or at the beginning of the next row or paragraph.
    /// </summary>
    /*override*/ String getEndText()
    {
        return ControlChar.CELL;
    }

    /// <summary>
    /// Allows only cell-level elements to be inserted.
    /// </summary>
    /*override*/ boolean canInsert(Node newChild)
    {
        return NodeUtil.isCellLevelNode(newChild);
    }

    /// <summary>
    /// Copies <see cref="CellPr"/> from each <see cref="Cell"/> of <see cref="Cells"/> of this row
    /// to a corresponding cell in the collection passed.
    /// </summary>
    void copyCellPrTo(CellCollection cells)
    {
        Debug.assertTrue(getCells().getCount() == cells.getCount());
        for (int j = 0; j < cells.getCount(); j++)
        {
            CellPr source = getCells().get(j).getCellPr();
            if (source != null)
                cells.get(j).setCellPr(AttrCollectionExtension.deepClone(source));
        }
    }

    /// <summary>
    /// Removes floating attributes from all paragraphs within the row.
    /// </summary>
    /// <remarks>
    /// AM. DOC/RTF have paragraph floating attributes which repeat corresponding floating attributes of table.
    /// If we leave them we should change them along with table attributes otherwise output is not OK.
    /// I decided just remove them upon DOC/RTF import if paragraph is in floating table, this is the way floating table stored in DOCX, so
    /// we get more unified Model regardless format.
    /// Output is seems to be good.
    /// </remarks>
    void removeParagraphFloatingAttributes()
    {
        for (Paragraph paragraph : (Iterable<Paragraph>) getChildNodes(NodeType.PARAGRAPH, true))
            paragraph.getParaPr().removeFloatingAttrs();
    }

    //>>>>>>>> #region  IRowAttrSource

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IRowAttrSource.*/getDirectRowAttr(int key)
    {
        return mTablePr.getDirectAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IRowAttrSource.*/fetchRowAttr(int key)
    {
        Object value = mTablePr.get(key);
        return (value != null) ? value : ((IRowAttrSource)this).fetchInheritedRowAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IRowAttrSource.*/fetchInheritedRowAttr(int key)
    {
        if (getParentTable() != null)
        {
            TableStyle tableStyle = ms.as(getParentTable().getStyle(), TableStyle.class);
            if (tableStyle != null)
                return ((IRowAttrSource)tableStyle).fetchRowAttr(key);
        }
        return TablePr.fetchDefaultAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IRowAttrSource.*/setRowAttr(int key, Object value)
    {
        mTablePr.setAttr(key, value);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IRowAttrSource.*/clearRowAttrs()
    {
        mTablePr.clear();
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IRowAttrSource.*/resetToDefaultAttrs() throws Exception
    {
        ((IRowAttrSource)mTablePr).resetToDefaultAttrs();
    }

    //<<<<<<<< #endregion 

    /// <summary>
    /// Gets a boolean value indicating if the row has the given attribute specified directly or via table style.
    /// </summary>
    boolean hasAttribute(int key)
    {
        Object value = ((IRowAttrSource)this).getDirectRowAttr(key);
        if (value != null)
            return true;

        TableStyle tableStyle = ms.as(getParentTable().getStyle(), TableStyle.class);
        if (tableStyle == null)
            return false;

        value = ((IRowAttrSource)tableStyle).getDirectRowAttr(key);

        return (value != null);
    }

    /// <summary>
    /// Removes indent for aligned row.
    /// </summary>
    /// <remarks>
    /// See WORDSNET-25666.
    /// </remarks>
    void validateAlignedIndent()
    {
        if (!getDocument().getDocPr().CompatibilityOptions.isWord2013OrLaterCompatible())
            return;

        if (getTablePr().getAlignment() != TableAlignment.LEFT)
            getTablePr().remove(TableAttr.LEFT_INDENT);

        if (getTablePr().hasFormatRevision())
        {
            TablePr revPr = (TablePr)getTablePr().getFormatRevision().getRevPr();

            /*TableAlignment*/int revAlignment = revPr.containsKey(TableAttr.ALIGNMENT)
                ? revPr.getAlignment()
                : getTablePr().getAlignment();

            if (revAlignment != TableAlignment.LEFT)
                revPr.remove(TableAttr.LEFT_INDENT);
        }
    }

    /// <summary>
    /// Specifies an identifier for the row that is unique within the document part.
    /// </summary>
    int getParaId() { return mParaId; }
    void setParaId(int value) { mParaId = value; }

    /// <summary>
    /// Specifies version identifier for the row.
    /// </summary>
    int getTextId() { return mTextId; }
    void setTextId(int value) { mTextId = value; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public EditRevision /*ITrackableNode.*/getInsertRevision() { return getTablePr().getInsertRevision(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*ITrackableNode.*/setInsertRevision(EditRevision value) { getTablePr().setInsertRevision(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public EditRevision /*ITrackableNode.*/getDeleteRevision() { return getTablePr().getDeleteRevision(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*ITrackableNode.*/setDeleteRevision(EditRevision value) { getTablePr().setDeleteRevision(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public MoveRevision /*IMoveTrackableNode.*/getMoveFromRevision() { return getTablePr().getMoveFromRevision(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IMoveTrackableNode.*/setMoveFromRevision(MoveRevision value) { getTablePr().setMoveFromRevision(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public MoveRevision /*IMoveTrackableNode.*/getMoveToRevision() { return getTablePr().getMoveToRevision(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IMoveTrackableNode.*/setMoveToRevision(MoveRevision value) { getTablePr().setMoveToRevision(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IMoveTrackableNode.*/removeMoveRevisions()
    {
        getTablePr().remove(RevisionAttr.MOVE_FROM_REVISION);
        getTablePr().remove(RevisionAttr.MOVE_TO_REVISION);
    }

    /// <summary>
    /// Specifies an identifier for the row that is unique within the document part. See [MS-DOCX] 2.4.1 paraId.
    /// </summary>
    /// <remarks>
    /// AM. See remarks in Paragraph.mParaId
    /// </remarks>
    private int mParaId;

    /// <summary>
    /// Specifies version identifier for the row.
    /// </summary>
    private int mTextId;

    private TablePr mTablePr;
    private RowFormat mRowFormat;
    private CellCollection mCells;
}

