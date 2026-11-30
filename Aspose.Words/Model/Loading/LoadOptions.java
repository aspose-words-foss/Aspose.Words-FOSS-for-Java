// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 05/07/2010 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.msObject;
import com.aspose.ms.System.msString;
import com.aspose.ms.System.Text.Encoding;


/**
 * Allows to specify additional options (such as password or base URI) when loading a document into a {@link com.aspose.words.Document} object.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/specify-load-options/">
 * Specify Load Options
 * </a>
 *  documentation article.
 * </p>
 */
public class LoadOptions
{
    /**
     * Initializes a new instance of this class with default values.
     */
    public LoadOptions()
    {
    }

    /**
     * A shortcut to initialize a new instance of this class with the specified password to load an encrypted document.
     *
     * @param password The password to open an encrypted document. Can be {@code null} or empty string.
     */
    public LoadOptions(String password)
    {
        mPassword = password;
    }

    /**
     * A shortcut to initialize a new instance of this class with properties set to the specified values.
     *
     * @param loadFormat The format of the document to be loaded. The value must be one of {@link com.aspose.words.LoadFormat} constants.
     * @param password The password to open an encrypted document. Can be {@code null} or empty string.
     * @param baseUri The string that will be used to resolve relative URIs to absolute. Can be {@code null} or empty string.
     */
    public LoadOptions(/*LoadFormat*/int loadFormat, String password, String baseUri)
    {
        mLoadFormat = loadFormat;
        mPassword = password;
        mBaseUri = baseUri;
    }

    /**
     * Determines whether the specified object is equal in value to the current object.
     */
    public /*override*/ boolean equals(Object obj)
    {
        if (msObject.referenceEquals(null, obj))
            return false;
        if (msObject.referenceEquals(this, obj))
            return true;
        if (obj.getClass() == LoadOptions.class)
        {
            LoadOptions other = (LoadOptions)obj;
            return (mLoadFormat == other.mLoadFormat) &&
                (msString.equals(mPassword, other.mPassword)) &&
                (msString.equals(mBaseUri, other.mBaseUri)) &&
                (mEncoding == other.mEncoding) &&
                (mResourceLoadingCallback == other.mResourceLoadingCallback) &&
                (mWarningCallback == other.mWarningCallback) &&
                (mPreserveIncludePictureField == other.mPreserveIncludePictureField) &&
                (mAllowTrailingWhitespaceForListItems == other.mAllowTrailingWhitespaceForListItems) &&
                mFontSettings.equals(other.mFontSettings) &&
                (mLoadMode == other.mLoadMode) &&
                // FOSS
                (mUpdateDirtyFields == other.mUpdateDirtyFields) &&
                (mConvertShapeToOfficeMath == other.mConvertShapeToOfficeMath) &&
                (mMsWordVersion == other.mMsWordVersion) &&
                (mConvertMetafilesToPng == other.mConvertMetafilesToPng) &&
                (getProgressCallback() == other.getProgressCallback()) &&
                (isLoadingBlankDocument() == other.isLoadingBlankDocument());
        }
        if (obj.getClass() == Document.class)
        {
            Document doc = (Document)obj;
            // FOSS
            return (mResourceLoadingCallback == doc.getResourceLoadingCallback()) &&
                (mWarningCallback == doc.getWarningCallback());
        }

        return false;
    }

    /// <summary>
    /// Copy constructor.
    /// </summary>
    LoadOptions(LoadOptions loadOptions)
    {
        if (loadOptions != null)
        {
            mLoadFormat = loadOptions.mLoadFormat;
            mPassword = loadOptions.mPassword;
            mBaseUri = loadOptions.mBaseUri;
            mEncoding = loadOptions.mEncoding;
            mResourceLoadingCallback = loadOptions.mResourceLoadingCallback;
            mWarningCallback = loadOptions.mWarningCallback;
            mPreserveIncludePictureField = loadOptions.mPreserveIncludePictureField;
            mAllowTrailingWhitespaceForListItems = loadOptions.mAllowTrailingWhitespaceForListItems;
            mFontSettings = loadOptions.mFontSettings;
            mLoadMode = loadOptions.mLoadMode;
            // FOSS
            mUpdateDirtyFields = loadOptions.mUpdateDirtyFields;
            mConvertShapeToOfficeMath = loadOptions.mConvertShapeToOfficeMath;
            mMsWordVersion = loadOptions.mMsWordVersion;
            mConvertMetafilesToPng = loadOptions.mConvertMetafilesToPng;
            setProgressCallback(loadOptions.getProgressCallback());
            isLoadingBlankDocument(loadOptions.isLoadingBlankDocument());
            mLanguagePreferences = loadOptions.getLanguagePreferences();
        }
    }

