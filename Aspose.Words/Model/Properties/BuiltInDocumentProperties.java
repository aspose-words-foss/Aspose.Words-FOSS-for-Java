// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 10/08/2005 by Dmitry Vorobyev
package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;
import com.aspose.StringToIntDictionary;
import com.aspose.ms.System.DateTime;
import com.aspose.ms.System.msString;
import com.aspose.StringToStringDictionary;


/**
 * A collection of built-in document properties.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/work-with-document-properties/">
 * Work with Document Properties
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
 * Provides access to {@link com.aspose.words.DocumentProperty} objects by their names (using an indexer) and via a set of typed properties that return values of appropriate types.
 * </p>
 * </p>
 * <p>
 * <p>
 * The names of the properties are case-insensitive.
 * </p>
 * <p>
 * The properties in the collection are sorted alphabetically by name.
 * </p>
 * </p>
 *
 * @see com.aspose.words.Document
 * @see com.aspose.words.Document#getBuiltInDocumentProperties()
 * @see com.aspose.words.Document#getCustomDocumentProperties()
 */
public class BuiltInDocumentProperties extends DocumentPropertyCollection
{
    /// <summary>
    /// Ctor.
    /// </summary>
    BuiltInDocumentProperties()
    {
    }

    /**
     * <overloads>
     * Returns a {@link com.aspose.words.DocumentProperty} object.
     * </overloads>
     * Returns a {@link com.aspose.words.DocumentProperty} object by the name of the property.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The string names of the properties correspond to the names of the typed properties available from {@link com.aspose.words.BuiltInDocumentProperties}.
     * </p>
     * <p>
     * If you request a property that is not present in the document, but the name of the property is recognized as a valid built-in name, a new {@link com.aspose.words.DocumentProperty} is created, added to the collection and returned. The newly created property is assigned a default value (empty string, zero, {@code false} or DateTime.MinValue depending on the type of the built-in property).
     * </p>
     * <p>
     * If you request a property that is not present in the document and the name is not recognized as a built-in name, a {@code null} is returned.
     * </p>
     * </p>
     *
     * @param name The case-insensitive name of the property to retrieve.
     * @return The corresponding {@link com.aspose.words.DocumentProperty} value.
     */
    public /*override*/ DocumentProperty get(String name)
    {
        ArgumentUtil.checkHasChars(name, "name");

        String newName = G_OLD_NAME_TO_NEW_NAME.get(name);

        // Use actual (new) name to access or create property. This is required for example if old property name is requested and property does not exist.
        // In this case if use requested name for creating property - it will not be created because gNameToPropertyType is mapped to new names.
        String actualName = (newName == null) ? name : newName;

        DocumentProperty prop = super.get(actualName);

        if (prop == null)
        {
            // A built in property was not found. This could be okay because it could really be missing
            // from the document, in this case create it on demand, but it must be a known name.
            // However, if an unknown built in property was requested, we will return null.
            int propType = G_NAME_TO_PROPERTY_TYPE.get(actualName);
            if (!StringToIntDictionary.isNullSubstitute(propType))
            {
                Object defaultValue = DocumentProperty.getDefaultValueForPropertyType((/*PropertyType*/int)propType);
                prop = add(actualName, defaultValue);
            }
        }

        return prop;
    }

    /**
     * Gets the name of the document's author.
     *
     * @return The name of the document's author.
     */
    public String getAuthor() { return this.get(PropertyName.AUTHOR).toString(); }
    /**
     * Sets the name of the document's author.
     *
     * @param value The name of the document's author.
     */
    public void setAuthor(String value) { this.get(PropertyName.AUTHOR).fromString(value); }

