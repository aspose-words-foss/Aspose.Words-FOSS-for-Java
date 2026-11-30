// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 30/10/2011 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Implements the GLOSSARY field.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-fields/">
 * Working with Fields
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * Inserts a glossary entry.
 * </p>
 */
public class FieldGlossary extends Field implements IFieldAutoTextCode
{
    /*override*/ FieldUpdateAction updateCore() throws Exception
    {
        return FieldAutoTextUpdater.update(this);
    }

    /**
     * Gets the name of the glossary entry to insert.
     *
     * @return The name of the glossary entry to insert.
     */
    public String getEntryName() { return getFieldCodeCache().getArgumentAsString(ENTRY_NAME_ARGUMENT_INDEX); }
    /**
     * Sets the name of the glossary entry to insert.
     *
     * @param value The name of the glossary entry to insert.
     */
    public void setEntryName(String value) throws Exception { getFieldCodeCache().setArgument(ENTRY_NAME_ARGUMENT_INDEX, value); }

    //JAVA-deleted Namesake Explicit Interface Implementation property:
    //String IFieldAutoTextCode.EntryName

    private static final int ENTRY_NAME_ARGUMENT_INDEX = 0;
}

