// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 25/04/2004 by Roman Korchagin
package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.DateTime;


/**
 * A collection of custom document properties.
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
 * Each {@link com.aspose.words.DocumentProperty} object represents a custom property of a container document.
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
public class CustomDocumentProperties extends DocumentPropertyCollection
{
    CustomDocumentProperties(Document document)
    {
        mDocument = document;
    }

    CustomDocumentProperties()
    {
    }

    /**
     * <overloads>
     * Creates a new custom document property.
     * </overloads>
     * Creates a new custom document property of the {@link com.aspose.words.PropertyType#STRING} data type.
     *
     * @param name The name of the property.
     * @param value The value of the property.
     * @return The newly created property object.
     */
    public DocumentProperty add(String name,  String value)
    {
        return super.add(name, value);
    }

    /**
     * Creates a new custom document property of the {@link com.aspose.words.PropertyType#NUMBER} data type.
     *
     * @param name The name of the property.
     * @param value The value of the property.
     * @return The newly created property object.
     */
    public DocumentProperty add(String name, int value)
    {
        return super.add(name, value);
    }

    /// <summary>
    /// Creates a new custom document property of the <see cref="PropertyType.DateTime"/> data type.
    /// </summary>
    /// <param name="name">The name of the property.</param>
    /// <param name="value">The value of the property.</param>
    /// <returns>The newly created property object.</returns>
    //JAVA: method is internalized
	DocumentProperty addInternal(String name, DateTime value)
    {
        return super.add(name, value);
    }

	//JAVA-added public wrapper for internalized method
	/**
	 * Creates a new custom document property of the {@link com.aspose.words.PropertyType#DATE_TIME} data type.
	 *
	 * @param name The name of the property.
	 * @param value The value of the property.
	 * @return The newly created property object.
	 */
	public DocumentProperty add(String name, java.util.Date value)
	{
		return addInternal(name, DateTime.fromJava(value));
	}

    /**
     * Creates a new custom document property of the {@link com.aspose.words.PropertyType#BOOLEAN} data type.
     *
     * @param name The name of the property.
     * @param value The value of the property.
     * @return The newly created property object.
     */
    public DocumentProperty add(String name, boolean value)
    {
        return super.add(name, value);
    }

    /**
     * Creates a new custom document property of the {@link com.aspose.words.PropertyType#DOUBLE} data type.
     *
     * @param name The name of the property.
     * @param value The value of the property.
     * @return The newly created property object.
     */
    public DocumentProperty add(String name, double value)
    {
        return super.add(name, value);
    }

    /**
     * Creates a new linked to content custom document property.
     *
     * @param name The name of the property.
     * @param linkSource The source of the property.
     * @return The newly created property object or {@code null} when the {@code linkSource} is invalid.
     */
    public DocumentProperty addLinkToContent(String name, String linkSource) throws Exception
    {
        String value = getLinkedContent(mDocument, linkSource);

        // MSW allows to create a linked content only for valid bookmarks.
        if (value == null)
            return null;

        DocumentProperty linkedProperty = super.add(name, value);
        linkedProperty.setLinkTarget(linkSource);

        return linkedProperty;
    }

    /*override*/ DocumentPropertyCollection create()
    {
        return new CustomDocumentProperties(mDocument);
    }

    void setDocument(Document document)
    {
        mDocument = document;
    }

    /// <summary>
    /// Gets a linked content (a bookmark text) from the document.
    /// </summary>
    private static String getLinkedContent(Document document, String linkTarget) throws Exception
    {
        Bookmark bookmark = document.getRange().getBookmarks().get(linkTarget);

        return (bookmark != null) ? bookmark.getText(true) : null;
    }

    private Document mDocument;
}

