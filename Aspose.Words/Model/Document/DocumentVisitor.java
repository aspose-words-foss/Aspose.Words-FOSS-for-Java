// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 01/11/2004 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.Debug;


/**
 * Base class for custom document visitors.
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
 * With {@link com.aspose.words.DocumentVisitor} you can define and execute custom operations that require enumeration over the document tree.
 * </p>
 * <p>
 * For example, Aspose.Words uses {@link com.aspose.words.DocumentVisitor} internally for saving {@link com.aspose.words.Document} in various formats and for other operations like finding fields or bookmarks over a fragment of a document.
 * </p>
 * <p>
 * To use {@link com.aspose.words.DocumentVisitor}:
 * </p>
 * <ol>
 * <li>
 * Create a class derived from {@link com.aspose.words.DocumentVisitor}.
 * </li>
 * <li>
 * Override and provide implementations for some or all of the VisitXXX methods to perform some custom operations.
 * </li>
 * <li>
 * Call {@link com.aspose.words.Node#accept(com.aspose.words.DocumentVisitor)} on the {@link com.aspose.words.Node} that you want to start the enumeration from.
 * </li>
 * </ol>
 * <p>
 * {@link com.aspose.words.DocumentVisitor} provides default implementations for all of the VisitXXX methods to make it easier to create new document visitors as only the methods required for the particular visitor need to be overridden. It is not necessary to override all of the visitor methods.
 * </p>
 * <p>
 * For more information see the Visitor design pattern.
 * </p>
 * </p>
 */
public abstract class DocumentVisitor
{
    /**
     * Only derived classes are allowed to instantiate a document visitor.
     */
    protected DocumentVisitor()
    {
    }

    /**
     * Called when enumeration of the document has started.
     *
     * @param doc The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitDocumentStart(Document doc) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of the document has finished.
     *
     * @param doc The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitDocumentEnd(Document doc) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a section has started.
     *
     * @param section The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitSectionStart(Section section) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a section has ended.
     *
     * @param section The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitSectionEnd(Section section) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of the main text story in a section has started.
     *
     * @param body The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitBodyStart(Body body) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of the main text story in a section has ended.
     *
     * @param body The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitBodyEnd(Body body) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a header or footer in a section has started.
     *
     * @param headerFooter The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitHeaderFooterStart(HeaderFooter headerFooter) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a header or footer in a section has ended.
     *
     * @param headerFooter The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitHeaderFooterEnd(HeaderFooter headerFooter) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a paragraph has started.
     *
     * @param paragraph The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitParagraphStart(Paragraph paragraph) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a paragraph has ended.
     *
     * @param paragraph The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitParagraphEnd(Paragraph paragraph) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a table has started.
     *
     * @param table The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitTableStart(Table table) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a table has ended.
     *
     * @param table The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitTableEnd(Table table) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a table row has started.
     *
     * @param row The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitRowStart(Row row) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a table row has ended.
     *
     * @param row The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitRowEnd(Row row) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a table cell has started.
     *
     * @param cell The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitCellStart(Cell cell) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a table cell has ended.
     *
     * @param cell The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitCellEnd(Cell cell) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when a run of text in the is encountered.
     *
     * @param run The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitRun(Run run) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when a field starts in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * A field in a Word document consists of a field code and field value.
     * </p>
     * <p>
     * For example, a field that displays a page number can be represented as follows:
     * </p>
     * <p>
     * [FieldStart]PAGE[FieldSeparator]98[FieldEnd]
     * </p>
     * <p>
     * The field separator separates field code from field value in the document. Note that some fields have only field code and do not have field separator and field value.
     * </p>
     * <p>
     * Fields can be nested.
     * </p>
     * </p>
     *
     * @param fieldStart The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitFieldStart(FieldStart fieldStart) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when a field separator is encountered in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The field separator separates field code from field value in the document. Note that some fields have only field code and do not have field separator and field value.
     * </p>
     * <p>
     * For more info see {@link com.aspose.words.DocumentVisitor#visitFieldStart(com.aspose.words.FieldStart)}
     * </p>
     * </p>
     *
     * @param fieldSeparator The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitFieldSeparator(FieldSeparator fieldSeparator) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when a field ends in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * For more info see {@link com.aspose.words.DocumentVisitor#visitFieldStart(com.aspose.words.FieldStart)}
     * </p>
     * </p>
     *
     * @param fieldEnd The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitFieldEnd(FieldEnd fieldEnd) throws Exception
    {
        return VisitorAction.CONTINUE;
    }


    /// <summary>
    /// Informs the acceptor node if deleted nodes should be given to the visitor.
    /// </summary>
    /// <remarks>
    /// This property can be used in the Accept() method of a specific node type. 
    /// Currently, only deleted FieldChar nodes are skipped using this property for some visitors.
    /// The default implementation returns true, to retain the default behavior before introduction of this property.
    /// </remarks>
    /*virtual*/ boolean getVisitsDeletedNodes() { return true; }

