// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 17/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Collections.msArrayList;


/**
 * Provides typed access to a collection of {@link com.aspose.words.Cell} nodes.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-tables/">
 * Working with Tables
 * </a>
 *  documentation article.
 * </p>
 */
public class CellCollection extends NodeCollection<Cell>
{
    CellCollection(CompositeNode parent)
    {
    	super(parent, NodeType.CELL, false);
	
    }

    /**
     * Retrieves a {@link com.aspose.words.Cell} at the given index.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The index is zero-based.
     * </p>
     * <p>
     * Negative indexes are allowed and indicate access from the back of the collection. For example -1 means the last item, -2 means the second before last and so on.
     * </p>
     * <p>
     * If index is greater than or equal to the number of items in the list, this returns a null reference.
     * </p>
     * <p>
     * If index is negative and its absolute value is greater than the number of items in the list, this returns a null reference.
     * </p>
     * </p>
     *
     * @param index An index into the collection.
     * @return The corresponding {@link com.aspose.words.Cell} value.
     */
    public /*new*/ Cell get(int index) { return (Cell)super.get(index); }

    /**
     * Copies all cells from the collection to a new array of cells.
     *
     * @return An array of cells.
     */
    public /*new*/ Cell[] toArray()
    {
        return msArrayList.toArray(this.<Cell>toList(), new Cell[0]);
    }

    /// <summary>
    /// Returns true if any cell has format revision.
    /// </summary>
    boolean hasFormatRevision()
    {
        for (Cell cell : (Iterable<Cell>) this)
            if(cell.getCellPr().hasFormatRevision())
                return true;

        return false;
    }
}

