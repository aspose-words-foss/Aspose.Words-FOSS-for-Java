// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 30/06/2004 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.ms;
import com.aspose.StringUtil;


/**
 * Represents a container for text of a footnote or endnote.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-footnote-and-endnote/">
 * Working with Footnote and Endnote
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
 * The {@link com.aspose.words.Footnote} class is used to represent both footnotes and endnotes in a Word document.
 * </p>
 * <p>
 * {@link com.aspose.words.Footnote} is an inline-level node and can only be a child of {@link com.aspose.words.Paragraph}.
 * </p>
 * <p>
 * {@link com.aspose.words.Footnote} can contain {@link com.aspose.words.Paragraph} and {@link com.aspose.words.Table} child nodes.
 * </p>
 * </p>
 *
 * @see com.aspose.words.Footnote#getFootnoteType()
 * @see com.aspose.words.DocumentBuilder#insertFootnote(int, java.lang.String)
 * @see com.aspose.words.FootnoteOptions
 * @see com.aspose.words.EndnoteOptions
 */
public class Footnote extends InlineStory implements ITrackableNode 
{
    /**
     * Initializes an instance of the {@link com.aspose.words.Footnote} class.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@link com.aspose.words.Footnote} is created, it belongs to the specified document, but is not yet part of the document and {@link com.aspose.words.Node#getParentNode()} is {@code null}.
     * </p>
     * <p>
     * To append {@link com.aspose.words.Footnote} to the document use {@link com.aspose.words.CompositeNode#insertAfter(com.aspose.words.Node, com.aspose.words.Node)} or {@link com.aspose.words.CompositeNode#insertBefore(com.aspose.words.Node, com.aspose.words.Node)} on the paragraph where you want the footnote inserted.
     * </p>
     * </p>
     *
     * @param doc The owner document.
     * @param footnoteType A {@link com.aspose.words.Footnote#getFootnoteType()} value that specifies whether this is a footnote or endnote. The value must be one of {@link com.aspose.words.FootnoteType} constants.
     */
    public Footnote(DocumentBase doc, /*FootnoteType*/int footnoteType)
    {
    	this(doc, footnoteType, true, "", new RunPr());
	
    }

    Footnote(DocumentBase doc, /*FootnoteType*/int footnoteType, boolean isAuto, String referenceMark, RunPr runPr)
    {
    	super(doc, runPr);
	
        mFootnoteType = footnoteType;
        mIsAuto = isAuto;
        mReferenceMark = referenceMark;
    }

    /**
     * Returns {@link com.aspose.words.NodeType#FOOTNOTE}.
     *
     * @return {@link com.aspose.words.NodeType#FOOTNOTE}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.FOOTNOTE; }

    /**
     * Returns {@link com.aspose.words.StoryType#FOOTNOTES} or {@link com.aspose.words.StoryType#ENDNOTES}.
     *
     * @return {@link com.aspose.words.StoryType#FOOTNOTES} or {@link com.aspose.words.StoryType#ENDNOTES}. The returned value is one of {@link com.aspose.words.StoryType} constants.
     */
    public /*override*/ /*StoryType*/int getStoryType()
    {
        switch (mFootnoteType)
        {
            case FootnoteType.FOOTNOTE: return StoryType.FOOTNOTES;
            case FootnoteType.ENDNOTE: return StoryType.ENDNOTES;
            default: throw new IllegalStateException("Unknown footnote type.");
        }
    }

    /**
     * Returns a value that specifies whether this is a footnote or endnote.
     *
     * @return A value that specifies whether this is a footnote or endnote. The returned value is one of {@link com.aspose.words.FootnoteType} constants.
     */
    public /*FootnoteType*/int getFootnoteType() { return mFootnoteType; }

