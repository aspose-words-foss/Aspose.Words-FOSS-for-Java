// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 20/08/2019 by Alexey Morozov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.NoSuchElementException;
import java.awt.Color;
import java.util.Iterator;
import com.aspose.ms.System.msObject;
import com.aspose.Debug;
import com.aspose.ms.System.Collections.msArrayList;
import com.aspose.HashSetGeneric;
import java.util.ArrayList;


/**
 * Represents a start of <b>ranged</b> structured document tag which accepts multi-sections content. See also {@link com.aspose.words.StructuredDocumentTagRangeEnd}.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-content-control-sdt/">
 * Structured Document Tags or Content Control
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * Can be immediate child of {@link com.aspose.words.Body} node <b>only</b>.
 * </p>
 */
public class StructuredDocumentTagRangeStart extends Node implements Iterable<Node>, IStructuredDocumentTag
{
    /**
     * Initializes a new instance of the <b>Structured document tag range start</b> class.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The following types of SDT can be created:
     * </p>
     * <ul>
     * <li>
     * {@link com.aspose.words.SdtType#CHECKBOX}
     * </li>
     * <li>
     * {@link com.aspose.words.SdtType#DROP_DOWN_LIST}
     * </li>
     * <li>
     * {@link com.aspose.words.SdtType#COMBO_BOX}
     * </li>
     * <li>
     * {@link com.aspose.words.SdtType#DATE}
     * </li>
     * <li>
     * {@link com.aspose.words.SdtType#BUILDING_BLOCK_GALLERY}
     * </li>
     * <li>
     * {@link com.aspose.words.SdtType#GROUP}
     * </li>
     * <li>
     * {@link com.aspose.words.SdtType#PICTURE}
     * </li>
     * <li>
     * {@link com.aspose.words.SdtType#RICH_TEXT}
     * </li>
     * <li>
     * {@link com.aspose.words.SdtType#PLAIN_TEXT}
     * </li>
     * </ul>
     * </p>
     *
     * @param doc The owner document.
     * @param type Type of SDT node. The value must be one of {@link com.aspose.words.SdtType} constants.
     */
    public StructuredDocumentTagRangeStart(DocumentBase doc, /*SdtType*/int type)
    {
    	this(doc, new StructuredDocumentTag(doc, type, MarkupLevel.BLOCK));
	
    }

    StructuredDocumentTagRangeStart(DocumentBase doc, StructuredDocumentTag sdt)
    {
    	super(doc);
	
        setInternalSdt(sdt);
    }

    /**
     * Returns a live collection of child nodes that match the specified types.
     */
    public NodeCollection getChildNodes(/*NodeType*/int nodeType, boolean isDeep)
    {
        return new NodeCollection(getDocument(), new StructuredDocumentTagRangeMatcher(nodeType, this, isDeep), true);
    }

