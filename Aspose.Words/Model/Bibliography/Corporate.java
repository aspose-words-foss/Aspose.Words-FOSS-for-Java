// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 08/06/2023 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Represents a corporate (an organization) bibliography source contributor.
 */
public final class Corporate extends Contributor
{
    /**
     * Initialize a new instance of the {@link com.aspose.words.Corporate} class.
     *
     * @param name The name of an organization.
     */
    public Corporate(String name)
    {
        setName(name);
    }

    /**
     * Gets the name of an organization.
     *
     * @return The name of an organization.
     */
    public String getName() { return mName; };
    /**
     * Sets the name of an organization.
     *
     * @param value The name of an organization.
     */
    public void setName(String value) { mName = value; };

    private String mName;

    /*override*/ Contributor deepClone()
    {
        return new Corporate(getName());
    }
}

