// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 29/02/2012 by Alexey Morozov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;


/**
 * Represents a <b>SubDocument</b> - which is a reference to an externally stored document.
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
 * In this version of Aspose.Words, {@link com.aspose.words.SubDocument} nodes do not provide public methods and properties to create or modify a subdocument. In this version you are not able to instantiate {@link com.aspose.words.SubDocument} nodes or modify existing except deleting them.
 * </p>
 * <p>
 * {@link com.aspose.words.SubDocument} can only be a child of {@link com.aspose.words.Paragraph}.
 * </p>
 * </p>
 */
public class SubDocument extends Node
{
    /// <summary>
    /// no public ctor.
    /// </summary>
    /// AM. I briefly tested insertion of SubDocuments into different containers such as paragraph, table or custom xml markup and 
    /// found that SubDocument is not "real" inline. For example, it can not be child of table cell paragraph. Word accepts it but move out 
    /// subDocument out of table and so on. Since SubDocument manipulation is not available for customers it's OK now.
    /// I raised separate task WORDSNET-6087 that must be completed before this ctor is made public.
    SubDocument(DocumentBase doc, String fileName)
    {
    	super(doc);
	
        setFileName(fileName);
    }

    /// <summary>
    /// Gets/sets filename of this SubDocument node.
    /// <para>
    /// <b>Note</b>It is user responsibility to check that filename is valid or 
    /// referred document can be accessed, this filename is written as is.
    /// </para>
    /// <para>Can not be null or empty string.</para>
    /// </summary>
    String getFileName() { return mFileName; }
    void setFileName(String value)
    {
        ArgumentUtil.checkHasChars(value, "fileName");
        mFileName = value;
    }

    /**
     * Returns {@link com.aspose.words.NodeType#SUB_DOCUMENT}.
     *
     * @return {@link com.aspose.words.NodeType#SUB_DOCUMENT}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.SUB_DOCUMENT; }


    /**
     * Accepts a visitor.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Enumerates over this node and all of its children. Each node calls a corresponding method on {@link com.aspose.words.DocumentVisitor}.
     * </p>
     * <p>
     * For more info see the Visitor design pattern.
     * </p>
     * </p>
     *
     * @param visitor The visitor that will visit the nodes.
     * @return True if all nodes were visited; false if {@link com.aspose.words.DocumentVisitor} stopped the operation before visiting all nodes.
     */
    public /*override*/ boolean accept(DocumentVisitor visitor) throws Exception
    {
        return visitorActionToBool(visitor.visitSubDocument(this));
    }

    private String mFileName;

}