    /*override*/ Node deepClone(boolean isCloneChildren, INodeCloningListener cloningListener)
    {
        StructuredDocumentTagRangeStart lhs = (StructuredDocumentTagRangeStart)super.deepClone(isCloneChildren, cloningListener);
        lhs.setInternalSdt((StructuredDocumentTag)getInternalSdt().deepClone(isCloneChildren, cloningListener));

        // AM. When document is cloned we should try to preserve original Ids.
        // Otherwise range link between range start/end will be lost.
        // I don't like this, maybe it's better to handle link translation in Document.Clone()? Postpone for a while.
        lhs.getInternalSdt().setIdExplicitly(getInternalSdt().getId());

        return lhs;
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public boolean /*IStructuredDocumentTag.*/isMultiSection() { return true; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Node /*IStructuredDocumentTag.*/getNode() { return this; }

    /**
     * Returns {@link com.aspose.words.NodeType#STRUCTURED_DOCUMENT_TAG_RANGE_START}.
     *
     * @return {@link com.aspose.words.NodeType#STRUCTURED_DOCUMENT_TAG_RANGE_START}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.STRUCTURED_DOCUMENT_TAG_RANGE_START; }

    /// <summary>
    /// Gets all nodes between this range start node and the range end node.
    /// </summary>
    NodeCollection getChildNodes() { return getChildNodes(NodeType.ANY, false); }

    /**
     * Gets the last child in the stdContent range.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If there is no last child node, a {@code null} is returned.
     * </p>
     *
     * @return The last child in the stdContent range.
     */
    public Node getLastChild()
    {
        if (getRangeEnd() != null)
            return getRangeEnd().getPreviousSibling();

        return null;
    }

    /**
     * Gets the level at which this structured document tag range start occurs in the document tree.
     *
     * @return The level at which this structured document tag range start occurs in the document tree. The returned value is one of {@link com.aspose.words.MarkupLevel} constants.
     */
    public /*MarkupLevel*/int getLevel() { return MarkupLevel.BLOCK; }

    /**
     * Gets type of this structured document tag.
     *
     * @return Type of this structured document tag. The returned value is one of {@link com.aspose.words.SdtType} constants.
     */
    public /*SdtType*/int getSdtType() { return getInternalSdt().getControlProperties().getType(); }

    /**
     * Gets the color of the structured document tag.
     *
     * @return The color of the structured document tag.
     */
    public Color getColor() { return getInternalSdt().getColor(); }
    /**
     * Sets the color of the structured document tag.
     *
     * @param value The color of the structured document tag.
     */
    public void setColor(Color value) { getInternalSdt().setColor(value); }

    /**
     * <p>
     * Specifies a unique read-only persistent numerical Id for this structured document tag.
     * </p>
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     *  Id attribute shall follow these rules:
     * <ul>
     * <li>
     * The document shall retain structured document tag ids only if the whole document is cloned {@link com.aspose.words.Document#deepClone()}.
     * </li>
     * <li>
     * During {@link com.aspose.words.DocumentBase#importNode(com.aspose.words.Node, boolean)} Id shall be retained if import does not cause conflicts with other structured document tag Ids in the target document.
     * </li>
     * <li>
     * If multiple structured document tag nodes specify the same decimal number value for the Id attribute, then the first structured document tag in the document shall maintain this original Id, and all subsequent structured document tag nodes shall have new identifiers assigned to them when the document is loaded.
     * </li>
     * <li>
     * During standalone structured document tag <b>M:Aspose.Words.Markup.StructuredDocumentTag.Clone(System.Boolean,Aspose.Words.INodeCloningListener)</b> operation new unique ID will be generated for the cloned structured document tag node.
     * </li>
     * <li>
     * If Id is not specified in the source document, then the structured document tag node shall have a new unique identifier assigned to it when the document is loaded.
     * </li>
     * </ul>
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getId() { return getInternalSdt().getId(); }

    /**
     * When set to {@code true}, this property will prohibit a user from deleting this structured document tag.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getLockContentControl() { return getInternalSdt().getLockContentControl(); }
    /**
     * When set to {@code true}, this property will prohibit a user from deleting this structured document tag.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setLockContentControl(boolean value) { getInternalSdt().setLockContentControl(value); }

    /**
     * When set to {@code true}, this property will prohibit a user from editing the contents of this structured document tag.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getLockContents() { return getInternalSdt().getLockContents(); }
    /**
     * When set to {@code true}, this property will prohibit a user from editing the contents of this structured document tag.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setLockContents(boolean value) { getInternalSdt().setLockContents(value); }

    /**
     * <p>
     * Specifies whether the content of this structured document tag shall be interpreted to contain placeholder text (as opposed to regular text contents within the structured document tag).
     * </p>
     * <p>
     * if set to {@code true}, this state shall be resumed (showing placeholder text) upon opening this document.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isShowingPlaceholderText() { return getInternalSdt().isShowingPlaceholderText(); }
    /**
     * <p>
     * Specifies whether the content of this structured document tag shall be interpreted to contain placeholder text (as opposed to regular text contents within the structured document tag).
     * </p>
     * <p>
     * if set to {@code true}, this state shall be resumed (showing placeholder text) upon opening this document.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void isShowingPlaceholderText(boolean value) { getInternalSdt().isShowingPlaceholderText(value); }

    /**
     * Gets the {@link com.aspose.words.BuildingBlock} containing placeholder text which should be displayed when this structured document tag run contents are empty, the associated mapped XML element is empty as specified via the {@link com.aspose.words.StructuredDocumentTagRangeStart#getXmlMapping()} element or the {@link com.aspose.words.StructuredDocumentTagRangeStart#isShowingPlaceholderText()} / {@link com.aspose.words.StructuredDocumentTagRangeStart#isShowingPlaceholderText(boolean)} element is {@code true}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Can be {@code null}, meaning that the placeholder is not applicable for this structured document tag.
     * </p>
     *
     * @return The {@link com.aspose.words.BuildingBlock} containing placeholder text which should be displayed when this structured document tag run contents are empty, the associated mapped XML element is empty as specified via the {@link com.aspose.words.StructuredDocumentTagRangeStart#getXmlMapping()} element or the {@link com.aspose.words.StructuredDocumentTagRangeStart#isShowingPlaceholderText()} / {@link com.aspose.words.StructuredDocumentTagRangeStart#isShowingPlaceholderText(boolean)} element is {@code true}.
     */
    public BuildingBlock getPlaceholder() { return getInternalSdt().getPlaceholder(); }

    /**
     * <p>
     * Gets or sets Name of the {@link com.aspose.words.BuildingBlock} containing placeholder text.
     * </p>
     *
     * @throws java.lang.IllegalStateException Throw if BuildingBlock with this name {@link com.aspose.words.BuildingBlock#getName()} / {@link com.aspose.words.BuildingBlock#setName(java.lang.String)} is not present in {@link com.aspose.words.Document#getGlossaryDocument()} / {@link com.aspose.words.Document#setGlossaryDocument(com.aspose.words.GlossaryDocument)}.
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getPlaceholderName() { return getInternalSdt().getPlaceholderName(); }
    /**
     * <p>
     * Gets or sets Name of the {@link com.aspose.words.BuildingBlock} containing placeholder text.
     * </p>
     *
     * @throws java.lang.IllegalStateException Throw if BuildingBlock with this name {@link com.aspose.words.BuildingBlock#getName()} / {@link com.aspose.words.BuildingBlock#setName(java.lang.String)} is not present in {@link com.aspose.words.Document#getGlossaryDocument()} / {@link com.aspose.words.Document#setGlossaryDocument(com.aspose.words.GlossaryDocument)}.
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setPlaceholderName(String value) { getInternalSdt().setPlaceholderName(value); }

    /**
     * Specifies a tag associated with the current structured document tag node. Can not be {@code null}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * A tag is an arbitrary string which applications can associate with structured document tag in order to identify it without providing a visible friendly name.
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getTag() { return getInternalSdt().getTag(); }
    /**
     * Specifies a tag associated with the current structured document tag node. Can not be {@code null}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * A tag is an arbitrary string which applications can associate with structured document tag in order to identify it without providing a visible friendly name.
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setTag(String value) { getInternalSdt().setTag(value); }

    /**
     * Specifies the friendly name associated with this structured document tag. Can not be {@code null}.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getTitle() { return getInternalSdt().getTitle(); }
    /**
     * Specifies the friendly name associated with this structured document tag. Can not be {@code null}.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setTitle(String value) { getInternalSdt().setTitle(value); }

    /**
     * Gets a string that represents the XML contained within the node in the {@link com.aspose.words.SaveFormat#FLAT_OPC} format.
     *
     * @return A string that represents the XML contained within the node in the {@link com.aspose.words.SaveFormat#FLAT_OPC} format.
     */
    public String getWordOpenXML() throws Exception
    {
        OpcDocumentFragmentWriter writer = new OpcDocumentFragmentWriter();
        return writer.saveToString(this);
    }

    /**
     * Gets a string that represents the XML contained within the node in the {@link com.aspose.words.SaveFormat#FLAT_OPC} format. Unlike the {@link com.aspose.words.StructuredDocumentTagRangeStart#getWordOpenXML()} property, this method generates a stripped-down document that excludes any non-content-related parts.
     *
     * @return A string that represents the XML contained within the node in the {@link com.aspose.words.SaveFormat#FLAT_OPC} format.
     */
    public String getWordOpenXMLMinimal() throws Exception
    {
        OpcDocumentFragmentWriter writer = new OpcDocumentFragmentWriter(true);
        return writer.saveToString(this);
    }

    /**
     * Gets the appearance of the structured document tag.
     *
     * @return The appearance of the structured document tag. The returned value is one of {@link com.aspose.words.SdtAppearance} constants.
     */
    public /*SdtAppearance*/int getAppearance() { return getInternalSdt().getAppearance(); }
    /**
     * Sets the appearance of the structured document tag.
     *
     * @param value The appearance of the structured document tag. The value must be one of {@link com.aspose.words.SdtAppearance} constants.
     */
    public void setAppearance(/*SdtAppearance*/int value)
    {
        getInternalSdt().setAppearance(value);

        SdtContentUpdater.updateNonBoundDataContent(getInternalSdt());
    }

    /**
     * Gets an object that represents the mapping of this structured document tag range to XML data in a custom XML part of the current document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * You can use the {@link com.aspose.words.XmlMapping#setMapping(com.aspose.words.CustomXmlPart, java.lang.String, java.lang.String)} method of this object to map a structured document tag range to XML data.
     * </p>
     *
     * @return An object that represents the mapping of this structured document tag range to XML data in a custom XML part of the current document.
     */
    public XmlMapping getXmlMapping() { return getInternalSdt().getXmlMapping(); }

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
        return visitorActionToBool(visitor.visitStructuredDocumentTagRangeStart(this));
    }

    /**
     * Specifies end of range if the {@link com.aspose.words.StructuredDocumentTag} is a ranged structured document tag. Otherwise returns {@code null}.
     *
     * @return The corresponding {@link com.aspose.words.StructuredDocumentTagRangeEnd} value.
     */
    public StructuredDocumentTagRangeEnd getRangeEnd()
    {
        if (getParentNode() == null)
            return null;

        // Resilience check. If the node is in the air, we take the last child of the parent.
        Node endRefNode = (isRemoved())
            ? getParentNode().getLastChild()
            : getDocument().getLastChild();

        // Range end node must be located after range start node.
        // If there is no range start node return null;
        return RangeNodeFinder.findRangeEnd(new NodeRange(this, false, endRefNode, true), getId());
    }

    /**
     * Provides support for the for each style iteration over the child nodes of this node.
     */
    public Iterator<Node> iterator()
    {
        return new StructuredDocumentTagRangeEnumerator(this);
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /**
     * Adds the specified node to the end of the stdContent range.
     *
     * @param newChild The node to add.
     * @return The node added.
     */
    public Node appendChild(Node newChild)
    {
        Node refNode = (getLastChild() != null) ? getLastChild() : this;
        return refNode.insertNext(newChild);
    }

    /**
     * Removes all the nodes between this range start node and the range end node.
     */
    public void removeAllChildren()
    {
        // Do not start the removal process without making sure that we can totally complete it.
        Node rangeEnd = getRangeEnd();
        if (rangeEnd == null)
            return;

        Section startSection = (getParentNode() != null) ? ((Body)getParentNode()).getParentSection() : null;
        Section endSection = (rangeEnd.getParentNode() != null) ? ((Body)rangeEnd.getParentNode()).getParentSection() : null;

        // Do not throw here to better follow CompositeNode pattern (composite node does not need parent to remove its child nodes).
        if ((startSection == null) || (endSection == null))
            return;

        if (msObject.referenceEquals(startSection, endSection))
        {
            // Just clear content between range nodes if any exists.
            if (getNextSibling() != rangeEnd)
                removeChildRange(getNextSibling(), rangeEnd.getPreviousSibling());
        }
        else
        {
            // Clear first section content after range end.
            if (getNextSibling() != null)
                removeChildRange(getNextSibling(), startSection.getBody().getLastChild());

            // Clear end section content before range end.
            if (rangeEnd.getPreviousSibling() != null)
                removeChildRange(endSection.getBody().getFirstChild(), rangeEnd.getPreviousSibling());

            // Move remaining content from first section to end section.
            while (startSection.getBody().hasChildNodes())
                endSection.getBody().insertBefore(startSection.getBody().getFirstChild(), rangeEnd);

            // Remove sections between range nodes including starting section.
            removeChildRange(startSection, endSection.getPreviousSibling());
        }
    }

    /**
     * Removes this range start and appropriate range end nodes of the structured document tag, but keeps its content inside the document tree.
     */
    public void removeSelfOnly()
    {
        if (getRangeEnd() != null)
            getRangeEnd().remove();
        remove();
    }

    void setId(int id)
    {
        getInternalSdt().setId(id);
    }

    /// <summary>
    /// Accepts StructuredDocumentTagRangeStart and all its pseudo child nodes.
    /// </summary>
    boolean acceptAsCompositeNode(DocumentVisitor visitor) throws Exception
    {
        if (!acceptPseudoChildren(visitor))
            return false;

        return visitorActionToBool(visitor.visitStructuredDocumentTagRangeStart(this));
    }

    /// <summary>
    /// Encapsulated StructuredDocumentTag.
    /// </summary>
    /// <remarks>
    /// Customer not going to access this. Instead they should work with structured document tag facade provided by this class.
    /// </remarks>
    StructuredDocumentTag getInternalSdt()
    {
        // Ensure that encapsulated node belongs to the same document as we can get another document
        // after some manipulation, for example, node cloned and appended to another document.
        // We need to consider making full implementation later instead of SDT encapsulation.
        if(mInternalSdt != null)
            mInternalSdt.setDocument(getDocument());

        return mInternalSdt;
    }

    void setInternalSdt(StructuredDocumentTag value)
    {
        mInternalSdt = value;
    }

    /// <summary>
    /// Removes range between nodes including reference nodes itself.
    /// </summary>
    private static void removeChildRange(Node first, Node last)
    {
        Debug.assertTrue(msObject.referenceEquals(first.getParentNode(), last.getParentNode()));

        CompositeNode parent = first.getParentNode();

        int startIndex = parent.indexOf(first);
        int count = parent.indexOf(last) - startIndex + 1;

        for(int i = 0; i < count; i++)
            parent.getChildNodes(NodeType.ANY, false).removeAt(startIndex);
    }

    /// <summary>
    /// Accepts pseudo child nodes for StructuredDocumentTagRangeStart.
    /// </summary>
    private boolean acceptPseudoChildren(DocumentVisitor visitor) throws Exception
    {
        for (Node node : this)
        {
            // Skip the nested StructuredDocumentTag ranges to avoid double iteration of their children.
            if ((node.getNodeType() == NodeType.STRUCTURED_DOCUMENT_TAG_RANGE_START) ||
                (node.getNodeType() == NodeType.STRUCTURED_DOCUMENT_TAG_RANGE_END))
                continue;

            if (!node.accept(visitor))
                return false;
        }

        return true;
    }

    private StructuredDocumentTag mInternalSdt;

    /// <summary>
    /// Implements node matching for ranged SDT range.
    /// </summary>
    /// <dev>
    /// The implementation is straight and not very effective. Will try to improve if customer complained.
    /// </dev>
    private static class StructuredDocumentTagRangeMatcher extends NodeMatcher
    {
        StructuredDocumentTagRangeMatcher(/*NodeType*/int nodeType, StructuredDocumentTagRangeStart start, boolean isDeep)
        {
            mRangeStart = start;
            mNodeType = nodeType;
            mIsDeep = isDeep;
            mDoc = start.getDocument();

            invalidate();
        }

        /*override*/ boolean isMatch(Node node)
        {
            if ((mNodeType != NodeType.ANY) && (node.getNodeType() != mNodeType))
                return false;

            checkInvalidate();

            return mRangeNodes.contains(node);
        }

        /*override*/ boolean isSkipMarkupNodes() { return false; }

        private boolean getRangeNodeListLocked() { return mOpenedRangedBlocks.getCount() > 0; }

        private void checkInvalidate()
        {
            if (mInitialChangeCount != mDoc.getTreeChangeCount())
                invalidate();
        }

        private void openRangedBlock(Node rangedBlock)
        {
            mOpenedRangedBlocks.add(((StructuredDocumentTagRangeStart)rangedBlock).getId());
        }

        private void closeRangedBlock(Node rangedBlock)
        {
            mOpenedRangedBlocks.remove(((StructuredDocumentTagRangeEnd)rangedBlock).getId());
        }

        private void invalidate()
        {
            mInitialChangeCount = mDoc.getTreeChangeCount();

            mRangeNodes.clear();
            mOpenedRangedBlocks.clear();

            // Collect range nodes.
            Node rangeEnd = mRangeStart.getRangeEnd();
            Node curNode = mRangeStart;
            while (true)
            {
                curNode = curNode.nextPreOrder(mDoc);

                // Nothing to enumerate or reached end of range node.
                if ((curNode == null) || (curNode == rangeEnd))
                    break;

                // Do not enumerate Body or Section nodes.
                if ((curNode.getNodeType() == NodeType.BODY) || (curNode.getNodeType() == NodeType.SECTION))
                    continue;

                if (!mIsDeep && curNode.getParentNode().getNodeType() != NodeType.BODY)
                    continue;

                if (!getRangeNodeListLocked())
                    msArrayList.add(mRangeNodes, curNode);

                if (mIsDeep)
                    continue;

                // We count the nested ranged blocks here. Their content shall not be taken into account by the
                // matcher if the isDeep flag is false.
                if (curNode.getNodeType() == NodeType.STRUCTURED_DOCUMENT_TAG_RANGE_START)
                    openRangedBlock(curNode);
                else if (curNode.getNodeType() == NodeType.STRUCTURED_DOCUMENT_TAG_RANGE_END)
                    closeRangedBlock(curNode);
            }
        }

        private /*final*/ HashSetGeneric<Integer> mOpenedRangedBlocks = new HashSetGeneric<Integer>();
        private /*final*/ ArrayList<Node> mRangeNodes = new ArrayList<Node>();
        private /*final*/ StructuredDocumentTagRangeStart mRangeStart;
        private /*final*/ DocumentBase mDoc;
        private /*final*/ /*NodeType*/int mNodeType;
        private /*final*/ boolean mIsDeep;
        private int mInitialChangeCount;
    }

    /// <summary>
    /// Helper class to locate range start/end nodes for ranged structured document tags.
    /// </summary>
    private static class RangeNodeFinder extends NodeFinder
    {
        private RangeNodeFinder(NodeRange range, int id)
        {
        	super(range, NodeType.STRUCTURED_DOCUMENT_TAG_RANGE_END);
	
            mId = id;
        }

        static StructuredDocumentTagRangeEnd findRangeEnd(NodeRange range, int id)
        {
            ArrayList<Node> nodes = new RangeNodeFinder(range, id).find();

            // Do strict check: only ONE range end can be present.
            return (nodes.size() == 1) ? (StructuredDocumentTagRangeEnd)nodes.get(0) : null;
        }

        protected /*override*/ boolean onNodeFinding()
        {
            return ((StructuredDocumentTagRangeEnd)getCurrentNode()).getId() == mId;
        }

        private /*final*/ int mId;
    }

    /// <summary>
    /// Provides for-each iteration over StructuredDocumentTag range nodes.
    /// </summary>
    private final static class StructuredDocumentTagRangeEnumerator implements Iterator<Node>
    {
        StructuredDocumentTagRangeEnumerator(StructuredDocumentTagRangeStart start)
        {
            mRangeStart = start;
            mDoc = start.getDocument();

            reset();
        }

        public void dispose()
        {
            // Nothing to dispose.
        }

        public Node next() { return mCurNode; }

        //JAVA-deleted Namesake Explicit Interface Implementation property:
        //Object IEnumerator.Current

        public boolean hasNext()
        {
            if (mRangeStart.getRangeEnd() == null)
                return false;

            if (mCurNode == null)
                mCurNode = mRangeStart;

            while (true)
            {
                mCurNode = mCurNode.nextPreOrder(mDoc);

                if (mCurNode == null)
                    break;

                if ((mCurNode.getNodeType() != NodeType.BODY) &&
                    (mCurNode.getNodeType() != NodeType.SECTION) &&
                    (mCurNode.getParentNode().getNodeType() == NodeType.BODY))
                    break;
            }
            if (mCurNode == mRangeStart.getRangeEnd())
                mCurNode = null;

            return (mCurNode != null);
        }

        public void reset()
        {
            mCurNode = null;
        }

        private Node mCurNode;
        private /*final*/ StructuredDocumentTagRangeStart mRangeStart;
        private /*final*/ DocumentBase mDoc;

    //JAVA-added for IEnumerator emulation
    public void remove() 
    {
        throw new UnsupportedOperationException();
    }
    }
}

