// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 14/08/2009 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Implements the NEXTIF field.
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
 * Compares the values designated by the expressions {@link com.aspose.words.FieldNextIf#getLeftExpression()} / {@link com.aspose.words.FieldNextIf#setLeftExpression(java.lang.String)} and {@link com.aspose.words.FieldNextIf#getRightExpression()} / {@link com.aspose.words.FieldNextIf#setRightExpression(java.lang.String)} in comparison using the operator designated by {@link com.aspose.words.FieldNextIf#getComparisonOperator()} / {@link com.aspose.words.FieldNextIf#setComparisonOperator(java.lang.String)}. If the comparison is true, the next data record is merged into the current merge document. (Merge fields that follow the NEXTIF in the main document are replaced by values from the next data record rather than the current data record.) If the comparison is false, the next data record is merged into a new merge document.
 * </p>
 */
public class FieldNextIf extends Field
{
    /*override*/ FieldUpdateAction updateCore() throws Exception
    {
        return MergeFieldUtil.updateRuleField(this, "«Next Record If»");
    }

    Constant getExpressionResult() throws Exception
    {
        FieldCodeComparison fieldCode = new FieldCodeComparison(getFieldCodeCache());
        return ComparisonEvaluator.evaluate(this, fieldCode);
    }

    /**
     * Gets the left part of the comparison expression.
     *
     * @return The left part of the comparison expression.
     */
    public String getLeftExpression() { return getFieldCodeCache().getArgumentAsString(LEFT_EXPRESSION_ARGUMENT_INDEX, false); }
    /**
     * Sets the left part of the comparison expression.
     *
     * @param value The left part of the comparison expression.
     */
    public void setLeftExpression(String value) throws Exception { getFieldCodeCache().setArgument(LEFT_EXPRESSION_ARGUMENT_INDEX, value); }

    /**
     * Gets the comparison operator.
     *
     * @return The comparison operator.
     */
    public String getComparisonOperator() { return getFieldCodeCache().getArgumentAsString(COMPARISON_OPERATOR_ARGUMENT_INDEX); }
    /**
     * Sets the comparison operator.
     *
     * @param value The comparison operator.
     */
    public void setComparisonOperator(String value) throws Exception { getFieldCodeCache().setArgument(COMPARISON_OPERATOR_ARGUMENT_INDEX, value); }

    /**
     * Gets the right part of the comparison expression.
     *
     * @return The right part of the comparison expression.
     */
    public String getRightExpression() { return getFieldCodeCache().getArgumentAsString(RIGHT_EXPRESSION_ARGUMENT_INDEX, false); }
    /**
     * Sets the right part of the comparison expression.
     *
     * @param value The right part of the comparison expression.
     */
    public void setRightExpression(String value) throws Exception { getFieldCodeCache().setArgument(RIGHT_EXPRESSION_ARGUMENT_INDEX, value); }

    private static final int LEFT_EXPRESSION_ARGUMENT_INDEX = 0;
    private static final int COMPARISON_OPERATOR_ARGUMENT_INDEX = 1;
    private static final int RIGHT_EXPRESSION_ARGUMENT_INDEX = 2;
}