    /**
     * Represents an estimate of the number of bytes in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Microsoft Word does not always set this property.
     * </p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getBytes() { return this.get(PropertyName.BYTES).toInt(); }
    /**
     * Represents an estimate of the number of bytes in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Microsoft Word does not always set this property.
     * </p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setBytes(int value) { this.get(PropertyName.BYTES).fromInt(value); }

    /**
     * Represents an estimate of the number of characters in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getCharacters() { return this.get(PropertyName.CHARACTERS).toInt(); }
    /**
     * Represents an estimate of the number of characters in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setCharacters(int value) { this.get(PropertyName.CHARACTERS).fromInt(value); }

    /**
     * Represents an estimate of the number of characters (including spaces) in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getCharactersWithSpaces() { return this.get(PropertyName.CHARACTERS_WITH_SPACES).toInt(); }
    /**
     * Represents an estimate of the number of characters (including spaces) in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setCharactersWithSpaces(int value) { this.get(PropertyName.CHARACTERS_WITH_SPACES).fromInt(value); }

    /**
     * Gets the document comments.
     *
     * @return The document comments.
     */
    public String getComments() { return this.get(PropertyName.COMMENTS).toString(); }
    /**
     * Sets the document comments.
     *
     * @param value The document comments.
     */
    public void setComments(String value) { this.get(PropertyName.COMMENTS).fromString(value); }

    /**
     * Gets the category of the document.
     *
     * @return The category of the document.
     */
    public String getCategory() { return this.get(PropertyName.CATEGORY).toString(); }
    /**
     * Sets the category of the document.
     *
     * @param value The category of the document.
     */
    public void setCategory(String value) { this.get(PropertyName.CATEGORY).fromString(value); }

    /**
     * Gets the company property.
     *
     * @return The company property.
     */
    public String getCompany() { return this.get(PropertyName.COMPANY).toString(); }
    /**
     * Sets the company property.
     *
     * @param value The company property.
     */
    public void setCompany(String value) { this.get(PropertyName.COMPANY).fromString(value); }

    /// <summary>
    /// Gets or sets date of the document creation in UTC.
    /// </summary>
    /// <remarks>
    /// <para>For documents originated from RTF format this property returns local time of the author's machine at the moment of document creation.</para>
    /// <para>Aspose.Words does not update this property.</para>
    /// </remarks>
    //JAVA: property accessor is internalized
	DateTime getCreatedTimeInternal() { return this.get(PropertyName.CREATE_TIME).toDateTimeInternal(); }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Gets date of the document creation in UTC.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * For documents originated from RTF format this property returns local time of the author's machine at the moment of document creation.
	 * </p>
	 * <p>
	 * Aspose.Words does not update this property.
	 * </p>
	 * </p>
	 *
	 * @return Date of the document creation in UTC.
	 */
	public java.util.Date getCreatedTime() { return DateTime.toJava(getCreatedTimeInternal()); }
    //JAVA: property accessor is internalized
	void setCreatedTimeInternal(DateTime value) { this.get(PropertyName.CREATE_TIME).fromDateTime(value); }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Sets date of the document creation in UTC.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * For documents originated from RTF format this property returns local time of the author's machine at the moment of document creation.
	 * </p>
	 * <p>
	 * Aspose.Words does not update this property.
	 * </p>
	 * </p>
	 *
	 * @param value Date of the document creation in UTC.
	 */
	public void setCreatedTime(java.util.Date value) { setCreatedTimeInternal(DateTime.fromJava(value)); }

    /**
     * Specifies the base string used for evaluating relative hyperlinks in this document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not use this property.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getHyperlinkBase() { return this.get(PropertyName.HYPERLINK_BASE).toString(); }
    /**
     * Specifies the base string used for evaluating relative hyperlinks in this document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not use this property.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setHyperlinkBase(String value) { this.get(PropertyName.HYPERLINK_BASE).fromString(value); }

    /**
     * Gets the document keywords.
     *
     * @return The document keywords.
     */
    public String getKeywords() { return this.get(PropertyName.KEYWORDS).toString(); }
    /**
     * Sets the document keywords.
     *
     * @param value The document keywords.
     */
    public void setKeywords(String value) { this.get(PropertyName.KEYWORDS).fromString(value); }

