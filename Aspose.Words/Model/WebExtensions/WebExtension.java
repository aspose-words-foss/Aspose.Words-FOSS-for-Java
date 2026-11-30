// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 09/10/2019 by Dmitry Sokolov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Represents a web extension object.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/work-with-office-add-ins/">
 * Work with Office Add-ins
 * </a>
 *  documentation article.
 * </p>
 */
public class WebExtension
{
    // Hide ctr.
    WebExtension() { }

    /**
     * Uniquely identifies the web extension instance in the current document.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getId() { return mId; };
    /**
     * Uniquely identifies the web extension instance in the current document.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setId(String value) { mId = value; };

    private String mId;

    /**
     * Specifies whether the user can interact with the web extension or not.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isFrozen() { return mIsFrozen; };
    /**
     * Specifies whether the user can interact with the web extension or not.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void isFrozen(boolean value) { mIsFrozen = value; };

    private boolean mIsFrozen;

    /**
     * Specifies the primary reference to an web extension.
     *
     * @return The corresponding {@link com.aspose.words.WebExtensionReference} value.
     */
    public WebExtensionReference getReference() { return mReference; }

    /**
     * Specifies a list of web extension bindings.
     *
     * @return The corresponding {@link com.aspose.words.WebExtensionBindingCollection} value.
     */
    public WebExtensionBindingCollection getBindings() { return mBindings; }

    /**
     * Specifies alternate references to a web extension.
     *
     * @return The corresponding {@link com.aspose.words.WebExtensionReferenceCollection} value.
     */
    public WebExtensionReferenceCollection getAlternateReferences() { return mAlternateReferences; }

    /**
     * Represents a set of web extension custom properties.
     *
     * @return The corresponding {@link com.aspose.words.WebExtensionPropertyCollection} value.
     */
    public WebExtensionPropertyCollection getProperties() { return mProperties; }

    /// <summary>
    /// Specifies a static image used to render the contents of the application for Office when it is not active.
    /// </summary>
    DmlBlip getSnapshot() { return mSnapshot;  }
    void setSnapshot(DmlBlip value) { mSnapshot = value; }

    private DmlBlip mSnapshot;
    private /*final*/ WebExtensionReference mReference = new WebExtensionReference();
    private /*final*/ WebExtensionBindingCollection mBindings = new WebExtensionBindingCollection();
    private /*final*/ WebExtensionPropertyCollection mProperties = new WebExtensionPropertyCollection();
    private /*final*/ WebExtensionReferenceCollection mAlternateReferences = new WebExtensionReferenceCollection();
}

