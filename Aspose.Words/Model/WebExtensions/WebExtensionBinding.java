// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 09/10/2019 by Dmitry Sokolov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Specifies a binding relationship between a web extension and the data in the document.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/work-with-office-add-ins/">
 * Work with Office Add-ins
 * </a>
 *  documentation article.
 * </p>
 */
public class WebExtensionBinding
{
    /// <summary>
    /// Hide default ctr.
    /// </summary>
    WebExtensionBinding() { }

    /**
     * Creates web extension binding with specified parameters.
     *
     * @param id Binding identifier.
     * @param bindingType Binding type. The value must be one of {@link com.aspose.words.WebExtensionBindingType} constants.
     * @param appRef Binding key used to map the binding entry in this list with the bound data in the document.
     */
    public WebExtensionBinding(String id, /*WebExtensionBindingType*/int bindingType, String appRef)
    {
        setId(id);
        setAppRef(appRef);
        setBindingType(bindingType);
    }

    /**
     * Specifies the binding identifier.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getId() { return mId; };
    /**
     * Specifies the binding identifier.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setId(String value) { mId = value; };

    private String mId;

    /**
     * Specifies the binding type.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.WebExtensionBindingType} constants.
     */
    public /*WebExtensionBindingType*/int getBindingType() { return mBindingType; };
    /**
     * Specifies the binding type.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.WebExtensionBindingType} constants.
     */
    public void setBindingType(/*WebExtensionBindingType*/int value) { mBindingType = value; };

    private /*WebExtensionBindingType*/int mBindingType;

    /**
     * Specifies the binding key used to map the binding entry in this list with the bound data in the document.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getAppRef() { return mAppRef; };
    /**
     * Specifies the binding key used to map the binding entry in this list with the bound data in the document.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setAppRef(String value) { mAppRef = value; };

    private String mAppRef;
}

