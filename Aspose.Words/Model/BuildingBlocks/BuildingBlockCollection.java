// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 04/03/2009 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Collections.msArrayList;


/**
 * A collection of {@link com.aspose.words.BuildingBlock} objects in the document.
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
 * You do not create instances of this class directly. To access a collection of building blocks use the {@link com.aspose.words.GlossaryDocument#getBuildingBlocks()} property.
 * </p>
 * </p>
 *
 * @see com.aspose.words.GlossaryDocument
 * @see com.aspose.words.GlossaryDocument#getBuildingBlocks()
 * @see com.aspose.words.BuildingBlock
 */
public class BuildingBlockCollection extends NodeCollection<BuildingBlock>
{
    BuildingBlockCollection(GlossaryDocument parent)
    {
    	super(parent, NodeType.BUILDING_BLOCK, false);
	
    }

    /**
     * Retrieves a building block at the given index.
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
     * @param index An index into the list of building blocks.
     * @return The corresponding {@link com.aspose.words.BuildingBlock} value.
     */
    public /*new*/ BuildingBlock get(int index) { return (BuildingBlock)super.get(index); }

    /**
     * Copies all building blocks from the collection to a new array of building blocks.
     *
     * @return An array of building blocks.
     */
    public /*new*/ BuildingBlock[] toArray()
    {
        return msArrayList.toArray(this.<BuildingBlock>toList(), new BuildingBlock[0]);
    }
}

