// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.ms;
import com.aspose.EncodingUtil;
import com.aspose.ms.System.IO.Stream;
import com.aspose.ArgumentUtil;
import com.aspose.UriUtil;
import com.aspose.ms.System.IO.Path;
import com.aspose.StringUtil;
import com.aspose.ConvertUtilCore;
import com.aspose.ms.System.IO.MemoryStream;
import java.util.ArrayList;
import com.aspose.ms.System.IO.Directory;
import com.aspose.ms.System.IO.File;
import com.aspose.ms.System.DateTime;
import com.aspose.SystemPal;
import com.aspose.Debug;
import com.aspose.FileSystem;
import com.aspose.ZipUtilPal;
import com.aspose.ms.System.IO.FileStream;
import com.aspose.DateTimeUtil;
import com.aspose.ms.System.msString;
import com.aspose.ms.System.msArray;
import com.aspose.ms.System.Convert;
import com.aspose.StringToObjDictionary;
import com.aspose.MemoryStorage;
import com.aspose.DictionaryExtension;
import java.util.LinkedHashMap;


/**
 * Represents a Word document.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-document/">
 * Working with Document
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
 * The {@link com.aspose.words.Document} is a central object in the Aspose.Words library.
 * </p>
 * <p>
 * To load an existing document in any of the {@link com.aspose.words.LoadFormat} formats, pass a file name or a stream into one of the {@link com.aspose.words.Document} constructors. To create a blank document, call the constructor without parameters.
 * </p>
 * <p>
 * Use one of the Save method overloads to save the document in any of the {@link com.aspose.words.SaveFormat} formats.
 * </p>
 * <p>
 * {@link com.aspose.words.Document} stores document-wide information such as {@link com.aspose.words.DocumentBase#getStyles()}, {@link com.aspose.words.Document#getBuiltInDocumentProperties()}, {@link com.aspose.words.Document#getCustomDocumentProperties()}, lists and macros. Most of these objects are accessible via the corresponding properties of the {@link com.aspose.words.Document}.
 * </p>
 * <p>
 * The {@link com.aspose.words.Document} is a root node of a tree that contains all other nodes of the document. The tree is a Composite design pattern and in many ways similar to XmlDocument. The content of the document can be manipulated freely programmatically:
 * </p>
 * <ul>
 * <li>
 * The nodes of the document can be accessed via typed collections, for example {@link com.aspose.words.Document#getSections()}, {@link com.aspose.words.ParagraphCollection} etc.
 * </li>
 * <li>
 * The nodes of the document can be selected by their node type using {@link com.aspose.words.CompositeNode#getChildNodes(int, boolean)} or using an XPath query with {@link com.aspose.words.CompositeNode#selectNodes(java.lang.String)} or {@link com.aspose.words.CompositeNode#selectSingleNode(java.lang.String)}.
 * </li>
 * <li>
 * Content nodes can be added or removed from anywhere in the document using {@link com.aspose.words.CompositeNode#insertBefore(com.aspose.words.Node, com.aspose.words.Node)}, {@link com.aspose.words.CompositeNode#insertAfter(com.aspose.words.Node, com.aspose.words.Node)}, {@link com.aspose.words.CompositeNode#removeChild(com.aspose.words.Node)} and other methods provided by the base class {@link com.aspose.words.CompositeNode}.
 * </li>
 * <li>
 * The formatting attributes of each node can be changed via the properties of that node.
 * </li>
 * </ul>
 * <p>
 * Consider using {@link com.aspose.words.DocumentBuilder} that simplifies the task of programmatically creating or populating the document tree.
 * </p>
 * <p>
 * The {@link com.aspose.words.Document} can contain only {@link com.aspose.words.Section} objects.
 * </p>
 * <p>
 * In Microsoft Word, a valid document needs to have at least one section.
 * </p>
 * </p>
 */
public class Document extends DocumentBase<Node> implements ISectionAttrSource, IWatermarkProvider
{

    /// <summary>
    /// Ctor that allows to create a completely empty document node or load a blank document.
    /// </summary>
    Document(/*DocumentCtorMode*/int documentCtorMode) throws Exception
    {
    	this(documentCtorMode, null);
	
    }

    /// <summary>
    /// Ctor that allows to create a completely empty document node or load a blank document.
    /// </summary>
    Document(/*DocumentCtorMode*/int documentCtorMode, LoadOptions loadOptions) throws Exception
    {
        switch (documentCtorMode)
        {
            case DocumentCtorMode.BLANK_DOCUMENT_NODE:
            {
                loadBlank(null);
                setLocaleDefaultsForNewDocument();
                break;
            }

            case DocumentCtorMode.EMPTY_DOCUMENT_NODE:
            {
                if (loadOptions != null)
                    postLoadTasks(loadOptions);

                break;
            }

            default:
                break;
        }
    }


    /// <summary>
    /// Opens an existing document from a stream.
    /// This ctor for internal use only, it is forbidden to use public ctors inside code to avoid extra credit billings.
    /// </summary>
    /// <param name="stream">Stream where to load the document from.</param>
    /// <param name="loadOptions">Additional options to use when loading a document. Can be <c>null</c>.</param>
    /// <param name="increaseCredit">Increase credit if it is needed (for example when <see cref="PlainTextDocument"/> document is created)</param>
    Document(Stream stream, LoadOptions loadOptions, boolean increaseCredit) throws Exception
    {
    	this(DocumentCtorMode.EMPTY_DOCUMENT_NODE);
	
        if (stream == null)
            throw new NullPointerException("Value cannot be null.\r\nParameter name: " + "stream");

        load(stream, loadOptions);

        // FOSS
    }

    /**
     * <overloads>
     * Creates or loads a document.
     * </overloads>
     * Creates a blank Word document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * A blank document is retrieved from resources, and by default, the resulting document looks more like created by {@link com.aspose.words.MsWordVersion#WORD_2007}. This blank document contains a default fonts table, minimal default styles, and latent styles.
     * </p>
     * <p>
     * {@link com.aspose.words.CompatibilityOptions#optimizeFor(int)} method can be used to optimize the document contents as well as default Aspose.Words behavior to a particular version of MS Word.
     * </p>
     * <p>
     * The document paper size is Letter by default. If you want to change page setup, use {@link com.aspose.words.Section#getPageSetup()}.
     * </p>
     * <p>
     * After creation, you can use {@link com.aspose.words.DocumentBuilder} to add document content easily.
     * </p>
     * </p>
     */
    public Document() throws Exception
    {
    	this(DocumentCtorMode.BLANK_DOCUMENT_NODE);
	
        // Please NOTE - It is forbidden to use public ctors inside code to avoid extra credit billings.
        // Use internal Document ctors instead.

        // FOSS
    }

    /**
     * Opens an existing document from a file. Automatically detects the file format.
     *
     * @throws com.aspose.words.UnsupportedFileFormatException The document format is not recognized or not supported.
     * @throws com.aspose.words.FileCorruptedException The document appears to be corrupted and cannot be loaded.
     * @throws java.lang.RuntimeException There is a problem with the document and it should be reported to Aspose.Words developers.
     * @throws java.io.IOException There is an input/output exception.
     * @throws com.aspose.words.IncorrectPasswordException The document is encrypted and requires a password to open, but you supplied an incorrect password.
     * @throws java.lang.IllegalArgumentException The name of the file cannot be null or empty string.
     * @param fileName File name of the document to open.
     */
    public Document( String fileName) throws Exception
    {
    	this(fileName, null);
	
        // Please NOTE - It is forbidden to use public ctors inside code to avoid extra credit billings.
        // Use internal Document ctors instead.
    }

    /**
     * Opens an existing document from a file. Allows to specify additional options such as an encryption password.
     *
     * @throws com.aspose.words.UnsupportedFileFormatException The document format is not recognized or not supported.
     * @throws com.aspose.words.FileCorruptedException The document appears to be corrupted and cannot be loaded.
     * @throws java.lang.RuntimeException There is a problem with the document and it should be reported to Aspose.Words developers.
     * @throws java.io.IOException There is an input/output exception.
     * @throws com.aspose.words.IncorrectPasswordException The document is encrypted and requires a password to open, but you supplied an incorrect password.
     * @throws java.lang.IllegalArgumentException The name of the file cannot be null or empty string.
     * @param fileName File name of the document to open.
     * @param loadOptions Additional options to use when loading a document. Can be {@code null}.
     */
    public Document(String fileName, LoadOptions loadOptions) throws Exception
    {
    	this(DocumentCtorMode.EMPTY_DOCUMENT_NODE);
	
        // Please NOTE - It is forbidden to use public ctors inside code to avoid extra credit billings.
        // Use internal Document ctors instead.

        ArgumentUtil.checkHasChars(fileName, "fileName");

        mOriginalFileName = fileName;
        mBaseUri = getBaseUriFromFileName(fileName);

        IResourceLoadingCallback resourceLoadingCallback = (loadOptions != null)
            ? loadOptions.getResourceLoadingCallback()
            : null;

        Stream stream = openDocumentStream(fileName, resourceLoadingCallback);
        if (stream == null)
            return;

        try /*JAVA: was using*/
        {
            load(stream, loadOptions);
        }
        finally { if (stream != null) stream.close(); }

        // FOSS

        attachMappedCustomXmlUpdater();
    }

    private static String getBaseUriFromFileName(String fileName) throws Exception
    {
        boolean hasFileScheme = UriUtil.hasFileScheme(fileName);

        if (hasFileScheme)
        {
            fileName = UriUtil.removeFileSchemePrefix(fileName);
        }

        // WORDSNET-26735 Correctly extract base URI in case when a document is loaded from a URI.
        if (UriUtil.isHrefWithScheme(fileName))
        {
            return UriUtil.getDirectoryHrefWithScheme(fileName);
        }

        String directoryName = Path.getDirectoryName(fileName);

        if (hasFileScheme)
        {
            directoryName = UriUtil.addFileSchemePrefix(directoryName);
        }

        return directoryName;
    }

    private static String getBaseUriFromLoadOptions(LoadOptions loadOptions, String originalFileName)
    {
        if (!StringUtil.hasChars(loadOptions.getBaseUri()))
        {
            return "";
        }

        if (StringUtil.hasChars(originalFileName))
        {
            if (UriUtil.hasFileScheme(originalFileName))
            {
                originalFileName = UriUtil.removeFileSchemePrefix(originalFileName);
            }

            // WORDSNET-26575 If a document is loaded from a URI and base URI specified in load options
            // doesn't have a scheme and document's URI has a scheme, we append that scheme to base URI.
            if (UriUtil.isHrefWithScheme(originalFileName) && !UriUtil.isHrefWithScheme(loadOptions.getBaseUri()))
            {
                String scheme = UriUtil.getScheme(originalFileName);
                return scheme + "://" + loadOptions.getBaseUri();
            }
        }

        return loadOptions.getBaseUri();
    }

    /// <summary>
    /// Opens an existing document from a stream. Automatically detects the file format.
    /// </summary>
    /// <include file='..\Docs\Text.xml' path='Topics/Topic[@name="Document.OpenStreamCommon"]/*'/>
    /// <param name="stream">Stream where to load the document from.</param>
    /// <include file='..\Docs\Text.xml' path='Topics/Topic[@name="Document.LoadStreamExceptions"]/*'/>
    ///
    /// <javaName>Document(java.io.InputStream stream)</javaName>
    // JAVA: the first public api change map will be used: Stream -> java.io.InputStream
    //JAVA: ctor is internalized
	Document( Stream stream) throws Exception
    {
    	this(stream, null);
	
        // Please NOTE - It is forbidden to use public ctors inside code to avoid extra credit billings.
        // Use internal Document ctors instead.
    }

	//JAVA-added public wrapper for internalized ctor
	/**
	 * Opens an existing document from a stream. Automatically detects the file format.
	 *
	 * @throws com.aspose.words.UnsupportedFileFormatException The document format is not recognized or not supported.
	 * @throws com.aspose.words.FileCorruptedException The document appears to be corrupted and cannot be loaded.
	 * @throws java.lang.RuntimeException There is a problem with the document and it should be reported to Aspose.Words developers.
	 * @throws java.io.IOException There is an input/output exception.
	 * @throws com.aspose.words.IncorrectPasswordException The document is encrypted and requires a password to open, but you supplied an incorrect password.
	 * @throws com.aspose.words.net.System.ArgumentNullException The stream cannot be null.
	 * @throws com.aspose.words.net.System.NotSupportedException The stream does not support reading or seeking.
	 * @throws com.aspose.words.net.System.ObjectDisposedException The stream is a disposed object.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 *  The document must be stored at the beginning of the stream.
	 * </p>
	 * </p>
	 * @param stream Stream where to load the document from.
	 */
	public Document( java.io.InputStream stream) throws Exception
	{
		this(Stream.fromJavaInputStream(stream));
	}

