// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 25/07/2016 by Anton Savko

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Allows to specify additional options when loading HTML document into a {@link com.aspose.words.Document} object.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/specify-load-options/">
 * Specify Load Options
 * </a>
 *  documentation article.
 * </p>
 */
public class HtmlLoadOptions extends LoadOptions
{
    /**
     * Initializes a new instance of this class with default values.
     */
    public HtmlLoadOptions()
    {
        // Empty constructor.
    }

    /**
     * A shortcut to initialize a new instance of this class with the specified password to load an encrypted document.
     *
     * @param password The password to open an encrypted document. Can be {@code null} or empty string.
     */
    public HtmlLoadOptions(String password)
    {
    	super(password);
	
        // Empty constructor.
    }

    /**
     * A shortcut to initialize a new instance of this class with properties set to the specified values.
     *
     * @param loadFormat The format of the document to be loaded. The value must be one of {@link com.aspose.words.LoadFormat} constants.
     * @param password The password to open an encrypted document. Can be {@code null} or empty string.
     * @param baseUri The string that will be used to resolve relative URIs to absolute. Can be {@code null} or empty string.
     */
    public HtmlLoadOptions(/*LoadFormat*/int loadFormat, String password, String baseUri)
    {
    	super(loadFormat, password, baseUri);
	
        // Empty constructor.
    }

    /// <summary>
    /// Copy constructor.
    /// </summary>
    HtmlLoadOptions(HtmlLoadOptions htmlLoadOptions)
    {
    	super(htmlLoadOptions);
	
        mApplyFormattingAsMsWord = htmlLoadOptions.mApplyFormattingAsMsWord;
        mConvertSvgToEmf = htmlLoadOptions.mConvertSvgToEmf;
        mIgnoreNoscriptElements = htmlLoadOptions.mIgnoreNoscriptElements;
        mPreferredControlType = htmlLoadOptions.mPreferredControlType;
        mSupportVml = htmlLoadOptions.mSupportVml;
        mWebRequestTimeout = htmlLoadOptions.mWebRequestTimeout;
        setBlockImportMode(htmlLoadOptions.getBlockImportMode());
        setSupportFontFaceRules(htmlLoadOptions.getSupportFontFaceRules());
    }

    /// <summary>
    /// Initializes a new instance of this class with <see cref="LoadOptions"/> instance.
    /// </summary>
    HtmlLoadOptions(LoadOptions loadOptions)
    {
    	super(loadOptions);
	
        // Empty constructor.
    }

    /*override*/ LoadOptions deepClone()
    {
        return new HtmlLoadOptions(this);
    }

    HtmlReaderSettings getHtmlReaderSettings()
    {
        HtmlReaderSettings settings = new HtmlReaderSettings();
        settings.ApplyFormattingAsMsWord = getApplyFormattingAsMsWord();
        settings.ConvertSvgToEmf = getConvertSvgToEmf();
        settings.IgnoreNoscriptElements = getIgnoreNoscriptElements();
        settings.MswVersion = getMswVersion();
        settings.PreferredControlType = getPreferredControlType();
        settings.SupportVml = getSupportVml();
        settings.UseHtmlBlocks = (getBlockImportMode() == BlockImportMode.PRESERVE) || getApplyFormattingAsMsWord();
        settings.SupportFontFaceRules = getSupportFontFaceRules();
        return settings;
    }

    /**
     * Gets a value indicating whether to support VML images.
     *
     * @return A value indicating whether to support VML images.
     */
    public boolean getSupportVml() { return mSupportVml; }
    /**
     * Sets a value indicating whether to support VML images.
     *
     * @param value A value indicating whether to support VML images.
     */
    public void setSupportVml(boolean value) { mSupportVml = value; }

