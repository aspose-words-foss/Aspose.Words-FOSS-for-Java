// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 06/07/2010 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Text.Encoding;
import com.aspose.ArgumentUtil;


/**
 * The base class for specifying additional options when saving a document into a text based formats.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/specify-save-options/">
 * Specify Save Options
 * </a>
 *  documentation article.
 * </p>
 */
public abstract class TxtSaveOptionsBase extends SaveOptions
{
    /// <summary>
    /// Specifies the encoding to use when exporting in text formats. 
    /// Default value is <ms><b>Encoding.UTF8</b></ms><java>'UTF-8' Charset</java><cpp><b>Encoding.UTF8</b></cpp>.
    /// </summary>
    /// <javaName>Encoding(java.nio.charset.Charset)</javaName>
    //JAVA: property accessor is internalized
	Encoding getEncodingInternal() { return mEncoding; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Specifies the encoding to use when exporting in text formats. Default value is'UTF-8' Charset.
	 *
	 * @return The corresponding {@link java.nio.charset.Charset} value.
	 */
	public java.nio.charset.Charset getEncoding() { return Encoding.toJava(getEncodingInternal()); }
    //JAVA: property accessor is internalized
	void setEncodingInternal(Encoding value)
    {
        if (value == null)
            throw new NullPointerException("Value cannot be null.\r\nParameter name: " + "value");
        mEncoding = value;
    }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Specifies the encoding to use when exporting in text formats. Default value is'UTF-8' Charset.
	 *
	 * @param value The corresponding {@link java.nio.charset.Charset} value.
	 */
	public void setEncoding(java.nio.charset.Charset value) { setEncodingInternal(Encoding.fromJava(value)); }

    /**
     * Specifies the string to use as a paragraph break when exporting in text formats.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ControlChar#CR_LF}.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getParagraphBreak() { return mParagraphBreak; }
    /**
     * Specifies the string to use as a paragraph break when exporting in text formats.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.ControlChar#CR_LF}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setParagraphBreak(String value)
    {
        ArgumentUtil.checkNotNull(value, "ParagraphBreak");
        mParagraphBreak = value;
    }

    /**
     * <p>
     * Allows to specify whether the page breaks should be preserved during export.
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
     * The property affects only page breaks that are inserted explicitly into a document. It is not related to page breaks that MS Word automatically inserts at the end of each page.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getForcePageBreaks() { return mForcePageBreaks; }
    /**
     * <p>
     * Allows to specify whether the page breaks should be preserved during export.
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
     * The property affects only page breaks that are inserted explicitly into a document. It is not related to page breaks that MS Word automatically inserts at the end of each page.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setForcePageBreaks(boolean value) { mForcePageBreaks = value; }

    /**
     * Specifies the way headers and footers are exported to the text formats. Default value is {@link com.aspose.words.TxtExportHeadersFootersMode#PRIMARY_ONLY}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.TxtExportHeadersFootersMode} constants.
     */
    public /*TxtExportHeadersFootersMode*/int getExportHeadersFootersMode() { return mExportHeadersFootersMode; }
    /**
     * Specifies the way headers and footers are exported to the text formats. Default value is {@link com.aspose.words.TxtExportHeadersFootersMode#PRIMARY_ONLY}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.TxtExportHeadersFootersMode} constants.
     */
    public void setExportHeadersFootersMode(/*TxtExportHeadersFootersMode*/int value) { mExportHeadersFootersMode = value; }

    private Encoding mEncoding = Encoding.getUTF8();
    private String mParagraphBreak = ControlChar.CR_LF;

    private boolean mForcePageBreaks;
    private /*TxtExportHeadersFootersMode*/int mExportHeadersFootersMode = TxtExportHeadersFootersMode.PRIMARY_ONLY;
}

