// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 30/10/2011 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Implements the FORMDROPDOWN field.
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
 * Inserts a drop-down list style form field.
 * </p>
 */
public class FieldFormDropDown extends Field
{
    /*override*/ NodeRange getFakeResult() throws Exception
    {
        // MF There is no way to get layout options here.
        // The one defined at the document level could be overridden by layout (e.g. in tests)
        // So this code assumes that layout will not invoke it if IsDontWrapDropDownFormFields is True.

        // No form field - no result.
        FormField formField = getStart().getFormField();
        if (formField == null)
            return null;

        Document document = fetchDocument();
        IFieldRunPrProvider provider = new FieldFakeResultRunPrProvider(this);
        final boolean IS_RTL_EMBEDDING = false; // Be consistent with FieldFakeResultAppender.

        // FORMDROPDOWN items are always single-line.
        return FieldTextHelper.getSingleLineTextRunRangeBidiAware(formField.getResult(), document, provider, IS_RTL_EMBEDDING);
    }
}