    /*virtual*/ LoadOptions deepClone()
    {
        return new LoadOptions(this);
    }

    /**
     * Specifies the format of the document to be loaded. Default is {@link com.aspose.words.LoadFormat#AUTO}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * It is recommended that you specify the {@link com.aspose.words.LoadFormat#AUTO} value and let Aspose.Words detect the file format automatically. If you know the format of the document you are about to load, you can specify the format explicitly and this will slightly reduce the loading time by the overhead associated with auto detecting the format. If you specify an explicit load format and it will turn out to be wrong, the auto detection will be invoked and a second attempt to load the file will be made.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.LoadFormat} constants.
     */
    public /*LoadFormat*/int getLoadFormat() { return mLoadFormat; }
    /**
     * Specifies the format of the document to be loaded. Default is {@link com.aspose.words.LoadFormat#AUTO}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * It is recommended that you specify the {@link com.aspose.words.LoadFormat#AUTO} value and let Aspose.Words detect the file format automatically. If you know the format of the document you are about to load, you can specify the format explicitly and this will slightly reduce the loading time by the overhead associated with auto detecting the format. If you specify an explicit load format and it will turn out to be wrong, the auto detection will be invoked and a second attempt to load the file will be made.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.LoadFormat} constants.
     */
    public void setLoadFormat(/*LoadFormat*/int value) { mLoadFormat = value; }

    /**
     * Gets the password for opening an encrypted document. Can be {@code null} or empty string. Default is {@code null}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * You need to know the password to open an encrypted document. If the document is not encrypted, set this to {@code null} or empty string.
     * </p>
     * </p>
     *
     * @return The password for opening an encrypted document.
     */
    public String getPassword() { return mPassword; }
    /**
     * Sets the password for opening an encrypted document. Can be {@code null} or empty string. Default is {@code null}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * You need to know the password to open an encrypted document. If the document is not encrypted, set this to {@code null} or empty string.
     * </p>
     * </p>
     *
     * @param value The password for opening an encrypted document.
     */
    public void setPassword(String value) { mPassword = value; }

    /**
     * Gets the string that will be used to resolve relative URIs found in the document into absolute URIs when required. Can be {@code null} or empty string. Default is {@code null}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property is used to resolve relative URIs into absolute in the following cases:
     * </p>
     * <ol>
     * <li>
     * When loading an HTML document from a stream and the document contains images with relative URIs and does not have a base URI specified in the BASE HTML element.
     * </li>
     * <li>
     * When saving a document to PDF and other formats, to retrieve images linked using relative URIs so the images can be saved into the output document.
     * </li>
     * </ol>
     * </p>
     *
     * @return The string that will be used to resolve relative URIs found in the document into absolute URIs when required.
     */
    public String getBaseUri() { return mBaseUri; }
    /**
     * Sets the string that will be used to resolve relative URIs found in the document into absolute URIs when required. Can be {@code null} or empty string. Default is {@code null}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property is used to resolve relative URIs into absolute in the following cases:
     * </p>
     * <ol>
     * <li>
     * When loading an HTML document from a stream and the document contains images with relative URIs and does not have a base URI specified in the BASE HTML element.
     * </li>
     * <li>
     * When saving a document to PDF and other formats, to retrieve images linked using relative URIs so the images can be saved into the output document.
     * </li>
     * </ol>
     * </p>
     *
     * @param value The string that will be used to resolve relative URIs found in the document into absolute URIs when required.
     */
    public void setBaseUri(String value) { mBaseUri = value; }

