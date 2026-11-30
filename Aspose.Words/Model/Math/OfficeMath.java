// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 16/12/2010 by Denis Darkin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.ms;
import com.aspose.ms.System.Text.msStringBuilder;
import com.aspose.ms.System.Text.Encoding;


/**
 * Represents an Office Math object such as function, equation, matrix or alike. Can contain child elements including runs of mathematical text, bookmarks, comments, other {@link com.aspose.words.OfficeMath} instances and some other nodes.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-officemath/">
 * Working with OfficeMath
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
 * In this version of Aspose.Words, {@link com.aspose.words.OfficeMath} nodes do not provide public methods and properties to create or modify a {@link com.aspose.words.OfficeMath} object. In this version you are not able to instantiate <b>N:Aspose.Words.Math</b> nodes or modify existing except deleting them.
 * </p>
 * <p>
 * {@link com.aspose.words.OfficeMath} can only be a child of {@link com.aspose.words.Paragraph}.
 * </p>
 * </p>
 */
public class OfficeMath extends CompositeNode<Node> implements IInline, ITrackableNode
{
    OfficeMath(DocumentBase doc, MathObject mathObject, RunPr runPr)
    {
    	super(doc);
	
        mMathObject = mathObject;
        if (runPr == null)
            throw new NullPointerException("Value cannot be null.\r\nParameter name: " + "runPr");

        mRunPr = runPr;
    }