    /// <summary>
    /// Gets or sets the date when the document was last printed in UTC.
    /// </summary>
    /// <remarks>
    /// <para>For documents originated from RTF format this property returns the local time of last print operation.</para>
    /// <para>If the document was never printed, this property will return DateTime.MinValue.</para>
    ///
    /// <para>Aspose.Words does not update this property.</para>
    /// </remarks>
    //JAVA: property accessor is internalized
	DateTime getLastPrintedInternal() { return this.get(PropertyName.LAST_PRINTED).toDateTimeInternal(); }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Gets the date when the document was last printed in UTC.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * For documents originated from RTF format this property returns the local time of last print operation.
	 * </p>
	 * <p>
	 * If the document was never printed, this property will return DateTime.MinValue.
	 * </p>
	 * <p>
	 * Aspose.Words does not update this property.
	 * </p>
	 * </p>
	 *
	 * @return The date when the document was last printed in UTC.
	 */
	public java.util.Date getLastPrinted() { return DateTime.toJava(getLastPrintedInternal()); }
    //JAVA: property accessor is internalized
	void setLastPrintedInternal(DateTime value) { this.get(PropertyName.LAST_PRINTED).fromDateTime(value); }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Sets the date when the document was last printed in UTC.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * For documents originated from RTF format this property returns the local time of last print operation.
	 * </p>
	 * <p>
	 * If the document was never printed, this property will return DateTime.MinValue.
	 * </p>
	 * <p>
	 * Aspose.Words does not update this property.
	 * </p>
	 * </p>
	 *
	 * @param value The date when the document was last printed in UTC.
	 */
	public void setLastPrinted(java.util.Date value) { setLastPrintedInternal(DateTime.fromJava(value)); }

    /**
     * Gets the name of the last author.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @return The name of the last author.
     */
    public String getLastSavedBy() { return this.get(PropertyName.LAST_SAVED_BY).toString(); }
    /**
     * Sets the name of the last author.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @param value The name of the last author.
     */
    public void setLastSavedBy(String value) { this.get(PropertyName.LAST_SAVED_BY).fromString(value); }

    /// <summary>
    /// Gets or sets the time of the last save in UTC.
    /// </summary>
    /// <remarks>
    /// <para>For documents originated from RTF format this property returns the local time of last save operation.</para>
    /// <para>Aspose.Words does not update this property.</para>
    /// </remarks>
    //JAVA: property accessor is internalized
	DateTime getLastSavedTimeInternal() { return this.get(PropertyName.LAST_SAVED_TIME).toDateTimeInternal(); }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Gets the time of the last save in UTC.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * For documents originated from RTF format this property returns the local time of last save operation.
	 * </p>
	 * <p>
	 * Aspose.Words does not update this property.
	 * </p>
	 * </p>
	 *
	 * @return The time of the last save in UTC.
	 */
	public java.util.Date getLastSavedTime() { return DateTime.toJava(getLastSavedTimeInternal()); }
    //JAVA: property accessor is internalized
	void setLastSavedTimeInternal(DateTime value) { this.get(PropertyName.LAST_SAVED_TIME).fromDateTime(value); }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Sets the time of the last save in UTC.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * For documents originated from RTF format this property returns the local time of last save operation.
	 * </p>
	 * <p>
	 * Aspose.Words does not update this property.
	 * </p>
	 * </p>
	 *
	 * @param value The time of the last save in UTC.
	 */
	public void setLastSavedTime(java.util.Date value) { setLastSavedTimeInternal(DateTime.fromJava(value)); }

