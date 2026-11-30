// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 13/07/2016 by Alexey Morozov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Specifies options for find/replace operations.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/find-and-replace/">
 * Find and Replace
 * </a>
 *  documentation article.
 * </p>
 */
public class FindReplaceOptions
{
    /**
     * Initializes a new instance of the FindReplaceOptions class with default settings.
     */
    public FindReplaceOptions()
    {
        mApplyFont = new Font(mApplyRunPr, null);
        mApplyParagraphFormat = new ParagraphFormat(mApplyParaPr, null);
    }

    /**
     * Initializes a new instance of the FindReplaceOptions class with the specified direction.
     *
     * @param direction The direction of the find and replace operation. The value must be one of {@link com.aspose.words.FindReplaceDirection} constants.
     */
    public FindReplaceOptions(/*FindReplaceDirection*/int direction)
    {
    	this();
	
        mDirection = direction;
    }

    /**
     * Initializes a new instance of the FindReplaceOptions class with the specified replacing callback.
     *
     * @param replacingCallback The callback to use for replacing found text.
     */
    public FindReplaceOptions(IReplacingCallback replacingCallback)
    {
    	this();
	
        setReplacingCallback(replacingCallback);
    }

    /**
     * Initializes a new instance of the FindReplaceOptions class with the specified direction and replacing callback.
     *
     * @param direction The direction of the find and replace operation. The value must be one of {@link com.aspose.words.FindReplaceDirection} constants.
     * @param replacingCallback The callback to use for replacing found text.
     */
    public FindReplaceOptions(/*FindReplaceDirection*/int direction, IReplacingCallback replacingCallback)
    {
    	this();
	
        mDirection = direction;
        setReplacingCallback(replacingCallback);
    }

    /**
     * Text formatting applied to new content.
     *
     * @return The corresponding {@link com.aspose.words.Font} value.
     */
    public Font getApplyFont() { return mApplyFont; }

    /**
     * Paragraph formatting applied to new content.
     *
     * @return The corresponding {@link com.aspose.words.ParagraphFormat} value.
     */
    public ParagraphFormat getApplyParagraphFormat() { return mApplyParagraphFormat; }

    /**
     * Selects direction for replace. Default value is {@link com.aspose.words.FindReplaceDirection#FORWARD}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.FindReplaceDirection} constants.
     */
    public /*FindReplaceDirection*/int getDirection() { return mDirection; }
    /**
     * Selects direction for replace. Default value is {@link com.aspose.words.FindReplaceDirection#FORWARD}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.FindReplaceDirection} constants.
     */
    public void setDirection(/*FindReplaceDirection*/int value) { mDirection = value; }

    /**
     * True indicates case-sensitive comparison, false indicates case-insensitive comparison.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getMatchCase() { return mMatchCase; }
    /**
     * True indicates case-sensitive comparison, false indicates case-insensitive comparison.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setMatchCase(boolean value) { mMatchCase = value; }

    /**
     * True indicates the oldValue must be a standalone word.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getFindWholeWordsOnly() { return mFindWholeWordsOnly; }
    /**
     * True indicates the oldValue must be a standalone word.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setFindWholeWordsOnly(boolean value) { mFindWholeWordsOnly = value; }

    /**
     * The user-defined method which is called before every replace occurrence.
     *
     * @return The corresponding {@link com.aspose.words.IReplacingCallback} value.
     */
    public IReplacingCallback getReplacingCallback() { return mReplacingCallback; }
    /**
     * The user-defined method which is called before every replace occurrence.
     *
     * @param value The corresponding {@link com.aspose.words.IReplacingCallback} value.
     */
    public void setReplacingCallback(IReplacingCallback value) { mReplacingCallback = value; }

    /**
     * True indicates that a text search is performed sequentially from top to bottom considering the text boxes. Default value is {@code false}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getUseLegacyOrder() { return mUseLegacyOrder; }
    /**
     * True indicates that a text search is performed sequentially from top to bottom considering the text boxes. Default value is {@code false}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setUseLegacyOrder(boolean value) { mUseLegacyOrder = value; }

    /**
     * Gets a boolean value indicating either to ignore text inside delete revisions. The default value is {@code false}.
     *
     * @return A boolean value indicating either to ignore text inside delete revisions.
     */
    public boolean getIgnoreDeleted() { return mIgnoreDeleted; }
    /**
     * Sets a boolean value indicating either to ignore text inside delete revisions. The default value is {@code false}.
     *
     * @param value A boolean value indicating either to ignore text inside delete revisions.
     */
    public void setIgnoreDeleted(boolean value) { mIgnoreDeleted = value; }

    /**
     * Gets a boolean value indicating either to ignore text inside insert revisions. The default value is {@code false}.
     *
     * @return A boolean value indicating either to ignore text inside insert revisions.
     */
    public boolean getIgnoreInserted() { return mIgnoreInserted; }
    /**
     * Sets a boolean value indicating either to ignore text inside insert revisions. The default value is {@code false}.
     *
     * @param value A boolean value indicating either to ignore text inside insert revisions.
     */
    public void setIgnoreInserted(boolean value) { mIgnoreInserted = value; }

