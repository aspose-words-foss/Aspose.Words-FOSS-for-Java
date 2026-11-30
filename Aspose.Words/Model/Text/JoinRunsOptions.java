// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 17/02/2026 by Vadim Saltykov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Provides configuration flags for the join runs operation.
 */
public class JoinRunsOptions
{
    /**
     * True indicates that the spacing attributes of all runs will be ignored when joining runs with same formatting.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is False.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getIgnoreSpacing() { return mIgnoreSpacing; };
    /**
     * True indicates that the spacing attributes of all runs will be ignored when joining runs with same formatting.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is False.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setIgnoreSpacing(boolean value) { mIgnoreSpacing = value; };

    private boolean mIgnoreSpacing;

    /**
     * True indicates that the redundant attributes of all runs will be ignored when joining runs with same formatting.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Redundant attributes are those attributes that do not affect the run with the given text content. The default value is False.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getIgnoreRedundant() { return mIgnoreRedundant; };
    /**
     * True indicates that the redundant attributes of all runs will be ignored when joining runs with same formatting.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Redundant attributes are those attributes that do not affect the run with the given text content. The default value is False.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setIgnoreRedundant(boolean value) { mIgnoreRedundant = value; };

    private boolean mIgnoreRedundant;

    /**
     * True indicates that the insignificant attributes of all runs will be ignored when joining runs with same formatting.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Insignificant attributes are those attributes that do not have a noticeable effect on the formatting of a run with the given text content. The default value is False.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getIgnoreInsignificant() { return mIgnoreInsignificant; };
    /**
     * True indicates that the insignificant attributes of all runs will be ignored when joining runs with same formatting.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Insignificant attributes are those attributes that do not have a noticeable effect on the formatting of a run with the given text content. The default value is False.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setIgnoreInsignificant(boolean value) { mIgnoreInsignificant = value; };

    private boolean mIgnoreInsignificant;
}

