// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 27/08/2010 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Implements the SET field.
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
 * Assigns new text to a bookmark.
 * </p>
 */
public class FieldSet extends Field
{
    /*override*/ FieldUpdateAction updateCore()
    {
        return new FieldUpdateActionSetBookmarkValue(this, getBookmarkName(), getBookmarkTextArgument());
    }

    /**
     * Gets the name of the bookmark.
     *
     * @return The name of the bookmark.
     */
    public String getBookmarkName() { return getFieldCodeCache().getArgumentAsString(BOOKMARK_NAME_ARGUMENT_INDEX); }
    /**
     * Sets the name of the bookmark.
     *
     * @param value The name of the bookmark.
     */
    public void setBookmarkName(String value) throws Exception { getFieldCodeCache().setArgument(BOOKMARK_NAME_ARGUMENT_INDEX, value); }

    /**
     * Gets the new text of the bookmark.
     *
     * @return The new text of the bookmark.
     */
    public String getBookmarkText() { return getFieldCodeCache().getArgumentAsString(BOOKMARK_TEXT_ARGUMENT_INDEX); }
    /**
     * Sets the new text of the bookmark.
     *
     * @param value The new text of the bookmark.
     */
    public void setBookmarkText(String value) throws Exception { getFieldCodeCache().setArgument(BOOKMARK_TEXT_ARGUMENT_INDEX, value); }

    private FieldArgument getBookmarkTextArgument() { return getFieldCodeCache().getArgument(BOOKMARK_TEXT_ARGUMENT_INDEX); }

    private static final int BOOKMARK_NAME_ARGUMENT_INDEX = 0;
    private static final int BOOKMARK_TEXT_ARGUMENT_INDEX = 1;
}

