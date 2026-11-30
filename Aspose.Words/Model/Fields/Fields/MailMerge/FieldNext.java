// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 14/08/2009 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Implements the NEXT field.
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
 * Merges the next data record into the current resulting merged document, rather than starting a new merged document.
 * </p>
 */
public class FieldNext extends Field
{
    /*override*/ FieldUpdateAction updateCore() throws Exception
    {
        return MergeFieldUtil.updateRuleField(this, "«Next Record»");
    }
}

