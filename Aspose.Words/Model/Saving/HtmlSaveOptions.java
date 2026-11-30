// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 05/07/2010 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;
import com.aspose.StringUtil;
import com.aspose.CssEscape;
import com.aspose.ms.System.Text.Encoding;
import com.aspose.Debug;
import com.aspose.ms.System.Text.UTF8Encoding;


/**
 * Can be used to specify additional options when saving a document into the {@link com.aspose.words.SaveFormat#HTML}, {@link com.aspose.words.SaveFormat#MHTML}, {@link com.aspose.words.SaveFormat#EPUB}, {@link com.aspose.words.SaveFormat#AZW_3} or {@link com.aspose.words.SaveFormat#MOBI} format.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/specify-save-options/">
 * Specify Save Options
 * </a>
 *  documentation article.
 * </p>
 */
public class HtmlSaveOptions extends SaveOptions implements Cloneable
{
    /**
     * Initializes a new instance of this class that can be used to save a document in the {@link com.aspose.words.SaveFormat#HTML} format.
     */
    public HtmlSaveOptions()
    {
    	this(SaveFormat.HTML);
	
    }

    /**
     * Initializes a new instance of this class that can be used to save a document in the {@link com.aspose.words.SaveFormat#HTML}, {@link com.aspose.words.SaveFormat#MHTML}, {@link com.aspose.words.SaveFormat#EPUB}, {@link com.aspose.words.SaveFormat#AZW_3} or {@link com.aspose.words.SaveFormat#MOBI} format.
     *
     * @param saveFormat Can be {@link com.aspose.words.SaveFormat#HTML}, {@link com.aspose.words.SaveFormat#MHTML}, {@link com.aspose.words.SaveFormat#EPUB}, {@link com.aspose.words.SaveFormat#AZW_3} or {@link com.aspose.words.SaveFormat#MOBI}. The value must be one of {@link com.aspose.words.SaveFormat} constants.
     */
    public HtmlSaveOptions(/*SaveFormat*/int saveFormat)
    {
        mSaveImageOptions.ScaleImageToShapeSize = true;
        mExportRoundtripInformation = true;
        setUpdateAmbiguousTextFont(true);

        setSaveFormatCore(saveFormat);

        // For some formats there are different defaults. They are set only once, when the object is constructed.
        // If you change save format subsequently, all these setting will remain unchanged.
        switch (saveFormat)
        {
            case SaveFormat.EPUB:
            case SaveFormat.AZW_3:
            {
                setExportHeadersFootersMode(ExportHeadersFootersMode.NONE);
                setCssStyleSheetType(CssStyleSheetType.EXTERNAL);
                setDocumentSplitCriteria(DocumentSplitCriteria.HEADING_PARAGRAPH);
                mExportRoundtripInformation = false;
                break;
            }
            case SaveFormat.MHTML:
            {
                mExportRoundtripInformation = false;
                break;
            }
            default:
                break;
        }
    }

    /// <summary>
    /// Initializes a new instance of default options that used to save a document fragment
    /// in the <see cref="SaveFormat.Html"/> format in the <see cref="Node.ToString(SaveFormat)"/> function.
    /// </summary>
    static HtmlSaveOptions createSaveFragmentOptions()
    {
        HtmlSaveOptions htmlOptions = new HtmlSaveOptions();
        // External resources are disabled by default.
        htmlOptions.setExportImagesAsBase64(true);
        htmlOptions.setCssStyleSheetType(CssStyleSheetType.INLINE);
        htmlOptions.setExportFontResources(false);
        htmlOptions.setExportRoundtripInformation(false);
        return htmlOptions;
    }

    /**
     * Specifies the format in which the document will be saved if this save options object is used. Can be {@link com.aspose.words.SaveFormat#HTML}, {@link com.aspose.words.SaveFormat#MHTML}, {@link com.aspose.words.SaveFormat#EPUB}, {@link com.aspose.words.SaveFormat#AZW_3} or {@link com.aspose.words.SaveFormat#MOBI}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.SaveFormat} constants.
     */
    public /*override*/ /*SaveFormat*/int getSaveFormat() { return mSaveFormat; }
    /**
     * Specifies the format in which the document will be saved if this save options object is used. Can be {@link com.aspose.words.SaveFormat#HTML}, {@link com.aspose.words.SaveFormat#MHTML}, {@link com.aspose.words.SaveFormat#EPUB}, {@link com.aspose.words.SaveFormat#AZW_3} or {@link com.aspose.words.SaveFormat#MOBI}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.SaveFormat} constants.
     */
    public /*override*/ void setSaveFormat(/*SaveFormat*/int value) { setSaveFormatCore(value); }

    /// <summary>
    /// Multiple main parts can appear if only saving HTML with document splitting.
    /// In EPUB all parts will be in the same container. So we still have one output file.
    /// </summary>
    /*override*/ boolean isMultipleMainPartsAllowed() { return (getSaveFormat() == SaveFormat.HTML) && (getDocumentSplitCriteria() != DocumentSplitCriteria.NONE); }

    HtmlSaveOptions deepClone()
    {
        return (HtmlSaveOptions)memberwiseClone();
    }

    /// <summary>
    /// Sets options we use for unit testing.
    /// </summary>
    /*override*/ void setTestMode()
    {
        super.setTestMode();

        // Don't output any volatile data when testing.
        setExportTimeStamps(false);
        // I think when HTML document has this, it gets validated on load (by XmlReader? I'm not sure).
        mHtmlVersion = HtmlVersion.XHTML;
        mExportXhtmlTransitional = true;
    }

    /**
     * Specifies whether negative left and right indents of paragraphs are normalized when saving to HTML, MHTML or EPUB. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When negative indent is not allowed, it is exported as zero margin to HTML. When negative indent is allowed, a paragraph might appear partially outside of the browser window.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getAllowNegativeIndent() { return mAllowNegativeIndent; }
    /**
     * Specifies whether negative left and right indents of paragraphs are normalized when saving to HTML, MHTML or EPUB. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When negative indent is not allowed, it is exported as zero margin to HTML. When negative indent is allowed, a paragraph might appear partially outside of the browser window.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setAllowNegativeIndent(boolean value) { mAllowNegativeIndent = value; }

    /**
     * Specifies the path and the name of the Cascading Style Sheet (CSS) file written when a document is exported to HTML. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property has effect only when saving a document to HTML format and external CSS style sheet is requested using {@link com.aspose.words.HtmlSaveOptions#getCssStyleSheetType()} / {@link com.aspose.words.HtmlSaveOptions#setCssStyleSheetType(int)}.
     * </p>
     * <p>
     * If this property is empty, the CSS file will be saved into the same folder and with the same name as the HTML document but with the ".css" extension.
     * </p>
     * <p>
     * If only path but no file name is specified in this property, the CSS file will be saved into the specified folder and will have the same name as the HTML document but with the ".css" extension.
     * </p>
     * <p>
     * If the folder specified by this property doesn't exist, it will be created automatically before the CSS file is saved.
     * </p>
     * <p>
     * Another way to specify a folder where external CSS file is saved is to use {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolder()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getCssStyleSheetType()
     * @see com.aspose.words.HtmlSaveOptions#setCssStyleSheetType(int)
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getCssStyleSheetFileName() { return mCssStyleSheetFileName; }
    /**
     * Specifies the path and the name of the Cascading Style Sheet (CSS) file written when a document is exported to HTML. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property has effect only when saving a document to HTML format and external CSS style sheet is requested using {@link com.aspose.words.HtmlSaveOptions#getCssStyleSheetType()} / {@link com.aspose.words.HtmlSaveOptions#setCssStyleSheetType(int)}.
     * </p>
     * <p>
     * If this property is empty, the CSS file will be saved into the same folder and with the same name as the HTML document but with the ".css" extension.
     * </p>
     * <p>
     * If only path but no file name is specified in this property, the CSS file will be saved into the specified folder and will have the same name as the HTML document but with the ".css" extension.
     * </p>
     * <p>
     * If the folder specified by this property doesn't exist, it will be created automatically before the CSS file is saved.
     * </p>
     * <p>
     * Another way to specify a folder where external CSS file is saved is to use {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolder()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getCssStyleSheetType()
     * @see com.aspose.words.HtmlSaveOptions#setCssStyleSheetType(int)
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setCssStyleSheetFileName(String value)
    {
        ArgumentUtil.checkNotNull(value, "CssStyleSheetFileName");
        mCssStyleSheetFileName = value;
    }

    /**
     * Specifies how CSS (Cascading Style Sheet) styles are exported to HTML, MHTML or EPUB. Default value is {@link com.aspose.words.CssStyleSheetType#INLINE} for HTML/MHTML and {@link com.aspose.words.CssStyleSheetType#EXTERNAL} for EPUB.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Saving CSS style sheet into an external file is only supported when saving to HTML. When you are exporting to one of the container formats (EPUB or MHTML) and specifying {@link com.aspose.words.CssStyleSheetType#EXTERNAL}, CSS file will be encapsulated into the output package.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getCssStyleSheetFileName()
     * @see com.aspose.words.HtmlSaveOptions#setCssStyleSheetFileName(java.lang.String)
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.CssStyleSheetType} constants.
     */
    public /*CssStyleSheetType*/int getCssStyleSheetType() { return mCssStyleSheetType; }
    /**
     * Specifies how CSS (Cascading Style Sheet) styles are exported to HTML, MHTML or EPUB. Default value is {@link com.aspose.words.CssStyleSheetType#INLINE} for HTML/MHTML and {@link com.aspose.words.CssStyleSheetType#EXTERNAL} for EPUB.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Saving CSS style sheet into an external file is only supported when saving to HTML. When you are exporting to one of the container formats (EPUB or MHTML) and specifying {@link com.aspose.words.CssStyleSheetType#EXTERNAL}, CSS file will be encapsulated into the output package.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getCssStyleSheetFileName()
     * @see com.aspose.words.HtmlSaveOptions#setCssStyleSheetFileName(java.lang.String)
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.CssStyleSheetType} constants.
     */
    public void setCssStyleSheetType(/*CssStyleSheetType*/int value) { mCssStyleSheetType = value; }

