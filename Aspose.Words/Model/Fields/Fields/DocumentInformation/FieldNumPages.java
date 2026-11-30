// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 09/11/2011 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Implements the NUMPAGES field.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-fields/">
 * Working with Fields
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * Retrieves the number of pages in the current document, as recorded in the <b>Pages</b> property of the built-in document properties.
 * </p>
 */
public class FieldNumPages extends Field
{
    // Actually updated by the layout engine.

    static IFieldInfoResultProvider FieldInfoResultProvider = new NumPagesInfoResultProvider();

    private static class NumPagesInfoResultProvider implements IFieldInfoResultProvider
    {
        public Constant /*IFieldInfoResultProvider.*/getResult(Document document, IFieldCode fieldCode)
        {
            // FOSS
            return new Int32Constant(0);
        }
    }
}