    /// <summary>
    /// Gets or sets the encoding that will be used to load an HTML, TXT, or CHM document if the encoding is not specified
    /// inside the document.
    /// Can be <c>null</c>. Default is <c>null</c>.
    /// </summary>
    /// <remarks>
    /// <para>This property is used only when loading HTML, TXT, or CHM documents.</para>
    /// <para>If encoding is not specified inside the document and this property is <c>null</c>, then the system will try to
    /// automatically detect the encoding.</para>
    /// </remarks>
    //JAVA: property accessor is internalized
	Encoding getEncodingInternal() { return mEncoding; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Gets the encoding that will be used to load an HTML, TXT, or CHM document if the encoding is not specified inside the document. Can be {@code null}. Default is {@code null}.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * This property is used only when loading HTML, TXT, or CHM documents.
	 * </p>
	 * <p>
	 * If encoding is not specified inside the document and this property is {@code null}, then the system will try to automatically detect the encoding.
	 * </p>
	 * </p>
	 *
	 * @return The encoding that will be used to load an HTML, TXT, or CHM document if the encoding is not specified inside the document.
	 */
	public java.nio.charset.Charset getEncoding() { return Encoding.toJava(getEncodingInternal()); }
    //JAVA: property accessor is internalized
	void setEncodingInternal(Encoding value) { mEncoding = value; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Sets the encoding that will be used to load an HTML, TXT, or CHM document if the encoding is not specified inside the document. Can be {@code null}. Default is {@code null}.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * This property is used only when loading HTML, TXT, or CHM documents.
	 * </p>
	 * <p>
	 * If encoding is not specified inside the document and this property is {@code null}, then the system will try to automatically detect the encoding.
	 * </p>
	 * </p>
	 *
	 * @param value The encoding that will be used to load an HTML, TXT, or CHM document if the encoding is not specified inside the document.
	 */
	public void setEncoding(java.nio.charset.Charset value) { setEncodingInternal(Encoding.fromJava(value)); }

    /**
     * Allows to control how external resources (images, style sheets) are loaded when a document is imported from HTML, MHTML.
     *
     * @return The corresponding {@link com.aspose.words.IResourceLoadingCallback} value.
     */
    public IResourceLoadingCallback getResourceLoadingCallback() { return mResourceLoadingCallback; }
    /**
     * Allows to control how external resources (images, style sheets) are loaded when a document is imported from HTML, MHTML.
     *
     * @param value The corresponding {@link com.aspose.words.IResourceLoadingCallback} value.
     */
    public void setResourceLoadingCallback(IResourceLoadingCallback value) { mResourceLoadingCallback = value; }

    /**
     * Called during a load operation, when an issue is detected that might result in data or formatting fidelity loss.
     *
     * @return The corresponding {@link com.aspose.words.IWarningCallback} value.
     */
    public IWarningCallback getWarningCallback() { return mWarningCallback; }
    /**
     * Called during a load operation, when an issue is detected that might result in data or formatting fidelity loss.
     *
     * @param value The corresponding {@link com.aspose.words.IWarningCallback} value.
     */
    public void setWarningCallback(IWarningCallback value) { mWarningCallback = value; }

    /**
     * Called during loading a document and accepts data about loading progress.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * {@link com.aspose.words.LoadFormat#DOCX}, {@link com.aspose.words.LoadFormat#FLAT_OPC}, {@link com.aspose.words.LoadFormat#DOCM}, {@link com.aspose.words.LoadFormat#DOTM}, {@link com.aspose.words.LoadFormat#DOTX}, {@link com.aspose.words.LoadFormat#MARKDOWN}, {@link com.aspose.words.LoadFormat#RTF}, {@link com.aspose.words.LoadFormat#WORD_ML}, {@link com.aspose.words.LoadFormat#DOC}, {@link com.aspose.words.LoadFormat#DOT}, {@link com.aspose.words.LoadFormat#ODT}, {@link com.aspose.words.LoadFormat#OTT} formats supported.
     * </p>
     * </p>
     *
     * @return The corresponding {@link com.aspose.words.IDocumentLoadingCallback} value.
     */
    public IDocumentLoadingCallback getProgressCallback() { return mProgressCallback; }
    /**
     * Called during loading a document and accepts data about loading progress.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * {@link com.aspose.words.LoadFormat#DOCX}, {@link com.aspose.words.LoadFormat#FLAT_OPC}, {@link com.aspose.words.LoadFormat#DOCM}, {@link com.aspose.words.LoadFormat#DOTM}, {@link com.aspose.words.LoadFormat#DOTX}, {@link com.aspose.words.LoadFormat#MARKDOWN}, {@link com.aspose.words.LoadFormat#RTF}, {@link com.aspose.words.LoadFormat#WORD_ML}, {@link com.aspose.words.LoadFormat#DOC}, {@link com.aspose.words.LoadFormat#DOT}, {@link com.aspose.words.LoadFormat#ODT}, {@link com.aspose.words.LoadFormat#OTT} formats supported.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link com.aspose.words.IDocumentLoadingCallback} value.
     */
    public void setProgressCallback(IDocumentLoadingCallback value) { mProgressCallback = value; }

    /**
     * Gets whether to preserve the INCLUDEPICTURE field when reading Microsoft Word formats. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * By default, the INCLUDEPICTURE field is converted into a shape object. You can override that if you need the field to be preserved, for example, if you wish to update it programmatically. Note however that this approach is not common for Aspose.Words. Use it on your own risk.
     * </p>
     * <p>
     * One of the possible use cases may be using a MERGEFIELD as a child field to dynamically change the source path of the picture. In this case you need the INCLUDEPICTURE to be preserved in the model.
     * </p>
     * </p>
     *
     * @return Whether to preserve the INCLUDEPICTURE field when reading Microsoft Word formats.
     */
    public boolean getPreserveIncludePictureField() { return mPreserveIncludePictureField; }
    /**
     * Sets whether to preserve the INCLUDEPICTURE field when reading Microsoft Word formats. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * By default, the INCLUDEPICTURE field is converted into a shape object. You can override that if you need the field to be preserved, for example, if you wish to update it programmatically. Note however that this approach is not common for Aspose.Words. Use it on your own risk.
     * </p>
     * <p>
     * One of the possible use cases may be using a MERGEFIELD as a child field to dynamically change the source path of the picture. In this case you need the INCLUDEPICTURE to be preserved in the model.
     * </p>
     * </p>
     *
     * @param value Whether to preserve the INCLUDEPICTURE field when reading Microsoft Word formats.
     */
    public void setPreserveIncludePictureField(boolean value) { mPreserveIncludePictureField = value; }

    /**
     * Gets whether to convert shapes with EquationXML to Office Math objects.
     *
     * @return Whether to convert shapes with EquationXML to Office Math objects.
     */
    public boolean getConvertShapeToOfficeMath() { return mConvertShapeToOfficeMath; }
    /**
     * Sets whether to convert shapes with EquationXML to Office Math objects.
     *
     * @param value Whether to convert shapes with EquationXML to Office Math objects.
     */
    public void setConvertShapeToOfficeMath(boolean value) { mConvertShapeToOfficeMath = value; }

    /**
     * Allows to specify document font settings.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When loading some formats, Aspose.Words may require to resolve the fonts. For example, when loading HTML documents Aspose.Words may resolve the fonts to perform font fallback.
     * </p>
     * <p>
     * If set to {@code null}, default static font settings {@link com.aspose.words.FontSettings#getDefaultInstance()} will be used.
     * </p>
     * <p>
     * The default value is {@code null}.
     * </p>
     * </p>
     *
     * @return The corresponding {@link com.aspose.words.FontSettings} value.
     */
    public FontSettings getFontSettings() { return mFontSettings; }
    /**
     * Allows to specify document font settings.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When loading some formats, Aspose.Words may require to resolve the fonts. For example, when loading HTML documents Aspose.Words may resolve the fonts to perform font fallback.
     * </p>
     * <p>
     * If set to {@code null}, default static font settings {@link com.aspose.words.FontSettings#getDefaultInstance()} will be used.
     * </p>
     * <p>
     * The default value is {@code null}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link com.aspose.words.FontSettings} value.
     */
    public void setFontSettings(FontSettings value) { mFontSettings = value; }

    /**
     * Allows to use temporary files when reading document. By default this property is {@code null} and no temporary files are used.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The folder must exist and be writable, otherwise an exception will be thrown.
     * </p>
     * <p>
     * Aspose.Words automatically deletes all temporary files when reading is complete.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getTempFolder() { return mTempFolder; }
    /**
     * Allows to use temporary files when reading document. By default this property is {@code null} and no temporary files are used.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The folder must exist and be writable, otherwise an exception will be thrown.
     * </p>
     * <p>
     * Aspose.Words automatically deletes all temporary files when reading is complete.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setTempFolder(String value) { mTempFolder = value; }

    /**
     * Gets whether to convert metafile( {@link FileFormat#WMF} or {@link FileFormat#EMF}) images to {@link FileFormat#PNG} image format.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Metafiles ( {@link FileFormat#WMF} or {@link FileFormat#EMF}) is an uncompressed image format and sometimes requires to much RAM to hold and process document. This option allows to convert all metafile images to {@link FileFormat#PNG} on document loading. Please note - conversion vector graphics to raster decreases quality of the images.
     * </p>
     *
     * @return Whether to convert metafile( {@link FileFormat#WMF} or {@link FileFormat#EMF}) images to {@link FileFormat#PNG} image format.
     */
    public boolean getConvertMetafilesToPng() { return mConvertMetafilesToPng; }
    /**
     * Sets whether to convert metafile( {@link FileFormat#WMF} or {@link FileFormat#EMF}) images to {@link FileFormat#PNG} image format.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Metafiles ( {@link FileFormat#WMF} or {@link FileFormat#EMF}) is an uncompressed image format and sometimes requires to much RAM to hold and process document. This option allows to convert all metafile images to {@link FileFormat#PNG} on document loading. Please note - conversion vector graphics to raster decreases quality of the images.
     * </p>
     *
     * @param value Whether to convert metafile( {@link FileFormat#WMF} or {@link FileFormat#EMF}) images to {@link FileFormat#PNG} image format.
     */
    public void setConvertMetafilesToPng(boolean value) { mConvertMetafilesToPng = value; }

    /// <summary>
    /// Enables fast text extraction mode in all flow format readers, which allows to skip formatting and non textual content to improve speed.
    /// Default value is LoadMode.Normal.
    /// </summary>
    /*LoadMode*/int getLoadMode() { return mLoadMode; }
    void setLoadMode(/*LoadMode*/int value) { mLoadMode = value; }

    boolean getSkipFormatting() { return mLoadMode >= LoadMode.SKIP_FORMATTING; }

    /// <summary>
    /// Allows to read theme data from DOC format.
    /// Used to avoid gold tests massive accept.
    /// </summary>
    boolean getReadDocTheme() { return mReadDocTheme; }
    void setReadDocTheme(boolean value) { mReadDocTheme = value; }
    /**
     * Allows to specify that the document loading process should match a specific MS Word version. Default value is {@link com.aspose.words.MsWordVersion#WORD_2019}
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Different Word versions may handle certain aspects of document content and formatting slightly differently during the loading process, which may result in minor differences in Document Object Model.
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.MsWordVersion} constants.
     */
    public /*MsWordVersion*/int getMswVersion() { return mMsWordVersion; }
    /**
     * Allows to specify that the document loading process should match a specific MS Word version. Default value is {@link com.aspose.words.MsWordVersion#WORD_2019}
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Different Word versions may handle certain aspects of document content and formatting slightly differently during the loading process, which may result in minor differences in Document Object Model.
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.MsWordVersion} constants.
     */
    public void setMswVersion(/*MsWordVersion*/int value) { mMsWordVersion = value; }

    /**
     * Specifies whether to update the fields with the {@code dirty} attribute.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getUpdateDirtyFields() { return mUpdateDirtyFields; }
    /**
     * Specifies whether to update the fields with the {@code dirty} attribute.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setUpdateDirtyFields(boolean value) { mUpdateDirtyFields = value; }

    /**
     * Specifies whether to ignore the OLE data.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Ignoring OLE data may reduce memory consumption and increase performance without data lost in a case when destination format does not support OLE objects.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getIgnoreOleData() { return mIgnoreOleData; };
    /**
     * Specifies whether to ignore the OLE data.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Ignoring OLE data may reduce memory consumption and increase performance without data lost in a case when destination format does not support OLE objects.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setIgnoreOleData(boolean value) { mIgnoreOleData = value; };

    private boolean mIgnoreOleData;


    /**
     * Gets whether to use LCID value obtained from Windows registry to determine page setup default margins.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     *  If set to {@code true}, then MS Word behavior is emulated which takes LCID value from Windows registry.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return Whether to use LCID value obtained from Windows registry to determine page setup default margins.
     */
    public boolean getUseSystemLcid() { return mUseSystemLcid; };
    /**
     * Sets whether to use LCID value obtained from Windows registry to determine page setup default margins.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     *  If set to {@code true}, then MS Word behavior is emulated which takes LCID value from Windows registry.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value Whether to use LCID value obtained from Windows registry to determine page setup default margins.
     */
    public void setUseSystemLcid(boolean value) { mUseSystemLcid = value; };

    private boolean mUseSystemLcid;

    /**
     * Gets language preferences that will be used when document is loading.
     *
     * @return Language preferences that will be used when document is loading.
     */
    public LanguagePreferences getLanguagePreferences() { return mLanguagePreferences; }

    /**
     * Defines how the document should be handled if errors occur during loading. Use this property to specify whether the system should attempt to recover the document or follow another defined behavior. The default value is {@link com.aspose.words.DocumentRecoveryMode#TRY_RECOVER}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.DocumentRecoveryMode} constants.
     */
    public /*DocumentRecoveryMode*/int getRecoveryMode() { return mRecoveryMode; }
    /**
     * Defines how the document should be handled if errors occur during loading. Use this property to specify whether the system should attempt to recover the document or follow another defined behavior. The default value is {@link com.aspose.words.DocumentRecoveryMode#TRY_RECOVER}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.DocumentRecoveryMode} constants.
     */
    public void setRecoveryMode(/*DocumentRecoveryMode*/int value) { mRecoveryMode = value; }

    /// <summary>
    /// Allows to control XmlMapping update upon loading.
    /// </summary>
    /// <remarks>
    /// Used for testing purpose only.
    /// Disabling mapped content feature helps to see how MS Word originally updates content.
    /// </remarks>
    boolean getUpdateXmlMapping() { return mUpdateXmlMapping; }
    void setUpdateXmlMapping(boolean value) { mUpdateXmlMapping = value; }

    /// <summary>
    /// Allows to control character units indents update.
    /// </summary>
    /// <remarks>
    /// Used for testing purpose only.
    /// Disabling character units indents update helps to see how MS Word originally updates content.
    /// </remarks>
    boolean getUpdateCharacterUnits() { return mUpdateCharacterUnits; }; void setUpdateCharacterUnits(boolean value) { mUpdateCharacterUnits = value; };

    private boolean mUpdateCharacterUnits = true;

    /// <summary>
    /// Indicates, whether the options is used to load blank document (<see cref="Document.LoadBlank(LoadOptions)"/>).
    /// </summary>
    boolean isLoadingBlankDocument() { return mIsLoadingBlankDocument; }; void isLoadingBlankDocument(boolean value) { mIsLoadingBlankDocument = value; };

    private boolean mIsLoadingBlankDocument;

    private IDocumentLoadingCallback mProgressCallback;
    private /*LoadFormat*/int mLoadFormat = LoadFormat.AUTO;
    private String mPassword;
    private String mBaseUri;
    private Encoding mEncoding;
    private IResourceLoadingCallback mResourceLoadingCallback;
    private IWarningCallback mWarningCallback;
    private boolean mPreserveIncludePictureField;
    private /*final*/ boolean mAllowTrailingWhitespaceForListItems = true;
    private FontSettings mFontSettings;
    private /*LoadMode*/int mLoadMode = LoadMode.NORMAL;
    private boolean mUpdateDirtyFields;
    private boolean mReadDocTheme;
    private String mTempFolder;

    /// <summary>
    /// True, means that shapes with EquationXML will be converted to Office Math objects.
    /// </summary>
    private boolean mConvertShapeToOfficeMath;

    /// <summary>
    /// Specifies which version of MSW must be used to fetch a correct set of defaults.
    /// MSW 2019's set of defaults is used, if this value was not explicitly specified.
    /// </summary>
    private /*MsWordVersion*/int mMsWordVersion = MsWordVersion.WORD_2019;
    private /*final*/ LanguagePreferences mLanguagePreferences = new LanguagePreferences();
    private /*DocumentRecoveryMode*/int mRecoveryMode = DocumentRecoveryMode.TRY_RECOVER;
    private boolean mConvertMetafilesToPng = false;
    private boolean mUpdateXmlMapping = true;
}