    /**
     * Represents an estimate of the number of lines in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getLines() { return this.get(PropertyName.LINES).toInt(); }
    /**
     * Represents an estimate of the number of lines in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setLines(int value) { this.get(PropertyName.LINES).fromInt(value); }

    /**
     * Indicates whether hyperlinks in a document are up-to-date.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getLinksUpToDate() { return this.get(PropertyName.LINKS_UP_TO_DATE).toBool(); }
    /**
     * Indicates whether hyperlinks in a document are up-to-date.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setLinksUpToDate(boolean value) { this.get(PropertyName.LINKS_UP_TO_DATE).fromBool(value); }

    /**
     * Indicates whether document thumbnail is cropped or scaled to fit the display.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getScaleCrop() { return this.get(PropertyName.SCALE_CROP).toBool(); }

    /**
     * Indicates whether the document is a shared document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getSharedDocument() { return this.get(PropertyName.SHARED_DOC).toBool(); }

    /**
     * Indicates whether hyperlinks in a document were changed.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getHyperlinksChanged() { return this.get(PropertyName.HYPERLINKS_CHANGED).toBool(); }

    /**
     * Gets the manager property.
     *
     * @return The manager property.
     */
    public String getManager() { return this.get(PropertyName.MANAGER).toString(); }
    /**
     * Sets the manager property.
     *
     * @param value The manager property.
     */
    public void setManager(String value) { this.get(PropertyName.MANAGER).fromString(value); }

    /**
     * Gets the name of the application.
     *
     * @return The name of the application.
     */
    public String getNameOfApplication() { return this.get(PropertyName.NAME_OF_APPLICATION).toString(); }
    /**
     * Sets the name of the application.
     *
     * @param value The name of the application.
     */
    public void setNameOfApplication(String value) { this.get(PropertyName.NAME_OF_APPLICATION).fromString(value); }

    /**
     * Represents an estimate of the number of pages in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words FOSS never updates this property.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getPages() { return this.get(PropertyName.PAGES).toInt(); }
    /**
     * Represents an estimate of the number of pages in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words FOSS never updates this property.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setPages(int value) { this.get(PropertyName.PAGES).fromInt(value); }

    /**
     * Represents an estimate of the number of paragraphs in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getParagraphs() { return this.get(PropertyName.PARAGRAPHS).toInt(); }
    /**
     * Represents an estimate of the number of paragraphs in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setParagraphs(int value) { this.get(PropertyName.PARAGRAPHS).fromInt(value); }

    /**
     * Gets the document revision number.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @return The document revision number.
     */
    public int getRevisionNumber() { return this.get(PropertyName.REVISION_NUMBER).toInt(); }
    /**
     * Sets the document revision number.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @param value The document revision number.
     */
    public void setRevisionNumber(int value) { this.get(PropertyName.REVISION_NUMBER).fromInt(value); }

    /**
     * Specifies the security level of a document as a numeric value.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Use this property for informational purposes only because Microsoft Word does not always set this property. This property is available in DOC and OOXML documents only.
     * </p>
     * <p>
     * To protect or unprotect a document use the {@link com.aspose.words.Document#protect(int, java.lang.String)} and {@link com.aspose.words.Document#unprotect()} methods.
     * </p>
     * <p>
     * Aspose.Words updates this property to a correct value before saving a document.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is a bitwise combination of {@link com.aspose.words.DocumentSecurity} constants.
     */
    public /*DocumentSecurity*/int getSecurity() { return (/*DocumentSecurity*/int)this.get(PropertyName.SECURITY).toInt(); }
    /**
     * Specifies the security level of a document as a numeric value.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Use this property for informational purposes only because Microsoft Word does not always set this property. This property is available in DOC and OOXML documents only.
     * </p>
     * <p>
     * To protect or unprotect a document use the {@link com.aspose.words.Document#protect(int, java.lang.String)} and {@link com.aspose.words.Document#unprotect()} methods.
     * </p>
     * <p>
     * Aspose.Words updates this property to a correct value before saving a document.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be a bitwise combination of {@link com.aspose.words.DocumentSecurity} constants.
     */
    public void setSecurity(/*DocumentSecurity*/int value) { this.get(PropertyName.SECURITY).fromInt((int)value); }

    /**
     * Gets the subject of the document.
     *
     * @return The subject of the document.
     */
    public String getSubject() { return this.get(PropertyName.SUBJECT).toString(); }
    /**
     * Sets the subject of the document.
     *
     * @param value The subject of the document.
     */
    public void setSubject(String value) { this.get(PropertyName.SUBJECT).fromString(value); }

