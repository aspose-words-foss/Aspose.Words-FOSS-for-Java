// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 27/02/2009 by Roman Korchagin
package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.StringUtil;
import com.aspose.ArgumentUtil;
import com.aspose.ms.System.Guid;


/**
 * Represents a glossary document entry such as a Building Block, AutoText or an AutoCorrect entry.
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
 * {@link com.aspose.words.BuildingBlock} can contain only {@link com.aspose.words.Section} nodes.
 * </p>
 * <p>
 * {@link com.aspose.words.BuildingBlock} can only be a child of {@link com.aspose.words.GlossaryDocument}.
 * </p>
 * <p>
 * You can create new building blocks and insert them into a glossary document. You can modify or delete existing building blocks. You can copy or move building blocks between documents. You can insert content of a building block into a document.
 * </p>
 * <p>
 * Corresponds to the <b>docPart</b>, <b>docPartPr</b> and <b>docPartBody</b> elements in OOXML.
 * </p>
 * </p>
 *
 * @see com.aspose.words.GlossaryDocument
 */
//public-internal
public class BuildingBlock extends CompositeNode<Node>
{
    /**
     * Initializes a new instance of this class.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@link com.aspose.words.BuildingBlock} is created, it belongs to the specified glossary document, but is not yet part of the glossary document and {@link com.aspose.words.Node#getParentNode()} is {@code null}.
     * </p>
     * <p>
     * To append {@link com.aspose.words.BuildingBlock} to a {@link com.aspose.words.GlossaryDocument} use {@link com.aspose.words.CompositeNode#appendChild(com.aspose.words.Node)}.
     * </p>
     * </p>
     *
     * @param glossaryDoc The owner document.
     */
    public BuildingBlock(GlossaryDocument glossaryDoc)
    {
    	super(glossaryDoc);
	
    }

    /**
     * Returns the {@link com.aspose.words.NodeType#BUILDING_BLOCK} value.
     *
     * @return The {@link com.aspose.words.NodeType#BUILDING_BLOCK} value. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.BUILDING_BLOCK; }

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
     * <p>
     * Calls {@link com.aspose.words.DocumentVisitor#visitBuildingBlockStart(com.aspose.words.BuildingBlock)}, then calls {@link com.aspose.words.Node#accept(com.aspose.words.DocumentVisitor)} for all child nodes of this building block, then calls {@link com.aspose.words.DocumentVisitor#visitBuildingBlockEnd(com.aspose.words.BuildingBlock)}.
     * </p>
     * </p>
     * <p>
     * <p>
     * Note: A building block node and its children are not visited when you execute a Visitor over a {@link com.aspose.words.Document}. If you want to execute a Visitor over a building block, you need to execute the visitor over {@link com.aspose.words.GlossaryDocument} or call {@link com.aspose.words.BuildingBlock#accept(com.aspose.words.DocumentVisitor)}.
     * </p>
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
     * Accepts a visitor for visiting the start of the BuildingBlock.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptStart(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitBuildingBlockStart(this);
    }

    /**
     * Accepts a visitor for visiting the end of the BuildingBlock.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptEnd(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitBuildingBlockEnd(this);
    }
    
    /*override*/ Node deepClone(boolean isCloneChildren, INodeCloningListener cloningListener)
    {
        BuildingBlock lhs = (BuildingBlock)super.deepClone(isCloneChildren, cloningListener);

        // Facade objects are reset to null.
        lhs.mSectionsCache = null;

        return lhs;
    }

    /// <summary>
    /// Can only add <see cref="Section"/> nodes.
    /// </summary>
    /*override*/ boolean canInsert(Node newChild)
    {
        return (newChild.getNodeType() == NodeType.SECTION);
    }

    void setNameSafe(String name)
    {
        if (StringUtil.hasChars(name))
            mName = name;
    }

    void setCategorySafe(String category)
    {
        if (StringUtil.hasChars(category))
            mCategory = category;
    }

