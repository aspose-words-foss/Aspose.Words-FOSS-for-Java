// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 08/11/2011 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Implements the SUBJECT field.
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
 * Retrieves, and optionally sets, the document's subject, as recorded in the <b>Subject</b> property of the built-in document properties.
 * </p>
 */
public class FieldSubject extends Field
{
    /*override*/ FieldUpdateAction updateCore() throws Exception
    {
        return new FieldUpdateActionApplyResult(this, getResultFieldSubject(fetchDocument(), getFieldCodeCache()));
    }

    private static String getResultFieldSubject(Document document, IFieldCode fieldCode) throws Exception
    {
        BuiltInDocumentProperties properties = document.getBuiltInDocumentProperties();

        String text = fieldCode.getArgumentAsString(TEXT_ARGUMENT_INDEX);
        if (text != null)
            properties.setSubject(text);

        return properties.getSubject();
    }

    /**
     * Gets the text of the subject.
     *
     * @return The text of the subject.
     */
    public String getText() { return getFieldCodeCache().getArgumentAsString(TEXT_ARGUMENT_INDEX); }
    /**
     * Sets the text of the subject.
     *
     * @param value The text of the subject.
     */
    public void setText(String value) throws Exception { getFieldCodeCache().setArgument(TEXT_ARGUMENT_INDEX, value); }

    private static final int TEXT_ARGUMENT_INDEX = 0;

    static IFieldInfoResultProvider FieldInfoResultProvider = new SubjectInfoResultProvider();

    private static class SubjectInfoResultProvider implements IFieldInfoResultProvider
    {
        public Constant /*IFieldInfoResultProvider.*/getResult(Document document, IFieldCode fieldCode) throws Exception
        {
            return new StringConstant(getResultFieldSubject(document, fieldCode));
        }
    }
}

