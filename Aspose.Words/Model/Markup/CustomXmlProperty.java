// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 18/01/2008 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;

/**
 * Represents a single custom XML attribute or a smart tag property.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-content-control-sdt/">
 * Structured Document Tags or Content Control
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
 * Used as an item of a {@link com.aspose.words.CustomXmlPropertyCollection} collection.
 * </p>
 * </p>
 */
public class CustomXmlProperty implements Cloneable
{
    /**
     * Initializes a new instance of this class.
     *
     * @param name The name of the property. Cannot be {@code null}.
     * @param uri The namespace URI of the property. Cannot be {@code null}.
     * @param value The value of the property. Cannot be {@code null}.
     */
    public CustomXmlProperty(String name, String uri, String value)
    {
        ArgumentUtil.checkNotNull(name, "name");
        mName = name;

        setUri(uri);
        setValue(value);
    }

    /**
     * Specifies the name of the custom XML attribute or smart tag property.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * <p>
     * Default is empty string.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getName() { return mName; }

    /**
     * Gets the namespace URI of the custom XML attribute or smart tag property.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * <p>
     * Default is empty string.
     * </p>
     * </p>
     *
     * @return The namespace URI of the custom XML attribute or smart tag property.
     */
    public String getUri() { return mUri; }
    /**
     * Sets the namespace URI of the custom XML attribute or smart tag property.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * <p>
     * Default is empty string.
     * </p>
     * </p>
     *
     * @param value The namespace URI of the custom XML attribute or smart tag property.
     */
    public void setUri(String value)
    {
        ArgumentUtil.checkNotNull(value, "uri");
        mUri = value;
    }

    /**
     * Gets the value of the custom XML attribute or smart tag property.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * <p>
     * Default is empty string.
     * </p>
     * </p>
     *
     * @return The value of the custom XML attribute or smart tag property.
     */
    public String getValue() { return mValue; }
    /**
     * Sets the value of the custom XML attribute or smart tag property.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * <p>
     * Default is empty string.
     * </p>
     * </p>
     *
     * @param value The value of the custom XML attribute or smart tag property.
     */
    public void setValue(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mValue = value;
    }

    /// <summary>
    /// Makes a deep clone of this object.
    /// </summary>
    CustomXmlProperty deepClone()
    {
        // Shallow copy is actually enough because all fields are strings.
        return (CustomXmlProperty)memberwiseClone();            
    }

    private /*final*/ String mName;
    private String mUri;
    private String mValue;

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