    /**
     * Returns a collection that represents all sections in the building block.
     *
     * @return A collection that represents all sections in the building block.
     */
    public SectionCollection getSections()
    {
        if (mSectionsCache == null)
            mSectionsCache = new SectionCollection(this);
        return mSectionsCache;
    }

    /**
     * Gets the first section in the building block.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Returns {@code null} if there are no sections.
     * </p>
     *
     * @return The first section in the building block.
     */
    public Section getFirstSection() { return (Section)getChild(NodeType.SECTION, 0, false); }

    /**
     * Gets the last section in the building block.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Returns {@code null} if there are no sections.
     * </p>
     *
     * @return The last section in the building block.
     */
    public Section getLastSection() { return (Section)getChild(NodeType.SECTION, -1, false); }

    /**
     * Gets the name of this building block.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The name may contain any string content, usually a friendly identifier. Multiple building blocks can have the same name.
     * </p>
     * <p>
     * Cannot be {@code null} and cannot be an empty string.
     * </p>
     * <p>
     * Corresponds to the <b>docPartPr.name</b> element in OOXML.
     * </p>
     * </p>
     *
     * @see com.aspose.words.BuildingBlock#getGallery()
     * @see com.aspose.words.BuildingBlock#setGallery(int)
     * @see com.aspose.words.BuildingBlock#getCategory()
     * @see com.aspose.words.BuildingBlock#setCategory(java.lang.String)
     * @return The name of this building block.
     */
    public String getName() { return mName; }
    /**
     * Sets the name of this building block.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The name may contain any string content, usually a friendly identifier. Multiple building blocks can have the same name.
     * </p>
     * <p>
     * Cannot be {@code null} and cannot be an empty string.
     * </p>
     * <p>
     * Corresponds to the <b>docPartPr.name</b> element in OOXML.
     * </p>
     * </p>
     *
     * @see com.aspose.words.BuildingBlock#getGallery()
     * @see com.aspose.words.BuildingBlock#setGallery(int)
     * @see com.aspose.words.BuildingBlock#getCategory()
     * @see com.aspose.words.BuildingBlock#setCategory(java.lang.String)
     * @param value The name of this building block.
     */
    public void setName(String value)
    {
        ArgumentUtil.checkHasChars(value, "name");
        mName = value;
    }

    /// <summary>
    /// When true, specifies that this is a built-in entry.
    /// </summary>
    boolean getDecorated() { return mDecorated; }
    void setDecorated(boolean value) { mDecorated = value; }