    /**
     * The number of milliseconds to wait before the web request times out. The default value is 100000 milliseconds (100 seconds).
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The number of milliseconds that Aspose.Words waits for a response, when loading external resources (images, style sheets) linked in HTML and MHTML documents.
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getWebRequestTimeout() { return mWebRequestTimeout; }
    /**
     * The number of milliseconds to wait before the web request times out. The default value is 100000 milliseconds (100 seconds).
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The number of milliseconds that Aspose.Words waits for a response, when loading external resources (images, style sheets) linked in HTML and MHTML documents.
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setWebRequestTimeout(int value) { mWebRequestTimeout = value; }

    /**
     * Gets preferred type of document nodes that will represent imported <input> and <select> elements. Default value is {@link com.aspose.words.HtmlControlType#FORM_FIELD}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Please note that setting this property does not guarantee that all imported controls will be of the specified type. If an HTML control is not representable with document nodes of the preferred type, Aspose.Words will use a compatible {@link com.aspose.words.HtmlControlType} for that control.
     * </p>
     *
     * @return Preferred type of document nodes that will represent imported <input> and <select> elements. The returned value is one of {@link com.aspose.words.HtmlControlType} constants.
     */
    public /*HtmlControlType*/int getPreferredControlType() { return mPreferredControlType; }
    /**
     * Sets preferred type of document nodes that will represent imported <input> and <select> elements. Default value is {@link com.aspose.words.HtmlControlType#FORM_FIELD}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Please note that setting this property does not guarantee that all imported controls will be of the specified type. If an HTML control is not representable with document nodes of the preferred type, Aspose.Words will use a compatible {@link com.aspose.words.HtmlControlType} for that control.
     * </p>
     *
     * @param value Preferred type of document nodes that will represent imported <input> and <select> elements. The value must be one of {@link com.aspose.words.HtmlControlType} constants.
     */
    public void setPreferredControlType(/*HtmlControlType*/int value) { mPreferredControlType = value; }

    /**
     * Gets a value indicating whether to ignore <noscript> HTML elements. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Like MS Word, Aspose.Words does not support scripts and by default loads content of <noscript> elements into the resulting document. In most browsers, however, scripts are supported and content from <noscript> is not visible. Setting this property to {@code true} forces Aspose.Words to ignore all <noscript> elements and helps to produce documents that look closer to what is seen in browsers.
     * </p>
     *
     * @return A value indicating whether to ignore <noscript> HTML elements.
     */
    public boolean getIgnoreNoscriptElements() { return mIgnoreNoscriptElements; }
    /**
     * Sets a value indicating whether to ignore <noscript> HTML elements. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Like MS Word, Aspose.Words does not support scripts and by default loads content of <noscript> elements into the resulting document. In most browsers, however, scripts are supported and content from <noscript> is not visible. Setting this property to {@code true} forces Aspose.Words to ignore all <noscript> elements and helps to produce documents that look closer to what is seen in browsers.
     * </p>
     *
     * @param value A value indicating whether to ignore <noscript> HTML elements.
     */
    public void setIgnoreNoscriptElements(boolean value) { mIgnoreNoscriptElements = value; }

    /**
     * Gets a value indicating whether to convert loaded SVG images to the EMF format. Default value is {@code false} and, if possible, loaded SVG images are stored as is without conversion.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Newer versions of MS Word support SVG images natively. If the MS Word version specified in load options supports SVG, Aspose.Words will store SVG images as is without conversion. If SVG is not supported, loaded SVG images will be converted to the EMF format.
     * </p>
     * <p>
     * If, however, this option is set to {@code true}, Aspose.Words will convert loaded SVG images to EMF even if SVG images are supported by the specified version of MS Word.
     * </p>
     * </p>
     *
     * @return A value indicating whether to convert loaded SVG images to the EMF format.
     */
    public boolean getConvertSvgToEmf() { return mConvertSvgToEmf; }
    /**
     * Sets a value indicating whether to convert loaded SVG images to the EMF format. Default value is {@code false} and, if possible, loaded SVG images are stored as is without conversion.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Newer versions of MS Word support SVG images natively. If the MS Word version specified in load options supports SVG, Aspose.Words will store SVG images as is without conversion. If SVG is not supported, loaded SVG images will be converted to the EMF format.
     * </p>
     * <p>
     * If, however, this option is set to {@code true}, Aspose.Words will convert loaded SVG images to EMF even if SVG images are supported by the specified version of MS Word.
     * </p>
     * </p>
     *
     * @param value A value indicating whether to convert loaded SVG images to the EMF format.
     */
    public void setConvertSvgToEmf(boolean value) { mConvertSvgToEmf = value; }

