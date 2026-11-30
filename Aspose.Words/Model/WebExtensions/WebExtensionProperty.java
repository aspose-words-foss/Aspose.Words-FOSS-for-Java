// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 09/10/2019 by Dmitry Sokolov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Specifies a web extension custom property.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/work-with-office-add-ins/">
 * Work with Office Add-ins
 * </a>
 *  documentation article.
 * </p>
 */
public class WebExtensionProperty
{
    /// <summary>
    /// Hide default ctr.
    /// </summary>
    WebExtensionProperty() { }

    /**
     * Creates web extension custom property with specified name and value.
     *
     * @param name Property name.
     * @param value Property value.
     */
    public WebExtensionProperty(String name, String value)
    {
        setName(name);
        setValue(value);
    }

    /**
     * Specifies a custom property name
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getName() { return mName; };
    /**
     * Specifies a custom property name
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setName(String value) { mName = value; };

    private String mName;

    /**
     * Specifies a custom property value.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getValue() { return mValue; };
    /**
     * Specifies a custom property value.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setValue(String value) { mValue = value; };

    private String mValue;
}

