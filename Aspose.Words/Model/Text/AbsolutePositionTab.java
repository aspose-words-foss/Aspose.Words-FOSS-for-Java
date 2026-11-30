// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 01/15/2012 by Denis Darkin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * An absolute position tab is a character which is used to advance the position on the current line of text when displaying this WordprocessingML content.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/aspose-words-document-object-model/">
 * Aspose.Words Document Object Model (DOM)
 * </a>
 *  documentation article.
 * </p>
 */
public class AbsolutePositionTab extends SpecialChar
{
    AbsolutePositionTab(DocumentBase doc, RunPr runPr)
    {
    	super(doc, ControlChar.TAB_CHAR, runPr);
	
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
     * Calls {@link com.aspose.words.DocumentVisitor#visitAbsolutePositionTab(com.aspose.words.AbsolutePositionTab)}.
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
        return visitorActionToBool(visitor.visitAbsolutePositionTab(this));
    }

    /// <summary>
    /// Specifies the location of the positional tab stop on the line, 
    /// as well as the alignment which shall be applied to text subsequent to this absolute position tab.
    /// </summary>
    /*AbsolutePositionTabAlignment*/int getAlignment() { return mAlignment; }
    void setAlignment(/*AbsolutePositionTabAlignment*/int value) { mAlignment = value; }

    /// <summary>
    /// Specifies the extents which shall be used to calculate the absolute positioning of this absolute position tab.
    /// </summary>
    /*AbsolutePositionTabPositioningBase*/int getPositioningBase() { return mPositioningBase; }
    void setPositioningBase(/*AbsolutePositionTabPositioningBase*/int value) { mPositioningBase = value; }

    /// <summary>
    /// Specifies the character which shall be used to fill in the space created by this absolute position tab.
    /// </summary>
    /*AbsolutePositionTabLeaderChar*/int getLeaderChar() { return mLeader; }
    void setLeaderChar(/*AbsolutePositionTabLeaderChar*/int value) { mLeader = value; }

    private /*AbsolutePositionTabAlignment*/int mAlignment = AbsolutePositionTabAlignment.DEFAULT;
    private /*AbsolutePositionTabLeaderChar*/int mLeader = AbsolutePositionTabLeaderChar.DEFAULT;
    private /*AbsolutePositionTabPositioningBase*/int mPositioningBase = AbsolutePositionTabPositioningBase.DEFAULT;
}