    /**
     * Gets the informational name of the document template.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * In Microsoft Word, this property is for informational purposes only and usually contains only the file name of the template without the path.
     * </p>
     * <p>
     * Empty string means the document is attached to the Normal template.
     * </p>
     * <p>
     * To get or set the actual name of the attached template, use the {@link com.aspose.words.Document#getAttachedTemplate()} / {@link com.aspose.words.Document#setAttachedTemplate(java.lang.String)} property.
     * </p>
     * </p>
     *
     * @see com.aspose.words.Document#getAttachedTemplate()
     * @see com.aspose.words.Document#setAttachedTemplate(java.lang.String)
     * @return The informational name of the document template.
     */
    public String getTemplate() { return this.get(PropertyName.TEMPLATE).toString(); }
    /**
     * Sets the informational name of the document template.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * In Microsoft Word, this property is for informational purposes only and usually contains only the file name of the template without the path.
     * </p>
     * <p>
     * Empty string means the document is attached to the Normal template.
     * </p>
     * <p>
     * To get or set the actual name of the attached template, use the {@link com.aspose.words.Document#getAttachedTemplate()} / {@link com.aspose.words.Document#setAttachedTemplate(java.lang.String)} property.
     * </p>
     * </p>
     *
     * @see com.aspose.words.Document#getAttachedTemplate()
     * @see com.aspose.words.Document#setAttachedTemplate(java.lang.String)
     * @param value The informational name of the document template.
     */
    public void setTemplate(String value) { this.get(PropertyName.TEMPLATE).fromString(value); }

    /**
     * <p>
     * Gets or sets the thumbnail of the document.
     * </p>
     *
     * @throws java.lang.IllegalStateException Thrown if the image is invalid or its format is unsupported for specific format of document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * For now this property is used only when a document is being exported to ePub, it's not read from and written to other document formats.
     * </p>
     * <p>
     * Image of arbitrary format can be set to this property, but the format is checked during export.
     * </p>
     * <p>
     * Only gif, jpeg and png images can be used for ePub publication.
     * </p>
     * </p>
     * @return The corresponding {@link byte[]} value.
     */
    
    public byte[] getThumbnail() { return this.get(PropertyName.THUMBNAIL).toByteArray(); }
    
    /**
     * <p>
     * Gets or sets the thumbnail of the document.
     * </p>
     *
     * @throws java.lang.IllegalStateException Thrown if the image is invalid or its format is unsupported for specific format of document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * For now this property is used only when a document is being exported to ePub, it's not read from and written to other document formats.
     * </p>
     * <p>
     * Image of arbitrary format can be set to this property, but the format is checked during export.
     * </p>
     * <p>
     * Only gif, jpeg and png images can be used for ePub publication.
     * </p>
     * </p>
     * @param value The corresponding {@link byte[]} value.
     */
    public void setThumbnail(byte[] value) { this.get(PropertyName.THUMBNAIL).fromByteArray(value); }

    /**
     * Gets the title of the document.
     *
     * @return The title of the document.
     */
    public String getTitle() { return this.get(PropertyName.TITLE).toString(); }
    /**
     * Sets the title of the document.
     *
     * @param value The title of the document.
     */
    public void setTitle(String value) { this.get(PropertyName.TITLE).fromString(value); }

    /**
     * Gets the total editing time in minutes.
     *
     * @return The total editing time in minutes.
     */
    public int getTotalEditingTime() { return this.get(PropertyName.TOTAL_EDITING_TIME).toInt(); }
    /**
     * Sets the total editing time in minutes.
     *
     * @param value The total editing time in minutes.
     */
    public void setTotalEditingTime(int value) { this.get(PropertyName.TOTAL_EDITING_TIME).fromInt(value); }