    /**
     * Called when a form field is encountered in the document.
     *
     * @param formField The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitFormField(FormField formField) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when a start of a bookmark is encountered in the document.
     *
     * @param bookmarkStart The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitBookmarkStart(BookmarkStart bookmarkStart) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when an end of a bookmark is encountered in the document.
     *
     * @param bookmarkEnd The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitBookmarkEnd(BookmarkEnd bookmarkEnd) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a footnote or endnote text has started.
     *
     * @param footnote The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitFootnoteStart(Footnote footnote) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a footnote or endnote text has ended.
     *
     * @param footnote The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitFootnoteEnd(Footnote footnote) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a comment text has started.
     *
     * @param comment The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitCommentStart(Comment comment) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a comment text has ended.
     *
     * @param comment The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitCommentEnd(Comment comment) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /// <summary>
    /// Called when a start of an MoveFrom range is encountered in the document.
    /// </summary>
    /// <param name="moveFromRangeStart">The object that is being visited.</param>
    /// <returns>A <see cref="Aspose.Words.VisitorAction"/> value that specifies how to continue the enumeration.</returns>
    /*virtual*/ /*VisitorAction*/int visitMoveFromRangeStart(MoveRangeStart moveFromRangeStart) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /// <summary>
    /// Called when an end of an MoveFrom range is encountered in the document.
    /// </summary>
    /// <param name="moveFromRangeEnd">The object that is being visited.</param>
    /// <returns>A <see cref="Aspose.Words.VisitorAction"/> value that specifies how to continue the enumeration.</returns>
    /*virtual*/ /*VisitorAction*/int visitMoveFromRangeEnd(MoveRangeEnd moveFromRangeEnd) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /// <summary>
    /// Called when a start of an MoveTo range is encountered in the document.
    /// </summary>
    /// <param name="moveToRangeStart">The object that is being visited.</param>
    /// <returns>A <see cref="Aspose.Words.VisitorAction"/> value that specifies how to continue the enumeration.</returns>
    /*virtual*/ /*VisitorAction*/int visitMoveToRangeStart(MoveRangeStart moveToRangeStart) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /// <summary>
    /// Called when an end of an MoveTo range is encountered in the document.
    /// </summary>
    /// <param name="moveToRangeEnd">The object that is being visited.</param>
    /// <returns>A <see cref="Aspose.Words.VisitorAction"/> value that specifies how to continue the enumeration.</returns>
    /*virtual*/ /*VisitorAction*/int visitMoveToRangeEnd(MoveRangeEnd moveToRangeEnd) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when a start of an editable range is encountered in the document.
     *
     * @param editableRangeStart The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitEditableRangeStart(EditableRangeStart editableRangeStart) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when an end of an editable range is encountered in the document.
     *
     * @param editableRangeEnd The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitEditableRangeEnd(EditableRangeEnd editableRangeEnd) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a shape has started.
     *
     * @param shape The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitShapeStart(Shape shape) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a shape has ended.
     *
     * @param shape The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitShapeEnd(Shape shape) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a group shape has started.
     *
     * @param groupShape The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitGroupShapeStart(GroupShape groupShape) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a group shape has ended.
     *
     * @param groupShape The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitGroupShapeEnd(GroupShape groupShape) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a Office Math object has started.
     *
     * @param officeMath The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitOfficeMathStart(OfficeMath officeMath) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a Office Math object has ended.
     *
     * @param officeMath The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitOfficeMathEnd(OfficeMath officeMath) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when a {@link com.aspose.words.SpecialChar} node is encountered in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * This method is not be called for generic control characters (see {@link com.aspose.words.ControlChar}) that can be present in the document.
     * </p>
     *
     * @param specialChar The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitSpecialChar(SpecialChar specialChar) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when a {@link com.aspose.words.AbsolutePositionTab} node is encountered in the document.
     *
     * @param tab The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitAbsolutePositionTab(AbsolutePositionTab tab) throws Exception
    {
        // by default we will treat AbsolutePositionTab as simple special char that represents regular \tab
        return visitSpecialChar(tab);
    }