    /**
     * Specifies a prefix which is added to all CSS class names. Default value is an empty string and generated CSS class names have no common prefix.
     *
     * @throws java.lang.IllegalArgumentException The value is not empty and is not a valid CSS identifier.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If this value is not empty, all CSS classes generated by Aspose.Words will start with the specified prefix. This might be useful, for example, if you add custom CSS to generated documents and want to prevent class name conflicts.
     * </p>
     * <p>
     * If the value is not {@code null} or empty, it must be a valid CSS identifier.
     * </p>
     * </p>
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getCssClassNamePrefix() { return mCssClassNamesPrefix; }
    /**
     * Specifies a prefix which is added to all CSS class names. Default value is an empty string and generated CSS class names have no common prefix.
     *
     * @throws java.lang.IllegalArgumentException The value is not empty and is not a valid CSS identifier.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If this value is not empty, all CSS classes generated by Aspose.Words will start with the specified prefix. This might be useful, for example, if you add custom CSS to generated documents and want to prevent class name conflicts.
     * </p>
     * <p>
     * If the value is not {@code null} or empty, it must be a valid CSS identifier.
     * </p>
     * </p>
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setCssClassNamePrefix(String value)
    {
        if (StringUtil.hasChars(value) && !CssEscape.isValidIdentifier(value))
            throw new IllegalArgumentException("The class name prefix must be a valid CSS identifier.");
        mCssClassNamesPrefix = value;
    }

    /**
     * Allows to control how document parts are saved when a document is saved to HTML or EPUB.
     *
     * @return The corresponding {@link com.aspose.words.IDocumentPartSavingCallback} value.
     */
    public IDocumentPartSavingCallback getDocumentPartSavingCallback() { return mDocumentPartSavingCallback; }
    /**
     * Allows to control how document parts are saved when a document is saved to HTML or EPUB.
     *
     * @param value The corresponding {@link com.aspose.words.IDocumentPartSavingCallback} value.
     */
    public void setDocumentPartSavingCallback(IDocumentPartSavingCallback value) { mDocumentPartSavingCallback = value; }

    /**
     * Allows to control how CSS styles are saved when a document is saved to HTML, MHTML or EPUB.
     *
     * @return The corresponding {@link com.aspose.words.ICssSavingCallback} value.
     */
    public ICssSavingCallback getCssSavingCallback() { return mCssSavingCallback; }
    /**
     * Allows to control how CSS styles are saved when a document is saved to HTML, MHTML or EPUB.
     *
     * @param value The corresponding {@link com.aspose.words.ICssSavingCallback} value.
     */
    public void setCssSavingCallback(ICssSavingCallback value) { mCssSavingCallback = value; }

    /**
     * Specifies how the document should be split when saving to {@link com.aspose.words.SaveFormat#HTML}, {@link com.aspose.words.SaveFormat#EPUB} or {@link com.aspose.words.SaveFormat#AZW_3} format. Default is {@link com.aspose.words.DocumentSplitCriteria#NONE} for HTML and {@link com.aspose.words.DocumentSplitCriteria#HEADING_PARAGRAPH} for EPUB and AZW3.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Normally you would want a document saved to HTML as a single file. But in some cases it is preferable to split the output into several smaller HTML pages. When saving to HTML format these pages will be output to individual files or streams. When saving to EPUB format they will be incorporated into corresponding packages.
     * </p>
     * <p>
     * A document cannot be split when saving in the MHTML format.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getDocumentSplitHeadingLevel()
     * @see com.aspose.words.HtmlSaveOptions#setDocumentSplitHeadingLevel(int)
     * @see com.aspose.words.HtmlSaveOptions#getDocumentPartSavingCallback()
     * @see com.aspose.words.HtmlSaveOptions#setDocumentPartSavingCallback(com.aspose.words.IDocumentPartSavingCallback)
     * @return The corresponding {@code int} value. The returned value is a bitwise combination of {@link com.aspose.words.DocumentSplitCriteria} constants.
     */
    public /*DocumentSplitCriteria*/int getDocumentSplitCriteria() { return mDocumentSplitCriteria; }
    /**
     * Specifies how the document should be split when saving to {@link com.aspose.words.SaveFormat#HTML}, {@link com.aspose.words.SaveFormat#EPUB} or {@link com.aspose.words.SaveFormat#AZW_3} format. Default is {@link com.aspose.words.DocumentSplitCriteria#NONE} for HTML and {@link com.aspose.words.DocumentSplitCriteria#HEADING_PARAGRAPH} for EPUB and AZW3.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Normally you would want a document saved to HTML as a single file. But in some cases it is preferable to split the output into several smaller HTML pages. When saving to HTML format these pages will be output to individual files or streams. When saving to EPUB format they will be incorporated into corresponding packages.
     * </p>
     * <p>
     * A document cannot be split when saving in the MHTML format.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getDocumentSplitHeadingLevel()
     * @see com.aspose.words.HtmlSaveOptions#setDocumentSplitHeadingLevel(int)
     * @see com.aspose.words.HtmlSaveOptions#getDocumentPartSavingCallback()
     * @see com.aspose.words.HtmlSaveOptions#setDocumentPartSavingCallback(com.aspose.words.IDocumentPartSavingCallback)
     * @param value The corresponding {@code int} value. The value must be a bitwise combination of {@link com.aspose.words.DocumentSplitCriteria} constants.
     */
    public void setDocumentSplitCriteria(/*DocumentSplitCriteria*/int value) { mDocumentSplitCriteria = value; }

    /**
     * Specifies the maximum level of headings at which to split the document. Default value is {@code 2}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@link com.aspose.words.HtmlSaveOptions#getDocumentSplitCriteria()} / {@link com.aspose.words.HtmlSaveOptions#setDocumentSplitCriteria(int)} includes {@link com.aspose.words.DocumentSplitCriteria#HEADING_PARAGRAPH} and this property is set to a value from 1 to 9, the document will be split at paragraphs formatted using <b>Heading 1</b>, <b>Heading 2</b> , <b>Heading 3</b> etc. styles up to the specified heading level.
     * </p>
     * <p>
     * By default, only <b>Heading 1</b> and <b>Heading 2</b> paragraphs cause the document to be split. Setting this property to zero will cause the document not to be split at heading paragraphs at all.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getDocumentSplitCriteria()
     * @see com.aspose.words.HtmlSaveOptions#setDocumentSplitCriteria(int)
     * @see com.aspose.words.HtmlSaveOptions#getDocumentPartSavingCallback()
     * @see com.aspose.words.HtmlSaveOptions#setDocumentPartSavingCallback(com.aspose.words.IDocumentPartSavingCallback)
     * @return The corresponding {@code int} value.
     */
    public int getDocumentSplitHeadingLevel() { return mDocumentSplitHeadingLevel; }
    /**
     * Specifies the maximum level of headings at which to split the document. Default value is {@code 2}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@link com.aspose.words.HtmlSaveOptions#getDocumentSplitCriteria()} / {@link com.aspose.words.HtmlSaveOptions#setDocumentSplitCriteria(int)} includes {@link com.aspose.words.DocumentSplitCriteria#HEADING_PARAGRAPH} and this property is set to a value from 1 to 9, the document will be split at paragraphs formatted using <b>Heading 1</b>, <b>Heading 2</b> , <b>Heading 3</b> etc. styles up to the specified heading level.
     * </p>
     * <p>
     * By default, only <b>Heading 1</b> and <b>Heading 2</b> paragraphs cause the document to be split. Setting this property to zero will cause the document not to be split at heading paragraphs at all.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getDocumentSplitCriteria()
     * @see com.aspose.words.HtmlSaveOptions#setDocumentSplitCriteria(int)
     * @see com.aspose.words.HtmlSaveOptions#getDocumentPartSavingCallback()
     * @see com.aspose.words.HtmlSaveOptions#setDocumentPartSavingCallback(com.aspose.words.IDocumentPartSavingCallback)
     * @param value The corresponding {@code int} value.
     */
    public void setDocumentSplitHeadingLevel(int value)
    {
        ArgumentUtil.checkRangeInclusive(value, 0, 9, "DocumentSplitHeadingLevel");
        mDocumentSplitHeadingLevel = value;
    }

