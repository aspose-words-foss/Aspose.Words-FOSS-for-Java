// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 17/11/2020 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * The comparison evaluation result.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-fields/">
 * Working with Fields
 * </a>
 *  documentation article.
 * </p>
 */
public final class ComparisonEvaluationResult
{
    /**
     * Creates a comparison evaluation result.
     */
    public ComparisonEvaluationResult(boolean result)
    {
        mResult = result;
    }

    /**
     * Creates a failed comparison evaluation result with the corresponding error message.
     */
    public ComparisonEvaluationResult(String errorMessage)
    {
        mErrorMessage = errorMessage;
    }

    /**
     * Gets the comparison evaluation result.
     *
     * @return The comparison evaluation result.
     */
    public boolean getResult() { return mResult; };

    private  boolean mResult;

    /**
     * Gets the failed comparison evaluation result's error message.
     *
     * @return The failed comparison evaluation result's error message.
     */
    public String getErrorMessage() { return mErrorMessage; };

    private  String mErrorMessage;
}