    /**
     * Gets a value that specifies how properties of block-level elements are imported. Default value is {@link com.aspose.words.BlockImportMode#MERGE}.
     *
     * @return A value that specifies how properties of block-level elements are imported. The returned value is one of {@link com.aspose.words.BlockImportMode} constants.
     */
    public /*BlockImportMode*/int getBlockImportMode() { return mBlockImportMode; };
    /**
     * Sets a value that specifies how properties of block-level elements are imported. Default value is {@link com.aspose.words.BlockImportMode#MERGE}.
     *
     * @param value A value that specifies how properties of block-level elements are imported. The value must be one of {@link com.aspose.words.BlockImportMode} constants.
     */
    public void setBlockImportMode(/*BlockImportMode*/int value) { mBlockImportMode = value; };

    private /*BlockImportMode*/int mBlockImportMode;

    /**
     * Gets a value indicating whether to support @font-face rules and whether to load declared fonts. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If this option is enabled, fonts declared in @font-face rules are loaded and embedded into the resulting document's font definitions (see {@link com.aspose.words.DocumentBase#getFontInfos()}). This makes the loaded fonts available for rendering but doesn't automatically enable embedding of the fonts upon saving. In order to save the document with loaded fonts, the {@link com.aspose.words.FontInfoCollection#getEmbedTrueTypeFonts()} / {@link com.aspose.words.FontInfoCollection#setEmbedTrueTypeFonts(boolean)} property of the {@link com.aspose.words.DocumentBase#getFontInfos()} collection should be set to {@code true}.
     * </p>
     * <p>
     * Supported font formats are TTF, EOT, and WOFF.
     * </p>
     * <p>
     *
     * @font-face rules are not supported when loading SVG images.
     * </p>
     * </p>
     * @return A value indicating whether to support @font-face rules and whether to load declared fonts.
     */
    public boolean getSupportFontFaceRules() { return mSupportFontFaceRules; };
    /**
     * Sets a value indicating whether to support @font-face rules and whether to load declared fonts. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If this option is enabled, fonts declared in @font-face rules are loaded and embedded into the resulting document's font definitions (see {@link com.aspose.words.DocumentBase#getFontInfos()}). This makes the loaded fonts available for rendering but doesn't automatically enable embedding of the fonts upon saving. In order to save the document with loaded fonts, the {@link com.aspose.words.FontInfoCollection#getEmbedTrueTypeFonts()} / {@link com.aspose.words.FontInfoCollection#setEmbedTrueTypeFonts(boolean)} property of the {@link com.aspose.words.DocumentBase#getFontInfos()} collection should be set to {@code true}.
     * </p>
     * <p>
     * Supported font formats are TTF, EOT, and WOFF.
     * </p>
     * <p>
     *
     * @font-face rules are not supported when loading SVG images.
     * </p>
     * </p>
     * @param value A value indicating whether to support @font-face rules and whether to load declared fonts.
     */
    public void setSupportFontFaceRules(boolean value) { mSupportFontFaceRules = value; };

    private boolean mSupportFontFaceRules;

    /// <summary>
    /// Gets or sets a value indicating whether the HTML reader should stick to MS Word behavior when converting CSS
    /// to model styles and formatting. Default value is <c>false</c>.
    /// </summary>
    /// <remarks>
    /// If this property is <c>true</c>, the HTML reader mimics MS Word's behavior when converting CSS declarations
    /// to model styles and formatting. If this property is <c>false</c>, the reader is allowed to apply certain
    /// enhancements that make documents imported from HTML look closer to what is seen in browsers.
    /// </remarks>
    boolean getApplyFormattingAsMsWord() { return mApplyFormattingAsMsWord; }
    void setApplyFormattingAsMsWord(boolean value) { mApplyFormattingAsMsWord = value; }

    private boolean mSupportVml;
    private int mWebRequestTimeout = 100000;
    private boolean mApplyFormattingAsMsWord;
    private /*HtmlControlType*/int mPreferredControlType;
    private boolean mIgnoreNoscriptElements;
    private boolean mConvertSvgToEmf;
}

