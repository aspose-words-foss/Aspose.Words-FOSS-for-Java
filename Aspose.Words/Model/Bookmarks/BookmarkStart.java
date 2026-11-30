// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;


/**
 * Represents a start of a bookmark in a Word document.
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
 * Use the {@link com.aspose.words.BookmarkStart#getBookmark()} class as a "facade" to work with a bookmark as a single object.
 * </p>
 * </p>
 */
public class BookmarkStart extends Node implements IBookmarkNode, IDisplaceableByCustomXml
{
    /**
     * Initializes a new instance of the {@link com.aspose.words.BookmarkStart} class.
     *
     * @param doc The owner document.
     * @param name The name of the bookmark. Cannot be {@code null}.
     */
    public BookmarkStart(DocumentBase doc, String name)
    {
    	this(doc, name, 0);
	
    }

    BookmarkStart(DocumentBase doc)
    {
    	super(doc);
	
    }

    BookmarkStart(DocumentBase doc, String name, int flags)
    {
    	super(doc);
	
        ArgumentUtil.checkNotNull(name, "name");
        mName = name;
        mFlags = flags;
    }

    /**
     * Returns {@link com.aspose.words.NodeType#BOOKMARK_START}.
     *
     * @return {@link com.aspose.words.NodeType#BOOKMARK_START}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.BOOKMARK_START; }

    /// <summary>
    /// Get the bookmark name.
    /// </summary>
    /// <remarks>
    /// <para>Cannot be <c>null</c>.</para>
    /// </remarks>
    String getNameInternal()
    {
        return mName;
    }

    /**
     * Gets the facade object that encapsulates this bookmark start and end.
     *
     * @return The facade object that encapsulates this bookmark start and end.
     */
    public Bookmark getBookmark() { return new Bookmark(this); }

    /// <summary>
    /// Returns original MS Word bookmark flags that sometimes specify if its a table column bookmark.
    /// </summary>
    int getFlags() { return mFlags; }

    /// <summary>
    /// Returns <c>true</c> if this bookmark is a table column bookmark.
    /// </summary>
    boolean isColumn() { return ((mFlags & 0x8000) == 0x8000); }

    /// <summary>
    /// Gets the zero-based index of the first column of the table column range associated with the bookmark.
    /// </summary>
    /// <remarks>
    /// Returns <b>-1</b> if this bookmark is not a table column bookmark.
    /// </remarks>
    int getFirstColumn() { return (isColumn() ? (mFlags & 0x007F) : -1); }
    void setFirstColumn(int value)
    {
        int newValue = mFlags;

        newValue &= ~0x007F;
        newValue |= (value & 0x007F);
        // Sets the flag indicating this is a table column bookmark.
        newValue |= 0x8000;

        mFlags = newValue;
    }

    /// <summary>
    /// Gets the zero-based index of the last column of the table column range associated with the bookmark.
    /// </summary>
    /// <remarks>
    /// Returns <b>-1</b> if this bookmark is not a table column bookmark.
    /// </remarks>
    int getLastColumn()
    {
        // The flags contains the zero-based index of the first column beyond the end of the table column range
        // associated with the bookmark.
        return (isColumn() ? (((mFlags & 0x7F00) >> 8) - 1) : -1);
    }
    void setLastColumn(int value)
    {
        int newValue = mFlags;

        newValue &= ~0x7F00;
        // Put value + 1, i.e. index of a column beyond the last column of the column range associated with
        // the bookmark.
        newValue |= (((value + 1) & 0x007F) << 8);
        // Sets the flag indicating this is a table column bookmark.
        newValue |= 0x8000;

        mFlags = newValue;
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
     * Calls {@link com.aspose.words.DocumentVisitor#visitBookmarkStart(com.aspose.words.BookmarkStart)}.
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
        return visitorActionToBool(visitor.visitBookmarkStart(this));
    }

    /**
     * Returns an empty string.
     *
     * @return An empty string.
     */
    public /*override*/ String getText()
    {
        return "";
    }

    /// <summary>
    /// Sets name of the bookmark.
    /// </summary>
    void setNameInternal(String name)
    {
        ArgumentUtil.checkNotNull(name, "name");
        mName = name;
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
    private int mFlags;
    private /*DisplacedByType*/int mDisplacedBy = DisplacedByType.UNSPECIFIED;
}

