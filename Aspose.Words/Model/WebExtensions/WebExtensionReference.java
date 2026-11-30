// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 09/10/2019 by Dmitry Sokolov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Represents the reference to a web extension. The reference is used to identify the provider location and version of the extension.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/work-with-office-add-ins/">
 * Work with Office Add-ins
 * </a>
 *  documentation article.
 * </p>
 */
public class WebExtensionReference
{
    /**
     * Identifier associated with the web extension within a catalog provider.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getId() { return mId; };
    /**
     * Identifier associated with the web extension within a catalog provider.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setId(String value) { mId = value; };

    private String mId;

    /**
     * Specifies the version of the web extension.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getVersion() { return mVersion; };
    /**
     * Specifies the version of the web extension.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setVersion(String value) { mVersion = value; };

    private String mVersion;

    /**
     * Specifies the instance of the marketplace where the web extension is stored.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getStore() { return mStore; };
    /**
     * Specifies the instance of the marketplace where the web extension is stored.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setStore(String value) { mStore = value; };

    private String mStore;

    /**
     * Specifies the type of marketplace.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.WebExtensionStoreType} constants.
     */
    public /*WebExtensionStoreType*/int getStoreType() { return mStoreType; };
    /**
     * Specifies the type of marketplace.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.WebExtensionStoreType} constants.
     */
    public void setStoreType(/*WebExtensionStoreType*/int value) { mStoreType = value; };

    private /*WebExtensionStoreType*/int mStoreType;
}