    /// <summary>
    /// Opens an existing document from a stream. Allows to specify additional options such as an encryption password.
    /// </summary>
    /// <include file='..\Docs\Text.xml' path='Topics/Topic[@name="Document.OpenStreamCommon"]/*'/>
    /// <param name="stream">The stream where to load the document from.</param>
    /// <param name="loadOptions">Additional options to use when loading a document. Can be <c>null</c>.</param>
    /// <include file='..\Docs\Text.xml' path='Topics/Topic[@name="Document.LoadStreamExceptions"]/*'/>
    ///
    /// <javaName>Document(java.io.InputStream stream, com.aspose.words.LoadOptions loadOptions)</javaName>
    // JAVA: the first public api change map will be used: Stream -> java.io.InputStream
    //JAVA: ctor is internalized
	Document( Stream stream, LoadOptions loadOptions) throws Exception
    {
    	this(DocumentCtorMode.EMPTY_DOCUMENT_NODE);
	
        // Please NOTE - It is forbidden to use public ctors inside code to avoid extra credit billings.
        // Use internal Document ctors instead.

        if (stream == null)
            throw new NullPointerException("Value cannot be null.\r\nParameter name: " + "stream");

        load(stream, loadOptions);

        attachMappedCustomXmlUpdater();

        // FOSS
    }

	//JAVA-added public wrapper for internalized ctor
	/**
	 * Opens an existing document from a stream. Allows to specify additional options such as an encryption password.
	 *
	 * @throws com.aspose.words.UnsupportedFileFormatException The document format is not recognized or not supported.
	 * @throws com.aspose.words.FileCorruptedException The document appears to be corrupted and cannot be loaded.
	 * @throws java.lang.RuntimeException There is a problem with the document and it should be reported to Aspose.Words developers.
	 * @throws java.io.IOException There is an input/output exception.
	 * @throws com.aspose.words.IncorrectPasswordException The document is encrypted and requires a password to open, but you supplied an incorrect password.
	 * @throws com.aspose.words.net.System.ArgumentNullException The stream cannot be null.
	 * @throws com.aspose.words.net.System.NotSupportedException The stream does not support reading or seeking.
	 * @throws com.aspose.words.net.System.ObjectDisposedException The stream is a disposed object.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 *  The document must be stored at the beginning of the stream.
	 * </p>
	 * </p>
	 * @param stream The stream where to load the document from.
	 * @param loadOptions Additional options to use when loading a document. Can be {@code null}.
	 */
	public Document( java.io.InputStream stream,LoadOptions loadOptions) throws Exception
	{
		this(Stream.fromJavaInputStream(stream), loadOptions);
	}

    /**
     * Gets the full path of the template attached to the document.
     *
     * @throws com.aspose.words.net.System.ArgumentNullException Throws if you attempt to set to a {@code null} value.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Empty string means the document is attached to the Normal template.
     * </p>
     * </p>
     * @see com.aspose.words.BuiltInDocumentProperties#getTemplate()
     * @see com.aspose.words.BuiltInDocumentProperties#setTemplate(java.lang.String)
     * @return The full path of the template attached to the document.
     */
    public String getAttachedTemplate() { return getDocPr().AttachedTemplate; }
    /**
     * Sets the full path of the template attached to the document.
     *
     * @throws com.aspose.words.net.System.ArgumentNullException Throws if you attempt to set to a {@code null} value.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Empty string means the document is attached to the Normal template.
     * </p>
     * </p>
     * @see com.aspose.words.BuiltInDocumentProperties#getTemplate()
     * @see com.aspose.words.BuiltInDocumentProperties#setTemplate(java.lang.String)
     * @param value The full path of the template attached to the document.
     */
    public void setAttachedTemplate(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        getDocPr().AttachedTemplate = value;
    }

    /**
     * Gets a flag indicating whether the styles in the document are updated to match the styles in the attached template each time the document is opened in MS Word.
     *
     * @return A flag indicating whether the styles in the document are updated to match the styles in the attached template each time the document is opened in MS Word.
     */
    public boolean getAutomaticallyUpdateStyles() { return getDocPr().LinkStyles; }
    /**
     * Sets a flag indicating whether the styles in the document are updated to match the styles in the attached template each time the document is opened in MS Word.
     *
     * @param value A flag indicating whether the styles in the document are updated to match the styles in the attached template each time the document is opened in MS Word.
     */
    public void setAutomaticallyUpdateStyles(boolean value) { getDocPr().LinkStyles = value; }

    /**
     * Specifies whether to turn on the gray shading on form fields.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getShadeFormData() { return !getDocPr().DoNotShadeFormData; }
    /**
     * Specifies whether to turn on the gray shading on form fields.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setShadeFormData(boolean value) { getDocPr().DoNotShadeFormData = !value; }

    /**
     * True if changes are tracked when this document is edited in Microsoft Word.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Setting this option only instructs Microsoft Word whether the track changes is turned on or off. This property has no effect on changes to the document that you make programmatically via Aspose.Words.
     * </p>
     * <p>
     * If you want to automatically track changes as they are made programmatically by Aspose.Words to this document use the {@link com.aspose.words.Document#startTrackRevisions(java.lang.String, java.util.Date)} method.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getTrackRevisions() { return getDocPr().TrackRevisions; }
    /**
     * True if changes are tracked when this document is edited in Microsoft Word.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Setting this option only instructs Microsoft Word whether the track changes is turned on or off. This property has no effect on changes to the document that you make programmatically via Aspose.Words.
     * </p>
     * <p>
     * If you want to automatically track changes as they are made programmatically by Aspose.Words to this document use the {@link com.aspose.words.Document#startTrackRevisions(java.lang.String, java.util.Date)} method.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setTrackRevisions(boolean value) { getDocPr().TrackRevisions = value; }

    /**
     * Specifies whether to display grammar errors in this document.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getShowGrammaticalErrors() { return !getDocPr().HideGrammaticalErrors; }
    /**
     * Specifies whether to display grammar errors in this document.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setShowGrammaticalErrors(boolean value) { getDocPr().HideGrammaticalErrors = !value; }

    /**
     * Specifies whether to display spelling errors in this document.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getShowSpellingErrors() { return !getDocPr().HideSpellingErrors; }
    /**
     * Specifies whether to display spelling errors in this document.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setShowSpellingErrors(boolean value) { getDocPr().HideSpellingErrors = !value; }

    /**
     * Returns {@code true} if the document has been checked for spelling.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * To recheck the spelling in the document, set this property to {@code false}.
     * </p>
     *
     * @return {@code true} if the document has been checked for spelling.
     */
    public boolean getSpellingChecked() { return getDocPr().ProofStateSpelling != ProofState.NONE; }
    /**
     * Returns {@code true} if the document has been checked for spelling.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * To recheck the spelling in the document, set this property to {@code false}.
     * </p>
     *
     * @param value {@code true} if the document has been checked for spelling.
     */
    public void setSpellingChecked(boolean value)
    {
        getDocPr().ProofStateSpelling = value
            ? ProofState.CLEAN
            : ProofState.NONE;
    }

    /**
     * Returns {@code true} if the document has been checked for grammar.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * To recheck the grammar in the document, set this property to {@code false}.
     * </p>
     *
     * @return {@code true} if the document has been checked for grammar.
     */
    public boolean getGrammarChecked() { return getDocPr().ProofStateGrammar != ProofState.NONE; }
    /**
     * Returns {@code true} if the document has been checked for grammar.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * To recheck the grammar in the document, set this property to {@code false}.
     * </p>
     *
     * @param value {@code true} if the document has been checked for grammar.
     */
    public void setGrammarChecked(boolean value)
    {
        getDocPr().ProofStateGrammar = value
            ? ProofState.CLEAN
            : ProofState.NONE;
    }

    /**
     * Specifies whether kerning applies to both Latin text and punctuation.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getPunctuationKerning() { return getDocPr().PunctuationKerning; }
    /**
     * Specifies whether kerning applies to both Latin text and punctuation.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setPunctuationKerning(boolean value) { getDocPr().PunctuationKerning = value; }

    /**
     * Returns {@link com.aspose.words.NodeType#DOCUMENT}.
     *
     * @return {@link com.aspose.words.NodeType#DOCUMENT}. The returned value is one of {@link com.aspose.words.NodeType} constants.
     */
    public /*override*/ /*NodeType*/int getNodeType() { return NodeType.DOCUMENT; }

    /**
     * Returns a collection that represents all the built-in document properties of the document.
     *
     * @return A collection that represents all the built-in document properties of the document.
     */
    public BuiltInDocumentProperties getBuiltInDocumentProperties() { return mBuiltInDocumentProperties; }

    /**
     * Returns a collection that represents a list of task pane add-ins.
     *
     * @return A collection that represents a list of task pane add-ins.
     */
    public TaskPaneCollection getWebExtensionTaskPanes() { return mWebExtensionTaskPanes; }

    /**
     * Returns a collection that represents all the custom document properties of the document.
     *
     * @return A collection that represents all the custom document properties of the document.
     */
    public CustomDocumentProperties getCustomDocumentProperties()
    {
        if (mCustomDocumentProperties == null)
            mCustomDocumentProperties = new CustomDocumentProperties(this);

        return mCustomDocumentProperties;
    }

    /**
     * Gets the currently active document protection type.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property allows to retrieve the currently set document protection type. To change the document protection type use the {@link com.aspose.words.Document#protect(int, java.lang.String)} and {@link com.aspose.words.Document#unprotect()} methods.
     * </p>
     * <p>
     * When a document is protected, the user can make only limited changes, such as adding annotations, making revisions, or completing a form.
     * </p>
     * <p>
     * Note that document protection is different from write protection. Write protection is specified using the {@link com.aspose.words.Document#getWriteProtection()}
     * </p>
     * </p>
     *
     * @see com.aspose.words.Document#protect(int, java.lang.String)
     * @see com.aspose.words.Document#unprotect()
     * @see com.aspose.words.Document#getWriteProtection()
     * @return The currently active document protection type. The returned value is one of {@link com.aspose.words.ProtectionType} constants.
     */
    public /*ProtectionType*/int getProtectionType() { return getDocPr().DocumentProtection.getEnforcedProtectionType(); }

    /// <summary>
    /// Exposes document protection settings for testing purposes.
    /// </summary>
    DocumentProtection getDocumentProtection() { return getDocPr().DocumentProtection; }

    /**
     * Returns a collection that represents all sections in the document.
     *
     * @return A collection that represents all sections in the document.
     */
    public SectionCollection getSections()
    {
        if (mSectionsCache == null)
            mSectionsCache = new SectionCollection(this);
        return mSectionsCache;
    }

    /**
     * Gets the first section in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Returns {@code null} if there are no sections.
     * </p>
     *
     * @return The first section in the document.
     */
    public Section getFirstSection() { return (Section)getChild(NodeType.SECTION, 0, false); }

    /**
     * Gets the last section in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Returns {@code null} if there are no sections.
     * </p>
     *
     * @return The last section in the document.
     */
    public Section getLastSection() { return (Section)getChild(NodeType.SECTION, -1, false); }

    /**
     * Provides options to control how the document is displayed in Microsoft Word.
     *
     * @return The corresponding {@link com.aspose.words.ViewOptions} value.
     */
    public ViewOptions getViewOptions() { return getDocPr().ViewOptions; }

    /**
     * Provides access to the document write protection options.
     *
     * @return The corresponding {@link com.aspose.words.WriteProtection} value.
     */
    public WriteProtection getWriteProtection() { return getDocPr().WriteProtection; }

    /**
     * Provides access to document compatibility options (that is, the user preferences entered on the <b>Compatibility</b> tab of the <b>Options</b> dialog in Word).
     *
     * @return The corresponding {@link com.aspose.words.CompatibilityOptions} value.
     */
    public CompatibilityOptions getCompatibilityOptions() { return getDocPr().CompatibilityOptions; }

    /**
     * Gets the object that contains all of the mail merge information for a document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * You can use this object to specify a mail merge data source for a document and this information (along with the available data fields) will appear in Microsoft Word when the user opens this document. Or you can use this object to query mail merge settings that the user has specified in Microsoft Word for this document.
     * </p>
     * <p>
     * This object is never {@code null}.
     * </p>
     * </p>
     *
     * @return The object that contains all of the mail merge information for a document.
     */
    public MailMergeSettings getMailMergeSettings() { return getDocPr().MailMergeSettings; }
    /**
     * Sets the object that contains all of the mail merge information for a document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * You can use this object to specify a mail merge data source for a document and this information (along with the available data fields) will appear in Microsoft Word when the user opens this document. Or you can use this object to query mail merge settings that the user has specified in Microsoft Word for this document.
     * </p>
     * <p>
     * This object is never {@code null}.
     * </p>
     * </p>
     *
     * @param value The object that contains all of the mail merge information for a document.
     */
    public void setMailMergeSettings(MailMergeSettings value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        getDocPr().MailMergeSettings = value;
    }

    /**
     * Provides access to document hyphenation options.
     *
     * @return The corresponding {@link com.aspose.words.HyphenationOptions} value.
     */
    public HyphenationOptions getHyphenationOptions() { return getDocPr().HyphenationOptions; }

    /**
     * Returns {@code true} if the document has any tracked changes.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * This property is a shortcut for comparing {@link com.aspose.words.RevisionCollection#getCount()} to zero.
     * </p>
     *
     * @return {@code true} if the document has any tracked changes.
     */
    public boolean hasRevisions() { return getRevisions().getCount() != 0; }

    /**
     * Returns {@code true} if the document has a VBA project (macros).
     *
     * @see com.aspose.words.Document#removeMacros()
     * @return {@code true} if the document has a VBA project (macros).
     */
    public boolean hasMacros() { return (mVbaProject != null); }

    /**
     * Provides access to the document watermark.
     *
     * @return The corresponding {@link com.aspose.words.Watermark} value.
     */
    public Watermark getWatermark()
    {
        if (mWatermark == null)
            mWatermark = new Watermark(this, this);

        return mWatermark;
    }

