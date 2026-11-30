// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.msString;
import com.aspose.StringUtil;


/**
 * Base class for elements that contain block-level nodes {@link com.aspose.words.Paragraph} and {@link com.aspose.words.Table}.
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
 * Text of a Word document is said to consist of several stories. The main text is stored in the main text story represented by {@link com.aspose.words.Body}, each header and footer is stored in a separate story represented by {@link com.aspose.words.HeaderFooter}.
 * </p>
 * </p>
 */
public abstract class Story extends CompositeNode<Node> implements IStory
{
    Story(DocumentBase doc, /*StoryType*/int storyType)
    {
    	super(doc);
	
        mStoryType = storyType;
    }

    /**
     * Gets the type of this story.
     *
     * @return The type of this story. The returned value is one of {@link com.aspose.words.StoryType} constants.
     */
    public /*StoryType*/int getStoryType() { return mStoryType; };

    private /*StoryType*/int mStoryType;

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

    /// <summary>
    /// Gets a collection of shapes that are immediate children of the story.
    /// </summary>
    ShapeCollection getShapes() { return (mShapes != null ? mShapes : (mShapes = new ShapeCollection(this))); }

    /// <summary>
    /// Gets a collection of structured document tags that are children of the story.
    /// </summary>
    StructuredDocumentTagCollection getStructuredDocumentTags()
    {
        return (mStructuredDocumentTags != null ? mStructuredDocumentTags : (mStructuredDocumentTags = new StructuredDocumentTagCollection(this)));
    }

    /// <summary>
    /// Returns true if the section contains only a single empty paragraph with a section break.
    /// </summary>
    boolean isSectionBreak() { return hasOneChildOnly() && (msString.equals(getLastChild().getText(), ControlChar.SECTION_BREAK)); }

    /*override*/ Node deepClone(boolean isCloneChildren, INodeCloningListener cloningListener)
    {
        Story lhs = (Story)super.deepClone(isCloneChildren, cloningListener);
        lhs.mParagraphs = null;
        lhs.mTables = null;
        lhs.mShapes = null;
        return lhs;
    }

    /**
     * Deletes all shapes from the text of this story.
     */
    public void deleteShapes()
    {
        NodeCollection groupShapes = getChildNodes(NodeType.GROUP_SHAPE, true);
        groupShapes.clear();

        NodeCollection shapes = getChildNodes(NodeType.SHAPE, true);
        shapes.clear();
    }

    /// <summary>
    /// Can insert only block level elements into the story.
    /// </summary>
    /*override*/ boolean canInsert(Node newChild)
    {
        return NodeUtil.isBlockLevelNode(newChild);
    }

    /**
     * A shortcut method that creates a {@link com.aspose.words.Paragraph} object with optional text and appends it to the end of this object.
     *
     * @param text The text for the paragraph. Can be {@code null} or empty string.
     * @return The newly created and appended paragraph.
     */
    public Paragraph appendParagraph(String text)
    {
        Paragraph para = new Paragraph(getDocument());
        appendChild(para);

        if (StringUtil.hasChars(text))
            para.appendChild(new Run(getDocument(), text));

        return para;
    }

    private ParagraphCollection mParagraphs;
    private TableCollection mTables;
    private ShapeCollection mShapes;
    private StructuredDocumentTagCollection mStructuredDocumentTags;
}