    /**
     * Gets a boolean value indicating either to ignore text inside fields. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This option affects whole field (all nodes between {@link com.aspose.words.NodeType#FIELD_START} and {@link com.aspose.words.NodeType#FIELD_END}).
     * </p>
     * <p>
     * To ignore only field codes, please use corresponding option {@link com.aspose.words.FindReplaceOptions#getIgnoreFieldCodes()} / {@link com.aspose.words.FindReplaceOptions#setIgnoreFieldCodes(boolean)}.
     * </p>
     * </p>
     *
     * @return A boolean value indicating either to ignore text inside fields.
     */
    public boolean getIgnoreFields() { return mIgnoreFields; }
    /**
     * Sets a boolean value indicating either to ignore text inside fields. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This option affects whole field (all nodes between {@link com.aspose.words.NodeType#FIELD_START} and {@link com.aspose.words.NodeType#FIELD_END}).
     * </p>
     * <p>
     * To ignore only field codes, please use corresponding option {@link com.aspose.words.FindReplaceOptions#getIgnoreFieldCodes()} / {@link com.aspose.words.FindReplaceOptions#setIgnoreFieldCodes(boolean)}.
     * </p>
     * </p>
     *
     * @param value A boolean value indicating either to ignore text inside fields.
     */
    public void setIgnoreFields(boolean value) { mIgnoreFields = value; }

    /**
     * Gets a boolean value indicating either to ignore text inside field codes. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This option affects only field codes (it does not ignore nodes between {@link com.aspose.words.NodeType#FIELD_SEPARATOR} and {@link com.aspose.words.NodeType#FIELD_END}).
     * </p>
     * <p>
     * To ignore whole field, please use corresponding option {@link com.aspose.words.FindReplaceOptions#getIgnoreFields()} / {@link com.aspose.words.FindReplaceOptions#setIgnoreFields(boolean)}.
     * </p>
     * </p>
     *
     * @return A boolean value indicating either to ignore text inside field codes.
     */
    public boolean getIgnoreFieldCodes() { return mIgnoreFieldCodes; }
    /**
     * Sets a boolean value indicating either to ignore text inside field codes. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This option affects only field codes (it does not ignore nodes between {@link com.aspose.words.NodeType#FIELD_SEPARATOR} and {@link com.aspose.words.NodeType#FIELD_END}).
     * </p>
     * <p>
     * To ignore whole field, please use corresponding option {@link com.aspose.words.FindReplaceOptions#getIgnoreFields()} / {@link com.aspose.words.FindReplaceOptions#setIgnoreFields(boolean)}.
     * </p>
     * </p>
     *
     * @param value A boolean value indicating either to ignore text inside field codes.
     */
    public void setIgnoreFieldCodes(boolean value) { mIgnoreFieldCodes = value; }

    /**
     * Gets a boolean value indicating either to ignore footnotes. The default value is {@code false}.
     *
     * @return A boolean value indicating either to ignore footnotes.
     */
    public boolean getIgnoreFootnotes() { return mIgnoreFootnotes; };
    /**
     * Sets a boolean value indicating either to ignore footnotes. The default value is {@code false}.
     *
     * @param value A boolean value indicating either to ignore footnotes.
     */
    public void setIgnoreFootnotes(boolean value) { mIgnoreFootnotes = value; };

    private boolean mIgnoreFootnotes;

    /**
     * Gets a boolean value indicating whether to recognize and use substitutions within replacement patterns. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * For the details on substitution elements please refer to: https://docs.microsoft.com/en-us/dotnet/standard/base-types/substitutions-in-regular-expressions.
     * </p>
     *
     * @return A boolean value indicating whether to recognize and use substitutions within replacement patterns.
     */
    public boolean getUseSubstitutions() { return mUseSubstitutions; }
    /**
     * Sets a boolean value indicating whether to recognize and use substitutions within replacement patterns. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * For the details on substitution elements please refer to: https://docs.microsoft.com/en-us/dotnet/standard/base-types/substitutions-in-regular-expressions.
     * </p>
     *
     * @param value A boolean value indicating whether to recognize and use substitutions within replacement patterns.
     */
    public void setUseSubstitutions(boolean value) { mUseSubstitutions = value; }

    /**
     * Gets a boolean value indicating that old find/replace algorithm is used.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Use this flag if you need exactly the same behavior as before advanced find/replace feature was introduced. Note that old algorithm does not support advanced features such as replace with breaks, apply formatting and so on.
     * </p>
     *
     * @return A boolean value indicating that old find/replace algorithm is used.
     */
    public boolean getLegacyMode() { return mLegacyMode; }
    /**
     * Sets a boolean value indicating that old find/replace algorithm is used.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Use this flag if you need exactly the same behavior as before advanced find/replace feature was introduced. Note that old algorithm does not support advanced features such as replace with breaks, apply formatting and so on.
     * </p>
     *
     * @param value A boolean value indicating that old find/replace algorithm is used.
     */
    public void setLegacyMode(boolean value) { mLegacyMode = value; }