    /// <summary>
    /// Specifies the encoding to use when exporting to HTML, MHTML or EPUB.
    /// Default value is <ms><c>new UTF8Encoding(false)</c> (UTF-8 without BOM)</ms><java>'UTF-8' Charset
    /// with BOM.</java><cpp><c>new UTF8Encoding(false)</c> (UTF-8 without BOM)</cpp>.
    /// </summary>
    /// <remarks>
    /// <java>
    /// Please note that BOM is added in the case of every Unicode charset (UTF-16, UTF-16BE, UTF-32, etc).
    /// </java>
    /// </remarks>
    /// <javaName>Encoding(java.nio.charset.Charset)</javaName>
    //JAVA: property accessor is internalized
	Encoding getEncodingInternal() { return mEncoding; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Specifies the encoding to use when exporting to HTML, MHTML or EPUB. Default value is'UTF-8' Charset with BOM..
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * Please note that BOM is added in the case of every Unicode charset (UTF-16, UTF-16BE, UTF-32, etc).
	 * </p>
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
	 * Specifies the encoding to use when exporting to HTML, MHTML or EPUB. Default value is'UTF-8' Charset with BOM..
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * Please note that BOM is added in the case of every Unicode charset (UTF-16, UTF-16BE, UTF-32, etc).
	 * </p>
	 *
	 * @param value The corresponding {@link java.nio.charset.Charset} value.
	 */
	public void setEncoding(java.nio.charset.Charset value) { setEncodingInternal(Encoding.fromJava(value)); }

    /**
     * Specifies the maximum level of headings populated to the navigation map when exporting to EPUB, MOBI, or AZW3 formats. Default value is {@code 3}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The navigation map allows user agents to provide an easy way of navigation through the document structure. Usually navigation points correspond to headings in the document. In order to populate headings up to level <b>N</b> assign this value to {@link com.aspose.words.HtmlSaveOptions#getNavigationMapLevel()} / {@link com.aspose.words.HtmlSaveOptions#setNavigationMapLevel(int)}.
     * </p>
     * <p>
     * By default, three levels of headings are populated: paragraphs of styles <b>Heading 1</b>, <b>Heading 2</b> and <b>Heading 3</b>. You can set this property to a value from 1 to 9 in order to request the corresponding maximum level. Setting it to zero will reduce the navigation map to only the document root or roots of document parts.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getNavigationMapLevel() { return mNavigationMapLevel; }
    /**
     * Specifies the maximum level of headings populated to the navigation map when exporting to EPUB, MOBI, or AZW3 formats. Default value is {@code 3}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The navigation map allows user agents to provide an easy way of navigation through the document structure. Usually navigation points correspond to headings in the document. In order to populate headings up to level <b>N</b> assign this value to {@link com.aspose.words.HtmlSaveOptions#getNavigationMapLevel()} / {@link com.aspose.words.HtmlSaveOptions#setNavigationMapLevel(int)}.
     * </p>
     * <p>
     * By default, three levels of headings are populated: paragraphs of styles <b>Heading 1</b>, <b>Heading 2</b> and <b>Heading 3</b>. You can set this property to a value from 1 to 9 in order to request the corresponding maximum level. Setting it to zero will reduce the navigation map to only the document root or roots of document parts.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setNavigationMapLevel(int value)
    {
        ArgumentUtil.checkRangeInclusive(value, 0, 9, "NavigationMapLevel");
        mNavigationMapLevel = value;
    }

    /**
     * Specifies whether to export built-in and custom document properties to HTML, MHTML or EPUB. Default value is {@code false}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportDocumentProperties() { return mExportDocumentProperties; }
    /**
     * Specifies whether to export built-in and custom document properties to HTML, MHTML or EPUB. Default value is {@code false}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportDocumentProperties(boolean value) { mExportDocumentProperties = value; }

    /**
     * Specifies whether font resources should be exported to HTML, MHTML or EPUB. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Exporting font resources allows for consistent document rendering independent of the fonts available in a given user's environment.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getExportFontResources()} / {@link com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)} is set to {@code true}, main HTML document will refer to every font via the CSS 3 <b>@font-face</b> at-rule and fonts will be output as separate files. When exporting to IDPF EPUB or MHTML formats, fonts will be embedded into the corresponding package along with other subsidiary files.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getExportFontsAsBase64()} / {@link com.aspose.words.HtmlSaveOptions#setExportFontsAsBase64(boolean)} is set to {@code true}, fonts will not be saved to separate files. Instead, they will be embedded into <b>@font-face</b> at-rules in Base64 encoding.
     * </p>
     * <p>
     * <b>Important!</b> When exporting font resources, font licensing issues should be considered. Authors who want to use specific fonts via a downloadable font mechanism must always carefully verify that their intended use is within the scope of the font license. Many commercial fonts presently do not allow web downloading of their fonts in any form. License agreements that cover some fonts specifically note that usage via <b>@font-face</b> rules in CSS style sheets is not allowed. Font subsetting can also violate license terms.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getFontResourcesSubsettingSizeThreshold()
     * @see com.aspose.words.HtmlSaveOptions#setFontResourcesSubsettingSizeThreshold(int)
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportFontResources() { return mExportFontResources; }
    /**
     * Specifies whether font resources should be exported to HTML, MHTML or EPUB. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Exporting font resources allows for consistent document rendering independent of the fonts available in a given user's environment.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getExportFontResources()} / {@link com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)} is set to {@code true}, main HTML document will refer to every font via the CSS 3 <b>@font-face</b> at-rule and fonts will be output as separate files. When exporting to IDPF EPUB or MHTML formats, fonts will be embedded into the corresponding package along with other subsidiary files.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getExportFontsAsBase64()} / {@link com.aspose.words.HtmlSaveOptions#setExportFontsAsBase64(boolean)} is set to {@code true}, fonts will not be saved to separate files. Instead, they will be embedded into <b>@font-face</b> at-rules in Base64 encoding.
     * </p>
     * <p>
     * <b>Important!</b> When exporting font resources, font licensing issues should be considered. Authors who want to use specific fonts via a downloadable font mechanism must always carefully verify that their intended use is within the scope of the font license. Many commercial fonts presently do not allow web downloading of their fonts in any form. License agreements that cover some fonts specifically note that usage via <b>@font-face</b> rules in CSS style sheets is not allowed. Font subsetting can also violate license terms.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getFontResourcesSubsettingSizeThreshold()
     * @see com.aspose.words.HtmlSaveOptions#setFontResourcesSubsettingSizeThreshold(int)
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportFontResources(boolean value) { mExportFontResources = value; }

    /**
     * Specifies whether fonts resources should be embedded to HTML in Base64 encoding. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * By default, fonts are written to separate files. If this option is set to {@code true}, fonts will be embedded into the document's CSS in Base64 encoding.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportFontsAsBase64() { return mExportFontsAsBase64; }
    /**
     * Specifies whether fonts resources should be embedded to HTML in Base64 encoding. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * By default, fonts are written to separate files. If this option is set to {@code true}, fonts will be embedded into the document's CSS in Base64 encoding.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportFontsAsBase64(boolean value) { mExportFontsAsBase64 = value; }

    /**
     * Specifies how headers and footers are output to HTML, MHTML or EPUB. Default value is {@link com.aspose.words.ExportHeadersFootersMode#PER_SECTION} for HTML/MHTML and {@link com.aspose.words.ExportHeadersFootersMode#NONE} for EPUB.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * It is hard to meaningfully output headers and footers to HTML because HTML is not paginated.
     * </p>
     * <p>
     * When this property is {@link com.aspose.words.ExportHeadersFootersMode#PER_SECTION}, Aspose.Words exports only primary headers and footers at the beginning and the end of each section.
     * </p>
     * <p>
     * When it is {@link com.aspose.words.ExportHeadersFootersMode#FIRST_SECTION_HEADER_LAST_SECTION_FOOTER} only first primary header and the last primary footer (including linked to previous) are exported.
     * </p>
     * <p>
     * You can disable export of headers and footers altogether by setting this property to {@link com.aspose.words.ExportHeadersFootersMode#NONE}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.ExportHeadersFootersMode} constants.
     */
    public /*ExportHeadersFootersMode*/int getExportHeadersFootersMode() { return mExportHeadersFootersMode; }
    /**
     * Specifies how headers and footers are output to HTML, MHTML or EPUB. Default value is {@link com.aspose.words.ExportHeadersFootersMode#PER_SECTION} for HTML/MHTML and {@link com.aspose.words.ExportHeadersFootersMode#NONE} for EPUB.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * It is hard to meaningfully output headers and footers to HTML because HTML is not paginated.
     * </p>
     * <p>
     * When this property is {@link com.aspose.words.ExportHeadersFootersMode#PER_SECTION}, Aspose.Words exports only primary headers and footers at the beginning and the end of each section.
     * </p>
     * <p>
     * When it is {@link com.aspose.words.ExportHeadersFootersMode#FIRST_SECTION_HEADER_LAST_SECTION_FOOTER} only first primary header and the last primary footer (including linked to previous) are exported.
     * </p>
     * <p>
     * You can disable export of headers and footers altogether by setting this property to {@link com.aspose.words.ExportHeadersFootersMode#NONE}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.ExportHeadersFootersMode} constants.
     */
    public void setExportHeadersFootersMode(/*ExportHeadersFootersMode*/int value) { mExportHeadersFootersMode = value; }

    /**
     * Specifies whether images are saved in Base64 format to the output HTML, MHTML or EPUB. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@code true} images data are exported directly into the <b>img</b> elements and separate files are not created.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportImagesAsBase64() { return mSaveImageOptions.ToBase64; }
    /**
     * Specifies whether images are saved in Base64 format to the output HTML, MHTML or EPUB. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@code true} images data are exported directly into the <b>img</b> elements and separate files are not created.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportImagesAsBase64(boolean value) { mSaveImageOptions.ToBase64 = value; }

    /**
     * Specifies whether language information is exported to HTML, MHTML or EPUB. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@code true} Aspose.Words outputs <b>lang</b> HTML attribute on the document elements that specify language. This can be needed to preserve language related semantics.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportLanguageInformation() { return mExportLanguageInformation; }
    /**
     * Specifies whether language information is exported to HTML, MHTML or EPUB. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@code true} Aspose.Words outputs <b>lang</b> HTML attribute on the document elements that specify language. This can be needed to preserve language related semantics.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportLanguageInformation(boolean value) { mExportLanguageInformation = value; }

    /**
     * Controls how list labels are output to HTML, MHTML or EPUB. Default value is {@link com.aspose.words.ExportListLabels#AUTO}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.ExportListLabels} constants.
     */
    public /*ExportListLabels*/int getExportListLabels() { return mExportListLabels; }
    /**
     * Controls how list labels are output to HTML, MHTML or EPUB. Default value is {@link com.aspose.words.ExportListLabels#AUTO}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.ExportListLabels} constants.
     */
    public void setExportListLabels(/*ExportListLabels*/int value) { mExportListLabels = value; }

    /**
     * Specifies in what format metafiles are saved when exporting to HTML, MHTML, or EPUB. Default value is {@link com.aspose.words.HtmlMetafileFormat#PNG}, meaning that metafiles are rendered to raster PNG images.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Metafiles are not natively displayed by HTML browsers. By default, Aspose.Words converts WMF and EMF images into PNG files when exporting to HTML. Other options are to convert metafiles to SVG images or to export them as is without conversion.
     * </p>
     * <p>
     * Some image transforms, in particular image cropping, will not be applied to metafile images if they are exported to HTML without conversion.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getImageResolution()
     * @see com.aspose.words.HtmlSaveOptions#setImageResolution(int)
     * @see com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()
     * @see com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.HtmlMetafileFormat} constants.
     */
    public /*HtmlMetafileFormat*/int getMetafileFormat() { return mSaveImageOptions.MetafileFormat; }
    /**
     * Specifies in what format metafiles are saved when exporting to HTML, MHTML, or EPUB. Default value is {@link com.aspose.words.HtmlMetafileFormat#PNG}, meaning that metafiles are rendered to raster PNG images.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Metafiles are not natively displayed by HTML browsers. By default, Aspose.Words converts WMF and EMF images into PNG files when exporting to HTML. Other options are to convert metafiles to SVG images or to export them as is without conversion.
     * </p>
     * <p>
     * Some image transforms, in particular image cropping, will not be applied to metafile images if they are exported to HTML without conversion.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getImageResolution()
     * @see com.aspose.words.HtmlSaveOptions#setImageResolution(int)
     * @see com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()
     * @see com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.HtmlMetafileFormat} constants.
     */
    public void setMetafileFormat(/*HtmlMetafileFormat*/int value) { mSaveImageOptions.MetafileFormat = value; }

    /**
     * Specifies whether page setup is exported to HTML, MHTML or EPUB. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Each {@link com.aspose.words.Section} in Aspose.Words document model provides page setup information via {@link com.aspose.words.PageSetup} class. When you export a document to HTML format you might need to keep this information for further usage. In particular, page setup might be important for rendering to paged media (printing) or subsequent conversion to the native Microsoft Word file formats (DOCX, DOC, RTF, WML).
     * </p>
     * <p>
     * In most cases HTML is intended for viewing in browsers where pagination is not performed. So this feature is inactive by default.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportPageSetup() { return mExportPageSetup; }
    /**
     * Specifies whether page setup is exported to HTML, MHTML or EPUB. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Each {@link com.aspose.words.Section} in Aspose.Words document model provides page setup information via {@link com.aspose.words.PageSetup} class. When you export a document to HTML format you might need to keep this information for further usage. In particular, page setup might be important for rendering to paged media (printing) or subsequent conversion to the native Microsoft Word file formats (DOCX, DOC, RTF, WML).
     * </p>
     * <p>
     * In most cases HTML is intended for viewing in browsers where pagination is not performed. So this feature is inactive by default.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportPageSetup(boolean value) { mExportPageSetup = value; }

    /**
     * Specifies whether page margins is exported to HTML, MHTML or EPUB. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Aspose.Words does not show area of page margins by default. If any elements are completely or partially clipped by the document edge the displayed area can be extended with this option.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportPageMargins() { return mExportPageMargins; }
    /**
     * Specifies whether page margins is exported to HTML, MHTML or EPUB. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Aspose.Words does not show area of page margins by default. If any elements are completely or partially clipped by the document edge the displayed area can be extended with this option.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportPageMargins(boolean value) { mExportPageMargins = value; }

    /**
     * Specifies whether font sizes should be output in relative units when saving to HTML, MHTML or EPUB. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * In many existing documents (HTML, IDPF EPUB) font sizes are specified in relative units. This allows applications to adjust text size when viewing/processing documents. For instance, Microsoft Internet Explorer has "View->Text Size" submenu, Adobe Digital Editions has two buttons: Increase/Decrease Text Size. If you expect this functionality to work then set {@link com.aspose.words.HtmlSaveOptions#getExportRelativeFontSize()} / {@link com.aspose.words.HtmlSaveOptions#setExportRelativeFontSize(boolean)} property to {@code true}.
     * </p>
     * <p>
     * Aspose Words document model contains and operates only with absolute font size units. Relative units need additional logic to be recalculated from some initial (standard) size. Font size of <b>Normal</b> document style is taken as standard. For instance, if <b>Normal</b> has 12pt font and some text is 18pt then it will be output as <b>1.5em.</b> to the HTML.
     * </p>
     * <p>
     * When this option is enabled, document elements other than text will still have absolute sizes. Also some text-related attributes might be expressed absolutely. In particular, line spacing specified with "exactly" rule might produce unwanted results when scaling text. So the source documents should be properly designed and tested when exporting with {@link com.aspose.words.HtmlSaveOptions#getExportRelativeFontSize()} / {@link com.aspose.words.HtmlSaveOptions#setExportRelativeFontSize(boolean)} set to {@code true}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportRelativeFontSize() { return mExportRelativeFontSize; }
    /**
     * Specifies whether font sizes should be output in relative units when saving to HTML, MHTML or EPUB. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * In many existing documents (HTML, IDPF EPUB) font sizes are specified in relative units. This allows applications to adjust text size when viewing/processing documents. For instance, Microsoft Internet Explorer has "View->Text Size" submenu, Adobe Digital Editions has two buttons: Increase/Decrease Text Size. If you expect this functionality to work then set {@link com.aspose.words.HtmlSaveOptions#getExportRelativeFontSize()} / {@link com.aspose.words.HtmlSaveOptions#setExportRelativeFontSize(boolean)} property to {@code true}.
     * </p>
     * <p>
     * Aspose Words document model contains and operates only with absolute font size units. Relative units need additional logic to be recalculated from some initial (standard) size. Font size of <b>Normal</b> document style is taken as standard. For instance, if <b>Normal</b> has 12pt font and some text is 18pt then it will be output as <b>1.5em.</b> to the HTML.
     * </p>
     * <p>
     * When this option is enabled, document elements other than text will still have absolute sizes. Also some text-related attributes might be expressed absolutely. In particular, line spacing specified with "exactly" rule might produce unwanted results when scaling text. So the source documents should be properly designed and tested when exporting with {@link com.aspose.words.HtmlSaveOptions#getExportRelativeFontSize()} / {@link com.aspose.words.HtmlSaveOptions#setExportRelativeFontSize(boolean)} set to {@code true}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportRelativeFontSize(boolean value) { mExportRelativeFontSize = value; }

    /**
     * Controls how text input form fields are saved to HTML or MHTML. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When set to {@code true}, exports text input form fields as normal text. When {@code false}, exports Word text input form fields as INPUT elements in HTML.
     * </p>
     * <p>
     * When exporting to EPUB, text input form fields are always saved as text due to requirements of this format.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportTextInputFormFieldAsText() { return mExportTextInputFormFieldAsText; }
    /**
     * Controls how text input form fields are saved to HTML or MHTML. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When set to {@code true}, exports text input form fields as normal text. When {@code false}, exports Word text input form fields as INPUT elements in HTML.
     * </p>
     * <p>
     * When exporting to EPUB, text input form fields are always saved as text due to requirements of this format.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportTextInputFormFieldAsText(boolean value) { mExportTextInputFormFieldAsText = value; }

    /**
     * Controls whether {@link com.aspose.words.Shape} nodes are converted to SVG images when saving to HTML, MHTML, EPUB or AZW3. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If this option is set to {@code true}, {@link com.aspose.words.Shape} nodes are exported as <svg> elements. Otherwise, they are rendered to bitmaps and are exported as <img> elements.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportShapesAsSvg() { return mSaveImageOptions.ShapesAsSvg; }
    /**
     * Controls whether {@link com.aspose.words.Shape} nodes are converted to SVG images when saving to HTML, MHTML, EPUB or AZW3. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If this option is set to {@code true}, {@link com.aspose.words.Shape} nodes are exported as <svg> elements. Otherwise, they are rendered to bitmaps and are exported as <img> elements.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportShapesAsSvg(boolean value) { mSaveImageOptions.ShapesAsSvg = value; }

    /**
     * Controls how drop-down form fields are saved to HTML or MHTML. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When set to {@code true}, exports drop-down form fields as normal text. When {@code false}, exports drop-down form fields as SELECT element in HTML.
     * </p>
     * <p>
     * When exporting to EPUB, text drop-down form fields are always saved as text due to requirements of this format.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportDropDownFormFieldAsText() { return mExportDropDownFormFieldAsText; }
    /**
     * Controls how drop-down form fields are saved to HTML or MHTML. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When set to {@code true}, exports drop-down form fields as normal text. When {@code false}, exports drop-down form fields as SELECT element in HTML.
     * </p>
     * <p>
     * When exporting to EPUB, text drop-down form fields are always saved as text due to requirements of this format.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportDropDownFormFieldAsText(boolean value) { mExportDropDownFormFieldAsText = value; }

    /**
     * Specifies whether to write page numbers to table of contents when saving HTML, MHTML and EPUB. Default value is {@code false}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportTocPageNumbers() { return mExportTocPageNumbers; }
    /**
     * Specifies whether to write page numbers to table of contents when saving HTML, MHTML and EPUB. Default value is {@code false}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportTocPageNumbers(boolean value) { mExportTocPageNumbers = value; }

    /**
     * Specifies whether to write the DOCTYPE declaration when saving to HTML or MHTML. When {@code true}, writes a DOCTYPE declaration in the document prior to the root element. Default value is {@code false}. When saving to EPUB or HTML5 ( {@link com.aspose.words.HtmlVersion#HTML_5}) the DOCTYPE declaration is always written.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words always writes well formed HTML regardless of this setting.
     * </p>
     * <p>
     * When {@code true}, the beginning of the HTML output document will look like this:
     * </p>
     * <pre>
     * {@code
     * <?xml version="1.0" encoding="utf-8" standalone="no" ?>
     * <!DOCTYPE html
     *       PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN"
     * "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
     * <html xmlns="http://www.w3.org/1999/xhtml" xml:lang="en" lang="en">
     * }
     * </pre>
     * <p>
     * Aspose.Words aims to output XHTML according to the XHTML 1.0 Transitional specification, but the output will not always validate against the DTD. Some structures inside a Microsoft Word document are hard or impossible to map to a document that will validate against the XHTML schema. For example, XHTML does not allow nested lists (UL cannot be nested inside another UL element), but in Microsoft Word document multilevel lists occur quite often.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportXhtmlTransitional() { return mExportXhtmlTransitional; }
    /**
     * Specifies whether to write the DOCTYPE declaration when saving to HTML or MHTML. When {@code true}, writes a DOCTYPE declaration in the document prior to the root element. Default value is {@code false}. When saving to EPUB or HTML5 ( {@link com.aspose.words.HtmlVersion#HTML_5}) the DOCTYPE declaration is always written.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words always writes well formed HTML regardless of this setting.
     * </p>
     * <p>
     * When {@code true}, the beginning of the HTML output document will look like this:
     * </p>
     * <pre>
     * {@code
     * <?xml version="1.0" encoding="utf-8" standalone="no" ?>
     * <!DOCTYPE html
     *       PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN"
     * "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
     * <html xmlns="http://www.w3.org/1999/xhtml" xml:lang="en" lang="en">
     * }
     * </pre>
     * <p>
     * Aspose.Words aims to output XHTML according to the XHTML 1.0 Transitional specification, but the output will not always validate against the DTD. Some structures inside a Microsoft Word document are hard or impossible to map to a document that will validate against the XHTML schema. For example, XHTML does not allow nested lists (UL cannot be nested inside another UL element), but in Microsoft Word document multilevel lists occur quite often.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportXhtmlTransitional(boolean value) { mExportXhtmlTransitional = value; }

    /**
     * Specifies version of HTML standard that should be used when saving the document to HTML or MHTML. Default value is {@link com.aspose.words.HtmlVersion#XHTML}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.HtmlVersion} constants.
     */
    public /*HtmlVersion*/int getHtmlVersion() { return mHtmlVersion; }
    /**
     * Specifies version of HTML standard that should be used when saving the document to HTML or MHTML. Default value is {@link com.aspose.words.HtmlVersion#XHTML}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.HtmlVersion} constants.
     */
    public void setHtmlVersion(/*HtmlVersion*/int value) { mHtmlVersion = value; }

    /**
     * Specifies whether to write the roundtrip information when saving to HTML, MHTML or EPUB. Default value is {@code true} for HTML and {@code false} for MHTML and EPUB.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Saving of the roundtrip information allows to restore document properties such as tab stops, comments, headers and footers during the HTML documents loading back into a {@link com.aspose.words.Document} object.
     * </p>
     * <p>
     * When {@code true}, the roundtrip information is exported as -aw-* CSS properties of the corresponding HTML elements.
     * </p>
     * <p>
     * When {@code false}, causes no roundtrip information to be output into produced files.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportRoundtripInformation() { return mExportRoundtripInformation; }
    /**
     * Specifies whether to write the roundtrip information when saving to HTML, MHTML or EPUB. Default value is {@code true} for HTML and {@code false} for MHTML and EPUB.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Saving of the roundtrip information allows to restore document properties such as tab stops, comments, headers and footers during the HTML documents loading back into a {@link com.aspose.words.Document} object.
     * </p>
     * <p>
     * When {@code true}, the roundtrip information is exported as -aw-* CSS properties of the corresponding HTML elements.
     * </p>
     * <p>
     * When {@code false}, causes no roundtrip information to be output into produced files.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportRoundtripInformation(boolean value) { mExportRoundtripInformation = value; }

    /**
     * Specifies a physical folder where all resources like images, fonts, and external CSS are saved when a document is exported to HTML. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} is the simplest way to specify a folder where all resources should be written. Another way is to use individual properties {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)}, {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)}, and {@link com.aspose.words.HtmlSaveOptions#getCssStyleSheetFileName()} / {@link com.aspose.words.HtmlSaveOptions#setCssStyleSheetFileName(java.lang.String)}.
     * </p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} has a lower priority than folders specified via {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)}, {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)}, and {@link com.aspose.words.HtmlSaveOptions#getCssStyleSheetFileName()} / {@link com.aspose.words.HtmlSaveOptions#setCssStyleSheetFileName(java.lang.String)}. For example, if both {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} and {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)} are specified, fonts will be saved to {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)}, while images and CSS will be saved to {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)}.
     * </p>
     * <p>
     * If the folder specified by {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} doesn't exist, it will be created automatically.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getFontsFolder()
     * @see com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImagesFolder()
     * @see com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getCssStyleSheetFileName()
     * @see com.aspose.words.HtmlSaveOptions#setCssStyleSheetFileName(java.lang.String)
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getResourceFolder() { return mResourceFolder; }
    /**
     * Specifies a physical folder where all resources like images, fonts, and external CSS are saved when a document is exported to HTML. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} is the simplest way to specify a folder where all resources should be written. Another way is to use individual properties {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)}, {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)}, and {@link com.aspose.words.HtmlSaveOptions#getCssStyleSheetFileName()} / {@link com.aspose.words.HtmlSaveOptions#setCssStyleSheetFileName(java.lang.String)}.
     * </p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} has a lower priority than folders specified via {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)}, {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)}, and {@link com.aspose.words.HtmlSaveOptions#getCssStyleSheetFileName()} / {@link com.aspose.words.HtmlSaveOptions#setCssStyleSheetFileName(java.lang.String)}. For example, if both {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} and {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)} are specified, fonts will be saved to {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)}, while images and CSS will be saved to {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)}.
     * </p>
     * <p>
     * If the folder specified by {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} doesn't exist, it will be created automatically.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getFontsFolder()
     * @see com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImagesFolder()
     * @see com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getCssStyleSheetFileName()
     * @see com.aspose.words.HtmlSaveOptions#setCssStyleSheetFileName(java.lang.String)
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setResourceFolder(String value)
    {
        ArgumentUtil.checkNotNull(value, "ResourceFolder");
        mResourceFolder = value;
    }

    /**
     * Specifies the name of the folder used to construct URIs of all resources written into an HTML document. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)} is the simplest way to specify how URIs for all resource files should be constructed. Same information can be specified for images and fonts separately via {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} and {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} properties, respectively. However, there is no individual property for CSS.
     * </p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)} has lower priority than {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} and {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)}. For example, if both {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)} and {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} are specified, fonts' URIs will be constructed using {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)}, while URIs of images and CSS will be constructed using {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)}.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)} is empty, the {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} property value will be used to construct resource URIs.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)} is set to '.' (dot), resource URIs will contain file names only, without any path.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolder()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getResourceFolderAlias() { return mResourceFolderAlias; }
    /**
     * Specifies the name of the folder used to construct URIs of all resources written into an HTML document. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)} is the simplest way to specify how URIs for all resource files should be constructed. Same information can be specified for images and fonts separately via {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} and {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} properties, respectively. However, there is no individual property for CSS.
     * </p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)} has lower priority than {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} and {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)}. For example, if both {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)} and {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} are specified, fonts' URIs will be constructed using {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)}, while URIs of images and CSS will be constructed using {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)}.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)} is empty, the {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} property value will be used to construct resource URIs.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)} is set to '.' (dot), resource URIs will contain file names only, without any path.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolder()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setResourceFolderAlias(String value)
    {
        ArgumentUtil.checkNotNull(value, "ResourceFolderAlias");
        mResourceFolderAlias = value;
    }

    /**
     * Specifies the physical folder where fonts are saved when exporting a document to HTML. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you save a {@link com.aspose.words.Document} in HTML format and {@link com.aspose.words.HtmlSaveOptions#getExportFontResources()} / {@link com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)} is set to {@code true}, Aspose.Words needs to save fonts used in the document as standalone files. {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)} allows you to specify where the fonts will be saved and {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} allows to specify how the font URIs will be constructed.
     * </p>
     * <p>
     * If you save a document into a file and provide a file name, Aspose.Words, by default, saves the fonts in the same folder where the document file is saved. Use {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)} to override this behavior.
     * </p>
     * <p>
     * If you save a document into a stream, Aspose.Words does not have a folder where to save the fonts, but still needs to save the fonts somewhere. In this case, you need to specify an accessible folder in the {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)} property.
     * </p>
     * <p>
     * If the folder specified by {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)} doesn't exist, it will be created automatically.
     * </p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} is another way to specify a folder where fonts should be saved.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolder()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getExportFontResources()
     * @see com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)
     * @see com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getFontsFolder() { return mFontsFolder; }
    /**
     * Specifies the physical folder where fonts are saved when exporting a document to HTML. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you save a {@link com.aspose.words.Document} in HTML format and {@link com.aspose.words.HtmlSaveOptions#getExportFontResources()} / {@link com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)} is set to {@code true}, Aspose.Words needs to save fonts used in the document as standalone files. {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)} allows you to specify where the fonts will be saved and {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} allows to specify how the font URIs will be constructed.
     * </p>
     * <p>
     * If you save a document into a file and provide a file name, Aspose.Words, by default, saves the fonts in the same folder where the document file is saved. Use {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)} to override this behavior.
     * </p>
     * <p>
     * If you save a document into a stream, Aspose.Words does not have a folder where to save the fonts, but still needs to save the fonts somewhere. In this case, you need to specify an accessible folder in the {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)} property.
     * </p>
     * <p>
     * If the folder specified by {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)} doesn't exist, it will be created automatically.
     * </p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} is another way to specify a folder where fonts should be saved.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolder()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getExportFontResources()
     * @see com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)
     * @see com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setFontsFolder(String value)
    {
        ArgumentUtil.checkNotNull(value, "FontsFolder");
        mFontsFolder = value;
    }

    /**
     * Specifies the name of the folder used to construct font URIs written into an HTML document. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you save a {@link com.aspose.words.Document} in HTML format and {@link com.aspose.words.HtmlSaveOptions#getExportFontResources()} / {@link com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)} is set to {@code true}, Aspose.Words needs to save fonts used in the document as standalone files. {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)} allows you to specify where the fonts will be saved and {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} allows to specify how the font URIs will be constructed.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} is not an empty string, then the font URI written to HTML will be <i>FontsFolderAlias + <font file name></i>.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} is an empty string, then the font URI written to HTML will be <i>FontsFolder + <font file name></i>.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} is set to '.' (dot), then the font file name will be written to HTML without path regardless of other options.
     * </p>
     * <p>
     * Alternative way to specify the name of the folder to construct font URIs is to use {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getExportFontResources()
     * @see com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)
     * @see com.aspose.words.HtmlSaveOptions#getFontsFolder()
     * @see com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getFontsFolderAlias() { return mFontsFolderAlias; }
    /**
     * Specifies the name of the folder used to construct font URIs written into an HTML document. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you save a {@link com.aspose.words.Document} in HTML format and {@link com.aspose.words.HtmlSaveOptions#getExportFontResources()} / {@link com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)} is set to {@code true}, Aspose.Words needs to save fonts used in the document as standalone files. {@link com.aspose.words.HtmlSaveOptions#getFontsFolder()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)} allows you to specify where the fonts will be saved and {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} allows to specify how the font URIs will be constructed.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} is not an empty string, then the font URI written to HTML will be <i>FontsFolderAlias + <font file name></i>.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} is an empty string, then the font URI written to HTML will be <i>FontsFolder + <font file name></i>.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getFontsFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setFontsFolderAlias(java.lang.String)} is set to '.' (dot), then the font file name will be written to HTML without path regardless of other options.
     * </p>
     * <p>
     * Alternative way to specify the name of the folder to construct font URIs is to use {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getExportFontResources()
     * @see com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)
     * @see com.aspose.words.HtmlSaveOptions#getFontsFolder()
     * @see com.aspose.words.HtmlSaveOptions#setFontsFolder(java.lang.String)
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setFontsFolderAlias(String value)
    {
        ArgumentUtil.checkNotNull(value, "FontsFolderAlias");
        mFontsFolderAlias = value;
    }

    /**
     * Controls which font resources need subsetting when saving to HTML, MHTML or EPUB. Default is {@code 0}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getExportFontResources()} / {@link com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)} allows exporting fonts as subsidiary files or as parts of the output package. If the document uses many fonts, especially with large number of glyphs, then output size can grow significantly. Font subsetting reduces the size of the exported font resource by filtering out glyphs that are not used by the current document.
     * </p>
     * <p>
     * Font subsetting works as follows:
     * </p>
     * <ul>
     * <li>
     * By default, all exported fonts are subsetted.
     * </li>
     * <li>
     * Setting {@link com.aspose.words.HtmlSaveOptions#getFontResourcesSubsettingSizeThreshold()} / {@link com.aspose.words.HtmlSaveOptions#setFontResourcesSubsettingSizeThreshold(int)} to a positive value instructs Aspose.Words to subset fonts which file size is larger than the specified value.
     * </li>
     * <li>
     * Setting the property to <b>Integer.MAX_VALUE</b> suppresses font subsetting.
     * </li>
     * </ul>
     * <p>
     * <b>Important!</b> When exporting font resources, font licensing issues should be considered. Authors who want to use specific fonts via a downloadable font mechanism must always carefully verify that their intended use is within the scope of the font license. Many commercial fonts presently do not allow web downloading of their fonts in any form. License agreements that cover some fonts specifically note that usage via <b>@font-face</b> rules in CSS style sheets is not allowed. Font subsetting can also violate license terms.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getExportFontResources()
     * @see com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)
     * @return The corresponding {@code int} value.
     */
    public int getFontResourcesSubsettingSizeThreshold() { return mFontResourcesSubsettingSizeThreshold; }
    /**
     * Controls which font resources need subsetting when saving to HTML, MHTML or EPUB. Default is {@code 0}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getExportFontResources()} / {@link com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)} allows exporting fonts as subsidiary files or as parts of the output package. If the document uses many fonts, especially with large number of glyphs, then output size can grow significantly. Font subsetting reduces the size of the exported font resource by filtering out glyphs that are not used by the current document.
     * </p>
     * <p>
     * Font subsetting works as follows:
     * </p>
     * <ul>
     * <li>
     * By default, all exported fonts are subsetted.
     * </li>
     * <li>
     * Setting {@link com.aspose.words.HtmlSaveOptions#getFontResourcesSubsettingSizeThreshold()} / {@link com.aspose.words.HtmlSaveOptions#setFontResourcesSubsettingSizeThreshold(int)} to a positive value instructs Aspose.Words to subset fonts which file size is larger than the specified value.
     * </li>
     * <li>
     * Setting the property to <b>Integer.MAX_VALUE</b> suppresses font subsetting.
     * </li>
     * </ul>
     * <p>
     * <b>Important!</b> When exporting font resources, font licensing issues should be considered. Authors who want to use specific fonts via a downloadable font mechanism must always carefully verify that their intended use is within the scope of the font license. Many commercial fonts presently do not allow web downloading of their fonts in any form. License agreements that cover some fonts specifically note that usage via <b>@font-face</b> rules in CSS style sheets is not allowed. Font subsetting can also violate license terms.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getExportFontResources()
     * @see com.aspose.words.HtmlSaveOptions#setExportFontResources(boolean)
     * @param value The corresponding {@code int} value.
     */
    public void setFontResourcesSubsettingSizeThreshold(int value)
    {
        if (value < 0)
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        mFontResourcesSubsettingSizeThreshold = value;
    }

    /**
     * Specifies the physical folder where images are saved when exporting a document to HTML format. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you save a {@link com.aspose.words.Document} in HTML format, Aspose.Words needs to save all images embedded in the document as standalone files. {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} allows you to specify where the images will be saved and {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} allows to specify how the image URIs will be constructed.
     * </p>
     * <p>
     * If you save a document into a file and provide a file name, Aspose.Words, by default, saves the images in the same folder where the document file is saved. Use {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} to override this behavior.
     * </p>
     * <p>
     * If you save a document into a stream, Aspose.Words does not have a folder where to save the images, but still needs to save the images somewhere. In this case, you need to specify an accessible folder in the {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} property or provide custom streams via the {@link com.aspose.words.HtmlSaveOptions#getImageSavingCallback()} / {@link com.aspose.words.HtmlSaveOptions#setImageSavingCallback(com.aspose.words.IImageSavingCallback)} event handler.
     * </p>
     * <p>
     * If the folder specified by {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} doesn't exist, it will be created automatically.
     * </p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} is another way to specify a folder where images should be saved.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolder()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImageSavingCallback()
     * @see com.aspose.words.HtmlSaveOptions#setImageSavingCallback(com.aspose.words.IImageSavingCallback)
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getImagesFolder() { return mImagesFolder; }
    /**
     * Specifies the physical folder where images are saved when exporting a document to HTML format. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you save a {@link com.aspose.words.Document} in HTML format, Aspose.Words needs to save all images embedded in the document as standalone files. {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} allows you to specify where the images will be saved and {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} allows to specify how the image URIs will be constructed.
     * </p>
     * <p>
     * If you save a document into a file and provide a file name, Aspose.Words, by default, saves the images in the same folder where the document file is saved. Use {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} to override this behavior.
     * </p>
     * <p>
     * If you save a document into a stream, Aspose.Words does not have a folder where to save the images, but still needs to save the images somewhere. In this case, you need to specify an accessible folder in the {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} property or provide custom streams via the {@link com.aspose.words.HtmlSaveOptions#getImageSavingCallback()} / {@link com.aspose.words.HtmlSaveOptions#setImageSavingCallback(com.aspose.words.IImageSavingCallback)} event handler.
     * </p>
     * <p>
     * If the folder specified by {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} doesn't exist, it will be created automatically.
     * </p>
     * <p>
     * {@link com.aspose.words.HtmlSaveOptions#getResourceFolder()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)} is another way to specify a folder where images should be saved.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolder()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImageSavingCallback()
     * @see com.aspose.words.HtmlSaveOptions#setImageSavingCallback(com.aspose.words.IImageSavingCallback)
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setImagesFolder(String value)
    {
        ArgumentUtil.checkNotNull(value, "ImagesFolder");
        mImagesFolder = value;
    }

    /**
     * Specifies the name of the folder used to construct image URIs written into an HTML document. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you save a {@link com.aspose.words.Document} in HTML format, Aspose.Words needs to save all images embedded in the document as standalone files. {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} allows you to specify where the images will be saved and {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} allows to specify how the image URIs will be constructed.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} is not an empty string, then the image URI written to HTML will be <i>ImagesFolderAlias + <image file name></i>.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} is an empty string, then the image URI written to HTML will be <i>ImagesFolder + <image file name></i>.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} is set to '.' (dot), then the image file name will be written to HTML without path regardless of other options.
     * </p>
     * <p>
     * Alternative way to specify the name of the folder to construct image URIs is to use {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImagesFolder()
     * @see com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImageSavingCallback()
     * @see com.aspose.words.HtmlSaveOptions#setImageSavingCallback(com.aspose.words.IImageSavingCallback)
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getImagesFolderAlias() { return mImagesFolderAlias; }
    /**
     * Specifies the name of the folder used to construct image URIs written into an HTML document. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you save a {@link com.aspose.words.Document} in HTML format, Aspose.Words needs to save all images embedded in the document as standalone files. {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} allows you to specify where the images will be saved and {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} allows to specify how the image URIs will be constructed.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} is not an empty string, then the image URI written to HTML will be <i>ImagesFolderAlias + <image file name></i>.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} is an empty string, then the image URI written to HTML will be <i>ImagesFolder + <image file name></i>.
     * </p>
     * <p>
     * If {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} is set to '.' (dot), then the image file name will be written to HTML without path regardless of other options.
     * </p>
     * <p>
     * Alternative way to specify the name of the folder to construct image URIs is to use {@link com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getResourceFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setResourceFolderAlias(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImagesFolder()
     * @see com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImageSavingCallback()
     * @see com.aspose.words.HtmlSaveOptions#setImageSavingCallback(com.aspose.words.IImageSavingCallback)
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setImagesFolderAlias(String value)
    {
        ArgumentUtil.checkNotNull(value, "ImagesFolderAlias");
        mImagesFolderAlias = value;
    }

    /**
     * Specifies the output resolution for images when exporting to HTML, MHTML or EPUB. Default is {@code 96 dpi}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property effects raster images when {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} is {@code true} and effects metafiles exported as raster images. Some image properties such as cropping or rotation require saving transformed images and in this case transformed images are created in the given resolution.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()
     * @see com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)
     * @return The corresponding {@code int} value.
     */
    public int getImageResolution() { return mSaveImageOptions.Resolution; }
    /**
     * Specifies the output resolution for images when exporting to HTML, MHTML or EPUB. Default is {@code 96 dpi}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property effects raster images when {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} is {@code true} and effects metafiles exported as raster images. Some image properties such as cropping or rotation require saving transformed images and in this case transformed images are created in the given resolution.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()
     * @see com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)
     * @param value The corresponding {@code int} value.
     */
    public void setImageResolution(int value)
    {
        ArgumentUtil.checkPositive(value, "ImageResolution");
        mSaveImageOptions.Resolution = value;
    }

    /**
     * Allows to control how images are saved when a document is saved to HTML, MHTML or EPUB.
     *
     * @return The corresponding {@link com.aspose.words.IImageSavingCallback} value.
     */
    public IImageSavingCallback getImageSavingCallback() { return mSaveImageOptions.ImageSavingCallback; }
    /**
     * Allows to control how images are saved when a document is saved to HTML, MHTML or EPUB.
     *
     * @param value The corresponding {@link com.aspose.words.IImageSavingCallback} value.
     */
    public void setImageSavingCallback(IImageSavingCallback value) { mSaveImageOptions.ImageSavingCallback = value; }

    /**
     * Specifies whether images are scaled by Aspose.Words to the bounding shape size when exporting to HTML, MHTML or EPUB. Default value is {@code true}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * An image in a Microsoft Word document is a shape. The shape has a size and the image has its own size. The sizes are not directly linked. For example, the image can be 1024x786 pixels, but shape that displays this image can be 400x300 points.
     * </p>
     * <p>
     * In order to display an image in the browser, it must be scaled to the shape size. The {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} property controls where the scaling of the image takes place: in Aspose.Words during export to HTML or in the browser when displaying the document.
     * </p>
     * <p>
     * When {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} is {@code true}, the image is scaled by Aspose.Words using high quality scaling during export to HTML. When {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} is {@code false}, the image is output with its original size and the browser has to scale it.
     * </p>
     * <p>
     * In general, browsers do quick and poor quality scaling. As a result, you will normally get better display quality in the browser and smaller file size when {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} is {@code true}, but better printing quality and faster conversion when {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} is {@code false}.
     * </p>
     * <p>
     * In addition to shapes containing individual raster images, this option also affects group shapes consisting of raster images. If {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} is {@code false} and a group shape contains raster images whose intrinsic resolution is higher than the value specified in {@link com.aspose.words.HtmlSaveOptions#getImageResolution()} / {@link com.aspose.words.HtmlSaveOptions#setImageResolution(int)}, Aspose.Words will increase rendering resolution for that group. This allows to better preserve quality of grouped high resolution images when saving to HTML.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getImageResolution()
     * @see com.aspose.words.HtmlSaveOptions#setImageResolution(int)
     * @return The corresponding {@code boolean} value.
     */
    public boolean getScaleImageToShapeSize() { return mSaveImageOptions.ScaleImageToShapeSize; }
    /**
     * Specifies whether images are scaled by Aspose.Words to the bounding shape size when exporting to HTML, MHTML or EPUB. Default value is {@code true}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * An image in a Microsoft Word document is a shape. The shape has a size and the image has its own size. The sizes are not directly linked. For example, the image can be 1024x786 pixels, but shape that displays this image can be 400x300 points.
     * </p>
     * <p>
     * In order to display an image in the browser, it must be scaled to the shape size. The {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} property controls where the scaling of the image takes place: in Aspose.Words during export to HTML or in the browser when displaying the document.
     * </p>
     * <p>
     * When {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} is {@code true}, the image is scaled by Aspose.Words using high quality scaling during export to HTML. When {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} is {@code false}, the image is output with its original size and the browser has to scale it.
     * </p>
     * <p>
     * In general, browsers do quick and poor quality scaling. As a result, you will normally get better display quality in the browser and smaller file size when {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} is {@code true}, but better printing quality and faster conversion when {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} is {@code false}.
     * </p>
     * <p>
     * In addition to shapes containing individual raster images, this option also affects group shapes consisting of raster images. If {@link com.aspose.words.HtmlSaveOptions#getScaleImageToShapeSize()} / {@link com.aspose.words.HtmlSaveOptions#setScaleImageToShapeSize(boolean)} is {@code false} and a group shape contains raster images whose intrinsic resolution is higher than the value specified in {@link com.aspose.words.HtmlSaveOptions#getImageResolution()} / {@link com.aspose.words.HtmlSaveOptions#setImageResolution(int)}, Aspose.Words will increase rendering resolution for that group. This allows to better preserve quality of grouped high resolution images when saving to HTML.
     * </p>
     * </p>
     *
     * @see com.aspose.words.HtmlSaveOptions#getImageResolution()
     * @see com.aspose.words.HtmlSaveOptions#setImageResolution(int)
     * @param value The corresponding {@code boolean} value.
     */
    public void setScaleImageToShapeSize(boolean value) { mSaveImageOptions.ScaleImageToShapeSize = value; }

    /**
     * Controls how table, row and cell widths are exported to HTML, MHTML or EPUB. Default value is {@link com.aspose.words.HtmlElementSizeOutputMode#ALL}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * In the HTML format, table, row and cell elements ( <b><table></b>, <b><tr></b>, <b><th></b>, <b><td></b>) can have their widths specified either in relative (percentage) or in absolute units. In a document in Aspose.Words, tables, rows and cells can have their widths specified using either relative or absolute units too.
     * </p>
     * <p>
     * When you convert a document to HTML using Aspose.Words, you might want to control how table, row and cell widths are exported to affect how the resulting document is displayed in the visual agent (e.g. a browser or viewer).
     * </p>
     * <p>
     * Use this property as a filter to specify what table widths values are exported into the destination document. For example, if you are converting a document to EPUB and intend to view the document on a mobile reading device, then you probably want to avoid exporting absolute width values. To do this you need to specify the output mode {@link com.aspose.words.HtmlElementSizeOutputMode#RELATIVE_ONLY} or {@link com.aspose.words.HtmlElementSizeOutputMode#NONE} so the viewer on the mobile device can layout the table to fit the width of the screen as best as it can.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.HtmlElementSizeOutputMode} constants.
     */
    public /*HtmlElementSizeOutputMode*/int getTableWidthOutputMode() { return mTableWidthOutputMode; }
    /**
     * Controls how table, row and cell widths are exported to HTML, MHTML or EPUB. Default value is {@link com.aspose.words.HtmlElementSizeOutputMode#ALL}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * In the HTML format, table, row and cell elements ( <b><table></b>, <b><tr></b>, <b><th></b>, <b><td></b>) can have their widths specified either in relative (percentage) or in absolute units. In a document in Aspose.Words, tables, rows and cells can have their widths specified using either relative or absolute units too.
     * </p>
     * <p>
     * When you convert a document to HTML using Aspose.Words, you might want to control how table, row and cell widths are exported to affect how the resulting document is displayed in the visual agent (e.g. a browser or viewer).
     * </p>
     * <p>
     * Use this property as a filter to specify what table widths values are exported into the destination document. For example, if you are converting a document to EPUB and intend to view the document on a mobile reading device, then you probably want to avoid exporting absolute width values. To do this you need to specify the output mode {@link com.aspose.words.HtmlElementSizeOutputMode#RELATIVE_ONLY} or {@link com.aspose.words.HtmlElementSizeOutputMode#NONE} so the viewer on the mobile device can layout the table to fit the width of the screen as best as it can.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.HtmlElementSizeOutputMode} constants.
     */
    public void setTableWidthOutputMode(/*HtmlElementSizeOutputMode*/int value) { mTableWidthOutputMode = value; }

    /**
     * Controls how OfficeMath objects are exported to HTML, MHTML or EPUB. Default value is {@link com.aspose.words.HtmlOfficeMathOutputMode#IMAGE}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.HtmlOfficeMathOutputMode} constants.
     */
    public /*HtmlOfficeMathOutputMode*/int getOfficeMathOutputMode() { return mOfficeMathOutputMode; }
    /**
     * Controls how OfficeMath objects are exported to HTML, MHTML or EPUB. Default value is {@link com.aspose.words.HtmlOfficeMathOutputMode#IMAGE}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.HtmlOfficeMathOutputMode} constants.
     */
    public void setOfficeMathOutputMode(/*HtmlOfficeMathOutputMode*/int value) { mOfficeMathOutputMode = value; }

    /**
     * Specifies whether original URL should be used as the URL of the linked images. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If value is set to {@code true} {@link com.aspose.words.ImageData#getSourceFullName()} / {@link com.aspose.words.ImageData#setSourceFullName(java.lang.String)} value is used as the URL of linked images and linked images are not loaded into document's folder or {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)}.
     * </p>
     * <p>
     * If value is set to {@code false} linked images are loaded into document's folder or {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} and URL of each linked image is constructed depending on document's folder, {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} and {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} properties.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportOriginalUrlForLinkedImages() { return mExportOriginalUrlForLinkedImages; }
    /**
     * Specifies whether original URL should be used as the URL of the linked images. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If value is set to {@code true} {@link com.aspose.words.ImageData#getSourceFullName()} / {@link com.aspose.words.ImageData#setSourceFullName(java.lang.String)} value is used as the URL of linked images and linked images are not loaded into document's folder or {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)}.
     * </p>
     * <p>
     * If value is set to {@code false} linked images are loaded into document's folder or {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} and URL of each linked image is constructed depending on document's folder, {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} and {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} properties.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportOriginalUrlForLinkedImages(boolean value) { mExportOriginalUrlForLinkedImages = value; }

    /**
     * Specifies whether to use CID (Content-ID) URLs to reference resources (images, fonts, CSS) included in MHTML documents. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This option affects only documents being saved to MHTML.
     * </p>
     * <p>
     * By default, resources in MHTML documents are referenced by file name (for example, "image.png"), which are matched against "Content-Location" headers of MIME parts.
     * </p>
     * <p>
     * This option enables an alternative method, where references to resource files are written as CID (Content-ID) URLs (for example, "cid:image.png") and are matched against "Content-ID" headers.
     * </p>
     * <p>
     * In theory, there should be no difference between the two referencing methods and either of them should work fine in any browser or mail agent. In practice, however, some agents fail to fetch resources by file name. If your browser or mail agent refuses to load resources included in an MTHML document (doesn't show images or doesn't load CSS styles), try exporting the document with CID URLs.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportCidUrlsForMhtmlResources() { return mExportCidUrlsForMhtmlResources; }
    /**
     * Specifies whether to use CID (Content-ID) URLs to reference resources (images, fonts, CSS) included in MHTML documents. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This option affects only documents being saved to MHTML.
     * </p>
     * <p>
     * By default, resources in MHTML documents are referenced by file name (for example, "image.png"), which are matched against "Content-Location" headers of MIME parts.
     * </p>
     * <p>
     * This option enables an alternative method, where references to resource files are written as CID (Content-ID) URLs (for example, "cid:image.png") and are matched against "Content-ID" headers.
     * </p>
     * <p>
     * In theory, there should be no difference between the two referencing methods and either of them should work fine in any browser or mail agent. In practice, however, some agents fail to fetch resources by file name. If your browser or mail agent refuses to load resources included in an MTHML document (doesn't show images or doesn't load CSS styles), try exporting the document with CID URLs.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportCidUrlsForMhtmlResources(boolean value) { mExportCidUrlsForMhtmlResources = value; }

    /**
     * Specifies whether font family names used in the document are resolved and substituted according to {@link com.aspose.words.Document#getFontSettings()} / {@link com.aspose.words.Document#setFontSettings(com.aspose.words.FontSettings)} when being written into HTML-based formats.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * By default, this option is set to {@code false} and font family names are written to HTML as specified in source documents. That is, {@link com.aspose.words.Document#getFontSettings()} / {@link com.aspose.words.Document#setFontSettings(com.aspose.words.FontSettings)} are ignored and no resolution or substitution of font family names is performed.
     * </p>
     * <p>
     * If this option is set to {@code true}, Aspose.Words uses {@link com.aspose.words.Document#getFontSettings()} / {@link com.aspose.words.Document#setFontSettings(com.aspose.words.FontSettings)} to resolve each font family name specified in a source document into the name of an available font family, performing font substitution as required.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getResolveFontNames() { return mResolveFontNames; };
    /**
     * Specifies whether font family names used in the document are resolved and substituted according to {@link com.aspose.words.Document#getFontSettings()} / {@link com.aspose.words.Document#setFontSettings(com.aspose.words.FontSettings)} when being written into HTML-based formats.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * By default, this option is set to {@code false} and font family names are written to HTML as specified in source documents. That is, {@link com.aspose.words.Document#getFontSettings()} / {@link com.aspose.words.Document#setFontSettings(com.aspose.words.FontSettings)} are ignored and no resolution or substitution of font family names is performed.
     * </p>
     * <p>
     * If this option is set to {@code true}, Aspose.Words uses {@link com.aspose.words.Document#getFontSettings()} / {@link com.aspose.words.Document#setFontSettings(com.aspose.words.FontSettings)} to resolve each font family name specified in a source document into the name of an available font family, performing font substitution as required.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setResolveFontNames(boolean value) { mResolveFontNames = value; };

    private boolean mResolveFontNames;

    /**
     * Specifies whether backslash characters should be replaced with yen signs. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * By default, Aspose.Words mimics MS Word's behavior and doesn't replace backslash characters with yen signs in generated HTML documents. However, previous versions of Aspose.Words performed such replacements in certain scenarios. This flag enables backward compatibility with previous versions of Aspose.Words.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getReplaceBackslashWithYenSign() { return mReplaceBackslashWithYenSign; };
    /**
     * Specifies whether backslash characters should be replaced with yen signs. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * By default, Aspose.Words mimics MS Word's behavior and doesn't replace backslash characters with yen signs in generated HTML documents. However, previous versions of Aspose.Words performed such replacements in certain scenarios. This flag enables backward compatibility with previous versions of Aspose.Words.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setReplaceBackslashWithYenSign(boolean value) { mReplaceBackslashWithYenSign = value; };

    private boolean mReplaceBackslashWithYenSign;

    /**
     * Specifies whether JavaScript will be removed from links. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If this option is enabled, all links containing JavaScript (e.g., links with "javascript:" in the href attribute) will be replaced with "javascript:void(0)". This can help prevent potential security risks, such as XSS attacks.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getRemoveJavaScriptFromLinks() { return mRemoveJavaScriptFromLinks; };
    /**
     * Specifies whether JavaScript will be removed from links. Default is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If this option is enabled, all links containing JavaScript (e.g., links with "javascript:" in the href attribute) will be replaced with "javascript:void(0)". This can help prevent potential security risks, such as XSS attacks.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setRemoveJavaScriptFromLinks(boolean value) { mRemoveJavaScriptFromLinks = value; };

    private boolean mRemoveJavaScriptFromLinks;

    /// <summary>
    /// Property for internal purposes.
    /// Set to export HTML in compliance with EPUB standard. May affect many changes that I hope to minimize in the future.
    /// <see cref="ExportBookmarkIdInsteadOfName"/> should be separate because it corresponds to an isolated feature.
    /// Default is <c>false</c>.
    /// </summary>
    boolean getEnforceEpubCompliance() { return mEnforceEpubCompliance; }
    void setEnforceEpubCompliance(boolean value) { mEnforceEpubCompliance = value; }

    /// <summary>
    /// Property for internal purposes.
    /// Specifies whether we output <b>id</b> with same value as <b>name</b> in bookmarks.
    /// </summary>
    /// <remarks>
    /// On import we accept <b>id</b> if <b>name</b> is absent (<b>name</b> commonly represents MS Word bookmarks
    /// and it is imported.)
    /// </remarks>
    boolean getExportBookmarkIdInsteadOfName()
    {
        // WORDSNET-26108 Both MOBI and AZW3 writers post-process bookmarks (anchors) in generated HTML and they expect
        // all bookmarks to have "name" attributes (don't support "id" attributes).
        if ((getSaveFormat() == SaveFormat.MOBI) || (getSaveFormat() == SaveFormat.AZW_3))
        {
            return false;
        }

        // We save EPUB with "id" attributes for compatibily with EPUB readers.
        // For example, navigation in Adobe Digital Editions works with "id" attributes only.
        if (getSaveFormat() == SaveFormat.EPUB)
        {
            return true;
        }

        // In HTML 5, the "name" attribute is deprecated and "id" must be used instead.
        return isHtml5();
    }

    /// <summary>
    /// Property for internal purposes.
    /// Specifies whether we output generic font families in font-family CSS attribute.
    /// Needed for EPUB export. Otherwise ADE doesn't distinguish fonts while rendering. WORDSNET-9515.
    /// Default is <c>false</c>.
    /// </summary>
    boolean getExportGenericFontFamilies() { return mExportGenericFontFamilies; }
    void setExportGenericFontFamilies(boolean value) { mExportGenericFontFamilies = value; }

    /// <summary>
    /// When <c>false</c>, causes no timestamps to be output into produced MHTML or EPUB files.
    /// Used when testing against gold files so don't have different output.
    /// Default is <c>true</c>.
    /// </summary>
    boolean getExportTimeStamps() { return mExportTimeStamps; }
    void setExportTimeStamps(boolean value) { mExportTimeStamps = value; }

    /// <summary>
    /// Property for internal purposes. Used for MHTML only.
    /// Needed to output in form acceptable for Aspose.Network.
    /// I added this to avoid removing code that will be needed later.
    /// Default is <c>true</c>.
    /// </summary>
    boolean getMhtmlEmailCompatible() { return mMhtmlEmailCompatible; }
    void setMhtmlEmailCompatible(boolean value) { mMhtmlEmailCompatible = value; }

    /// <summary>
    /// Property for internal purposes.
    /// Specifies the media type to output for EPUB export.
    /// (Is there any reason to make it public?)
    /// Default is <c>text/html</c>.
    /// </summary>
    String getMediaType() { return mMediaType; }
    void setMediaType(String value) { mMediaType = value; }

    /// <summary>
    /// Indicates whether the output HTML should conform to HTML5 standard.
    /// See also <see cref="HtmlVersion"/>.
    /// </summary>
    boolean isHtml5() { return getWebStandard() == WebStandard.HTML_5; }

    private void setSaveFormatCore(/*SaveFormat*/int saveFormat)
    {
        switch (saveFormat)
        {
            case SaveFormat.HTML:
            case SaveFormat.MHTML:
            case SaveFormat.EPUB:
            case SaveFormat.AZW_3:
            case SaveFormat.MOBI:
                mSaveFormat = saveFormat;
                break;
            default:
                throw new IllegalArgumentException("An invalid SaveFormat for this options type was chosen.");
        }
    }

