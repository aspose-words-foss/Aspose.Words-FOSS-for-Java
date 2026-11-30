// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Represents an end of a Word field in a document.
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
 * {@link com.aspose.words.FieldEnd} is an inline-level node and represented by the {@link com.aspose.words.ControlChar#FIELD_END_CHAR} control character in the document.
 * </p>
 * <p>
 * {@link com.aspose.words.FieldEnd} can only be a child of {@link com.aspose.words.Paragraph}.
 * </p>
 * <p>
 * A complete field in a Microsoft Word document is a complex structure consisting of a field start character, field code, field separator character, field result and field end character. Some fields only have field start, field code and field end.
 * </p>
 * <p>
 * To easily insert a new field into a document, use the {@link com.aspose.words.DocumentBuilder#insertField(java.lang.String)} method.
 * </p>
 * </p>
 */
public class FieldEnd extends FieldChar
{
    /// <summary>
    /// Initializes a new instance of this class.
    /// </summary>
    /// <param name="doc">The owner document.</param>
    /// <param name="runPr">Run attributes of the field character.</param>
    /// <param name="type">The type of the field.</param>
    /// <param name="hasSeparator">Indicates whether this field has a field separator or not.
    /// This MUST be set properly, otherwise some code might give exceptions.</param>
    FieldEnd(DocumentBase doc, RunPr runPr, /*FieldType*/int type, boolean hasSeparator)
    {
    	super(doc, ControlChar.FIELD_END_CHAR, runPr, type);
	
        hasSeparator(hasSeparator);
    }

    /**
     * Returns {@link com.aspose.words.NodeType#FIELD_END}.
     *
     * @return {@link com.aspose.words.NodeType#FIELD_END}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.FIELD_END; }

    /**
     * Returns {@code true} if this field has a separator.
     *
     * @return {@code true} if this field has a separator.
     */
    public boolean hasSeparator() { return mHasSeparator; }; private void hasSeparator(boolean value) { mHasSeparator = value; };

    private boolean mHasSeparator;

    FieldNumberRevision getNumberRevision() { return getRunPr().getNumberRevision(); }
    void setNumberRevision(FieldNumberRevision value) { getRunPr().setNumberRevision(value); }

    void setHasSeparator(boolean value)
    {
        hasSeparator(value);
    }

    /**
     * Accepts a visitor.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Calls {@link com.aspose.words.DocumentVisitor#visitFieldEnd(com.aspose.words.FieldEnd)}.
     * </p>
     * <p>
     * For more info see the Visitor design pattern.
     * </p>
     * </p>
     *
     * @param visitor The visitor that will visit the node.
     * @return <b>False</b> if the visitor requested the enumeration to stop.
     */
    public /*override*/ boolean accept(DocumentVisitor visitor) throws Exception
    {
        return visitorActionToBool(visitor.visitFieldEnd(this));
    }
}

