// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 06/07/2010 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Can be used to specify additional options when saving a document into the {@link com.aspose.words.SaveFormat#TEXT} format.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/specify-save-options/">
 * Specify Save Options
 * </a>
 *  documentation article.
 * </p>
 */
public class TxtSaveOptions extends TxtSaveOptionsBase
{
    /**
     * Specifies the format in which the document will be saved if this save options object is used. Can only be {@link com.aspose.words.SaveFormat#TEXT}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.SaveFormat} constants.
     */
    public /*override*/ /*SaveFormat*/int getSaveFormat() { return SaveFormat.TEXT; }
    /**
     * Specifies the format in which the document will be saved if this save options object is used. Can only be {@link com.aspose.words.SaveFormat#TEXT}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.SaveFormat} constants.
     */
    public /*override*/ void setSaveFormat(/*SaveFormat*/int value)
    {
        if (value != SaveFormat.TEXT)
            throw new IllegalArgumentException("An invalid SaveFormat for this options type was chosen.");
    }

    /**
     * <p>
     * Specifies whether the program should simplify list labels in case of complex label formatting not being adequately represented by plain text.
     * </p>
     * <p>
     * If set to {@code true}, numbered list labels are written in simple numeric format and itemized list labels as simple ASCII characters. The default value is {@code false}.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getSimplifyListLabels() { return mSimplifyListLabels; };
    /**
     * <p>
     * Specifies whether the program should simplify list labels in case of complex label formatting not being adequately represented by plain text.
     * </p>
     * <p>
     * If set to {@code true}, numbered list labels are written in simple numeric format and itemized list labels as simple ASCII characters. The default value is {@code false}.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setSimplifyListLabels(boolean value) { mSimplifyListLabels = value; };

    private boolean mSimplifyListLabels;

    /**
     * <p>
     * Specifies whether to add bi-directional marks before each BiDi run when exporting in plain text format.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getAddBidiMarks() { return mAddBidiMarks; };
    /**
     * <p>
     * Specifies whether to add bi-directional marks before each BiDi run when exporting in plain text format.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setAddBidiMarks(boolean value) { mAddBidiMarks = value; };

    private boolean mAddBidiMarks;

    /**
     * Gets a {@link com.aspose.words.TxtListIndentation} object that specifies how many and which character to use for indentation of list levels. By default, it is zero count of character '\0', that means no indentation.
     *
     * @return A {@link com.aspose.words.TxtListIndentation} object that specifies how many and which character to use for indentation of list levels.
     */
    public TxtListIndentation getListIndentation() { return mListIndentation; }

    /**
     * Specifies whether the program should attempt to preserve layout of tables when saving in the plain text format. The default value is {@code false}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getPreserveTableLayout() { return mPreserveTableLayout; };
    /**
     * Specifies whether the program should attempt to preserve layout of tables when saving in the plain text format. The default value is {@code false}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setPreserveTableLayout(boolean value) { mPreserveTableLayout = value; };

    private boolean mPreserveTableLayout;

    /**
     * Gets an integer value that specifies the maximum number of characters per one line. The default value is 0, that means no limit.
     *
     * @return An integer value that specifies the maximum number of characters per one line.
     */
    public int getMaxCharactersPerLine() { return mMaxCharactersPerLine; };
    /**
     * Sets an integer value that specifies the maximum number of characters per one line. The default value is 0, that means no limit.
     *
     * @param value An integer value that specifies the maximum number of characters per one line.
     */
    public void setMaxCharactersPerLine(int value) { mMaxCharactersPerLine = value; };

    private int mMaxCharactersPerLine;

    /**
     * Specifies how OfficeMath will be written to the output file. Default value is {@link com.aspose.words.TxtOfficeMathExportMode#TEXT}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.TxtOfficeMathExportMode} constants.
     */
    public /*TxtOfficeMathExportMode*/int getOfficeMathExportMode() { return mOfficeMathExportMode; };
    /**
     * Specifies how OfficeMath will be written to the output file. Default value is {@link com.aspose.words.TxtOfficeMathExportMode#TEXT}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.TxtOfficeMathExportMode} constants.
     */
    public void setOfficeMathExportMode(/*TxtOfficeMathExportMode*/int value) { mOfficeMathExportMode = value; };

    private /*TxtOfficeMathExportMode*/int mOfficeMathExportMode;

    private /*final*/ TxtListIndentation mListIndentation = new TxtListIndentation();
}

