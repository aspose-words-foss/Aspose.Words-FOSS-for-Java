// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 22/01/2016 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.ArrayList;
import com.aspose.ms.System.Collections.msArrayList;


/**
 * Builds a complex field argument consisting of fields, nodes, and plain text.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-fields/">
 * Working with Fields
 * </a>
 *  documentation article.
 * </p>
 */
public class FieldArgumentBuilder implements IFieldBuildingBlock
{
    /**
     * Initializes an instance of the {@link com.aspose.words.FieldArgumentBuilder} class.
     */
    public FieldArgumentBuilder()
    {
        mBuildingBlocks = new ArrayList<IFieldBuildingBlock>();
    }

    /**
     * Adds a plain text to the argument.
     */
    public FieldArgumentBuilder addText(String text)
    {
        msArrayList.add(mBuildingBlocks, new TextFieldBuildingBlock(text));

        return this;
    }

    /**
     * Adds a node to the argument.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Only text level nodes are supported at the moment.
     * </p>
     */
    public FieldArgumentBuilder addNode(Inline node)
    {
        msArrayList.add(mBuildingBlocks, new NodeFieldBuildingBlock(node));

        return this;
    }

    /**
     * Adds a field represented by a {@link com.aspose.words.FieldBuilder} to the argument.
     */
    public FieldArgumentBuilder addField(FieldBuilder fieldBuilder)
    {
        msArrayList.add(mBuildingBlocks, fieldBuilder);

        return this;
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFieldBuildingBlock.*/buildBlock(DocumentBuilder documentBuilder) throws Exception
    {
        for (IFieldBuildingBlock buildingBlock : mBuildingBlocks)
            buildingBlock.buildBlock(documentBuilder);
    }

    private /*final*/ ArrayList<IFieldBuildingBlock> mBuildingBlocks;
}