    OfficeMath(DocumentBase doc, MathObject mathObject)
    {
    	this(doc, mathObject, new RunPr());
	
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
     * Enumerates over this node and all of its children. Each node calls a corresponding method on {@link com.aspose.words.DocumentVisitor}.
     * </p>
     * <p>
     * For more info see the Visitor design pattern.
     * </p>
     * </p>
     * <p>
     * Calls {@link com.aspose.words.DocumentVisitor#visitOfficeMathStart(com.aspose.words.OfficeMath)}, then calls {@link com.aspose.words.Node#accept(com.aspose.words.DocumentVisitor)} for all child nodes of the Office Math and calls {@link com.aspose.words.DocumentVisitor#visitOfficeMathEnd(com.aspose.words.OfficeMath)} at the end.
     * </p>
     *
     * @param visitor The visitor that will visit the nodes.
     * @return True if all nodes were visited; false if {@link com.aspose.words.DocumentVisitor} stopped the operation before visiting all nodes.
     */
    public /*override*/ boolean accept(DocumentVisitor visitor) throws Exception
    {
        return acceptCore(visitor);
    }

    /*override*/ Node deepClone(boolean isCloneChildren, INodeCloningListener cloningListener)
    {
        OfficeMath lhs = (OfficeMath)super.deepClone(isCloneChildren, cloningListener);
        lhs.mRunPr = AttrCollectionExtension.deepClone(mRunPr);
        lhs.mMathObject = AttrCollectionExtension.deepClone(mMathObject);
        return lhs;
    }

    /**
     * Accepts a visitor for visiting the start of the office math.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptStart(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitOfficeMathStart(this);
    }

    /**
     * Accepts a visitor for visiting the end of the office math.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptEnd(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitOfficeMathEnd(this);
    }

    /// <summary>
    /// Allows to insert other Office Math objects and some non-math nodes.
    /// Types of nodes allowed to be inserted depends on the particular math node type.
    /// </summary>
    /*override*/ boolean canInsert(Node newChild)
    {
        return mMathObject.canInsert(newChild);
    }

    /// <summary>
    /// Returns top level office math that is ancestor of this office math.
    /// </summary>
    OfficeMath getTopLevelOfficeMath()
    {
        OfficeMath parentMath = ms.as(getParentNode(), OfficeMath.class);
        return (parentMath == null) ? this : parentMath.getTopLevelOfficeMath();
    }

    /// <summary>
    /// This method determines if this OfficeMath object has a delete revision.
    /// </summary>
    /// <summary>
    /// In HTML we can't write "ins" and "del" elements inside MathML.
    /// Thereby to produce valid HTML we consider that OfficeMath object has a revision
    /// if all its children that can have revisions have them.
    /// </summary>
    boolean hasDeleteRevision()
    {
        return hasRevisableParts() && allRevisablePartsHaveDeleteRevisions();
    }

    /// <summary>
    /// This method determines if this OfficeMath object has an insert revision.
    /// </summary>
    /// <summary>
    /// In HTML we can't write "ins" and "del" elements inside MathML.
    /// Thereby to produce valid HTML we consider that OfficeMath object has a revision
    /// if all its children that can have revisions have them.
    /// </summary>
    boolean hasInsertRevision()
    {
        return hasRevisableParts() && allRevisablePartsHaveInsertRevisions();
    }

    /// <summary>
    /// Recursively checks if this OfficeMath has at least one revisable part.
    /// </summary>
    private boolean hasRevisableParts()
    {
        if (isRevisable())
        {
            return true;
        }

        Node childNode = getFirstChild();
        while (childNode != null)
        {
            OfficeMath childMath = ms.as(childNode, OfficeMath.class);
            if ((childMath != null) && childMath.hasRevisableParts())
            {
                return true;
            }
            childNode = childNode.getNextSibling();
        }

        return false;
    }

    private boolean allRevisablePartsHaveDeleteRevisions()
    {
        if (isRevisable() && !getRunPr().hasDeleteRevision())
        {
            return false;
        }

        Node childNode = getFirstChild();
        while (childNode != null)
        {
            OfficeMath childMath = ms.as(childNode, OfficeMath.class);
            if ((childMath != null) && !childMath.allRevisablePartsHaveDeleteRevisions())
            {
                return false;
            }
            childNode = childNode.getNextSibling();
        }

        return true;
    }

    private boolean allRevisablePartsHaveInsertRevisions()
    {
        if (isRevisable() && !getRunPr().hasInsertRevision())
        {
            return false;
        }

        Node childNode = getFirstChild();
        while (childNode != null)
        {
            OfficeMath childMath = ms.as(childNode, OfficeMath.class);
            if ((childMath != null) && !childMath.allRevisablePartsHaveInsertRevisions())
            {
                return false;
            }
            childNode = childNode.getNextSibling();
        }

        return true;
    }


    private String toStringInternal(String indent)
    {
        StringBuilder sb = new StringBuilder();
        msStringBuilder.appendLine(sb, indent + "MathObject:" + mMathObject.getMathObjectType());
        childNodesToString(sb, this, indent + "  ");
        return sb.toString();
    }

    /// <summary>
    /// Determines if OfficeMath object can have revisions.
    /// </summary>
    private boolean isRevisable()
    {
        return (getMathObjectType() != MathObjectType.O_MATH_PARA) &&
               (getMathObjectType() != MathObjectType.O_MATH) &&
               (getMathObjectType() != MathObjectType.ARGUMENT) &&
               (getMathObjectType() != MathObjectType.SUBSCRIPT_PART) &&
               (getMathObjectType() != MathObjectType.SUPERSCRIPT_PART) &&
               (getMathObjectType() != MathObjectType.NUMERATOR) &&
               (getMathObjectType() != MathObjectType.DENOMINATOR) &&
               (getMathObjectType() != MathObjectType.FUNCTION_NAME) &&
               (getMathObjectType() != MathObjectType.DEGREE);
    }

    private static void childNodesToString(StringBuilder sb, CompositeNode rootNode, String indent)
    {
        for (Node node : (Iterable<Node>) rootNode)
        {
            if (node instanceof OfficeMath)
            {
                msStringBuilder.appendLine(sb, ((OfficeMath)node).toStringInternal(indent));
            }
            else
            {
                msStringBuilder.appendLine(sb, indent + nodeTypeToString(node.getNodeType()));
                if (node instanceof CompositeNode)
                    childNodesToString(sb, (CompositeNode)node, indent + "  ");
            }
        }
    }

    boolean isTopLevel() { return (getParentNode() != null) && (getParentNode().getNodeType() != NodeType.OFFICE_MATH); }

    /// <summary>
    /// Returns true if office math must be rendered in the inline mode.
    /// </summary>
    boolean isInline() { return OfficeMathUtil.isInline(this); }

    /// <summary>
    /// Returns true if office math is converted from Ruby.
    /// </summary>
    boolean isConvertedFromRuby() { return mIsConvertedFromRuby; }
    void isConvertedFromRuby(boolean value) { mIsConvertedFromRuby = value; }

    /// <summary>
    /// Returns true if office math is converted from EQ field.
    /// </summary>
    boolean isConvertedFromEQ() { return mIsConvertedFromEQ; }
    void isConvertedFromEQ(boolean value) { mIsConvertedFromEQ = value; }

    /// <summary>
    /// Specifies the horizontal offset.
    /// </summary>
    /// <remarks>
    /// Specifies the offset applied to the element defined by the \d EQ token (displacement).
    /// </remarks>
    int getDisplacement() { return mDisplacement; }; void setDisplacement(int value) { mDisplacement = value; };

    private int mDisplacement;

    //>>>>>>>> #region  IRunAttrSource

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IRunAttrSource.*/getDirectRunAttr(int key)
    {
        return mRunPr.getDirectAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IRunAttrSource.*/getDirectRunAttr(int key, /*RevisionsView*/int revisionsView)
    {
        return mRunPr.getDirectAttr(key, revisionsView);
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
        mRunPr.setAttr(fontAttr, value);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IRunAttrSource.*/removeRunAttr(int key)
    {
        mRunPr.remove(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IRunAttrSource.*/clearRunAttrs()
    {
        mRunPr.clear();
    }

    //<<<<<<<< #endregion  IRunAttrSource

    /**
     * Returns {@link com.aspose.words.NodeType#OFFICE_MATH}.
     *
     * @return {@link com.aspose.words.NodeType#OFFICE_MATH}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.OFFICE_MATH; }

    /**
     * Retrieves the parent {@link com.aspose.words.Paragraph} of this node.
     *
     * @return The corresponding {@link com.aspose.words.Paragraph} value.
     */
    public Paragraph getParentParagraph() { return (Paragraph)getAncestor(NodeType.PARAGRAPH); }

    /// <summary>
    /// All properties specific to particular math entities are encapsulated inside these descendants.
    /// </summary>
    MathObject getMathObject() { return mMathObject; }
    void setMathObject(MathObject value) { mMathObject = value; }

    RunPr getRunPr() { return mRunPr; }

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
    public DocumentBase /*IInline.*/getDocument_IInline() { return super.getDocument(); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public RunPr /*IInline.*/getExpandedRunPr_IInline(/*RunPrExpandFlags*/int flags)
    {
        return InlineHelper.getExpandedRunPr(this, flags);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public RunPr /*IInline.*/getRunPr_IInline() { return mRunPr; }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IInline.*/setRunPr_IInline(RunPr value) { mRunPr = value; }

    /// <summary>
    /// Full copy of #DEBUG Node.ToString(). Used by OdtWriter to generate Id for OfficeMath objects.
    /// </summary>
    String getId()
    {
        StringBuilder sb = new StringBuilder(nodeTypeToString(getNodeType()));
        sb.append(' ');

        for (Node node = this; node != null && node.getParentNode() != null; node = node.getParentNode())
        {
            int index = 0;
            for (Node n = node.getParentNode().getFirstChild(); n != null && n != node; n = n.getNextSibling())
                index++;
            msStringBuilder.appendFormat(sb, "{0}{1}", (node == this ? "" : "."), index);
        }

        return sb.toString();
    }

    /**
     * Gets type {@link com.aspose.words.OfficeMath#getMathObjectType()} of this Office Math object.
     *
     * @return Type {@link com.aspose.words.OfficeMath#getMathObjectType()} of this Office Math object. The returned value is one of {@link com.aspose.words.MathObjectType} constants.
     */
    public /*MathObjectType*/int getMathObjectType() { return mMathObject.getMathObjectType(); }

    /// <summary>
    /// Gets/sets an encoding that was used to encode equation XML, if this office math object is read from
    /// equation XML.
    /// </summary>
    /// <dev>
    /// We use the encoding on saving a document to write in same encoding that it was read.
    /// </dev>
    Encoding getEquationXmlEncoding() { return mEquationXmlEncoding; }
    void setEquationXmlEncoding(Encoding value) { mEquationXmlEncoding = value; }

    /**
     * Gets/sets Office Math justification.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Justification cannot be set to the Office Math with display format type {@link com.aspose.words.OfficeMathDisplayType#INLINE}.
     * </p>
     * <p>
     * Inline justification cannot be set to the Office Math with display format type {@link com.aspose.words.OfficeMathDisplayType#DISPLAY}.
     * </p>
     * <p>
     * Corresponding {@link com.aspose.words.OfficeMath#getDisplayType()} / {@link com.aspose.words.OfficeMath#setDisplayType(int)} has to be set before setting Office Math justification.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.OfficeMathJustification} constants.
     */
    public /*OfficeMathJustification*/int getJustification()
    {
        if (getDisplayType() == OfficeMathDisplayType.DISPLAY)
            return ((MathObjectOMathPara)getMathObject()).getJustification();

        return OfficeMathJustification.INLINE;
    }
    /**
     * Gets/sets Office Math justification.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Justification cannot be set to the Office Math with display format type {@link com.aspose.words.OfficeMathDisplayType#INLINE}.
     * </p>
     * <p>
     * Inline justification cannot be set to the Office Math with display format type {@link com.aspose.words.OfficeMathDisplayType#DISPLAY}.
     * </p>
     * <p>
     * Corresponding {@link com.aspose.words.OfficeMath#getDisplayType()} / {@link com.aspose.words.OfficeMath#setDisplayType(int)} has to be set before setting Office Math justification.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.OfficeMathJustification} constants.
     */
    public void setJustification(/*OfficeMathJustification*/int value)
    {
        switch (getDisplayType())
        {
            case OfficeMathDisplayType.DISPLAY:
            {
                if (value == OfficeMathJustification.INLINE)
                    throw new IllegalArgumentException("Inline justification cannot be set to the Office Math displayed on its own line. " +
                        "Please, use OfficeMath.DisplayType property to change OfficeMathDisplayType.");

                ((MathObjectOMathPara)getMathObject()).setJustification(value);
                break;
            }
            case OfficeMathDisplayType.INLINE:
            {
                if (value != OfficeMathJustification.INLINE)
                    throw new IllegalArgumentException("Justification cannot be set to the Office Math displayed inline with text. " +
                        "Please, use OfficeMath.DisplayType property to change OfficeMathDisplayType.");
                break;
            }
            default:
                // Do nothing.
                break;
        }
    }

    /**
     * Gets/sets Office Math display format type which represents whether an equation is displayed inline with the text or displayed on its own line.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Display format type has effect for top level Office Math only.
     * </p>
     * <p>
     * Returned display format type is always {@link com.aspose.words.OfficeMathDisplayType#INLINE} for nested Office Math.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.OfficeMathDisplayType} constants.
     */
    public /*OfficeMathDisplayType*/int getDisplayType()
    {
        if (getMathObject().getMathObjectType() == MathObjectType.O_MATH_PARA)
            return OfficeMathDisplayType.DISPLAY;

        return OfficeMathDisplayType.INLINE;
    }
    /**
     * Gets/sets Office Math display format type which represents whether an equation is displayed inline with the text or displayed on its own line.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Display format type has effect for top level Office Math only.
     * </p>
     * <p>
     * Returned display format type is always {@link com.aspose.words.OfficeMathDisplayType#INLINE} for nested Office Math.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.OfficeMathDisplayType} constants.
     */
    public void setDisplayType(/*OfficeMathDisplayType*/int value)
    {
        // DisplayType can be changed for top level Office Math only.
        // OMath paragraph cannot be nested inside another OMath paragraph.
        if (!isTopLevel())
            throw new IllegalArgumentException("DisplayType cannot be changed for the nested Office Math. Please, check the parent node type to make sure it is top level Office Math.");

        switch (value)
        {
            case OfficeMathDisplayType.INLINE:
                OfficeMathUtil.changeToInline(this);
                break;
            case OfficeMathDisplayType.DISPLAY:
                OfficeMathUtil.changeToDisplay(this);
                break;
            default:
                // Do nothing.
                break;
        }
    }

    private MathObject mMathObject;
    private RunPr mRunPr;
    private Encoding mEquationXmlEncoding;
    private boolean mIsConvertedFromRuby;
    private boolean mIsConvertedFromEQ;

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
}