    /// <summary>
    /// Gets or sets an identifier (a 128-bit GUID) that uniquely identifies this building block.
    /// </summary>
    /// <remarks>
    /// <para>Can be used by an application to uniquely reference a building block regardless of
    /// different naming due to localization.</para>
    /// 
    /// <para>Corresponds to the <b>docPartPr.guid</b> element in OOXML.</para>
    /// </remarks>
    //JAVA: property accessor is internalized
	Guid getGuidInternal() { return mGuid; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Gets an identifier (a 128-bit GUID) that uniquely identifies this building block.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * Can be used by an application to uniquely reference a building block regardless of different naming due to localization.
	 * </p>
	 * <p>
	 * Corresponds to the <b>docPartPr.guid</b> element in OOXML.
	 * </p>
	 * </p>
	 *
	 * @return An identifier (a 128-bit GUID) that uniquely identifies this building block.
	 */
	public java.util.UUID getGuid() { return Guid.toJava(getGuidInternal()); }
    //JAVA: property accessor is internalized
	void setGuidInternal(Guid value) { mGuid = value; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Sets an identifier (a 128-bit GUID) that uniquely identifies this building block.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * Can be used by an application to uniquely reference a building block regardless of different naming due to localization.
	 * </p>
	 * <p>
	 * Corresponds to the <b>docPartPr.guid</b> element in OOXML.
	 * </p>
	 * </p>
	 *
	 * @param value An identifier (a 128-bit GUID) that uniquely identifies this building block.
	 */
	public void setGuid(java.util.UUID value) { setGuidInternal(Guid.fromJava(value)); }


    /**
     * Gets the description associated with this building block.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The description may contain any string content, usually additional information.
     * </p>
     * <p>
     * Cannot be {@code null}, but can be an empty string.
     * </p>
     * <p>
     * Corresponds to the <b>docPartPr.description</b> element in OOXML.
     * </p>
     * </p>
     *
     * @return The description associated with this building block.
     */
    public String getDescription() { return mDescription; }
    /**
     * Sets the description associated with this building block.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The description may contain any string content, usually additional information.
     * </p>
     * <p>
     * Cannot be {@code null}, but can be an empty string.
     * </p>
     * <p>
     * Corresponds to the <b>docPartPr.description</b> element in OOXML.
     * </p>
     * </p>
     *
     * @param value The description associated with this building block.
     */
    public void setDescription(String value)
    {
        ArgumentUtil.checkNotNull(value, "description");
        mDescription = value;
    }

    /**
     * Specifies the first-level categorization for the building block for the purposes of classification or user interface sorting.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Building blocks in Microsoft Word user interface are arranged into Galleries. Each {@link com.aspose.words.BuildingBlock#getGallery()} / {@link com.aspose.words.BuildingBlock#setGallery(int)} can have multiple Categories. Each block within a {@link com.aspose.words.BuildingBlock#getCategory()} / {@link com.aspose.words.BuildingBlock#setCategory(java.lang.String)} has a {@link com.aspose.words.BuildingBlock#getName()} / {@link com.aspose.words.BuildingBlock#setName(java.lang.String)}.
     * </p>
     * <p>
     * Corresponds to the <b>docPartPr.category.gallery</b> element in OOXML.
     * </p>
     * </p>
     *
     * @see com.aspose.words.BuildingBlock#getCategory()
     * @see com.aspose.words.BuildingBlock#setCategory(java.lang.String)
     * @see com.aspose.words.BuildingBlock#getName()
     * @see com.aspose.words.BuildingBlock#setName(java.lang.String)
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.BuildingBlockGallery} constants.
     */
    public /*BuildingBlockGallery*/int getGallery() { return mGallery; }
    /**
     * Specifies the first-level categorization for the building block for the purposes of classification or user interface sorting.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Building blocks in Microsoft Word user interface are arranged into Galleries. Each {@link com.aspose.words.BuildingBlock#getGallery()} / {@link com.aspose.words.BuildingBlock#setGallery(int)} can have multiple Categories. Each block within a {@link com.aspose.words.BuildingBlock#getCategory()} / {@link com.aspose.words.BuildingBlock#setCategory(java.lang.String)} has a {@link com.aspose.words.BuildingBlock#getName()} / {@link com.aspose.words.BuildingBlock#setName(java.lang.String)}.
     * </p>
     * <p>
     * Corresponds to the <b>docPartPr.category.gallery</b> element in OOXML.
     * </p>
     * </p>
     *
     * @see com.aspose.words.BuildingBlock#getCategory()
     * @see com.aspose.words.BuildingBlock#setCategory(java.lang.String)
     * @see com.aspose.words.BuildingBlock#getName()
     * @see com.aspose.words.BuildingBlock#setName(java.lang.String)
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.BuildingBlockGallery} constants.
     */
    public void setGallery(/*BuildingBlockGallery*/int value) { mGallery = value; }

    /**
     * Specifies the second-level categorization for the building block.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Building blocks in Microsoft Word user interface are arranged into Galleries. Each {@link com.aspose.words.BuildingBlock#getGallery()} / {@link com.aspose.words.BuildingBlock#setGallery(int)} can have multiple Categories. Each block within a {@link com.aspose.words.BuildingBlock#getCategory()} / {@link com.aspose.words.BuildingBlock#setCategory(java.lang.String)} has a {@link com.aspose.words.BuildingBlock#getName()} / {@link com.aspose.words.BuildingBlock#setName(java.lang.String)}.
     * </p>
     * <p>
     * Cannot be {@code null} and cannot be an empty string.
     * </p>
     * <p>
     * Corresponds to the <b>docPartPr.category.name</b> element in OOXML.
     * </p>
     * </p>
     *
     * @see com.aspose.words.BuildingBlock#getGallery()
     * @see com.aspose.words.BuildingBlock#setGallery(int)
     * @see com.aspose.words.BuildingBlock#getName()
     * @see com.aspose.words.BuildingBlock#setName(java.lang.String)
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getCategory() { return mCategory; }
    /**
     * Specifies the second-level categorization for the building block.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Building blocks in Microsoft Word user interface are arranged into Galleries. Each {@link com.aspose.words.BuildingBlock#getGallery()} / {@link com.aspose.words.BuildingBlock#setGallery(int)} can have multiple Categories. Each block within a {@link com.aspose.words.BuildingBlock#getCategory()} / {@link com.aspose.words.BuildingBlock#setCategory(java.lang.String)} has a {@link com.aspose.words.BuildingBlock#getName()} / {@link com.aspose.words.BuildingBlock#setName(java.lang.String)}.
     * </p>
     * <p>
     * Cannot be {@code null} and cannot be an empty string.
     * </p>
     * <p>
     * Corresponds to the <b>docPartPr.category.name</b> element in OOXML.
     * </p>
     * </p>
     *
     * @see com.aspose.words.BuildingBlock#getGallery()
     * @see com.aspose.words.BuildingBlock#setGallery(int)
     * @see com.aspose.words.BuildingBlock#getName()
     * @see com.aspose.words.BuildingBlock#setName(java.lang.String)
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setCategory(String value)
    {
        ArgumentUtil.checkHasChars(value, "category");
        mCategory = value;
    }

    /**
     * Specifies the behavior that shall be applied when the contents of the building block is inserted into the main document.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.BuildingBlockBehavior} constants.
     */
    public /*BuildingBlockBehavior*/int getBehavior() { return mBehavior; }
    /**
     * Specifies the behavior that shall be applied when the contents of the building block is inserted into the main document.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.BuildingBlockBehavior} constants.
     */
    public void setBehavior(/*BuildingBlockBehavior*/int value) { mBehavior = value; }

    /// <summary>
    /// The SPEC says it is a paragraph style identifier, but it does not look so.
    /// We just preserve it as a string.
    /// </summary>
    String getStyle() { return mStyle; }
    void setStyle(String value)
    {
        ArgumentUtil.checkNotNull(value, "style");
        mStyle = value;
    }

    /**
     * Specifies the building block type.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The building block type can influence the visibility and behavior of the building block in Microsoft Word.
     * </p>
     * <p>
     * Corresponds to the <b>docPartPr.types</b> element in OOXML.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.BuildingBlockType} constants.
     */
    
    public /*BuildingBlockType*/int getType() { return mType; }
    
    /**
     * Specifies the building block type.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The building block type can influence the visibility and behavior of the building block in Microsoft Word.
     * </p>
     * <p>
     * Corresponds to the <b>docPartPr.types</b> element in OOXML.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.BuildingBlockType} constants.
     */
    public void setType(/*BuildingBlockType*/int value) { mType = value; }

    private String mName = "(Empty Name)";
    private boolean mDecorated;
    private Guid mGuid = Guid.Empty;    // Must be initialized for Java to work.
    private String mDescription = "";
    private /*BuildingBlockGallery*/int mGallery = BuildingBlockGallery.DEFAULT;
    private String mCategory = "(Empty Category)";
    private /*BuildingBlockBehavior*/int mBehavior = BuildingBlockBehavior.DEFAULT;
    private String mStyle = "";
    private /*BuildingBlockType*/int mType = BuildingBlockType.DEFAULT;

    /// <summary>
    /// Facade, created on demand.
    /// </summary>
    private SectionCollection mSectionsCache;
}