    /// <summary>
    /// Returns <c>true</c> if the document has toolbar or command customizations.
    /// </summary>
    boolean hasCustomizations() { return (hasAttachedToolbars() || hasAllocatedCommands() || hasKeyMaps()); }

    boolean hasAttachedToolbars() { return (mAttachedToolbars != null) && (mAttachedToolbars.length > 0); }

    boolean hasAllocatedCommands() { return (mAllocatedCommands != null) && (mAllocatedCommands.size() > 0); }

    boolean hasKeyMaps() { return (mKeyMaps != null) && (mKeyMaps.size() > 0); }

    /**
     * Gets the number of document versions that was stored in the DOC document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Versions in Microsoft Word are accessed via the File/Versions menu. Microsoft Word supports versions only for DOC files.
     * </p>
     * <p>
     * This property allows to detect if there were document versions stored in this document before it was opened in Aspose.Words. Aspose.Words provides no other support for document versions. If you save this document using Aspose.Words, the document will be saved without versions.
     * </p>
     * </p>
     *
     * @return The number of document versions that was stored in the DOC document.
     */
    public int getVersionsCount() { return getDocPr().VersionsCount; }

    /**
     * Gets the interval (in points) between the default tab stops.
     *
     * @see com.aspose.words.TabStopCollection
     * @see com.aspose.words.TabStop
     * @return The interval (in points) between the default tab stops.
     */
    public double getDefaultTabStop() { return ConvertUtilCore.twipToPoint(getDocPr().DefaultTabStop); }
    /**
     * Sets the interval (in points) between the default tab stops.
     *
     * @see com.aspose.words.TabStopCollection
     * @see com.aspose.words.TabStop
     * @param value The interval (in points) between the default tab stops.
     */
    public void setDefaultTabStop(double value)
    {
        // According to 2.15.1.24 (defaultTabStop) of the specification, the default tab stop should be a positive
        // whole number. But it looks like MS Word also supports and uses zero as default tab stop.
        if (value < 0)
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        getDocPr().DefaultTabStop = ConvertUtilCore.pointToTwip(value);
    }

    /**
     * Gets the {@link com.aspose.words.Document#getTheme()} object for this document.
     *
     * @return The {@link com.aspose.words.Document#getTheme()} object for this document.
     */
    public Theme getTheme()
    {
        initializeThemeIfNeeded();
        return mTheme;
    }

    private void initializeThemeIfNeeded()
    {
        if (getThemeInternal() == null)
            setThemeInternal(Theme.getBuiltInTheme().deepClone());
    }

    /*override*/ Theme getThemeInternal()
    {
        return mTheme;
    }

    void setThemeInternal(Theme theme)
    {
        mTheme = theme;
        // FIX 15915 Attach document to update colors when theme is changed.
        if (mTheme != null)
            mTheme.attach(this);
    }

    /**
     * Gets the collection of Custom XML Data Storage Parts.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words loads and saves Custom XML Parts into OOXML and DOC documents only.
     * </p>
     * <p>
     * This property cannot be {@code null}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CustomXmlPart
     * @return The collection of Custom XML Data Storage Parts.
     */
    public CustomXmlPartCollection getCustomXmlParts() { return mCustomXmlParts; }
    /**
     * Sets the collection of Custom XML Data Storage Parts.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words loads and saves Custom XML Parts into OOXML and DOC documents only.
     * </p>
     * <p>
     * This property cannot be {@code null}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CustomXmlPart
     * @param value The collection of Custom XML Data Storage Parts.
     */
    public void setCustomXmlParts(CustomXmlPartCollection value)
    {
        ArgumentUtil.checkNotNull(value, "customXmlParts");
        mCustomXmlParts = value;
    }

    /**
     * Gets the collection of custom parts (arbitrary content) that are linked to the OOXML package using "unknown relationships".
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Do not confuse these custom parts with Custom XML Data. If you need to access Custom XML parts, use the {@link com.aspose.words.Document#getCustomXmlParts()} / {@link com.aspose.words.Document#setCustomXmlParts(com.aspose.words.CustomXmlPartCollection)} property.
     * </p>
     * <p>
     * This collection contains OOXML parts whose parent is the OOXML package and they targets are of an "unknown relationship". For more information see {@link com.aspose.words.CustomPart}.
     * </p>
     * <p>
     * Aspose.Words loads and saves custom parts into OOXML documents only.
     * </p>
     * <p>
     * This property cannot be {@code null}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CustomPart
     * @return The collection of custom parts (arbitrary content) that are linked to the OOXML package using "unknown relationships".
     */
    public CustomPartCollection getPackageCustomParts() { return mPackageCustomParts; }
    /**
     * Sets the collection of custom parts (arbitrary content) that are linked to the OOXML package using "unknown relationships".
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Do not confuse these custom parts with Custom XML Data. If you need to access Custom XML parts, use the {@link com.aspose.words.Document#getCustomXmlParts()} / {@link com.aspose.words.Document#setCustomXmlParts(com.aspose.words.CustomXmlPartCollection)} property.
     * </p>
     * <p>
     * This collection contains OOXML parts whose parent is the OOXML package and they targets are of an "unknown relationship". For more information see {@link com.aspose.words.CustomPart}.
     * </p>
     * <p>
     * Aspose.Words loads and saves custom parts into OOXML documents only.
     * </p>
     * <p>
     * This property cannot be {@code null}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CustomPart
     * @param value The collection of custom parts (arbitrary content) that are linked to the OOXML package using "unknown relationships".
     */
    public void setPackageCustomParts(CustomPartCollection value)
    {
        ArgumentUtil.checkNotNull(value, "packageCustomParts");
        mPackageCustomParts = value;
    }

    byte[] getDropdownStrings() { return mDropdownStrings; }
    void setDropdownStrings(byte[] value) { mDropdownStrings = value; }

    /// <summary>
    /// Corresponds to the CompObj stream sometimes present in the document. Can be <c>null</c>.
    /// </summary>
    MemoryStream getCompObj() { return mCompObj; }
    void setCompObj(MemoryStream value) { mCompObj = value; }

    /// <summary>
    /// MsoEnvelope data. See [MS-OSHARED] section 2.3.8.1.
    /// </summary>
    /// <remarks>
    /// Customer just wants this data to be preserved so don't waste time to parse it for a while.
    /// </remarks>
    byte[] getMsoEnvelope() { return mMsoEnvelope; }
    void setMsoEnvelope(byte[] value) { mMsoEnvelope = value; }

    /// <summary>
    /// Contains the binary data with the custom toolbars.
    /// Can be null.
    /// </summary>
    byte[] getAttachedToolbars() { return mAttachedToolbars; }
    void setAttachedToolbars(byte[] value) { mAttachedToolbars = value; }

    /// <summary>
    /// Contains <see cref="AllocatedCommand"/> objects.
    /// The order is important because it matches the order in the binary DOC.
    /// Do not delete or insert items here unless you are loading a document.
    /// Can be null.
    /// </summary>
    ArrayList<AllocatedCommand> getAllocatedCommands() { return mAllocatedCommands; }
    void setAllocatedCommands(ArrayList<AllocatedCommand> value) { mAllocatedCommands = value; }

    /// <summary>
    /// Contains <see cref="KeyMap"/> objects.
    /// Can be null.
    /// </summary>
    ArrayList<KeyMap> getKeyMaps() { return mKeyMaps; }
    void setKeyMaps(ArrayList<KeyMap> value) { mKeyMaps = value; }

    /// <summary>
    /// Gets or sets the flags that specify what document events are active.
    /// When an event is turned on, the corresponding macro must exist in the VBA project.
    /// </summary>
    /*VbaDocumentEvents*/int getVbaDocumentEvents() { return mVbaDocumentEvents; }
    void setVbaDocumentEvents(/*VbaDocumentEvents*/int value) { mVbaDocumentEvents = value; }

    /**
     * Returns the collection of variables added to a document or template.
     *
     * @return The collection of variables added to a document or template.
     */
    public /*new*/ VariableCollection getVariables() { return super.getVariables(); }

    /**
     * Gets the glossary document within this document or template. A glossary document is a storage for AutoText, AutoCorrect and Building Block entries defined in a document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property returns {@code null} if the document does not have a glossary document.
     * </p>
     * <p>
     * You can add a glossary document to a document by creating a {@link com.aspose.words.GlossaryDocument} object and assigning to this property.
     * </p>
     * </p>
     *
     * @see com.aspose.words.GlossaryDocument
     * @return The glossary document within this document or template.
     */
    public GlossaryDocument getGlossaryDocument() { return mGlossary; }
    /**
     * Sets the glossary document within this document or template. A glossary document is a storage for AutoText, AutoCorrect and Building Block entries defined in a document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property returns {@code null} if the document does not have a glossary document.
     * </p>
     * <p>
     * You can add a glossary document to a document by creating a {@link com.aspose.words.GlossaryDocument} object and assigning to this property.
     * </p>
     * </p>
     *
     * @see com.aspose.words.GlossaryDocument
     * @param value The glossary document within this document or template.
     */
    public void setGlossaryDocument(GlossaryDocument value)
    {
        mGlossary = value;
        Document mainDocument = this;
        mGlossary.setMainDocument(mainDocument);
        mGlossary = mGlossary;
    }

    /// <summary>
    /// Base URI of the document.
    /// </summary>
    /// <remarks>
    /// <p>The <b>BaseUri</b> property is used to resolve relative URI of images when importing or
    /// inserting HTML and also when exporting to HTML or PDF.</p>
    /// <p>Base URI can have optional protocol, optional host name, optional port and required path parts.</p>
    /// <p>If the document was created blank or loaded from a stream, then <b>BaseUri</b> will have the <c>null</c> value.</p>
    /// <p>If the document was loaded from a local file, then <b>BaseUri</b> will store the name of the folder
    /// that contains the file.</p>
    /// </remarks>
    String getBaseUri() { return mBaseUri; }
    void setBaseUri(String value) { mBaseUri = value; }

    /**
     * Gets the original file name of the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Returns {@code null} if the document was loaded from a stream or created blank.
     * </p>
     * </p>
     *
     * @return The original file name of the document.
     */
    public String getOriginalFileName() { return mOriginalFileName; }

    String getSavedFileName() { return mSavedFileName; }

    /**
     * Gets the format of the original document that was loaded into this object.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If you created a new blank document, returns the {@link com.aspose.words.LoadFormat#DOC} value.
     * </p>
     * </p>
     *
     * @return The format of the original document that was loaded into this object. The returned value is one of {@link com.aspose.words.LoadFormat} constants.
     */
    public /*LoadFormat*/int getOriginalLoadFormat() { return mOriginalLoadFormat; }

    /**
     * Gets the OOXML compliance version determined from the loaded document content. Makes sense only for OOXML documents.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If you created a new blank document or load non OOXML document returns the {@link com.aspose.words.OoxmlCompliance#ECMA_376_2006} value.
     * </p>
     * </p>
     *
     * @return The OOXML compliance version determined from the loaded document content. The returned value is one of {@link com.aspose.words.OoxmlCompliance} constants.
     */
    public /*OoxmlCompliance*/int getCompliance()
    {
        if (getComplianceInfo() == null)
            return OoxmlCompliance.ECMA_376_2006;

        switch (getComplianceInfo().getCompliance())
        {
            case OoxmlComplianceCore.ECMA_376:
                return OoxmlCompliance.ECMA_376_2006;
            case OoxmlComplianceCore.ISO_TRANSITIONAL:
                return OoxmlCompliance.ISO_29500_2008_TRANSITIONAL;
            case OoxmlComplianceCore.ISO_STRICT:
                return OoxmlCompliance.ISO_29500_2008_STRICT;
            default:
                return OoxmlCompliance.ECMA_376_2006;
        }
    }

    /**
     * Gets the collection of digital signatures for this document and their validation results.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This collection contains digital signatures that were loaded from the original document. These digital signatures will not be saved when you save this {@link com.aspose.words.Document} object into a file or stream because saving or converting will produce a document that is different from the original and the original digital signatures will no longer be valid.
     * </p>
     * <p>
     * This collection is never {@code null}. If the document is not signed, it will contain zero elements.
     * </p>
     * </p>
     *
     * @return The collection of digital signatures for this document and their validation results.
     */
    public DigitalSignatureCollection getDigitalSignatures() { return mDigitalSignatures; }

    /**
     * Gets document font settings.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property allows to specify font settings per document. If set to {@code null}, default static font settings {@link com.aspose.words.FontSettings#getDefaultInstance()} will be used.
     * </p>
     * <p>
     * The default value is {@code null}.
     * </p>
     * </p>
     *
     * @return Document font settings.
     */
    public FontSettings getFontSettings() { return mFontSettings; }
    /**
     * Sets document font settings.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property allows to specify font settings per document. If set to {@code null}, default static font settings {@link com.aspose.words.FontSettings#getDefaultInstance()} will be used.
     * </p>
     * <p>
     * The default value is {@code null}.
     * </p>
     * </p>
     *
     * @param value Document font settings.
     */
    public void setFontSettings(FontSettings value) { mFontSettings = value; }

    /// <summary>
    /// Returns the effective font settings instance.
    /// </summary>
    FontSettings getEffectiveFontSettings() { return mFontSettings != null ? mFontSettings : FontSettings.getDefaultInstance(); }

