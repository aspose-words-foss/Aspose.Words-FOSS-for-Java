// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 25/08/2011 by Kamimura Andrey

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Provides data for the {@link com.aspose.words.IResourceLoadingCallback#resourceLoading(com.aspose.words.ResourceLoadingArgs)} method.
 */
public class ResourceLoadingArgs
{
    /// <summary>
    /// Internal ctor.
    /// </summary>
    /// <param name="absoluteUri">Absolute URI of the resource. Aspose.Words uses it to download the resource by default.</param>
    /// <param name="originalUri">Original URI of the resource as specified in imported document.</param>
    /// <param name="resourceType">Type of resource.</param>
    ResourceLoadingArgs(String absoluteUri, String originalUri, /*ResourceType*/int resourceType)
    {
        mOriginalUri = originalUri;
        mResourceType = resourceType;
        setUri(absoluteUri);
    }

    /**
     * Type of resource.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.ResourceType} constants.
     */
    public /*ResourceType*/int getResourceType() { return mResourceType; };

    private /*ResourceType*/int mResourceType;

    /**
     * <p>
     * URI of the resource which is used for downloading if {@link com.aspose.words.IResourceLoadingCallback#resourceLoading(com.aspose.words.ResourceLoadingArgs)} returns {@link com.aspose.words.ResourceLoadingAction#DEFAULT}.
     * </p>
     * <p>
     * Initially it's set to absolute URI of the resource, but user can redefine it to any value.
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getUri() { return mUri; };
    /**
     * <p>
     * URI of the resource which is used for downloading if {@link com.aspose.words.IResourceLoadingCallback#resourceLoading(com.aspose.words.ResourceLoadingArgs)} returns {@link com.aspose.words.ResourceLoadingAction#DEFAULT}.
     * </p>
     * <p>
     * Initially it's set to absolute URI of the resource, but user can redefine it to any value.
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setUri(String value) { mUri = value; };

    private String mUri;

    /**
     * Original URI of the resource as specified in imported document.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getOriginalUri() { return mOriginalUri; };

    private  String mOriginalUri;

    /**
     * Sets user provided data of the resource which is used if {@link com.aspose.words.IResourceLoadingCallback#resourceLoading(com.aspose.words.ResourceLoadingArgs)} returns {@link com.aspose.words.ResourceLoadingAction#USER_PROVIDED}.
     */
    public void setData(byte[] data)
    {
        mData = data;
    }

    /// <summary>
    /// Returns user provided data of the resource.
    /// </summary>
    byte[] getData()
    {
        return mData;
    }

    /// <summary>
    /// Returns <c>true</c> if data is empty.
    /// </summary>
    boolean isDataEmpty() { return (mData == null) || (mData.length == 0); }

    private byte[] mData;
}