    SaveImageOptions getSaveImageOptions()
    {
        mSaveImageOptions.UseAntiAliasing = getUseAntiAliasing();
        return mSaveImageOptions;
    }

    /// <summary>
    /// Specifies whether OfficeMath objects should be converted to Shape objects during validation.
    /// </summary>
    boolean isConvertOfficeMathToShape() { return mOfficeMathOutputMode == HtmlOfficeMathOutputMode.IMAGE; }

    /// <summary>
    /// Gets the Web standard in which the document should be saved.
    /// Extends <see cref="SaveFormat"/> property for markup languages formats (HTML, EPUB and MHTML).
    /// </summary>
    /*WebStandard*/int getWebStandard()
    {
        /*WebStandard*/int webStandard = WebStandard.XHTML_TRANSITIONAL_QUIRKS;
        switch (getSaveFormat())
        {
            case SaveFormat.HTML:
            case SaveFormat.MHTML:
            case SaveFormat.AZW_3:
            case SaveFormat.MOBI:
            {
                switch (mHtmlVersion)
                {
                    case HtmlVersion.XHTML:
                    {
                        webStandard = mExportXhtmlTransitional
                            ? WebStandard.XHTML_TRANSITIONAL
                            : WebStandard.XHTML_TRANSITIONAL_QUIRKS;
                        break;
                    }
                    case HtmlVersion.HTML_5:
                    {
                        webStandard = WebStandard.HTML_5;
                        break;
                    }
                    default:
                    {
                        Debug.assertTrue(false);
                        break;
                    }
                }
                break;
            }
            case SaveFormat.EPUB:
            {
                webStandard = WebStandard.EPUB;
                break;
            }
            default:
            {
                Debug.assertTrue(false);
                break;
            }
        }

        return webStandard;
    }

