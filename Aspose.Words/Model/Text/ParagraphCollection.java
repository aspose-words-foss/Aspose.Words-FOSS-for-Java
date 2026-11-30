// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 19/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Collections.msArrayList;


/**
 * Provides typed access to a collection of {@link com.aspose.words.Paragraph} nodes.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-paragraphs/">
 * Working with Paragraphs
 * </a>
 *  documentation article.
 * </p>
 */
public class ParagraphCollection extends NodeCollection<Paragraph>
{
    ParagraphCollection(CompositeNode parent)
    {
    	super(parent, NodeType.PARAGRAPH, false);
	
    }

    /**
     * Retrieves a {@link com.aspose.words.Paragraph} at the given index.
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
     * @return The corresponding {@link com.aspose.words.Paragraph} value.
     */
    public /*new*/ Paragraph get(int index) { return (Paragraph)super.get(index); }

    /**
     * Copies all paragraphs from the collection to a new array of paragraphs.
     *
     * @return An array of paragraphs.
     */
    public /*new*/ Paragraph[] toArray()
    {
        return msArrayList.toArray(this.<Paragraph>toList(), new Paragraph[0]);
    }
}

