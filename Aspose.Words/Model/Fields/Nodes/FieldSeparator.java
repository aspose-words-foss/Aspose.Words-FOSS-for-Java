// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Represents a Word field separator that separates the field code from the field result.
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
 * {@link com.aspose.words.FieldSeparator} is an inline-level node and represented by the {@link com.aspose.words.ControlChar#FIELD_SEPARATOR_CHAR} control character in the document.
 * </p>
 * <p>
 * {@link com.aspose.words.FieldSeparator} can only be a child of {@link com.aspose.words.Paragraph}.
 * </p>
 * <p>
 * A complete field in a Microsoft Word document is a complex structure consisting of a field start character, field code, field separator character, field result and field end character. Some fields only have field start, field code and field end.
 * </p>
 * <p>
 * To easily insert a new field into a document, use the {@link com.aspose.words.DocumentBuilder#insertField(java.lang.String)} method.
 * </p>
 * </p>
 */
public class FieldSeparator extends FieldChar
{
    /// <summary>
    /// Initializes a new instance of this class.
    /// </summary>
    FieldSeparator(DocumentBase doc, RunPr runPr, /*FieldType*/int type)
    {
    	super(doc, ControlChar.FIELD_SEPARATOR_CHAR, runPr, type);
	
        mOleObject = null;  // To satisfy Java final.
    }

    /// <summary>
    /// Initializes a new instance of this class with associated OleObject.
    /// 
    /// </summary>
    FieldSeparator(DocumentBase doc, RunPr runPr, /*FieldType*/int type, OleObject oleObject)
    {
    	super(doc, ControlChar.FIELD_SEPARATOR_CHAR, runPr, type);
	
        mOleObject = oleObject;
    }

    /**
     * Returns {@link com.aspose.words.NodeType#FIELD_SEPARATOR}.
     *
     * @return {@link com.aspose.words.NodeType#FIELD_SEPARATOR}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.FIELD_SEPARATOR; }

    /// <summary>
    /// Data of a linked OLE object.
    /// This is only set for LINK fields that link data using text, rtf or HTML format.
    /// All other OLE objects are represented in the model as a Shape object.
    /// 
    /// It is interesting to note that it does not really store the actual data of an OLE object,
    /// it stores some "proxy" or whatever and in theory, MS Word can regenerate this if we don't write it.
    /// 
    /// MS Word WordML does not store this.
    /// MS Word DOC stores this.
    /// MS Word RTF probably needs it because it stores some data.
    /// 
    /// It would be nice if we can get rid of this, but if I don't write it to DOC,
    /// the user has to do manual update for the object in MS Word before he can work with it.
    /// 
    /// So for the time being, lets keep this in the model.
    /// </summary>
    OleObject getOleObject() { return mOleObject; };

    private OleObject mOleObject;

    /**
     * Accepts a visitor.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Calls {@link com.aspose.words.DocumentVisitor#visitFieldSeparator(com.aspose.words.FieldSeparator)}.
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
        return visitorActionToBool(visitor.visitFieldSeparator(this));
    }
}