    private /*final*/ SaveImageOptions mSaveImageOptions = new SaveImageOptions();

    private /*SaveFormat*/int mSaveFormat;
    private boolean mExportTimeStamps = true;

    // HTML export options
    private boolean mExportLanguageInformation = false;
    private String mResourceFolder = "";
    private String mResourceFolderAlias = "";
    private String mImagesFolder = "";
    private String mImagesFolderAlias = "";
    private String mCssStyleSheetFileName = "";
    private ICssSavingCallback mCssSavingCallback;
    private boolean mExportTextInputFormFieldAsText = false;
    private boolean mExportDropDownFormFieldAsText = false;
    private /*ExportHeadersFootersMode*/int mExportHeadersFootersMode = ExportHeadersFootersMode.PER_SECTION;
    private boolean mAllowNegativeIndent = false;
    private boolean mExportDocumentProperties = false;
    private boolean mExportRoundtripInformation;
    private boolean mExportOriginalUrlForLinkedImages = false;
    private boolean mExportCidUrlsForMhtmlResources = false;

    private /*CssStyleSheetType*/int mCssStyleSheetType = CssStyleSheetType.INLINE;
    private /*HtmlElementSizeOutputMode*/int mTableWidthOutputMode = HtmlElementSizeOutputMode.ALL;
    private /*HtmlOfficeMathOutputMode*/int mOfficeMathOutputMode = HtmlOfficeMathOutputMode.IMAGE;
    private boolean mExportPageSetup = false;

