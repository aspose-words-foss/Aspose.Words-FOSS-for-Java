// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 27/02/2009 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.msString;


/**
 * Represents the root element for a glossary document within a Word document. A glossary document is a storage for AutoText, AutoCorrect entries and Building Blocks.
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
 * Some documents, usually templates, can contain AutoText, AutoCorrect entries and/or Building Blocks (also known as <i>glossary document entries</i>, <i>document parts</i> or <i>building blocks</i>).
 * </p>
 * <p>
 * To access building blocks, you need to load a document into a {@link com.aspose.words.Document} object. Building blocks will be available via the {@link com.aspose.words.Document#getGlossaryDocument()} / {@link com.aspose.words.Document#setGlossaryDocument(com.aspose.words.GlossaryDocument)} property.
 * </p>
 * <p>
 * {@link com.aspose.words.GlossaryDocument} can contain any number of {@link com.aspose.words.BuildingBlock} objects. Each {@link com.aspose.words.BuildingBlock} represents one document part.
 * </p>
 * <p>
 * Corresponds to the <b>glossaryDocument</b> and <b>docParts</b> elements in OOXML.
 * </p>
 * </p>
 *
 * @see com.aspose.words.Document
 * @see com.aspose.words.Document#getGlossaryDocument()
 * @see com.aspose.words.Document#setGlossaryDocument(com.aspose.words.GlossaryDocument)
 * @see com.aspose.words.BuildingBlock
 */
public class GlossaryDocument extends DocumentBase<BuildingBlock>
{
    /**
     * Returns the {@link com.aspose.words.NodeType#GLOSSARY_DOCUMENT} value.
     *
     * @return The {@link com.aspose.words.NodeType#GLOSSARY_DOCUMENT} value. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.GLOSSARY_DOCUMENT; }

    /// <summary>
    /// Helps to resolve fonts in this document.
    /// </summary>
    /*override*/ DocumentFontProvider getFontProvider() { return mMainDocument != null ? mMainDocument.getFontProvider() : null; }

    /// <summary>
    /// Returns null as glossary document does not have its own theme.
    /// </summary>
    /*override*/ Theme getThemeInternal()
    {
        return null;
    }

    /*override*/ void suspendTrackRevisions(/*SuspendedRevisionTypes*/int revisionTypes)
    {
        // Do not track changes in glossary.
    }

    /*override*/ void resumeTrackRevisions(/*SuspendedRevisionTypes*/int revisionTypes)
    {
        // Do not track changes in glossary.
    }

    /*override*/ boolean isTrackRevisionsEnabled() { return false; }

    /*override*/ boolean isMoveRevisionsTracked() { return false; }

    /**
     * Returns a typed collection that represents all building blocks in the glossary document.
     *
     * @return A typed collection that represents all building blocks in the glossary document.
     */
    public BuildingBlockCollection getBuildingBlocks()
    {
        if (mBuildingBlocksCache == null)
            mBuildingBlocksCache = new BuildingBlockCollection(this);
        return mBuildingBlocksCache;
    }

    /**
     * Gets the first building block in the glossary document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Returns {@code null} if there are no building blocks available.
     * </p>
     *
     * @return The first building block in the glossary document.
     */
    public BuildingBlock getFirstBuildingBlock() { return (BuildingBlock)getChild(NodeType.BUILDING_BLOCK, 0, false); }

    /**
     * Gets the last building block in the glossary document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Returns {@code null} if there are no building blocks available.
     * </p>
     *
     * @return The last building block in the glossary document.
     */
    public BuildingBlock getLastBuildingBlock() { return (BuildingBlock)getChild(NodeType.BUILDING_BLOCK, -1, false); }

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
     * Calls {@link com.aspose.words.DocumentVisitor#visitGlossaryDocumentStart(com.aspose.words.GlossaryDocument)}, then calls {@link com.aspose.words.Node#accept(com.aspose.words.DocumentVisitor)} for all child nodes of this node and then calls {@link com.aspose.words.DocumentVisitor#visitGlossaryDocumentEnd(com.aspose.words.GlossaryDocument)} at the end.
     * </p>
     * </p>
     * <p>
     * <p>
     * Note: A glossary document node and its children are not visited when you execute a Visitor over a {@link com.aspose.words.Document}. If you want to execute a Visitor over a glossary document, you need to call {@link com.aspose.words.GlossaryDocument#accept(com.aspose.words.DocumentVisitor)}.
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
     * Accepts a visitor for visiting the start of the Glossary document.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptStart(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitGlossaryDocumentStart(this);
    }

    /**
     * Accepts a visitor for visiting the end of the Glossary document.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptEnd(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitGlossaryDocumentEnd(this);
    }

    /// <summary>
    /// Can only add building blocks.
    /// </summary>
    /*override*/ boolean canInsert(Node newChild)
    {
        return (newChild.getNodeType() == NodeType.BUILDING_BLOCK);
    }

    /*override*/ Node deepClone(boolean isCloneChildren, INodeCloningListener cloningListener)
    {
        GlossaryDocument lhs = (GlossaryDocument)super.deepClone(isCloneChildren, cloningListener);

        // Facade objects are reset to null.
        lhs.mBuildingBlocksCache = null;
        lhs.mMainDocument = null;
        return lhs;
    }

    /**
     * Finds a building block using the specified gallery, category and name.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This is a convenience method that iterates over all building blocks in this collection and returns the first building block that matches the specified gallery, category and name.
     * </p>
     * <p>
     * Microsoft Word organizes building blocks into galleries. The galleries are predefined using the {@link com.aspose.words.BuildingBlockGallery} enum. Within each gallery, building blocks can be organized into one or more categories. The category name is a string. Each building block has a name. A building block name is not guaranteed to be unique.
     * </p>
     * </p>
     *
     * @param gallery The gallery criteria. The value must be one of {@link com.aspose.words.BuildingBlockGallery} constants.
     * @param category The category criteria. Can be {@code null}, in which case it will not be used for comparison.
     * @param name The building block name criteria.
     * @return The matching building block or {@code null} if a match was not found.
     */
    public BuildingBlock getBuildingBlock(/*BuildingBlockGallery*/int gallery, String category, String name)
    {
        for (BuildingBlock block : (Iterable<BuildingBlock>) this)
        {
            if ((block.getGallery() == gallery) && ((category == null) || (msString.equals(block.getCategory(), category))) && (msString.equals(block.getName(), name)))
                return block;
        }
        return null;
    }

    Document getMainDocument() { return mMainDocument; }
    void setMainDocument(Document value) { mMainDocument = value; }

    private Document mMainDocument;
    private BuildingBlockCollection mBuildingBlocksCache;
}