    /**
     * Called when enumeration of a smart tag has started.
     *
     * @param smartTag The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitSmartTagStart(SmartTag smartTag) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a smart tag has ended.
     *
     * @param smartTag The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitSmartTagEnd(SmartTag smartTag) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a structured document tag has started.
     *
     * @param sdt The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitStructuredDocumentTagStart(StructuredDocumentTag sdt) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a structured document tag has ended.
     *
     * @param sdt The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitStructuredDocumentTagEnd(StructuredDocumentTag sdt) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a glossary document has started.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Note: A glossary document node and its children are not visited when you execute a Visitor over a {@link com.aspose.words.Document}. If you want to execute a Visitor over a glossary document, you need to call {@link com.aspose.words.GlossaryDocument#accept(com.aspose.words.DocumentVisitor)}.
     * </p>
     * </p>
     *
     * @param glossary The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitGlossaryDocumentStart(GlossaryDocument glossary) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a glossary document has ended.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Note: A glossary document node and its children are not visited when you execute a Visitor over a {@link com.aspose.words.Document}. If you want to execute a Visitor over a glossary document, you need to call {@link com.aspose.words.GlossaryDocument#accept(com.aspose.words.DocumentVisitor)}.
     * </p>
     * </p>
     *
     * @param glossary The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitGlossaryDocumentEnd(GlossaryDocument glossary) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a building block has started.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Note: A building block node and its children are not visited when you execute a Visitor over a {@link com.aspose.words.Document}. If you want to execute a Visitor over a building block, you need to execute the visitor over {@link com.aspose.words.GlossaryDocument} or call {@link com.aspose.words.BuildingBlock#accept(com.aspose.words.DocumentVisitor)}.
     * </p>
     * </p>
     *
     * @param block The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitBuildingBlockStart(BuildingBlock block) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when enumeration of a building block has ended.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Note: A building block node and its children are not visited when you execute a Visitor over a {@link com.aspose.words.Document}. If you want to execute a Visitor over a building block, you need to execute the visitor over {@link com.aspose.words.GlossaryDocument} or call {@link com.aspose.words.BuildingBlock#accept(com.aspose.words.DocumentVisitor)}.
     * </p>
     * </p>
     *
     * @param block The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitBuildingBlockEnd(BuildingBlock block) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when the start of a commented range of text is encountered.
     *
     * @param commentRangeStart The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitCommentRangeStart(CommentRangeStart commentRangeStart) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when the end of a commented range of text is encountered.
     *
     * @param commentRangeEnd The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitCommentRangeEnd(CommentRangeEnd commentRangeEnd) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when a sub-document is encountered.
     *
     * @param subDocument The object that is being visited.
     * @return A {@link com.aspose.words.VisitorAction} value that specifies how to continue the enumeration. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*virtual*/ /*VisitorAction*/int visitSubDocument(SubDocument subDocument) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    void lock()
    {
        mLockCount++;
    }

    /**
     * Called when a StructuredDocumentTagRangeStart is encountered.
     */
    public /*virtual*/ /*VisitorAction*/int visitStructuredDocumentTagRangeStart(StructuredDocumentTagRangeStart sdtRangeStart) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    /**
     * Called when a StructuredDocumentTagRangeEnd is encountered.
     */
    public /*virtual*/ /*VisitorAction*/int visitStructuredDocumentTagRangeEnd(StructuredDocumentTagRangeEnd sdtRangeEnd) throws Exception
    {
        return VisitorAction.CONTINUE;
    }

    void unlock()
    {
        Debug.assertTrue(mLockCount > 0, "Attempt to Unlock() at lock count 0 or less!");

        // Do not over-Unlock().
        if (mLockCount > 0)
        {
            // Over-unlocking here would cause subsequent Lock() failure.
            mLockCount--;
        }
    }

    boolean isLocked() { return (mLockCount > 0); }

    /// <summary>
    /// Greater than zero indicates the document content is being skipped.
    /// </summary>
    private int mLockCount;
}