    /**
     * Holds a value that specifies whether this is a auto-numbered footnote or footnote with user defined custom reference mark.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * {@link com.aspose.words.Footnote#getReferenceMark()} / {@link com.aspose.words.Footnote#setReferenceMark(java.lang.String)} initialized with empty string if {@link com.aspose.words.Footnote#isAuto()} / {@link com.aspose.words.Footnote#isAuto(boolean)} set to {@code false}.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isAuto() { return mIsAuto; }
    /**
     * Holds a value that specifies whether this is a auto-numbered footnote or footnote with user defined custom reference mark.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * {@link com.aspose.words.Footnote#getReferenceMark()} / {@link com.aspose.words.Footnote#setReferenceMark(java.lang.String)} initialized with empty string if {@link com.aspose.words.Footnote#isAuto()} / {@link com.aspose.words.Footnote#isAuto(boolean)} set to {@code false}.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void isAuto(boolean value) 
    {
        mIsAuto = value;
        if (!mIsAuto)
            mReferenceMark = "";
    }

    //FIX 4993: Holds user defined custom reference mark for non-autonumbered footnotes.
    /**
     * Gets/sets custom reference mark to be used for this footnote. Default value is <b>empty string</b>, meaning auto-numbered footnotes are used.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If this property is set to <b>empty string</b> or {@code null}, then {@link com.aspose.words.Footnote#isAuto()} / {@link com.aspose.words.Footnote#isAuto(boolean)} property will automatically be set to {@code true}, if set to anything else then {@link com.aspose.words.Footnote#isAuto()} / {@link com.aspose.words.Footnote#isAuto(boolean)} will be set to {@code false}.
     * </p>
     * <p>
     * RTF-format can only store 1 symbol as custom reference mark, so upon export only the first symbol will be written others will be discard.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getReferenceMark() { return mReferenceMark; }
    /**
     * Gets/sets custom reference mark to be used for this footnote. Default value is <b>empty string</b>, meaning auto-numbered footnotes are used.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If this property is set to <b>empty string</b> or {@code null}, then {@link com.aspose.words.Footnote#isAuto()} / {@link com.aspose.words.Footnote#isAuto(boolean)} property will automatically be set to {@code true}, if set to anything else then {@link com.aspose.words.Footnote#isAuto()} / {@link com.aspose.words.Footnote#isAuto(boolean)} will be set to {@code false}.
     * </p>
     * <p>
     * RTF-format can only store 1 symbol as custom reference mark, so upon export only the first symbol will be written others will be discard.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setReferenceMark(String value) {
        // TODO WORDSNET-23410 A footnote with no reference mark and not auto. Valid in Word, rendered as nothing.
        mReferenceMark = value;
        mIsAuto = !StringUtil.hasChars(mReferenceMark);
    }

    /**
     * Gets the actual text of the reference mark displayed in the document for this footnote.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * To initially populate values of this property for all reference marks of the document, or to update the values after changes in the document that might affect the reference marks, you must execute the {@link com.aspose.words.Document#updateActualReferenceMarks()} method. Updating fields ( {@link com.aspose.words.Document#updateFields()}) may also be necessary to get the correct result.
     * </p>
     *
     * @return The actual text of the reference mark displayed in the document for this footnote.
     */
    public String getActualReferenceMark()
    {
        if (!isAuto())
            return (mReferenceMark != null ? mReferenceMark : "");

        if (mIndex < 0)
            return ""; // The value is not populated yet.

        Section parentSection = (Section)getAncestor(NodeType.SECTION);
        if (parentSection == null)
            return "";

        Document document = ms.as(getDocument(), Document.class);
        if (document == null)
            return "";

        /*NumberStyle*/int numberStyle = (getFootnoteType() == FootnoteType.FOOTNOTE)
            ? parentSection.getPageSetup().getFootnoteOptions().getNumberStyle()
            : parentSection.getPageSetup().getEndnoteOptions().getNumberStyle();

        return NumberConverter.numberToString(mIndex, numberStyle, true);
    }

    /// <summary>
    /// Gets or sets the actual index of this footnote on the page/section/document depending on the current
    /// footnote or endnote options.
    /// </summary>
    int getIndex() { return mIndex; }
    void setIndex(int value) { mIndex = value; }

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
     * <p>
     * Calls DocumentVisitor.VisitFootnoteStart, then calls Accept for all child nodes of the footnote and calls DocumentVisitor.VisitFootnoteEnd at the end.
     * </p>
     *
     * @param visitor The visitor that will visit the nodes.
     * @return True if all nodes were visited; false if {@link com.aspose.words.DocumentVisitor} stopped the operation before visiting all nodes.
     */
    public /*override*/ boolean accept(DocumentVisitor visitor) throws Exception
    {
        return acceptCore(visitor);
    }

    /**
     * Accepts a visitor for visiting the start of the footnote.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptStart(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitFootnoteStart(this);
    }

    /**
     * Accepts a visitor for visiting the end of the footnote.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptEnd(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitFootnoteEnd(this);
    }

    void setFootnoteType(/*FootnoteType*/int type)
    {
        mFootnoteType = type;
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public EditRevision /*ITrackableNode.*/getInsertRevision() { return getRunPr().getInsertRevision(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*ITrackableNode.*/setInsertRevision(EditRevision value) { getRunPr().setInsertRevision(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public EditRevision /*ITrackableNode.*/getDeleteRevision() { return getRunPr().getDeleteRevision(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*ITrackableNode.*/setDeleteRevision(EditRevision value) { getRunPr().setDeleteRevision(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public MoveRevision /*IMoveTrackableNode.*/getMoveFromRevision() { return getRunPr().getMoveFromRevision(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IMoveTrackableNode.*/setMoveFromRevision(MoveRevision value) { getRunPr().setMoveFromRevision(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public MoveRevision /*IMoveTrackableNode.*/getMoveToRevision() { return getRunPr().getMoveToRevision(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IMoveTrackableNode.*/setMoveToRevision(MoveRevision value) { getRunPr().setMoveToRevision(value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IMoveTrackableNode.*/removeMoveRevisions()
    {
        getRunPr().remove(RevisionAttr.MOVE_FROM_REVISION);
        getRunPr().remove(RevisionAttr.MOVE_TO_REVISION);
    }

    private /*FootnoteType*/int mFootnoteType;
    private boolean mIsAuto;
    private String mReferenceMark;
    private int mIndex = -1;
}