    /**
     * Gets the content type of the document.
     *
     * @return The content type of the document.
     */
    public String getContentType() { return this.get(PropertyName.CONTENT_TYPE).toString(); }
    /**
     * Sets the content type of the document.
     *
     * @param value The content type of the document.
     */
    public void setContentType(String value) { this.get(PropertyName.CONTENT_TYPE).fromString(value); }

    /**
     * Gets the content status of the document.
     *
     * @return The content status of the document.
     */
    public String getContentStatus() { return this.get(PropertyName.CONTENT_STATUS).toString(); }
    /**
     * Sets the content status of the document.
     *
     * @param value The content status of the document.
     */
    public void setContentStatus(String value) { this.get(PropertyName.CONTENT_STATUS).fromString(value); }

    /// <summary>
    /// Sets the total editing time in minutes to the value if it is in the valid range, otherwise sets it to 0.
    /// </summary>
    void setTotalEditingTimeSafe(int value)
    {
        setTotalEditingTime(((value > 0) && (value < Integer.MAX_VALUE)) ? value : 0);
    }

    /**
     * Represents the version number of the application that created the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When a document was created by Microsoft Word, then high 16 bit represent the major version and low 16 bit represent the build number.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getVersion() { return this.get(PropertyName.VERSION).toInt(); }
    /**
     * Represents the version number of the application that created the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When a document was created by Microsoft Word, then high 16 bit represent the major version and low 16 bit represent the build number.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setVersion(int value) { this.get(PropertyName.VERSION).fromInt(value); }

    /**
     * Represents an estimate of the number of words in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getWords() { return this.get(PropertyName.WORDS).toInt(); }
    /**
     * Represents an estimate of the number of words in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setWords(int value) { this.get(PropertyName.WORDS).fromInt(value); }

    /**
     * Specifies document headings and their names.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Every heading pair occupies two elements in this array.
     * </p>
     * <p>
     * The first element of the pair is a {@link java.lang.String} and specifies the heading name. The second element of the pair is an {@link int} and specifies the count of document parts for this heading in the {@link com.aspose.words.BuiltInDocumentProperties#getTitlesOfParts()} / {@link com.aspose.words.BuiltInDocumentProperties#setTitlesOfParts(java.lang.String[])} property.
     * </p>
     * <p>
     * The total sum of counts for all heading pairs in this property must be equal to the number of elements in the {@link com.aspose.words.BuiltInDocumentProperties#getTitlesOfParts()} / {@link com.aspose.words.BuiltInDocumentProperties#setTitlesOfParts(java.lang.String[])} property.
     * </p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @see com.aspose.words.BuiltInDocumentProperties#getTitlesOfParts()
     * @see com.aspose.words.BuiltInDocumentProperties#setTitlesOfParts(java.lang.String[])
     * @return The corresponding {@link java.lang.Object[]} value.
     */
    
    public Object[] getHeadingPairs() { return (Object[])this.get(PropertyName.HEADING_PAIRS).getValueInternal(); }
    
    /**
     * Specifies document headings and their names.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Every heading pair occupies two elements in this array.
     * </p>
     * <p>
     * The first element of the pair is a {@link java.lang.String} and specifies the heading name. The second element of the pair is an {@link int} and specifies the count of document parts for this heading in the {@link com.aspose.words.BuiltInDocumentProperties#getTitlesOfParts()} / {@link com.aspose.words.BuiltInDocumentProperties#setTitlesOfParts(java.lang.String[])} property.
     * </p>
     * <p>
     * The total sum of counts for all heading pairs in this property must be equal to the number of elements in the {@link com.aspose.words.BuiltInDocumentProperties#getTitlesOfParts()} / {@link com.aspose.words.BuiltInDocumentProperties#setTitlesOfParts(java.lang.String[])} property.
     * </p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @see com.aspose.words.BuiltInDocumentProperties#getTitlesOfParts()
     * @see com.aspose.words.BuiltInDocumentProperties#setTitlesOfParts(java.lang.String[])
     * @param value The corresponding {@link java.lang.Object[]} value.
     */
    public void setHeadingPairs(Object[] value) { this.get(PropertyName.HEADING_PAIRS).setValueInternal(value); }

