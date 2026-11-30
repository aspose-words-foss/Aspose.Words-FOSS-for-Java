// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 26/02/2012 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Implements the QUOTE field.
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
 * Retrieves the specified text.
 * </p>
 */
public class FieldQuote extends Field
{
    /*override*/ FieldUpdateAction updateCore() throws Exception
    {
        FieldQuoteUpdater updater = new FieldQuoteUpdater(this);
        return updater.update();
    }

    /**
     * Gets the text to retrieve.
     *
     * @return The text to retrieve.
     */
    public String getText() { return getFieldCodeCache().getArgumentAsString(TEXT_ARGUMENT_INDEX); }
    /**
     * Sets the text to retrieve.
     *
     * @param value The text to retrieve.
     */
    public void setText(String value) throws Exception { getFieldCodeCache().setArgument(TEXT_ARGUMENT_INDEX, value); }

    private static final int TEXT_ARGUMENT_INDEX = 0;
}