    /// <summary>
    /// Helps to resolve fonts in this document.
    /// </summary>
    /*override*/ DocumentFontProvider getFontProvider()
    {
        if (mFontProvider == null)
            mFontProvider = new DocumentFontProvider(this);
        return mFontProvider;
    }

    /**
     * Gets the {@link com.aspose.words.Document#getBibliography()} object that represents the list of sources available in the document.
     *
     * @return The {@link com.aspose.words.Document#getBibliography()} object that represents the list of sources available in the document.
     */
    public Bibliography getBibliography() throws Exception
    {
        return (mBibliography != null ? mBibliography : (mBibliography = new Bibliography(this)));
    }

    /**
     * Returns a {@link com.aspose.words.Document#getFrameset()} instance if this document represents a frames page.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If the document is not framed, the property has the {@code null} value.
     * </p>
     *
     * @return A {@link com.aspose.words.Document#getFrameset()} instance if this document represents a frames page.
     */
    public Frameset getFrameset() { return mFrame; }
    void setFrameset(Frameset value) { mFrame = value; }

    /**
     * Specifies whether to include textboxes, footnotes and endnotes in word count statistics.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getIncludeTextboxesFootnotesEndnotesInStat() { return !getDocPr().DoNotIncludeSubDocsInStats; }
    /**
     * Specifies whether to include textboxes, footnotes and endnotes in word count statistics.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setIncludeTextboxesFootnotesEndnotesInStat(boolean value) { getDocPr().DoNotIncludeSubDocsInStats = !value; }

    int getNextTocEntryBookmarkIndex()
    {
        return mTocEntryBookmarkIndex++;
    }

    /*override*/ Node deepClone(boolean isCloneChildren, INodeCloningListener cloningListener)
    {
        Document lhs = (Document)super.deepClone(isCloneChildren, cloningListener);

        // Clone only objects that can be changed during the document lifetime.
        lhs.mBuiltInDocumentProperties = (BuiltInDocumentProperties)mBuiltInDocumentProperties.deepClone();

        lhs.mCustomDocumentProperties = (CustomDocumentProperties)getCustomDocumentProperties().deepClone();
        lhs.mCustomDocumentProperties.setDocument(lhs);

        if (mGlossary != null)
            lhs.setGlossaryDocument((GlossaryDocument)mGlossary.deepClone(true, cloningListener));

        if (mTheme != null)
            lhs.mTheme = mTheme.deepClone();

        if (getComplianceInfo() != null)
            lhs.setComplianceInfo(getComplianceInfo().deepClone());

        lhs.mCustomXmlParts = mCustomXmlParts.deepClone();
        lhs.mPackageCustomParts = mPackageCustomParts.deepClone();

        if (mBibliography != null)
            lhs.mBibliography = mBibliography.deepClone(lhs);

        // WORDSNET-28870 We need to create a copy of CompObj to save a cloned document in a thread-safe manner.
        if (mCompObj != null)
            cloneCompObj(lhs);

        // These objects we do not change therefore we do not deep copy them.
        //
        // DigitalSignatures
        // Frames
        //
        // DropdownStrings
        // Cmds
        // CompObj
        //
        // AttachedToolbars
        // AllocatedCommands
        //
        // OriginalFileName and BaseUri are immutable and don't need to be copied.

        if (mVbaProject != null)
            lhs.mVbaProject = mVbaProject.deepClone();

        // Facade objects are reset to null.
        lhs.mSectionsCache = null;
        lhs.mFootnoteOptionsCache = null;
        lhs.mEndnoteOptionsCache = null;
        lhs.mRevisionsCache = null;
        lhs.mFontProvider = null;

        lhs.mFieldNumListLabels = null;

        if (mEditSession != null)
            lhs.mEditSession = new EditSession(mEditSession.getAuthor(), mEditSession.getDateTime());

        // SDT nodes are cloned before cloning custom XML parts, so we need reassign parts here.
        lhs.resolveSdtXmlMapping();

        lhs.getDocPr().Rsids = getDocPr().Rsids.deepClone();

        if (lhs.mMappedCustomXmlUpdater != null)
            lhs.attachMappedCustomXmlUpdater();

        return lhs;
    }

    private void cloneCompObj(Document lhs)
    {
    	/*JAVA-added try/catch to wrap a checked exception into unchecked one*/
    	try
    	{
        	lhs.mCompObj = new MemoryStream();
        	mCompObj.writeTo(lhs.mCompObj);
    	}
    	catch (Exception e)
    	{
    		throw new RuntimeException(e);
    	}
    }

    /**
     * Performs a deep copy of the {@link com.aspose.words.Document}.
     *
     * @return The cloned document.
     */
    public Document deepClone()
    {
        Document newDoc = (Document)deepClone(true);
        return newDoc;
    }

