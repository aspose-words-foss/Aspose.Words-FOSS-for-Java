// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Base class for inline-level nodes that can contain paragraphs and tables.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/logical-levels-of-nodes-in-a-document/">
 * Logical Levels of Nodes in a Document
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
 * {@link com.aspose.words.InlineStory} is a container for block-level nodes {@link com.aspose.words.Paragraph} and {@link com.aspose.words.Table}.
 * </p>
 * <p>
 * The classes that derive from {@link com.aspose.words.InlineStory} are inline-level nodes that can contain their own text (paragraphs and tables). For example, a {@link com.aspose.words.Comment} node contains text of a comment and a {@link com.aspose.words.Footnote} contains text of a footnote.
 * </p>
 * </p>
 */
public abstract class InlineStory extends CompositeNode<Node> implements IInline, IStory
{
    InlineStory(DocumentBase doc, RunPr runPr)
    {
    	super(doc);
	
        if (runPr == null)
            throw new NullPointerException("Value cannot be null.\r\nParameter name: " + "runPr");

        setRunPr(runPr);
    }

    /**
     * Returns the type of the story.
     *
     * @return The type of the story. The returned value is one of {@link com.aspose.words.StoryType} constants.
     */
    public abstract /*StoryType*/int getStoryType();

    /**
     * Retrieves the parent {@link com.aspose.words.Paragraph} of this node.
     *
     * @return The corresponding {@link com.aspose.words.Paragraph} value.
     */
    public Paragraph getParentParagraph() { return (Paragraph)getAncestor(NodeType.PARAGRAPH); }

    /**
     * Gets the first paragraph in the story.
     *
     * @return The first paragraph in the story.
     */
    public Paragraph getFirstParagraph() { return (Paragraph)getChild(NodeType.PARAGRAPH, 0, false); }

    /**
     * Gets the last paragraph in the story.
     *
     * @return The last paragraph in the story.
     */
    public Paragraph getLastParagraph() { return (Paragraph)getChild(NodeType.PARAGRAPH, -1, false); }

    /**
     * Gets a collection of paragraphs that are immediate children of the story.
     *
     * @return A collection of paragraphs that are immediate children of the story.
     */
    public ParagraphCollection getParagraphs() { return (mParagraphs != null ? mParagraphs : (mParagraphs = new ParagraphCollection(this))); }

    /**
     * Gets a collection of tables that are immediate children of the story.
     *
     * @return A collection of tables that are immediate children of the story.
     */
    public TableCollection getTables() { return (mTables != null ? mTables : (mTables = new TableCollection(this))); }

    /**
     * Returns true if this object was inserted in Microsoft Word while change tracking was enabled.
     *
     * @return True if this object was inserted in Microsoft Word while change tracking was enabled.
     */
    public boolean isInsertRevision() { return InlineHelper.isInsertRevision(this); }

    /**
     * Returns true if this object was deleted in Microsoft Word while change tracking was enabled.
     *
     * @return True if this object was deleted in Microsoft Word while change tracking was enabled.
     */
    public boolean isDeleteRevision() { return InlineHelper.isDeleteRevision(this); }

    /**
     * Returns {@code true} if this object was moved (deleted) in Microsoft Word while change tracking was enabled.
     *
     * @return {@code true} if this object was moved (deleted) in Microsoft Word while change tracking was enabled.
     */
    public boolean isMoveFromRevision() { return InlineHelper.isMoveFromRevision(this); }

    /**
     * Returns {@code true} if this object was moved (inserted) in Microsoft Word while change tracking was enabled.
     *
     * @return {@code true} if this object was moved (inserted) in Microsoft Word while change tracking was enabled.
     */
    public boolean isMoveToRevision() { return InlineHelper.isMoveToRevision(this); }

    /**
     * Provides access to the font formatting of the anchor character of this object.
     *
     * @return The corresponding {@link com.aspose.words.Font} value.
     */
    public Font getFont() { return (mFont != null ? mFont : (mFont = new Font(this, getDocument()))); }

    RunPr getRunPr() { return mRunPr; }; void setRunPr(RunPr value) { mRunPr = value; };

    private RunPr mRunPr;

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public RunPr /*IInline.*/getRunPr_IInline() { return getRunPr(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IInline.*/setRunPr_IInline(RunPr value) { setRunPr(value); }

    /// <summary>
    /// Added by VA for DOCX import.
    /// </summary>
    void setRunPrInternal(RunPr runPr)
    {
        setRunPr(runPr);
    }

    /*override*/ Node deepClone(boolean isCloneChildren, INodeCloningListener cloningListener)
    {
        InlineStory lhs = (InlineStory)super.deepClone(isCloneChildren, cloningListener);
        lhs.setRunPr(AttrCollectionExtension.deepClone(getRunPr()));
        lhs.mFont = null;
        lhs.mParagraphs = null;
        lhs.mTables = null;
        return lhs;
    }

    /**
     * If the last child is not a paragraph, creates and appends one empty paragraph.
     */
    public void ensureMinimum()
    {
        WordUtil.ensureNonEmptyStory(this);
    }

    /// <summary>
    /// Allows to insert block level nodes.
    /// </summary>
    /*override*/ boolean canInsert(Node newChild)
    {
        return NodeUtil.isBlockLevelNode(newChild);
    }

    /// <summary>
    /// Creates a fully expanded version of the RunPr object.
    /// </summary>
    RunPr getExpandedRunPr(/*RunPrExpandFlags*/int flags)
    {
        return InlineHelper.getExpandedRunPr(this, flags);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Paragraph /*IInline.*/getParentParagraph_IInline() { return this.getParentParagraph(); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public DocumentBase /*IInline.*/getDocument_IInline() { return this.getDocument(); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public RunPr /*IInline.*/getExpandedRunPr_IInline(/*RunPrExpandFlags*/int flags)
    {
        return InlineHelper.getExpandedRunPr(this, flags);
    }

    //>>>>>>>> #region  IRunAttrSource

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IRunAttrSource.*/getDirectRunAttr(int key)
    {
        return getRunPr().getDirectAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IRunAttrSource.*/getDirectRunAttr(int key, /*RevisionsView*/int revisionsView)
    {
        return getRunPr().getDirectAttr(key, revisionsView);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IRunAttrSource.*/fetchInheritedRunAttr(int fontAttr)
    {
        return InlineHelper.fetchInheritedAttr(this, fontAttr);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IRunAttrSource.*/setRunAttr(int fontAttr, Object value)
    {
        getRunPr().setAttr(fontAttr, value);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IRunAttrSource.*/removeRunAttr(int key)
    {
        getRunPr().remove(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IRunAttrSource.*/clearRunAttrs()
    {
        getRunPr().clear();
    }

    //<<<<<<<< #endregion 

    private Font mFont;
    private ParagraphCollection mParagraphs;
    private TableCollection mTables;
}

