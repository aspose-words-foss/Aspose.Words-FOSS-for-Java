// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 18/06/2011 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Provides information about the current product name and version.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/generator-or-producer-name-included-in-output-documents/">
 * Generator or Producer Name Included in Output Documents
 * </a>
 *  documentation article.
 * </p>
 */
public /*static*/ class BuildVersionInfo
{
	/* Simulation of static class by using private constructor */
	private BuildVersionInfo()
	{}

    /**
     * Gets the full name of the product.
     *
     * @return The full name of the product.
     */
    public static String getProduct()
    {
        return AssemblyConstants.PRODUCT;
    }

    /**
     * Gets the product version.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The product version is in the "Major.Minor.Hotfix.0" format.
     * </p>
     * </p>
     *
     * @return The product version.
     */
    public static String getVersion() { return AssemblyConstants.VERSION; }
}