    /// <summary>
    /// Default value is UTF-8 without BOM.
    /// </summary>
    private Encoding mEncoding = new UTF8Encoding(false);

    private boolean mExportXhtmlTransitional;
    private /*HtmlVersion*/int mHtmlVersion = HtmlVersion.XHTML;
    private boolean mExportRelativeFontSize = false;
    private boolean mExportFontResources = false;
    private int mFontResourcesSubsettingSizeThreshold = 0;
    private String mFontsFolder = "";
    private String mFontsFolderAlias = "";
    private /*DocumentSplitCriteria*/int mDocumentSplitCriteria = DocumentSplitCriteria.NONE;
    private int mDocumentSplitHeadingLevel = 2;
    private /*ExportListLabels*/int mExportListLabels = ExportListLabels.AUTO;

    private IDocumentPartSavingCallback mDocumentPartSavingCallback;
    private boolean mExportTocPageNumbers;

    // Other possible options to add:
    // Quality of JPEG files exported.
    // Whether to export BMP, JPEG and PNG images in their original formats or convert them all to one format.

    // MHTML export options
    private boolean mMhtmlEmailCompatible = true;

    // EPUB export options
    private int mNavigationMapLevel = 3;

    private String mMediaType = "text/html";
    private boolean mExportGenericFontFamilies = false;
    private boolean mEnforceEpubCompliance = false;
    private boolean mExportPageMargins = false;
    private boolean mExportFontsAsBase64 = false;
    private String mCssClassNamesPrefix = "";

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