    /**
     * Each string in the array specifies the name of a part in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @see com.aspose.words.BuiltInDocumentProperties#getHeadingPairs()
     * @see com.aspose.words.BuiltInDocumentProperties#setHeadingPairs(java.lang.Object[])
     * @return The corresponding {@link java.lang.String[]} value.
     */
    
    public String[] getTitlesOfParts() { return (String[])this.get(PropertyName.TITLES_OF_PARTS).getValueInternal(); }
    
    /**
     * Each string in the array specifies the name of a part in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not update this property.
     * </p>
     * </p>
     *
     * @see com.aspose.words.BuiltInDocumentProperties#getHeadingPairs()
     * @see com.aspose.words.BuiltInDocumentProperties#setHeadingPairs(java.lang.Object[])
     * @param value The corresponding {@link java.lang.String[]} value.
     */
    public void setTitlesOfParts(String[] value) { this.get(PropertyName.TITLES_OF_PARTS).setValueInternal(value); }

    /// <summary>
    /// Gets a flag indicating that current document is created in MS Word 2007 or in lower version.
    /// </summary>
    boolean isWord2007OrLower()
    {
        return (("Microsoft Office Word".equals(getNameOfApplication())) || (AssemblyConstants.FAMILY.equals(getNameOfApplication()))) &&
            ((/*MsWordVersionCore*/int)(getVersion() >> 16) <= MsWordVersionCore.WORD_2007);
    }

    /// <summary>
    /// RK MS Word 2007 seems to trim spaces for string properties when saving to most
    /// of the formats (it looks like does not trim in DOC only).
    /// To make all gold ExportImport tests work (and to look more like MS Word) we trim spaces too.
    /// </summary>
    void trimSpaces()
    {
        for (DocumentProperty prop : (Iterable<DocumentProperty>) this)
        {
            switch (prop.getType())
            {
                case PropertyType.STRING:
                {
                    prop.fromString(msString.trim(prop.toString()));
                    break;
                }
                case PropertyType.STRING_ARRAY:
                {
                    String[] values = (String[])prop.getValueInternal();
                    for (int i = 0; i < values.length; i++)
                        values[i] = makeEmptyStringIfAllSpaces(values[i]);
                    break;
                }
                case PropertyType.OBJECT_ARRAY:
                {
                    Object[] values = (Object[])prop.getValueInternal();
                    for (int i = 0; i < values.length; i++)
                    {
                        if (values[i] instanceof String)
                            values[i] = makeEmptyStringIfAllSpaces((String)values[i]);
                    }
                    break;
                }
                default:
                    // Do nothing.
                    break;
            }
        }
    }

    /// <summary>
    /// Internal boolean property value setter.
    /// </summary>
    void setProperty(String propertyName, boolean value)
    {
        this.get(propertyName).fromBool(value);
    }

    private static String makeEmptyStringIfAllSpaces(String value)
    {
        for (int i = 0; i < value.length(); i++)
        {
            if (value.charAt(i) != ' ')
                return value;
        }
        return "";
    }

    /*override*/ DocumentPropertyCollection create()
    {
        return new BuiltInDocumentProperties();
    }

    // Pending hyperlinks. See _PID_HLINKS property.
    Hlinks Hlinks;

    /// <summary>
    /// Stores pairs of "old" property names (used by Aspose.Words early versions) and "new" property names (used by MS Word).
    /// Case-insensitive.
    /// </summary>
    private static /*final*/ StringToStringDictionary G_OLD_NAME_TO_NEW_NAME;
    /// <summary>
    /// Stores names of all known built in properties and their data types.
    /// Case-insensitive.
    /// </summary>
    private static /*final*/ StringToIntDictionary G_NAME_TO_PROPERTY_TYPE;

