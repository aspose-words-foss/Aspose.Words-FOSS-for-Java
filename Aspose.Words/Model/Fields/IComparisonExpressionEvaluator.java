// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 17/11/2020 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * When implemented, allows to override default comparison expressions evaluation for the {@link com.aspose.words.FieldIf} and {@link com.aspose.words.FieldCompare} fields.
 *
 * @see com.aspose.words.FieldOptions#getComparisonExpressionEvaluator()
 * @see com.aspose.words.FieldOptions#setComparisonExpressionEvaluator(com.aspose.words.IComparisonExpressionEvaluator)
 */
public interface IComparisonExpressionEvaluator
{
    /**
     * Evaluates comparison expression.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The implementation should return {@code null} to indicate that the default evaluation should be performed.
     * </p>
     */
    public ComparisonEvaluationResult evaluate(Field field, ComparisonExpression expression);
}

