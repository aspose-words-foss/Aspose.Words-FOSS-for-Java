// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 06/07/2010 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Can be used to specify additional options when saving a document into the {@link com.aspose.words.SaveFormat#WORD_ML} format.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/specify-save-options/">
 * Specify Save Options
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
 * At the moment provides only the {@link com.aspose.words.WordML2003SaveOptions#getSaveFormat()} / {@link com.aspose.words.WordML2003SaveOptions#setSaveFormat(int)} property, but in the future may have other options added.
 * </p>
 * </p>
 */
public class WordML2003SaveOptions extends SaveOptions
{
    /**
     * Specifies the format in which the document will be saved if this save options object is used. Can only be {@link com.aspose.words.SaveFormat#WORD_ML}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.SaveFormat} constants.
     */
    public /*override*/ /*SaveFormat*/int getSaveFormat() { return SaveFormat.WORD_ML; }
    /**
     * Specifies the format in which the document will be saved if this save options object is used. Can only be {@link com.aspose.words.SaveFormat#WORD_ML}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.SaveFormat} constants.
     */
    public /*override*/ void setSaveFormat(/*SaveFormat*/int value)
    {
        if (value != SaveFormat.WORD_ML)
            throw new IllegalArgumentException("An invalid SaveFormat for this options type was chosen.");
    }
}

