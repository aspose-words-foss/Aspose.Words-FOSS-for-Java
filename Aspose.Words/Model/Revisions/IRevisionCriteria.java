// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 12/10/2023 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Implement this interface if you want to control when certain {@link com.aspose.words.Revision} should be accepted/rejected or not by the {@link com.aspose.words.RevisionCollection#accept(com.aspose.words.IRevisionCriteria)}/ {@link com.aspose.words.RevisionCollection#reject(com.aspose.words.IRevisionCriteria)} methods.
 */
public interface IRevisionCriteria
{
    /**
     * Checks whether or not specified {@code revision} matches criteria.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The method implementation should not accept/reject the revision or modify it in any way due to unexpected results.
     * </p>
     *
     * @param revision The {@link com.aspose.words.Revision} instance to match criteria.
     * @return {@code True} if the {@code revision} matches criteria, otherwise {@code False}.
     */
    public boolean isMatch(Revision revision) throws Exception;
}

