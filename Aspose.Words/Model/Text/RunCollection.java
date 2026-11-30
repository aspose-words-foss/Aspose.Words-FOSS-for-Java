// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 19/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Collections.msArrayList;


/**
 * Provides typed access to a collection of {@link com.aspose.words.Run} nodes.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/programming-with-documents/">
 * Programming with Documents
 * </a>
 *  documentation article.
 * </p>
 */
public class RunCollection extends NodeCollection<Run>
{
    RunCollection(CompositeNode parent)
    {
    	super(parent, NodeType.RUN, false);
	
    }

    /**
     * Retrieves a {@link com.aspose.words.Run} at the given index.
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
     * @return The corresponding {@link com.aspose.words.Run} value.
     */
    public /*new*/ Run get(int index) { return (Run)super.get(index); }

    /**
     * Copies all runs from the collection to a new array of runs.
     *
     * @return An array of runs.
     */
    public /*new*/ Run[] toArray()
    {
        return msArrayList.toArray(this.<Run>toList(), new Run[0]);
    }
}

