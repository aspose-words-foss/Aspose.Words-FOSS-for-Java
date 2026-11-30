// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 14/08/2009 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Implements the MERGESEQ field.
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
 * At the moment the MERGEREC and MERGESEQ fields implement the same functionality because we don't know for sure how to skip records in Aspose.Words mail merge.
 * </p>
 */
public class FieldMergeSeq extends Field
{
    /*override*/ FieldUpdateAction updateCore() throws Exception
    {
        Constant value = getUpdater().getDataProviders().getValue(this);
        if (value == null)
            return MergeFieldUtil.processUnusedField(this, "«Merge Sequence #»");

        return new FieldUpdateActionApplyResult(this, value);
    }
}