    /// <summary>
    /// Reassigns custom XML parts in SDT XML mapping.
    /// </summary>
    private void resolveSdtXmlMapping()
    {
        NodeCollection sdts = getChildNodes(NodeType.STRUCTURED_DOCUMENT_TAG, true);
        for (StructuredDocumentTag sdt : (Iterable<StructuredDocumentTag>) sdts)
            sdt.getXmlMapping().resolveCustomXmlPart();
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
     * Calls {@link com.aspose.words.DocumentVisitor#visitDocumentStart(com.aspose.words.Document)}, then calls {@link com.aspose.words.Node#accept(com.aspose.words.DocumentVisitor)} for all child nodes of the document and calls {@link com.aspose.words.DocumentVisitor#visitDocumentEnd(com.aspose.words.Document)} at the end.
     * </p>
     *
     * @param visitor The visitor that will visit the nodes.
     * @return True if all nodes were visited; false if {@link com.aspose.words.DocumentVisitor} stopped the operation before visiting all nodes.
     */
    public /*override*/ boolean accept(DocumentVisitor visitor) throws Exception
    {
        return acceptCore(visitor);
    }

    /**
     * Accepts a visitor for visiting the start of the document.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptStart(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitDocumentStart(this);
    }

    /**
     * Accepts a visitor for visiting the end of the document.
     *
     * @param visitor The document visitor.
     * @return The action to be taken by the visitor. The returned value is one of {@link com.aspose.words.VisitorAction} constants.
     */
    public /*override*/ /*VisitorAction*/int acceptEnd(DocumentVisitor visitor) throws Exception
    {
        return visitor.visitDocumentEnd(this);
    }

    /**
     * Appends the specified document to the end of this document.
     *
     * @param srcDoc The document to append.
     * @param importFormatMode Specifies how to merge style formatting that clashes. The value must be one of {@link com.aspose.words.ImportFormatMode} constants.
     */
    public void appendDocument(Document srcDoc, /*ImportFormatMode*/int importFormatMode)
    {
        appendDocument(srcDoc, importFormatMode, null);
    }

    /**
     * Appends the specified document to the end of this document.
     *
     * @param srcDoc The document to append.
     * @param importFormatMode Specifies how to merge style formatting that clashes. The value must be one of {@link com.aspose.words.ImportFormatMode} constants.
     * @param importFormatOptions Allows to specify options that affect formatting of a result document.
     */
    public void appendDocument(Document srcDoc, /*ImportFormatMode*/int importFormatMode, ImportFormatOptions importFormatOptions)
    {
        // FIX 22103. Reworked to use DocumentInserter instead of pure NodeImporter for appending documents.
        DocumentInserter documentInserter = new DocumentInserter(this);
        documentInserter.appendDocument(srcDoc, importFormatMode, importFormatOptions);
    }

    /// <summary>
    /// Merges the specified documents to the end of this document.
    /// </summary>
    /// <remarks>
    /// Tries to keep the documents as they looked before the merge.
    /// </remarks>
    void mergeDocuments(/*params*/ Document... srcDocs) throws Exception
    {
        DocumentMerger.mergeDocuments(this, srcDocs);
    }

    /**
     * <overloads>
     * Saves the document.
     * </overloads>
     * Saves the document to a file. Automatically determines the save format from the extension.
     *
     * @param fileName The name for the document. If a document with the specified file name already exists, the existing document is overwritten.
     * @return Additional information that you can optionally use.
     */
    public SaveOutputParameters save(String fileName) throws Exception
    {
        return save(fileName, null);
    }

    /**
     * Saves the document to a file in the specified format.
     *
     * @param fileName The name for the document. If a document with the specified file name already exists, the existing document is overwritten.
     * @param saveFormat The format in which to save the document. The value must be one of {@link com.aspose.words.SaveFormat} constants.
     * @return Additional information that you can optionally use.
     */
    public SaveOutputParameters save(String fileName, /*SaveFormat*/int saveFormat) throws Exception
    {
        return save(fileName, SaveOptions.createSaveOptions(saveFormat));
    }

    /**
     * Saves the document to a file using the specified save options.
     *
     * @param fileName The name for the document. If a document with the specified file name already exists, the existing document is overwritten.
     * @param saveOptions Specifies the options that control how the document is saved. Can be {@code null}.
     * @return Additional information that you can optionally use.
     */
    public SaveOutputParameters save(String fileName, SaveOptions saveOptions) throws Exception
    {
        if (saveOptions != null && !saveOptions.isMultipleMainPartsAllowed())
            ArgumentUtil.checkHasChars(fileName, "fileName");

        return save(null, fileName, saveOptions);
    }

    /// <summary>
    /// Saves the document to a stream or file using the specified save options.
    /// </summary>
    /// <param name="stream">Stream where to save the document.
    /// Can be <c>null</c>.</param>
    /// <param name="fileName">The name for the document. If a document with the
    /// specified file name already exists, the existing document is overwritten.
    /// Can be <c>null</c>.</param>
    /// <param name="saveOptions">Specifies the options that control how the document is saved. Can be <c>null</c>.</param>
    /// <returns>Additional information that you can optionally use.</returns>
    private SaveOutputParameters save(Stream stream, String fileName, SaveOptions saveOptions) throws Exception
    {
        if (saveOptions == null)
        {
            saveOptions = (fileName == null)
                ? new OoxmlSaveOptions()
                : SaveOptions.createSaveOptions(fileName);
        }

        SaveInfo saveInfo = new SaveInfo(this, stream, fileName, saveOptions);

        // FOSS

        DocumentValidator validator = null;
        if (saveOptions.isFlowFormat())
        {
            // We call validator here only when saving into flow formats because for
            // fixed page formats the validator has already been called by the layout engine.
            validator = new DocumentValidator();
            validator.execute(saveInfo);

            saveInfo.setShapeToConvertedOfficeMath(validator.getShapeToConvertedOfficeMath());
        }

        SaveOutputParameters result;
        if (!saveOptions.isMultipleMainPartsAllowed())
        {
            // "Classic" mode with one main output file.
            if (stream == null && !StringUtil.hasChars(fileName))
                throw new IllegalArgumentException("The arguments Stream and fileName cannot be null or empty string.");

            if (stream == null)
            {
                String directory = Path.getDirectoryName(fileName);
                if (StringUtil.hasChars(directory) && !Directory.exists(directory))
                {
                    Directory.createDirectory(directory);
                }

                // FOSS
                {
                    Stream streamResource = stream = File.create(fileName);
                    try /*JAVA: was using*/
                    {
                        saveInfo.Stream = stream;
                        result = saveCore(saveInfo);
                    }
                    finally { if (streamResource != null) streamResource.close(); }
                }
            }
            else
            {
                result = saveCore(saveInfo);
            }
        }
        else
        {
            result = saveCore(saveInfo);
        }

        if (validator != null)
            validator.revert();

        return result;
    }

    private void setupLoadWarningCallback(LoadOptions loadOptions)
    {
        if (loadOptions == null)
            return;

        // INSP DD This code deserves a comment.
        if (loadOptions.getWarningCallback() != null)
            setWarningCallback(loadOptions.getWarningCallback());
        else if (getWarningCallback() != null)
            loadOptions.setWarningCallback(getWarningCallback());
    }

    /**
     * Saves the document to a stream using the specified format.
     *
     * @param stream Stream where to save the document.
     * @param saveFormat The format in which to save the document. The value must be one of {@link com.aspose.words.SaveFormat} constants.
     * @return Additional information that you can optionally use.
     */
    //JAVA-added public wrapper for internalized member
    public SaveOutputParameters save(java.io.OutputStream stream, /*SaveFormat*/int saveFormat) throws Exception
    {
        MemoryStream tempStream = new MemoryStream();
        SaveOutputParameters result = save(tempStream, saveFormat);
        tempStream.setPosition(0);
        com.aspose.ms.java.IO.JavaOnlyStreamUtil.copyStream(tempStream, stream);
        return result;
    }
    SaveOutputParameters save( Stream stream, /*SaveFormat*/int saveFormat) throws Exception
    {
        return save(stream, SaveOptions.createSaveOptions(saveFormat));
    }

    /**
     * Saves the document to a stream using the specified save options.
     *
     * @param stream Stream where to save the document.
     * @param saveOptions Specifies the options that control how the document is saved. Can be {@code null}. If this is {@code null}, the document will be saved in the binary DOC format.
     * @return Additional information that you can optionally use.
     */
    //JAVA-added public wrapper for internalized member
    public SaveOutputParameters save(java.io.OutputStream stream, SaveOptions saveOptions) throws Exception
    {
        MemoryStream tempStream = new MemoryStream();
        SaveOutputParameters result = save(tempStream, saveOptions);
        tempStream.setPosition(0);
        com.aspose.ms.java.IO.JavaOnlyStreamUtil.copyStream(tempStream, stream);
        return result;
    }
    SaveOutputParameters save( Stream stream, SaveOptions saveOptions) throws Exception
    {
        if (!saveOptions.isMultipleMainPartsAllowed() && stream == null)
            throw new NullPointerException("Value cannot be null.\r\nParameter name: " + "stream");

        return save(stream, null, saveOptions);
    }

    // RK There is no HttpResponse in .NET Framework Client Profile.

    /**
     * If the document contains no sections, creates one section with one paragraph.
     */
    public void ensureMinimum()
    {
        getStyles().ensureMinimum();

        // Ensure a section.
        Section section = getFirstSection();
        if (section == null)
            section = (Section)appendChild(new Section(this));

        section.ensureMinimum();
    }

    /**
     * Accepts all tracked changes in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * This method is a shortcut for {@link com.aspose.words.RevisionCollection#acceptAll()}.
     * </p>
     */
    public void acceptAllRevisions() throws Exception
    {
        getRevisions().acceptAll();
    }

    /**
     * <overloads>
     * Protects the document from changes.
     * </overloads>
     * Protects the document from changes without changing the existing password or assigns a random password.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When a document is protected, the user can make only limited changes, such as adding annotations, making revisions, or completing a form.
     * </p>
     * <p>
     * When you protect a document, and the document already has a protection password, the existing protection password is not changed.
     * </p>
     * <p>
     * When you protect a document, and the document does not have a protection password, this method assigns a random password that makes it impossible to unprotect the document in Microsoft Word, but you still can unprotect the document in Aspose.Words as it does not require a password when unprotecting.
     * </p>
     * </p>
     *
     * @param type Specifies the protection type for the document. The value must be one of {@link com.aspose.words.ProtectionType} constants.
     */
    public void protect(/*ProtectionType*/int type)
    {
        getDocPr().DocumentProtection.protectOld(type);
        removeSectionUnlock(type);
        autoUpdateTrackRevisions();
    }

    /**
     * Protects the document from changes and optionally sets a protection password.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When a document is protected, the user can make only limited changes, such as adding annotations, making revisions, or completing a form.
     * </p>
     * <p>
     * Note that document protection is different from write protection. Write protection is specified using the {@link com.aspose.words.Document#getWriteProtection()}.
     * </p>
     * </p>
     *
     * @param type Specifies the protection type for the document. The value must be one of {@link com.aspose.words.ProtectionType} constants.
     * @param password The password to protect the document with. Specify {@code null} or empty string if you want to protect the document without a password.
     */
    public void protect(/*ProtectionType*/int type, String password)
    {
        getDocPr().DocumentProtection.protect(type, password);
        removeSectionUnlock(type);
        autoUpdateTrackRevisions();
    }

    /**
     * <overloads>
     * Removes protection from the document.
     * </overloads>
     * Removes protection from the document regardless of the password.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This method unprotects the document even if it has a protection password.
     * </p>
     * <p>
     * Note that document protection is different from write protection. Write protection is specified using the {@link com.aspose.words.Document#getWriteProtection()}.
     * </p>
     * </p>
     */
    public void unprotect()
    {
        getDocPr().DocumentProtection.unprotect();
        autoUpdateTrackRevisions();
    }

    /**
     * Removes protection from the document if a correct password is specified.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This method unprotects the document only if a correct password is specified.
     * </p>
     * <p>
     * Note that document protection is different from write protection. Write protection is specified using the {@link com.aspose.words.Document#getWriteProtection()}.
     * </p>
     * </p>
     *
     * @param password The password to unprotect the document with.
     * @return {@code true} if a correct password was specified and the document was unprotected.
     */
    public boolean unprotect(String password)
    {
        boolean isPasswordValid = getDocPr().DocumentProtection.validatePassword(password);
        if (isPasswordValid)
            unprotect();
        return isPasswordValid;
    }

    /// <summary>
    /// FIX 5515 When turning on revisions only protection, MS Word also automatically turns on track revisions,
    /// so do we now. Otherwise it was possible to freely edit the document.
    /// </summary>
    private void autoUpdateTrackRevisions()
    {
        // Do not turn off tracking if it already is turned on.
        if (!getTrackRevisions())
            setTrackRevisions((getProtectionType() == ProtectionType.ALLOW_ONLY_REVISIONS));
    }

    /**
     * Implements an earlier approach to table column widths re-calculation that has known issues.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The method is deprecated and it will be removed in a few releases.
     * </p>
     */
    @Deprecated () // 2022-03-11 WORDSNET-23539.
    public void updateTableLayout()
    {
        // FIX 749 - Word seems to store incorrect width values if the preferred widths
        // of the cells are percents. In this case, we should recalculate the widths.
        NodeCollection tables = new NodeCollection(this, NodeType.TABLE, true);
        for (Table table : (Iterable<Table>) tables)
        {
            // Only invoke topmost tables because nested tables are handled by their parent tables.
            if (!table.isNested())
                table.updateLayout();
        }
    }

    /**
     * Updates list labels for all list items in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This method updates list label properties such as {@link com.aspose.words.ListLabel#getLabelValue()} and {@link com.aspose.words.ListLabel#getLabelString()} for each {@link com.aspose.words.Paragraph#getListLabel()} object in the document.
     * </p>
     * <p>
     * Also, this method is sometimes implicitly called when updating fields in the document. This is required because some fields that may reference list numbers (such as TOC or REF) need them be up-to-date.
     * </p>
     * </p>
     */
    public void updateListLabels() throws Exception
    {
        ListLabelUpdater.updateListLabels(this);
    }

    /**
     * Updates the {@link com.aspose.words.Footnote#getActualReferenceMark()} property of all footnotes and endnotes in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Updating fields ( {@link com.aspose.words.Document#updateFields()}) may be necessary to get the correct result.
     * </p>
     */
    public void updateActualReferenceMarks() throws Exception
    {
        FootnoteIndexUpdater.execute(this);
    }

    /**
     * Removes all macros (the VBA project) as well as toolbars and command customizations from the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * By removing all macros from a document you can ensure the document contains no macro viruses.
     * </p>
     * </p>
     */
    public void removeMacros()
    {
        // RK We always had this behavior for removing toolbar and command customizations too,
        // but now we parse customizations separately we can provide a separate method to users if needed.
        mAttachedToolbars = null;
        mAllocatedCommands = null;
        mKeyMaps = null;

        mVbaProject = null;
        mVbaDocumentEvents = 0;
    }

    /**
     * Updates the values of fields in the whole document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you open, modify and then save a document, Aspose.Words does not update fields automatically, it keeps them intact. Therefore, you would usually want to call this method before saving if you have modified the document programmatically and want to make sure the proper (calculated) field values appear in the saved document.
     * </p>
     * <p>
     * There is no need to update fields after executing a mail merge because mail merge is a kind of field update and automatically updates all fields in the document.
     * </p>
     * <p>
     * This method does not update all field types. For the detailed list of supported field types, see the Programmers Guide.
     * </p>
     * <p>
     * This method does not update fields that are related to the page layout algorithms (e.g. PAGE, PAGES, PAGEREF). In the Aspose.Words FOSS version these fields are never updated.
     * </p>
     * <p>
     * Use the {@link com.aspose.words.Document#normalizeFieldTypes()} method before fields updating if there were document changes that affected field types.
     * </p>
     * <p>
     * To update fields in a specific part of the document use {@link com.aspose.words.Range#updateFields()}.
     * </p>
     * </p>
     */
    public void updateFields() throws Exception
    {
        // Field engine tracking is quite complex task so postpone it till later and
        // suspend tracking during this operation.
        SuspendTrackRevisionsDocument suspendTrackRevisionsDocumentResource = new SuspendTrackRevisionsDocument(this);
        try /*JAVA: was using*/
        {
        SuspendMappedCustomXmlUpdateDocument suspendMappedCustomXmlUpdateDocumentResource = new SuspendMappedCustomXmlUpdateDocument(this);
        try /*JAVA: was using*/
        {
            getRange().updateFields();
        }
        finally { if (suspendMappedCustomXmlUpdateDocumentResource != null) suspendMappedCustomXmlUpdateDocumentResource.dispose(); }
        }
        finally { if (suspendTrackRevisionsDocumentResource != null) suspendTrackRevisionsDocumentResource.dispose(); }
    }

    /**
     * Unlinks fields in the whole document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Replaces all the fields in the whole document with their most recent results.
     * </p>
     * <p>
     * To unlink fields in a specific part of the document use {@link com.aspose.words.Range#unlinkFields()}.
     * </p>
     * </p>
     */
    public void unlinkFields() throws Exception
    {
        SuspendTrackRevisionsDocument suspendTrackRevisionsDocumentResource = new SuspendTrackRevisionsDocument(this);
        try /*JAVA: was using*/
        {
            getRange().unlinkFields();
        }
        finally { if (suspendTrackRevisionsDocumentResource != null) suspendTrackRevisionsDocumentResource.dispose(); }
    }

    /**
     * Changes field type values {@link com.aspose.words.FieldChar#getFieldType()} of {@link com.aspose.words.FieldStart}, {@link com.aspose.words.FieldSeparator}, {@link com.aspose.words.FieldEnd} in the whole document so that they correspond to the field types contained in the field codes.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Use this method after document changes that affect field types.
     * </p>
     * <p>
     * To change field type values in a specific part of the document use {@link com.aspose.words.Range#normalizeFieldTypes()}.
     * </p>
     * </p>
     */
    public void normalizeFieldTypes()
    {
        getRange().normalizeFieldTypes();
    }

    /**
     * Joins runs with same formatting in all paragraphs of the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This is an optimization method. Some documents contain adjacent runs with same formatting. Usually this occurs if a document was intensively edited manually. You can reduce the document size and speed up further processing by joining these runs.
     * </p>
     * <p>
     * The operation checks every {@link com.aspose.words.Paragraph} node in the document for adjacent {@link com.aspose.words.Run} nodes having identical properties. It ignores unique identifiers used to track editing sessions of run creation and modification. First run in every joining sequence accumulates all text. Remaining runs are deleted from the document.
     * </p>
     * </p>
     *
     * @return Number of joins performed. When <b>N</b> adjacent runs are being joined they count as <b>N - 1</b> joins.
     */
    public int joinRunsWithSameFormatting()
    {
        // WORDSNET-27660 Suspend XML update during this run join.
        SuspendMappedCustomXmlUpdateDocument suspendMappedCustomXmlUpdateDocumentResource = new SuspendMappedCustomXmlUpdateDocument(this);
        try /*JAVA: was using*/
        {
            NodeCollection paragraphs = getChildNodes(NodeType.PARAGRAPH, true);
            StringBuilder sb = new StringBuilder(1024);
            int joinCount = 0;

            for (Paragraph para : (Iterable<Paragraph>) paragraphs)
                joinCount += para.joinRunsWithSameFormatting(sb, null);

            return joinCount;
        }
        finally { if (suspendMappedCustomXmlUpdateDocumentResource != null) suspendMappedCustomXmlUpdateDocumentResource.dispose(); }
    }

    /**
     * Converts formatting specified in table styles into direct formatting on tables in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This method exists because this version of Aspose.Words provides only limited support for table styles (see below). This method might be useful when you load a DOCX or WordprocessingML document that contains tables formatted with table styles and you need to query formatting of tables, cells, paragraphs or text.
     * </p>
     * <p>
     * This version of Aspose.Words provides limited support for table styles as follows:
     * </p>
     * <ul>
     * <li>
     * Table styles defined in DOCX or WordprocessingML documents are preserved as table styles when saving the document as DOCX or WordprocessingML.
     * </li>
     * <li>
     * Table styles defined in DOCX or WordprocessingML documents are automatically converted to direct formatting on tables when saving the document into any other format, rendering or printing.
     * </li>
     * <li>
     * Table styles defined in DOC documents are preserved as table styles when saving the document as DOC only.
     * </li>
     * </ul>
     * </p>
     */
    public void expandTableStylesToDirectFormatting() throws Exception
    {
        TableFormattingExpander expander = new TableFormattingExpander();
        for (Table table : (Iterable<Table>) getChildNodes(NodeType.TABLE, true))
            expander.expand(table);
    }

    /**
     * Cleans unused styles and lists from the document.
     */
    public void cleanup() throws Exception
    {
        CleanupOptions options = new CleanupOptions();
        cleanup(options);
    }

    /**
     * Cleans unused styles and lists from the document depending on given {@link com.aspose.words.CleanupOptions}.
     */
    public void cleanup(CleanupOptions options) throws Exception
    {
        DocumentCleaner.execute(this, options);

        if (getGlossaryDocument() != null)
            DocumentCleaner.execute(getGlossaryDocument(), options);
    }

    /**
     * Removes external XML schema references from this document.
     */
    public void removeExternalSchemaReferences()
    {
        getXmlNamespaces().clear();
        getXmlSchemaReferences().clear();
    }

    /// <summary>
    /// Starts automatically marking all further changes you make to the document programmatically as revision changes.
    /// </summary>
    /// <remarks>
    /// <p>If you call this method and then make some changes to the document programmatically,
    /// save the document and later open the document in MS Word you will see these changes as revisions.</p>
    ///
    /// <p>Currently Aspose.Words supports tracking of node insertions and deletions only. Formatting changes are not
    /// recorded as revisions.</p>
    ///
    /// <p>Automatic tracking of changes is supported both when modifying this document through node manipulations
    ///  as well as when using <see cref="DocumentBuilder" /></p>
    ///
    /// <p>This method does not change the <see cref="Document.TrackRevisions" /> option and does not use its value
    /// for the purposes of revision tracking.</p>
    /// </remarks>
    /// <param name="author">Initials of the author to use for revisions.</param>
    /// <param name="dateTime">The date and time to use for revisions.</param>
    /// <seealso cref="StopTrackRevisions"/>
    //JAVA: method is internalized
	void startTrackRevisionsInternal(String author, DateTime dateTime)
    {
        mTrackRevisionsEnabled = true;
        mEditSession = new EditSession(author, dateTime);
    }

	//JAVA-added public wrapper for internalized method
	/**
	 * Starts automatically marking all further changes you make to the document programmatically as revision changes.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * If you call this method and then make some changes to the document programmatically, save the document and later open the document in MS Word you will see these changes as revisions.
	 * </p>
	 * <p>
	 * Currently Aspose.Words supports tracking of node insertions and deletions only. Formatting changes are not recorded as revisions.
	 * </p>
	 * <p>
	 * Automatic tracking of changes is supported both when modifying this document through node manipulations as well as when using {@link com.aspose.words.DocumentBuilder}
	 * </p>
	 * <p>
	 * This method does not change the {@link com.aspose.words.Document#getTrackRevisions()} / {@link com.aspose.words.Document#setTrackRevisions(boolean)} option and does not use its value for the purposes of revision tracking.
	 * </p>
	 * </p>
	 *
	 * @see com.aspose.words.Document#stopTrackRevisions()
	 * @param author Initials of the author to use for revisions.
	 * @param dateTime The date and time to use for revisions.
	 */
	public void startTrackRevisions(String author, java.util.Date dateTime)
	{
		startTrackRevisionsInternal(author, DateTime.fromJava(dateTime));
	}

    /**
     * Starts automatically marking all further changes you make to the document programmatically as revision changes.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If you call this method and then make some changes to the document programmatically, save the document and later open the document in MS Word you will see these changes as revisions.
     * </p>
     * <p>
     * Currently Aspose.Words supports tracking of node insertions and deletions only. Formatting changes are not recorded as revisions.
     * </p>
     * <p>
     * Automatic tracking of changes is supported both when modifying this document through node manipulations as well as when using {@link com.aspose.words.DocumentBuilder}
     * </p>
     * <p>
     * This method does not change the {@link com.aspose.words.Document#getTrackRevisions()} / {@link com.aspose.words.Document#setTrackRevisions(boolean)} option and does not use its value for the purposes of revision tracking.
     * </p>
     * </p>
     *
     * @see com.aspose.words.Document#stopTrackRevisions()
     * @param author Initials of the author to use for revisions.
     */
    public void startTrackRevisions(String author)
    {
        startTrackRevisionsInternal(author, DateTime.getNow());
    }

    /**
     * Stops automatic marking of document changes as revisions.
     *
     * @see com.aspose.words.Document#startTrackRevisions(java.lang.String, java.util.Date)
     */
    public void stopTrackRevisions()
    {
        mTrackRevisionsEnabled = false;
    }

    /**
     * Copies styles from the specified template to a document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * When styles are copied from a template to a document, like-named styles in the document are redefined to match the style descriptions in the template. Unique styles from the template are copied to the document. Unique styles in the document remain intact.
     * </p>
     */
    public void copyStylesFromTemplate(String template) throws Exception
    {
        // WORDSNET-20391 This resource is defined by user, there is no need to use IResourceLoadingCallback.
        Stream stream = SystemPal.openStreamFromHref(template);
        try /*JAVA: was using*/
        {
            Document templateDoc = new Document(stream, null, false);
            copyStylesFromTemplate(templateDoc);
        }
        finally { if (stream != null) stream.close(); }
    }

    /**
     * Copies styles from the specified template to a document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * When styles are copied from a template to a document, like-named styles in the document are redefined to match the style descriptions in the template. Unique styles from the template are copied to the document. Unique styles in the document remain intact.
     * </p>
     */
    public void copyStylesFromTemplate(Document template)
    {
        getStyles().copyStylesFromTemplate(template.getStyles());
    }

    /// <summary>
    /// A collection of <see cref="XmlNamespace"/> objects that represents the entire collection of schemas in the Schema Library.
    /// </summary>
    XmlNamespaceCollection getXmlNamespaces() { return getDocPr().XmlNamespaces; }

    /// <summary>
    /// A collection of XMLSchemaReference objects that represent the unique namespaces that are attached to a document.
    /// </summary>
    XmlSchemaReferenceCollection getXmlSchemaReferences() { return getDocPr().XmlSchemaReferences; }

    /// <summary>
    /// Current edit session.
    /// </summary>
    EditSession getEditSession() { return mEditSession; }
    void setEditSession(EditSession value) { mEditSession = value; }

    /// <summary>
    /// Maps filename to the base folder (folder of the original document file name).
    /// </summary>
    /// <param name="fileName">Can be relative or absolute path. When this is
    /// absolute path, then it is returned without change.
    /// This also works okay when the file name is a UNC path.</param>
    String mapFileName(String fileName) throws Exception
    {
        String baseFolder = (mBaseUri != null) ? mBaseUri : "";
        //Path.Combine returns fileName without changes if it is an absolute path.
        return Path.getFullPath(Path.combine(baseFolder, fileName));
    }

    /// <summary>
    /// Can only add Section nodes to Document.
    /// </summary>
    /*override*/ boolean canInsert(Node newChild)
    {
        return (newChild.getNodeType() == NodeType.SECTION);
    }

    /// <summary>
    /// Detects file format and loads the document from a stream.
    /// </summary>
    void load(Stream stream, LoadOptions loadOptions) throws Exception
    {
        Debug.assertTrue(stream != null);

        // andrnosk: WORDSNET-8678 Some of customers are complaining because AW cannot load zero size file
        // (Empty docx-files can be created by right-clicking and chose -> New Microsoft Word Document),
        // that is why if the stream is empty we have to load blank document and return.
        if (stream.getLength() <= 0)
        {
            loadBlank(loadOptions);
            setLocaleDefaultsForNewDocument();
            return;
        }

        // If the user gives us no load options, use default.
        if (loadOptions == null)
            loadOptions = new LoadOptions();

        // Setup warning callback.
        if (loadOptions.getWarningCallback() != null)
            setWarningCallback(loadOptions.getWarningCallback());

        if (loadOptions.getLoadFormat() != LoadFormat.AUTO)
        {
            // The user has specified the format explicitly. Probably he is hoping to win some time by
            // avoiding auto detection. We do what he wants and attempt to load the format explicitly.
            // But the user might be fooled by the document's extension and specify wrong format
            // and loading will fail. It is too hard to explain to the user he is wrong, so we just
            // silence all exceptions if this attempt fails and perform a proper auto detection.
            long savedPos = stream.getPosition();
            try
            {
                loadCore(stream, loadOptions);
                return;
            }
            catch(Exception e)
            {
                // Silence all exceptions. Let the auto-detection proceed.

                // Original LoadOption object must not be changed during loading.
                loadOptions = loadOptions.deepClone();
                loadOptions.setLoadFormat(LoadFormat.AUTO);
                stream.setPosition(savedPos);

                // FIX 22014 - Remove loaded nodes to avoid content duplication.
                resetState();
            }
        }

        // Load with auto detection.
        loadCore(stream, loadOptions);
    }

    private void loadCore(Stream stream, LoadOptions loadOptions) throws Exception
    {
        Debug.assertTrue(stream != null);
        Debug.assertTrue(loadOptions != null);

        try
        {
            // Auto-recover from one frequent user's mistake - attempt to load from a memory stream
            // that was written to just before. Its position will be at the end, reset to start.
            if (stream.getPosition() == stream.getLength())
                stream.setPosition(0);

            // The lines copy the data we need from loadOptions into this document instance.
            setupLoadWarningCallback(loadOptions);

            // FOSS

            // andrnosk: WORDSNET-927 Use ResourceLoadingCallback specified in LoadOptions.
            setResourceLoadingCallback(loadOptions.getResourceLoadingCallback());
            setFontSettings(loadOptions.getFontSettings());

            String baseUriFromLoadOptions = getBaseUriFromLoadOptions(loadOptions, mOriginalFileName);
            if (StringUtil.hasChars(baseUriFromLoadOptions))
            {
                mBaseUri = baseUriFromLoadOptions;
            }

            // Perform file format detection if required.
            FileFormatInfo fileFormatInfo = null;
            if (loadOptions.getLoadFormat() == LoadFormat.AUTO)
            {
                FileFormatDetector detector = new FileFormatDetector();
                fileFormatInfo = detector.detect(stream, loadOptions.getEncodingInternal());

                // WORDSNET-26415 Fallback into WordDocument stream to get actual document content.
                if (fileFormatInfo.EmbeddedInWordDocument)
                {
                    FileSystem fs = new FileSystem(stream);
                    stream = (Stream)fs.getRoot().get("WordDocument");
                }

                // FIX 24408 Fallback unknown format to TXT depending on input file extension.
                // FIX 24982, 25109. Word does not fallback to TXT for ZIP-archives.
                // WORDSNET-27211 Don't fallback to TXT when load format specified explicitly.
                if ((fileFormatInfo.getLoadFormat() == LoadFormat.UNKNOWN) && !ZipUtilPal.isZipFile(stream) &&
                    (mOriginalLoadFormat == LoadFormat.AUTO))
                {
                    // FIX 24603, 24609. Fallback unknown format to TXT for all streams, but not only FileStream.
                    FileStream fileStream = ms.as(stream, FileStream.class);
                    String ext = (fileStream != null)
                        ? Path.getExtension(fileStream.getName()).toLowerCase()
                        : "";

                    // IN. Actually, .sxw format is opened successfully with Word,
                    // and just cannot be opened in LibreOffice. But I left it for backward compatibility,
                    // as we have corresponding test for that in TestOdtContentReader.TestOpenOfficeWriter().
                    if ((!".docx".equals(ext)) && (!".odt".equals(ext)) && (!".sxw".equals(ext)))
                    {
                        fileFormatInfo.setLoadFormat(LoadFormat.TEXT);
                        fileFormatInfo.setEncoding(detector.getEncoding());
                    }
                }

                mOriginalLoadFormat = fileFormatInfo.getLoadFormat();
            }
            else
            {
                // WORDSNET-27211 We here because customer set load format explicitly. Let's just use it.
                mOriginalLoadFormat = loadOptions.getLoadFormat();
            }

            ProgressUtils.warnWhenProgressUnsupported(
                mOriginalLoadFormat, loadOptions.getWarningCallback(), loadOptions.getProgressCallback());

            // FOSS

            IDocumentReader documentReader = ReaderFactory.createReader(stream, loadOptions,
                mOriginalLoadFormat, fileFormatInfo, this);

            SuspendMappedCustomXmlUpdateDocument suspendMappedCustomXmlUpdateDocumentResource = new SuspendMappedCustomXmlUpdateDocument(this);
            try /*JAVA: was using*/
            {

                if (documentReader.isEncrypted())
                {
                    Stream decryptedStream = documentReader.decrypt();
                    // The easiest way to proceed here is to recurse.
                    loadCore(decryptedStream, loadOptions);
                    // Return, to avoid executing the common code below second time.
                    return;
                }

                // FOSS

                documentReader.read();

                if (FileFormatUtil.isPageSetupApplicable(mOriginalLoadFormat) &&
                    (loadOptions.getLanguagePreferences().getDefaultEditingLanguage() != EditingLanguage.ENGLISH_US))
                    getFirstSection().setPaperSizeByLanguage(loadOptions.getLanguagePreferences().getDefaultEditingLanguage());

                // FOSS

                postLoadTasks(loadOptions);

                if (loadOptions.getUpdateDirtyFields())
                    FieldUpdater.updateDirtyFields(this);
            }
            finally { if (suspendMappedCustomXmlUpdateDocumentResource != null) suspendMappedCustomXmlUpdateDocumentResource.dispose(); }
        }
        catch (Exception e)
        {
            // Cancellation was requested from the progress callback.
            CancellationException cancellationException = ms.as(e, CancellationException.class);
            if ((cancellationException != null) && (cancellationException.getCause() != null))
                throw (Exception)cancellationException.getCause();

            throw FileFormatUtil.convertLoadException(e);
        }
    }

    /// <summary>
    /// Performs post-loading useful tasks such as untangling bookmarks.
    /// </summary>
    private void postLoadTasks(LoadOptions loadOptions) throws Exception
    {
        DocumentPostLoader postLoader = new DocumentPostLoader();
        postLoader.execute(this, loadOptions, mOriginalLoadFormat);
    }

    /// <summary>
    /// Opens a document stream from the given file path or URI. Uses <see cref="IResourceLoadingCallback"/>,
    /// if specified. Can return <c>null</c>.
    /// </summary>
    /// <remarks>
    /// This overload uses <see cref="IResourceLoadingCallback"/> only if the given file path or URI represents
    /// a href with scheme.
    /// </remarks>
    static Stream openDocumentStream(String pathOrUri, IResourceLoadingCallback resourceLoadingCallback) throws Exception
    {
        return openDocumentStream(pathOrUri, resourceLoadingCallback, true);
    }

    /// <summary>
    /// Opens a document stream from the given file path or URI. Uses <see cref="IResourceLoadingCallback"/>,
    /// if specified. Can return <c>null</c>.
    /// </summary>
    /// <remarks>
    /// This overload can optionally use <see cref="IResourceLoadingCallback"/> every time it is present or only if
    /// the given file path or URI represents a href with scheme.
    /// </remarks>
    static Stream openDocumentStream(
        String pathOrUri,
        IResourceLoadingCallback resourceLoadingCallback,
        boolean useCallbackIfHrefWithSchemeOnly) throws Exception
    {
        if (!useCallbackIfHrefWithSchemeOnly || UriUtil.isHrefWithScheme(pathOrUri))
        {
            if (resourceLoadingCallback != null)
            {
                ResourceLoadingArgs args = new ResourceLoadingArgs("", pathOrUri, ResourceType.DOCUMENT);
                switch (resourceLoadingCallback.resourceLoading(args))
                {
                    case ResourceLoadingAction.DEFAULT:
                        return SystemPal.openStreamFromHref(pathOrUri);
                    case ResourceLoadingAction.SKIP:
                        return null;
                    case ResourceLoadingAction.USER_PROVIDED:
                        return !args.isDataEmpty()
                            ? new MemoryStream(args.getData())
                            : null;
                    default:
                        Debug.fail("Never invoked!");
                        return null;
                }
            }

            return SystemPal.openStreamFromHref(pathOrUri);
        }

        return File.openRead(pathOrUri);
    }

    /// <summary>
    /// Loads a blank document from the embedded resource.
    ///
    /// We load a blank document from a resource so the resulting document looks more like created by MS Word.
    /// The blank document resource includes a default fonts table, minimum default styles and also latent styles.
    /// </summary>
    void loadBlank(LoadOptions origLoadOptions) throws Exception
    {
        Debug.assertTrue(!hasChildNodes());
        final String RESOURCE_NAME = "Aspose.Words.Resources.Blank.docx";
        Stream stream = ResourceUtil.fetchResourceStream(RESOURCE_NAME);
        try /*JAVA: was using*/
        {
            // alexnosk WORDSNET-19906 Specify LoadFormat.Docx explicitly to skip file format detection to minimize blank document creation time.
            // Since we are sure Blank.docx is not encrypted, it is safe to specify it explicitly.
            LoadOptions blankDocLoadOptions = new LoadOptions();
            blankDocLoadOptions.setLoadFormat(LoadFormat.DOCX);
            blankDocLoadOptions.isLoadingBlankDocument(true);

            // FIX 23836. Notify about progress when blank document is loading.
            blankDocLoadOptions.setProgressCallback((origLoadOptions != null) ? origLoadOptions.getProgressCallback() : null);

            load(stream, blankDocLoadOptions);
        }
        finally { if (stream != null) stream.close(); }

        // Make sure the new document does not have some rubbish in the properties.
        getBuiltInDocumentProperties().setAuthor("");
        getBuiltInDocumentProperties().setCompany("");
        getBuiltInDocumentProperties().setCreatedTimeInternal(DateTime.MinValue);
        getBuiltInDocumentProperties().setLastSavedBy("");
        getBuiltInDocumentProperties().setLastSavedTimeInternal(DateTime.MinValue);
        // FIX J969. Platform-specific Creator tag in PDF tests causes separate golds for Java. Use Family instead of Product.
        getBuiltInDocumentProperties().setNameOfApplication(AssemblyConstants.FAMILY);
        getBuiltInDocumentProperties().setRevisionNumber(1);

        // Blank.docx contains some locale identifiers assigned to the styles that we don't want, remove them.
        getStyles().removeLocaleIdsFromStyles();

        // FIX 6478. We should set this props to false, because we load Doc file, where this prop is true.
        getDocPr().CompatibilityOptions.setUICompat97To2003(false);

        // FIX 16234. Resource file blank.doc has this property set to true, so reset it to false by design.
        // Note, we should reset it in two places so they are synchronized.
        getFontInfos().setEmbedSystemFonts(false);
        getDocPr().EmbedSystemFonts = false;
    }

    /// <summary>
    /// Save implementation.
    /// </summary>
    /// <param name="saveInfo"></param>
    private SaveOutputParameters saveCore(SaveInfo saveInfo) throws Exception
    {
        SaveOptions saveOptions = saveInfo.SaveOptions;
        Debug.assertTrue(saveOptions != null);

        // FOSS
        Debug.assertTrue((saveInfo.Stream != null) || saveOptions.isMultipleMainPartsAllowed());

        ProgressUtils.warnWhenProgressUnsupported(saveInfo.getSaveFormat(), getWarningCallback(), saveOptions.getProgressCallback());

        mSavedFileName = saveInfo.getFileName();

        // FIX 19842. Use UTC time to update properties.
        if (saveOptions.getUpdateLastSavedTimeProperty())
            getBuiltInDocumentProperties().setLastSavedTimeInternal(DateTimeUtil.toUniversalTime(DateTimeUtil.getNow()));

        if (saveOptions.getUpdateLastPrintedProperty())
            getBuiltInDocumentProperties().setLastPrintedInternal(DateTimeUtil.toUniversalTime(DateTimeUtil.getNow()));

        if (saveOptions.getUpdateCreatedTimeProperty())
            getBuiltInDocumentProperties().setCreatedTimeInternal(DateTimeUtil.toUniversalTime(DateTimeUtil.getNow()));

        if (saveOptions.getSetBuiltInThemeIfNull())
        {
            // FIX 6886. Use built-in theme if theme is null.
            initializeThemeIfNeeded();
        }

        if (!saveOptions.isFlowFormat() && saveOptions.getUpdateFields())
            updateFieldsBeforeSave();

        if (mBibliography != null)
            mBibliography.save();

        IDocumentWriter writer = WriterFactory.createWriter(saveOptions.getSaveFormat());

        // FOSS

        SaveOutputParameters result = writer.saveToStream(saveInfo);

        return result;
    }

    private void updateFieldsBeforeSave() throws Exception
    {
        SuspendTrackRevisionsDocument suspendTrackRevisionsDocumentResource = new SuspendTrackRevisionsDocument(this);
        try /*JAVA: was using*/
        {
            FieldUpdater.updateFieldsBeforeSave(this);
        }
        finally { if (suspendTrackRevisionsDocumentResource != null) suspendTrackRevisionsDocumentResource.dispose(); }
    }

    /// <summary>
    /// Suspends revision tracking.
    /// </summary>
    /*override*/ void suspendTrackRevisions(/*SuspendedRevisionTypes*/int revisionTypes)
    {
        switch (revisionTypes)
        {
            case SuspendedRevisionTypes.ALL:
                mRevisionTrackingLockCount++;
                break;
            case SuspendedRevisionTypes.MOVE:
                mMoveRevisionTrackingLockCount++;
                break;
            default:
                throw new IllegalStateException();
        }
    }

    /// <summary>
    /// Resumes revision tracking.
    /// </summary>
    /*override*/ void resumeTrackRevisions(/*SuspendedRevisionTypes*/int revisionTypes)
    {
        switch (revisionTypes)
        {
            case SuspendedRevisionTypes.ALL:
                mRevisionTrackingLockCount--;
                break;
            case SuspendedRevisionTypes.MOVE:
                mMoveRevisionTrackingLockCount--;
                break;
            default:
                throw new IllegalStateException();
        }
    }

    /// <summary>
    /// Updates styles from attached template or path provided in load options.
    /// </summary>
    void updateStyles(SaveOptions so) throws Exception
    {
        String path = StringUtil.hasChars(so.getDefaultTemplate()) ? so.getDefaultTemplate() : getDocPr().AttachedTemplate;

        if (!StringUtil.hasChars(path))
        {
            WarningUtil.warn(getWarningCallback(), WarningType.DATA_LOSS,
                WarningSource.VALIDATOR, WarningStrings.EMPTY_TEMPLATE_PATH);
            return;
        }

        Document template = null;
        try
        {
            // Resiliently open template to update styles from.
            Stream stream = openDocumentStream(path, getResourceLoadingCallback());
            try /*JAVA: was using*/
            {
                FileFormatDetector detector = new FileFormatDetector();
                FileFormatInfo fi = detector.detect(stream);

                // Log warning when template type is not allowed.
                if (!fi.isDocumentTemplate())
                    throw new IllegalStateException();

                template = new Document(stream, null, false);
            }
            finally { if (stream != null) stream.close(); }
        }
        catch(Exception e)
        {
            WarningUtil.warn(getWarningCallback(), WarningType.DATA_LOSS,
                             WarningSource.VALIDATOR, WarningStrings.FAILED_TEMPLATE_LOAD, path);
        }

        if (template != null)
            getStyles().updateFromTemplate(template);
    }

    /// <summary>
    /// Indicates that node changes should be marked instead of real deletion/insertion.
    /// </summary>
    /*override*/ boolean isTrackRevisionsEnabled() { return (mRevisionTrackingLockCount == 0) && mTrackRevisionsEnabled; }

    /// <summary>
    /// Indicates whether node movements are tracked as move revisions. If it is <c>false</c>, the movements are
    /// represented as <see cref="RevisionType.Deletion"/> and <see cref="RevisionType.Insertion"/> revisions.
    /// </summary>
    /*override*/ boolean isMoveRevisionsTracked() { return isTrackRevisionsEnabled() && (mMoveRevisionTrackingLockCount == 0); }

    /// <summary>
    /// Returns Node by its id, used for debugging.
    /// </summary>
    /// <param name="id">Node string id</param>
    /// <returns></returns>
    Node getNodeById(String id)
    {
        String[] path = msString.split(id, '.');
        msArray.reverse(path);
        CompositeNode node = this;

        for (int i = 0; i < path.length - 1; i++)
            node = (CompositeNode)node.getChildNodes(NodeType.ANY, false).get(Convert.toInt32(path[i]));

        return node.getChildNodes(NodeType.ANY, false).get(Convert.toInt32(path[path.length - 1]));
    }

    /// <summary>
    /// Is created on demand, makes sense only for OOXML documents. For other documents it is <c>null</c>.
    /// </summary>
    OoxmlComplianceInfo getComplianceInfo() { return mComplianceInfo; }; void setComplianceInfo(OoxmlComplianceInfo value) { mComplianceInfo = value; };

    private OoxmlComplianceInfo mComplianceInfo;

    /// <summary>
    /// Sets defaults, that depend on current locale, to all sections.
    /// </summary>
    private void setLocaleDefaultsForNewDocument()
    {
        for (Section section : (Iterable<Section>) getSections())
            section.getSectPr().setLocaleDefaultsForNewDocument();
    }

    /// <summary>
    /// Removes Unlock from the single-sectioned document.
    /// </summary>
    private void removeSectionUnlock(/*ProtectionType*/int type)
    {
        if (type != ProtectionType.ALLOW_ONLY_FORM_FIELDS)
            return;

        // MSW unconditionally removes Unlocked attribute for single section document only.
        if (getSections().getCount() == 1)
            getFirstSection().getSectPr().remove(SectAttr.UNLOCKED);
    }

    /// <summary>
    /// Returns value indicating whether the document has cover page or not.
    /// </summary>
    boolean hasCoverPage()
    {
        NodeCollection stds = getChildNodes(NodeType.STRUCTURED_DOCUMENT_TAG, true);
        for (StructuredDocumentTag std : (Iterable<StructuredDocumentTag>) stds)
        {
            if (!std.isSdtDocPart())
                continue;

            if (std.getControlProperties() == null)
                continue;

            if (!StructuredDocumentTag.COVER_PAGE_BUILDING_BLOCK_GALLERY.equals(std.getBuildingBlockGallery()))
                continue;

            return true;
        }

        return false;
    }

    //>>>>>>>> #region  Rendering

    /// <summary>
    /// A cache for graphics context.
    /// While rendering complex 3D effects using <see cref="Dml3DEffectsRenderingMode.Advanced"/>,
    /// the graphics context is taken from this cache, if it is not here, a new one is created.
    /// For 1 document, we must have 1 graphic context.
    /// </summary>
    StringToObjDictionary<Object> getOpenGLGraphicsContextCache()
    {
        if (mOpenGLGraphicsContextCache == null)
            mOpenGLGraphicsContextCache = new StringToObjDictionary<Object>();

        return mOpenGLGraphicsContextCache;
    }

    /**
     * Gets a collection of revisions (tracked changes) that exist in this document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The returned collection is a "live" collection, which means if you remove parts of a document that contain revisions, the deleted revisions will automatically disappear from this collection.
     * </p>
     * </p>
     *
     * @return A collection of revisions (tracked changes) that exist in this document.
     */
    public RevisionCollection getRevisions()
    {
        if (mRevisionsCache == null)
            mRevisionsCache = new RevisionCollection(this);

        return mRevisionsCache;
    }

    /**
     * Gets a value indicating whether to work with the original or revised version of a document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is <b> {@link com.aspose.words.RevisionsView#ORIGINAL} </b>.
     * </p>
     *
     * @return A value indicating whether to work with the original or revised version of a document. The returned value is one of {@link com.aspose.words.RevisionsView} constants.
     */
    public /*RevisionsView*/int getRevisionsView() { return mRevisionsView; }
    /**
     * Sets a value indicating whether to work with the original or revised version of a document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is <b> {@link com.aspose.words.RevisionsView#ORIGINAL} </b>.
     * </p>
     *
     * @param value A value indicating whether to work with the original or revised version of a document. The value must be one of {@link com.aspose.words.RevisionsView} constants.
     */
    public void setRevisionsView(/*RevisionsView*/int value) { mRevisionsView = value; }

    /**
     * Gets the character spacing adjustment of a document.
     *
     * @return The character spacing adjustment of a document. The returned value is one of {@link com.aspose.words.JustificationMode} constants.
     */
    public /*JustificationMode*/int getJustificationMode() { return getDocPr().CharacterSpacingType; }
    /**
     * Sets the character spacing adjustment of a document.
     *
     * @param value The character spacing adjustment of a document. The value must be one of {@link com.aspose.words.JustificationMode} constants.
     */
    public void setJustificationMode(/*JustificationMode*/int value) { getDocPr().CharacterSpacingType = value; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IWatermarkProvider.*/add(Shape watermark) throws Exception
    {
        // If a section has no headers, it will be linked with the headers of the first section.
        // So, the first section should have headers, and other sections may not have headers.
        getFirstSection().addWatermark(watermark, true);
        for (int i = 1; i < getSections().getCount(); i++)
            getSections().get(i).addWatermark(watermark, false);

        // FOSS
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Shape /*IWatermarkProvider.*/get()
    {
        // WORDSNET-28260 Resilience against completely empty document.
        if (getFirstSection() == null)
            return null;

        // FIX 24516 Resilience when primary header is missing.
        HeaderFooter headerPrimary = getFirstSection().getHeadersFooters().getByHeaderFooterType(HeaderFooterType.HEADER_PRIMARY);
        if (headerPrimary == null)
            return null;

        ShapeCollection shapes = headerPrimary.getShapes();
        for (Shape shape : (Iterable<Shape>) shapes)
        {
            if (shape.isWatermark())
                return shape;
        }

        return null;
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IWatermarkProvider.*/remove()
    {
        for (Section section : (Iterable<Section>) getSections())
        {
            section.removeWatermark();
            // FOSS
        }
    }

    //<<<<<<<< #endregion  Rendering

    /// <summary>
    /// Attaches an instance of <see cref="MappedCustomXmlUpdater"/> as a node changing callback.
    /// </summary>
    private void attachMappedCustomXmlUpdater()
    {
        mMappedCustomXmlUpdater = new MappedCustomXmlUpdater(this);
        addInternalNodeChangingCallback(mMappedCustomXmlUpdater);
    }

    //>>>>>>>> #region  Footnote and Endnote Options

    /**
     * Provides options that control numbering and positioning of footnotes in this document.
     *
     * @return The corresponding {@link com.aspose.words.FootnoteOptions} value.
     */
    public FootnoteOptions getFootnoteOptions()
    {
        if (mFootnoteOptionsCache == null)
            mFootnoteOptionsCache = new FootnoteOptions(this);
        return mFootnoteOptionsCache;
    }

    /**
     * Provides options that control numbering and positioning of endnotes in this document.
     *
     * @return The corresponding {@link com.aspose.words.EndnoteOptions} value.
     */
    public EndnoteOptions getEndnoteOptions()
    {
        if (mEndnoteOptionsCache == null)
            mEndnoteOptionsCache = new EndnoteOptions(this);
        return mEndnoteOptionsCache;
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*ISectionAttrSource.*/getDirectSectionAttr(int key)
    {
        return getDocPr().FootnotePr.getDirectSectionAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*ISectionAttrSource.*/getDirectSectionAttr(int key, /*RevisionsView*/int revisionsView)
    {
        return getDocPr().FootnotePr.getDirectSectionAttr(key, revisionsView);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*ISectionAttrSource.*/fetchInheritedSectionAttr(int key)
    {
        return SectPr.fetchDefaultAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*ISectionAttrSource.*/fetchSectionAttr(int key)
    {
        Object value = ((ISectionAttrSource)this).getDirectSectionAttr(key);
        return (value != null) ? value : ((ISectionAttrSource)this).fetchInheritedSectionAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*ISectionAttrSource.*/fetchSectionAttr(int key, /*RevisionsView*/int revisionsView)
    {
        Object value = ((ISectionAttrSource)this).getDirectSectionAttr(key, revisionsView);
        return (value != null) ? value : ((ISectionAttrSource)this).fetchInheritedSectionAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*ISectionAttrSource.*/setSectionAttr(int key, Object value)
    {
        getDocPr().FootnotePr.setSectionAttr(key, value);

        for (Section section : (Iterable<Section>) getSections())
            ((ISectionAttrSource)section).setSectionAttr(key, value);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*ISectionAttrSource.*/setSectionAttr(int key, Object value, /*RevisionsView*/int revisionsView)
    {
        getDocPr().FootnotePr.setAttr(key, value, revisionsView);

        for (Section section : (Iterable<Section>) getSections())
            ((ISectionAttrSource)section).setSectionAttr(key, value, revisionsView);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*ISectionAttrSource.*/clearSectionAttrs()
    {
        getDocPr().FootnotePr.clearSectionAttrs();

        for (Section section : (Iterable<Section>) getSections())
            ((ISectionAttrSource)section).clearSectionAttrs();
    }

    //<<<<<<<< #endregion  Footnote and Endnote Options

    //>>>>>>>> #region  Fields

    /**
     * Gets a {@link com.aspose.words.FieldOptions} object that represents options to control field handling in the document.
     *
     * @return A {@link com.aspose.words.FieldOptions} object that represents options to control field handling in the document.
     */
    public FieldOptions getFieldOptions()
    {
        if (mFieldOptionsCache == null)
            mFieldOptionsCache = new FieldOptions(this);
        return mFieldOptionsCache;
    }

    /**
     * Gets a flag indicating that Microsoft Word will remove all user information from comments, revisions and document properties upon saving the document.
     *
     * @return A flag indicating that Microsoft Word will remove all user information from comments, revisions and document properties upon saving the document.
     */
    public boolean getRemovePersonalInformation() { return getDocPr().RemovePersonalInformation; }
    /**
     * Sets a flag indicating that Microsoft Word will remove all user information from comments, revisions and document properties upon saving the document.
     *
     * @param value A flag indicating that Microsoft Word will remove all user information from comments, revisions and document properties upon saving the document.
     */
    public void setRemovePersonalInformation(boolean value) { getDocPr().RemovePersonalInformation = value; }

    /**
     * Gets a {@link com.aspose.words.Document#getVbaProject()} / {@link com.aspose.words.Document#setVbaProject(com.aspose.words.VbaProject)}.
     *
     * @return A {@link com.aspose.words.Document#getVbaProject()} / {@link com.aspose.words.Document#setVbaProject(com.aspose.words.VbaProject)}.
     */
    public VbaProject getVbaProject() { return mVbaProject; }
    /**
     * Sets a {@link com.aspose.words.Document#getVbaProject()} / {@link com.aspose.words.Document#setVbaProject(com.aspose.words.VbaProject)}.
     *
     * @param value A {@link com.aspose.words.Document#getVbaProject()} / {@link com.aspose.words.Document#setVbaProject(com.aspose.words.VbaProject)}.
     */
    public void setVbaProject(VbaProject value) { mVbaProject = value; }

    void readVbaProject(MemoryStorage storage, byte[] signature) throws Exception
    {
        if (storage != null)
        {
            mVbaProject = new VbaProject(storage);
            mVbaProject.setSignature(signature);
        }
    }

    /// <summary>
    /// Gets previously set <see cref="FieldNumListLabel"/> instance for the given field start.
    /// </summary>
    /// <param name="fieldStart"></param>
    /// <returns></returns>
    FieldNumListLabel getFieldNumListLabel(FieldStart fieldStart)
    {
        if (mFieldNumListLabels == null)
            return null;

        FieldNumListLabel value = DictionaryExtension.getValueOrNull(mFieldNumListLabels, fieldStart);
        return value;
    }

    /// <summary>
    /// Sets the specified <see cref="FieldNumListLabel"/> instance for the given field start.
    /// </summary>
    /// <param name="fieldStart"></param>
    /// <param name="label"></param>
    void setFieldNumListLabel(FieldStart fieldStart, FieldNumListLabel label)
    {
        // Create on the first demand.
        if (mFieldNumListLabels == null)
            mFieldNumListLabels = new LinkedHashMap<FieldStart, FieldNumListLabel>();

        mFieldNumListLabels.put(fieldStart, label);
    }

    /// <summary>
    /// Forgets all of the previously set <see cref="FieldNumListLabel"/> instances for every field start
    /// within the document.
    /// </summary>
    void clearFieldNumListLabels()
    {
        mFieldNumListLabels = null;
    }

    DateTime getCurrentDateTimeCache()
    {
        if (DateTime.equals(mCurrentDateTimeCache, DateTime.MinValue))
            mCurrentDateTimeCache = DateTimeUtil.getNow();

        return mCurrentDateTimeCache;
    }

    FieldUpdateProgressContext getFieldUpdateProgressContext() { return mFieldUpdateProgressContext; }; void setFieldUpdateProgressContext(FieldUpdateProgressContext value) { mFieldUpdateProgressContext = value; };

    private FieldUpdateProgressContext mFieldUpdateProgressContext;
    //<<<<<<<< #endregion 

    // RK It is interesting to note that if you clone a document and attempt to save both documents
    // using different threads, it could screw up because some of these unparsed structures are
    // memory streams and they have position, etc that are not safe for multithreading.
    // The risk of this is small, but if this ever happens, I need to store this data in a better way.

    // Word document fields
    private BuiltInDocumentProperties mBuiltInDocumentProperties = new BuiltInDocumentProperties();
    private CustomDocumentProperties mCustomDocumentProperties;
    /// <summary>
    /// Can be null.
    /// </summary>
    private GlossaryDocument mGlossary;
    /// <summary>
    /// Can be null.
    /// </summary>
    private Theme mTheme;
    private CustomXmlPartCollection mCustomXmlParts = new CustomXmlPartCollection();
    private CustomPartCollection mPackageCustomParts = new CustomPartCollection();

    /// <summary>
    /// AM. I avoided to use late creation of signature collection to simplify reader's code.
    /// </summary>
    private /*final*/ DigitalSignatureCollection mDigitalSignatures = new DigitalSignatureCollection();

    /// <summary>
    /// Represents root frame object of this document. Can be null.
    /// </summary>
    private Frameset mFrame;

    // Some unparsed data.
    private byte[] mDropdownStrings;
    private MemoryStream mCompObj;
    private byte[] mMsoEnvelope;

    // MS Word UI customization related.
    private byte[] mAttachedToolbars;
    private ArrayList<AllocatedCommand> mAllocatedCommands;
    private ArrayList<KeyMap> mKeyMaps;

    // VBA related.
    private /*VbaDocumentEvents*/int mVbaDocumentEvents;
    private VbaProject mVbaProject;

    /// <summary>
    /// The original name of the file from which the document was loaded. Can be null.
    /// </summary>
    private /*final*/ String mOriginalFileName;
    private String mSavedFileName;
    private /*LoadFormat*/int mOriginalLoadFormat;
    /// <summary>
    /// Supposed to be the folder where the document is stored. Can be null.
    /// </summary>
    private String mBaseUri;

    /// <summary>
    /// Facades, created on demand.
    /// </summary>
    private SectionCollection mSectionsCache;
    private StringToObjDictionary<Object> mOpenGLGraphicsContextCache;
    private FootnoteOptions mFootnoteOptionsCache;
    private EndnoteOptions mEndnoteOptionsCache;
    private RevisionCollection mRevisionsCache;
    private LinkedHashMap<FieldStart, FieldNumListLabel> mFieldNumListLabels;
    private int mTocEntryBookmarkIndex = 256000000;
    private FieldOptions mFieldOptionsCache;

    /// <summary>
    /// It seems that in DOC (and in the model) there is an 8 byte prefix before the signature.
    /// 4 bytes length of the signature without the prefix.
    /// 4 bytes - the value 8. Not sure what it is. Maybe length of the prefix.
    /// </summary>
    static final int VBA_SIGNATURE_PREFIX_LENGTH = 8;

    // Shows how long writing to fixed page format takes.
    // This is needed for performance tests.
    long FixedPageFormatStoringMilliseconds = 0;

    private boolean mTrackRevisionsEnabled;
    private int mRevisionTrackingLockCount;
    private int mMoveRevisionTrackingLockCount;
    private EditSession mEditSession;

    // Initialize DateTime for Java.
    private DateTime mCurrentDateTimeCache = DateTime.MinValue;

    private FontSettings mFontSettings;
    private DocumentFontProvider mFontProvider;

    private /*RevisionsView*/int mRevisionsView = RevisionsView.ORIGINAL;

    private /*final*/ TaskPaneCollection mWebExtensionTaskPanes = new TaskPaneCollection();

    private Watermark mWatermark;

    private MappedCustomXmlUpdater mMappedCustomXmlUpdater;
    private Bibliography mBibliography;
    /// <summary>
    /// Static ctor.
    /// </summary>
    static/* Document()*/
    {
        // Register encodings supported in the desktop .NET Framework but not in .NET Standard.
        EncodingUtil.registerEncodings();
    }
}

