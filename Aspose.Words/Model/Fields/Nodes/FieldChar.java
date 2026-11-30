// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 07/11/2006 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Base class for nodes that represent field characters in a document.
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
 * <p>
 * A complete field in a Microsoft Word document is a complex structure consisting of a field start character, field code, field separator character, field result and field end character. Some fields only have field start, field code and field end.
 * </p>
 * <p>
 * To easily insert a new field into a document, use the {@link com.aspose.words.DocumentBuilder#insertField(java.lang.String)} method.
 * </p>
 * </p>
 *
 * @see com.aspose.words.FieldStart
 * @see com.aspose.words.FieldSeparator
 * @see com.aspose.words.FieldEnd
 */
public abstract class FieldChar extends SpecialChar
{
    FieldChar(DocumentBase doc, char fieldChar, RunPr runPr, /*FieldType*/int type)
    {
    	super(doc, fieldChar, runPr);
	
        setFieldType(type);
    }

    /**
     * Returns a field for the field char.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * A new {@link com.aspose.words.Field} object is created each time the method is called.
     * </p>
     *
     * @return A field for the field char.
     */
    public Field getField()
    {
        return FieldBundle
            .getFieldBundle(this)
            .getField();
    }

    /**
     * Returns the type of the field.
     *
     * @return The type of the field. The returned value is one of {@link com.aspose.words.FieldType} constants.
     */
    public /*FieldType*/int getFieldType() { return mFieldType; };
    // Sets field type for this field char node. Used during WordML import for late assignment of field type.
    void setFieldType(/*FieldType*/int value) { mFieldType = value; };

    private /*FieldType*/int mFieldType;

    /**
     * Gets whether the parent field is locked (should not recalculate its result).
     *
     * @return Whether the parent field is locked (should not recalculate its result).
     */
    public boolean isLocked() { return mIsLocked; };
    /**
     * Sets whether the parent field is locked (should not recalculate its result).
     *
     * @param value Whether the parent field is locked (should not recalculate its result).
     */
    public void isLocked(boolean value) { mIsLocked = value; };

    private boolean mIsLocked;

    /**
     * Gets whether the current result of the field is no longer correct (stale) due to other modifications made to the document.
     *
     * @return Whether the current result of the field is no longer correct (stale) due to other modifications made to the document.
     */
    public boolean isDirty() { return mIsDirty; };
    /**
     * Sets whether the current result of the field is no longer correct (stale) due to other modifications made to the document.
     *
     * @param value Whether the current result of the field is no longer correct (stale) due to other modifications made to the document.
     */
    public void isDirty(boolean value) { mIsDirty = value; };

    private boolean mIsDirty;

    /// <summary>
    /// If true field result is not intended to be visible to the user.
    /// </summary>
    boolean isPrivate() { return mIsPrivate; }; void isPrivate(boolean value) { mIsPrivate = value; };

    private boolean mIsPrivate;

}