    /// <summary>
    /// Static ctor.
    /// </summary>
    static/* BuiltInDocumentProperties()*/
    {
        G_OLD_NAME_TO_NEW_NAME = new StringToStringDictionary(false);
        G_OLD_NAME_TO_NEW_NAME.add("Last Author", PropertyName.LAST_SAVED_BY);
        G_OLD_NAME_TO_NEW_NAME.add("Revision Number", PropertyName.REVISION_NUMBER);
        G_OLD_NAME_TO_NEW_NAME.add("Total Editing Time", PropertyName.TOTAL_EDITING_TIME);
        G_OLD_NAME_TO_NEW_NAME.add("Last Print Date", PropertyName.LAST_PRINTED);
        G_OLD_NAME_TO_NEW_NAME.add("Creation Date", PropertyName.CREATE_TIME);
        G_OLD_NAME_TO_NEW_NAME.add("Last Save Time", PropertyName.LAST_SAVED_TIME);
        G_OLD_NAME_TO_NEW_NAME.add("Number of Pages", PropertyName.PAGES);
        G_OLD_NAME_TO_NEW_NAME.add("Number of Words", PropertyName.WORDS);
        G_OLD_NAME_TO_NEW_NAME.add("Number of Characters", PropertyName.CHARACTERS);
        G_OLD_NAME_TO_NEW_NAME.add("Application Name", PropertyName.NAME_OF_APPLICATION);
        G_OLD_NAME_TO_NEW_NAME.add("Number of Bytes", PropertyName.BYTES);
        G_OLD_NAME_TO_NEW_NAME.add("Number of Lines", PropertyName.LINES);
        G_OLD_NAME_TO_NEW_NAME.add("Number of Paragraphs", PropertyName.PARAGRAPHS);

        G_NAME_TO_PROPERTY_TYPE = new StringToIntDictionary(false);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.TITLE, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.SUBJECT, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.AUTHOR, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.KEYWORDS, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.COMMENTS, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.TEMPLATE, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.LAST_SAVED_BY, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.REVISION_NUMBER, (int)PropertyType.NUMBER);    // This is string in OLE storage, but int in the model.
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.TOTAL_EDITING_TIME, (int)PropertyType.NUMBER);  // This is date time in OLE storage, but int minutes in the model.
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.LAST_PRINTED, (int)PropertyType.DATE_TIME);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.CREATE_TIME, (int)PropertyType.DATE_TIME);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.LAST_SAVED_TIME, (int)PropertyType.DATE_TIME);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.PAGES, (int)PropertyType.NUMBER);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.WORDS, (int)PropertyType.NUMBER);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.CHARACTERS, (int)PropertyType.NUMBER);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.SECURITY, (int)PropertyType.NUMBER);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.NAME_OF_APPLICATION, (int)PropertyType.STRING);

        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.CATEGORY, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.BYTES, (int)PropertyType.NUMBER);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.LINES, (int)PropertyType.NUMBER);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.PARAGRAPHS, (int)PropertyType.NUMBER);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.HEADING_PAIRS, (int)PropertyType.OBJECT_ARRAY);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.TITLES_OF_PARTS, (int)PropertyType.STRING_ARRAY);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.MANAGER, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.COMPANY, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.LINKS_UP_TO_DATE, (int)PropertyType.BOOLEAN);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.SCALE_CROP, (int)PropertyType.BOOLEAN);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.SHARED_DOC, (int)PropertyType.BOOLEAN);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.HYPERLINKS_CHANGED, (int)PropertyType.BOOLEAN);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.CHARACTERS_WITH_SPACES, (int)PropertyType.NUMBER);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.HYPERLINK_BASE, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.VERSION, (int)PropertyType.NUMBER);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.CONTENT_STATUS, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.CONTENT_TYPE, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.DOC_VERSION, (int)PropertyType.STRING);
        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.LANGUAGE, (int)PropertyType.STRING);

        G_NAME_TO_PROPERTY_TYPE.add(PropertyName.THUMBNAIL, (int)PropertyType.BYTE_ARRAY);
    }
}

