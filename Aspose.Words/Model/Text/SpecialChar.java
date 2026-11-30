// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 21/05/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Base class for special characters in the document.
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
 * A Microsoft Word document can include a number of special characters that represent fields, form fields, shapes, OLE objects, footnotes etc. For the list of special characters see {@link com.aspose.words.ControlChar}.
 * </p>
 * <p>
 * {@link com.aspose.words.SpecialChar} is an inline-node and can only be a child of {@link com.aspose.words.Paragraph}.
 * </p>
 * <p>
 * {@link com.aspose.words.SpecialChar} char is used as a base class for more specific classes that represent special characters that Aspose.Words provides programmatic access for. The {@link com.aspose.words.SpecialChar} class is also used itself to represent special character for which Aspose.Words does not provide detailed programmatic access.
 * </p>
 * </p>
 */
public class SpecialChar extends Inline
{
    SpecialChar(DocumentBase doc, char ch, RunPr runPr)
    {
    	super(doc, runPr);
	
        mChar = ch;
        mText = Character.toString(ch);
    }

    /**
     * Returns {@link com.aspose.words.NodeType#SPECIAL_CHAR}.
     *
     * @return {@link com.aspose.words.NodeType#SPECIAL_CHAR}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.SPECIAL_CHAR; }

    /// <summary>
    /// Gets the special character that this node represents.
    /// </summary>
    char getChar() { return mChar; };

    private char mChar;

    /**
     * Accepts a visitor.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Calls {@link com.aspose.words.DocumentVisitor#visitSpecialChar(com.aspose.words.SpecialChar)}.
     * </p>
     * <p>
     * For more info see the Visitor design pattern.
     * </p>
     * </p>
     *
     * @param visitor The visitor that will visit the node.
     * @return {@code false} if the visitor requested the enumeration to stop.
     */
    public /*override*/ boolean accept(DocumentVisitor visitor) throws Exception
    {
        return visitorActionToBool(visitor.visitSpecialChar(this));
    }

    /**
     * Gets the special character that this node represents.
     *
     * @return The string that contains the character that this node represents.
     */
    public /*override*/ String getText()
    {
        return mText;
    }

    private /*final*/ String mText;
}

