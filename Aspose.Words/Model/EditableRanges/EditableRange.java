// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 31/05/2013 by Andrey Noskov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Represents a single editable range.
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
 * {@link com.aspose.words.EditableRange} is a "facade" object that encapsulates two nodes {@link com.aspose.words.EditableRange#getEditableRangeStart()} and {@link com.aspose.words.EditableRange#getEditableRangeEnd()} in a document tree and allows to work with an editable range as a single object.
 * </p>
 * </p>
 */
public class EditableRange
{
    EditableRange(EditableRangeStart editableRangeStart)
    {
        if (editableRangeStart == null)
            throw new NullPointerException("Value cannot be null.\r\nParameter name: " + "editableRangeStart");
        mEditableRangeStart = editableRangeStart;
    }

    /**
     * Removes the editable range from the document. Does not remove content inside the editable range.
     */
    public void remove() throws Exception
    {
        getEditableRangeStart().remove();
        getEditableRangeEnd().remove();
    }

    /**
     * Gets the editable range identifier.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The region must be demarcated using the {@link com.aspose.words.EditableRange#getEditableRangeStart()} and {@link com.aspose.words.EditableRange#getEditableRangeEnd()}
     * </p>
     * <p>
     * Editable range identifiers are supposed to be unique across a document and Aspose.Words automatically maintains editable range identifiers when loading, saving and combining documents.
     * </p>
     * </p>
     *
     * @return The editable range identifier.
     */
    public int getId() { return mEditableRangeStart.getId(); }

    /**
     * Gets the single user for editable range.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This editor can be stored in one of the following forms:
     * </p>
     * <p>
     * DOMAIN\Username - for users whose access shall be authenticated using the current user's domain credentials.
     * </p>
     * <p>
     * user@domain.com - for users whose access shall be authenticated using the user's e-mail address as credentials.
     * </p>
     * <p>
     * user - for users whose access shall be authenticated using the current user's machine credentials.
     * </p>
     * <p>
     * Single user and editor group cannot be set simultaneously for the specific editable range, if the one is set, the other will be clear.
     * </p>
     * </p>
     *
     * @return The single user for editable range.
     */
    public String getSingleUser() { return getEditableRangeStart().getSingleUser(); }
    /**
     * Sets the single user for editable range.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This editor can be stored in one of the following forms:
     * </p>
     * <p>
     * DOMAIN\Username - for users whose access shall be authenticated using the current user's domain credentials.
     * </p>
     * <p>
     * user@domain.com - for users whose access shall be authenticated using the user's e-mail address as credentials.
     * </p>
     * <p>
     * user - for users whose access shall be authenticated using the current user's machine credentials.
     * </p>
     * <p>
     * Single user and editor group cannot be set simultaneously for the specific editable range, if the one is set, the other will be clear.
     * </p>
     * </p>
     *
     * @param value The single user for editable range.
     */
    public void setSingleUser(String value)
    {
        getEditableRangeStart().setSingleUser(value);
        getEditableRangeStart().setEditorGroup(EditorType.UNSPECIFIED);
    }

    /**
     * Gets an alias (or editing group) which shall be used to determine if the current user shall be allowed to edit this editable range.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Single user and editor group cannot be set simultaneously for the specific editable range, if the one is set, the other will be clear.
     * </p>
     * </p>
     *
     * @return An alias (or editing group) which shall be used to determine if the current user shall be allowed to edit this editable range. The returned value is one of {@link com.aspose.words.EditorType} constants.
     */
    public /*EditorType*/int getEditorGroup() { return getEditableRangeStart().getEditorGroup(); }
    /**
     * Sets an alias (or editing group) which shall be used to determine if the current user shall be allowed to edit this editable range.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Single user and editor group cannot be set simultaneously for the specific editable range, if the one is set, the other will be clear.
     * </p>
     * </p>
     *
     * @param value An alias (or editing group) which shall be used to determine if the current user shall be allowed to edit this editable range. The value must be one of {@link com.aspose.words.EditorType} constants.
     */
    public void setEditorGroup(/*EditorType*/int value)
    {
        getEditableRangeStart().setEditorGroup(value);
        getEditableRangeStart().setSingleUser("");
    }

    /**
     * Gets the node that represents the start of the editable range.
     *
     * @return The node that represents the start of the editable range.
     */
    public EditableRangeStart getEditableRangeStart() { return mEditableRangeStart; }

    /**
     * Gets the node that represents the end of the editable range.
     *
     * @return The node that represents the end of the editable range.
     */
    public EditableRangeEnd getEditableRangeEnd() throws Exception
    {
        if (mEditableRangeEnd == null)
            mEditableRangeEnd = EditableRangeFinder.findEditableRangeEnd(mEditableRangeStart.getDocument(), getId());
        return mEditableRangeEnd;
    }

    private /*final*/ EditableRangeStart mEditableRangeStart;
    
    /// <summary>
    /// This is not really nice when editable range end can be deleted from the document and this will not get updated.
    /// </summary>
    private EditableRangeEnd mEditableRangeEnd;
}

