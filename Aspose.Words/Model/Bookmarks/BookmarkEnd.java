// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 04/05/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;


/**
 * Represents an end of a bookmark in a Word document.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-bookmarks/">
 * Working with Bookmarks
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
 * A complete bookmark in a Word document consists of a {@link com.aspose.words.BookmarkStart} and a matching {@link com.aspose.words.BookmarkEnd} with the same bookmark name.
 * </p>
 * <p>
 * {@link com.aspose.words.BookmarkStart} and {@link com.aspose.words.BookmarkEnd} are just markers inside a document that specify where the bookmark starts and ends.
 * </p>
 * <p>
 * Use the {@link com.aspose.words.Bookmark} class as a "facade" to work with a bookmark as a single object.
 * </p>
 * </p>
 */
public class BookmarkEnd extends Node implements IBookmarkNode, IDisplaceableByCustomXml
{
    /**
     * Initializes a new instance of the {@link com.aspose.words.BookmarkEnd} class.
     *
     * @param doc The owner document.
     * @param name The name of the bookmark. Cannot be {@code null}.
     */
    public BookmarkEnd(DocumentBase doc, String name)
    {
    	super(doc);
	
        ArgumentUtil.checkNotNull(name, "name");
        mName = name;
    }

    BookmarkEnd(DocumentBase doc)
    {
    	super(doc);
	
    }

    /**
     * Returns {@link com.aspose.words.NodeType#BOOKMARK_END}.
     *
     * @return {@link com.aspose.words.NodeType#BOOKMARK_END}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.BOOKMARK_END; }

    /// <summary>
    /// Gets the name of the bookmark.
    /// </summary>
    /// <remarks>
    /// <para>Cannot be <c>null</c>.</para>
    /// </remarks>
    String getNameInternal()
    {
        return mName;
    }

    /// <summary>
    /// Sets name of the bookmark.
    /// </summary>
    void setNameInternal(String name)
    {
        ArgumentUtil.checkNotNull(name, "name");
        mName = name;
    }

    /// <summary>
    /// Specifies that placement of the bookmark node is directly linked with the location of the physical 
    /// presentation of a custom XML element in the document.
    /// </summary>
    /*DisplacedByType*/int getDisplacedBy() { return mDisplacedBy; }
    void setDisplacedBy(/*DisplacedByType*/int value) { mDisplacedBy = value; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*DisplacedByType*/int /*IDisplaceableByCustomXml.*/getDisplacedByCustomXml() { return mDisplacedBy; }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IDisplaceableByCustomXml.*/setDisplacedByCustomXml(/*DisplacedByType*/int value) { mDisplacedBy = value; }

    /**
     * Accepts a visitor.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Calls {@link com.aspose.words.DocumentVisitor#visitBookmarkEnd(com.aspose.words.BookmarkEnd)}.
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
        return visitorActionToBool(visitor.visitBookmarkEnd(this));
    }


    //>>>>>>>> #region  IBookmarkNode implementation.
    /**
     * Gets the bookmark name.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * </p>
     *
     * @return The bookmark name.
     */
    public String getName() { return getNameInternal(); }
    /**
     * Sets the bookmark name.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * </p>
     *
     * @param value The bookmark name.
     */
    public void setName(String value) { setNameInternal(value); }
    //<<<<<<<< #endregion 

    private String mName = "";
    private /*DisplacedByType*/int mDisplacedBy = DisplacedByType.UNSPECIFIED;
}