    /**
     * Gets a boolean value indicating either to ignore content of {@link com.aspose.words.StructuredDocumentTag}. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this option is set to {@code true}, the content of {@link com.aspose.words.StructuredDocumentTag} will be treated as a simple text.
     * </p>
     * <p>
     * Otherwise, {@link com.aspose.words.StructuredDocumentTag} will be processed as standalone Story and replacing pattern will be searched separately for each {@link com.aspose.words.StructuredDocumentTag}, so that if pattern crosses a {@link com.aspose.words.StructuredDocumentTag}, then replacement will not be performed for such pattern.
     * </p>
     * </p>
     *
     * @return A boolean value indicating either to ignore content of {@link com.aspose.words.StructuredDocumentTag}.
     */
    public boolean getIgnoreStructuredDocumentTags() { return mIgnoreStructuredDocumentTags; };
    /**
     * Sets a boolean value indicating either to ignore content of {@link com.aspose.words.StructuredDocumentTag}. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this option is set to {@code true}, the content of {@link com.aspose.words.StructuredDocumentTag} will be treated as a simple text.
     * </p>
     * <p>
     * Otherwise, {@link com.aspose.words.StructuredDocumentTag} will be processed as standalone Story and replacing pattern will be searched separately for each {@link com.aspose.words.StructuredDocumentTag}, so that if pattern crosses a {@link com.aspose.words.StructuredDocumentTag}, then replacement will not be performed for such pattern.
     * </p>
     * </p>
     *
     * @param value A boolean value indicating either to ignore content of {@link com.aspose.words.StructuredDocumentTag}.
     */
    public void setIgnoreStructuredDocumentTags(boolean value) { mIgnoreStructuredDocumentTags = value; };

    private boolean mIgnoreStructuredDocumentTags;

    /**
     * <p>
     * Gets or sets a boolean value indicating either it is allowed to replace paragraph break when there is no next sibling paragraph.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * This option allows to replace paragraph break when there is no next sibling paragraph to which all child nodes can be moved, by finding any (not necessarily sibling) next paragraph after the paragraph being replaced.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getSmartParagraphBreakReplacement() { return mSmartParagraphBreakReplacement; };
    /**
     * <p>
     * Gets or sets a boolean value indicating either it is allowed to replace paragraph break when there is no next sibling paragraph.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * This option allows to replace paragraph break when there is no next sibling paragraph to which all child nodes can be moved, by finding any (not necessarily sibling) next paragraph after the paragraph being replaced.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setSmartParagraphBreakReplacement(boolean value) { mSmartParagraphBreakReplacement = value; };

    private boolean mSmartParagraphBreakReplacement;

    /**
     * <p>
     * Gets or sets a boolean value indicating either to ignore shapes within a text.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getIgnoreShapes() { return mIgnoreShapes; };
    /**
     * <p>
     * Gets or sets a boolean value indicating either to ignore shapes within a text.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setIgnoreShapes(boolean value) { mIgnoreShapes = value; };

    private boolean mIgnoreShapes;

    /**
     * Gets a boolean value indicating either to ignore text inside OfficeMath/>. The default value is {@code true}.
     *
     * @return A boolean value indicating either to ignore text inside OfficeMath/>.
     */
    public boolean getIgnoreOfficeMath() { return mIgnoreOfficeMath; }
    /**
     * Sets a boolean value indicating either to ignore text inside OfficeMath/>. The default value is {@code true}.
     *
     * @param value A boolean value indicating either to ignore text inside OfficeMath/>.
     */
    public void setIgnoreOfficeMath(boolean value) { mIgnoreOfficeMath = value; }

    RunPr getApplyRunPr() { return mApplyRunPr; }

    ParaPr getApplyParaPr() { return mApplyParaPr; }

    private /*FindReplaceDirection*/int mDirection = FindReplaceDirection.FORWARD;

    private /*final*/ Font mApplyFont;
    private /*final*/ ParagraphFormat mApplyParagraphFormat;

    private /*final*/ RunPr mApplyRunPr = new RunPr();
    private /*final*/ ParaPr mApplyParaPr = new ParaPr();

    private boolean mMatchCase;
    private boolean mFindWholeWordsOnly;
    private IReplacingCallback mReplacingCallback;
    private boolean mUseLegacyOrder;

    private boolean mIgnoreDeleted;
    private boolean mIgnoreInserted;
    private boolean mIgnoreFields;
    private boolean mIgnoreFieldCodes;

    private boolean mIgnoreOfficeMath = true;

    private boolean mUseSubstitutions;
    private boolean mLegacyMode;
}

