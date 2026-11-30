// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 17/11/2020 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * The comparison expression.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-fields/">
 * Working with Fields
 * </a>
 *  documentation article.
 * </p>
 */
public final class ComparisonExpression
{
    ComparisonExpression(String leftExpression, String comparisonOperator, String rightExpression)
    {
        mLeftExpression = leftExpression;
        mComparisonOperator = comparisonOperator;
        mRightExpression = rightExpression;
    }

    /**
     * Gets the left expression.
     *
     * @return The left expression.
     */
    public String getLeftExpression() { return mLeftExpression; };

    private  String mLeftExpression;

    /**
     * Gets the comparison operator.
     *
     * @return The comparison operator.
     */
    public String getComparisonOperator() { return mComparisonOperator; };

    private  String mComparisonOperator;

    /**
     * Gets the right expression.
     *
     * @return The right expression.
     */
    public String getRightExpression() { return mRightExpression; };

    private  String mRightExpression;
}

