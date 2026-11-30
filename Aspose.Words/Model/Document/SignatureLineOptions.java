// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 20/12/2015 by Alexander Zhiltsov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Allows to specify options for signature line being inserted. Used in {@link com.aspose.words.DocumentBuilder}.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-digital-signatures/">
 * Work with Digital Signatures
 * </a>
 *  documentation article.
 * </p>
 */
public class SignatureLineOptions
{
    /**
     * Gets suggested signer of the signature line. Default value for this property is <b>empty string</b>.
     *
     * @return Suggested signer of the signature line.
     */
    public String getSigner() { return mSigner; }
    /**
     * Sets suggested signer of the signature line. Default value for this property is <b>empty string</b>.
     *
     * @param value Suggested signer of the signature line.
     */
    public void setSigner(String value) { mSigner = value; }

    /**
     * Gets suggested signer's title. Default value for this property is <b>empty string</b>.
     *
     * @return Suggested signer's title.
     */
    public String getSignerTitle() { return mSignerTitle; }
    /**
     * Sets suggested signer's title. Default value for this property is <b>empty string</b>.
     *
     * @param value Suggested signer's title.
     */
    public void setSignerTitle(String value) { mSignerTitle = value; }

    /**
     * Gets suggested signer's e-mail address. Default value for this property is <b>empty string</b>.
     *
     * @return Suggested signer's e-mail address.
     */
    public String getEmail() { return mEmail; }
    /**
     * Sets suggested signer's e-mail address. Default value for this property is <b>empty string</b>.
     *
     * @param value Suggested signer's e-mail address.
     */
    public void setEmail(String value) { mEmail = value; }

    /**
     * Gets a value indicating that default instructions is shown in the Sign dialog. Default value for this property is {@code true}.
     *
     * @return A value indicating that default instructions is shown in the Sign dialog.
     */
    public boolean getDefaultInstructions() { return mDefaultInstructions; }
    /**
     * Sets a value indicating that default instructions is shown in the Sign dialog. Default value for this property is {@code true}.
     *
     * @param value A value indicating that default instructions is shown in the Sign dialog.
     */
    public void setDefaultInstructions(boolean value)
    {
        mDefaultInstructions = value;
        if (value)
            mInstructions = "";
    }

    /**
     * Gets instructions to the signer that are displayed on signing the signature line. Default value for this property is <b>empty string</b>.
     *
     * @return Instructions to the signer that are displayed on signing the signature line.
     */
    public String getInstructions() { return mInstructions; }
    /**
     * Sets instructions to the signer that are displayed on signing the signature line. Default value for this property is <b>empty string</b>.
     *
     * @param value Instructions to the signer that are displayed on signing the signature line.
     */
    public void setInstructions(String value) { mInstructions = value; }

    /**
     * Gets a value indicating that the signer can add comments in the Sign dialog. Default value for this property is {@code false}.
     *
     * @return A value indicating that the signer can add comments in the Sign dialog.
     */
    public boolean getAllowComments() { return mAllowComments; }
    /**
     * Sets a value indicating that the signer can add comments in the Sign dialog. Default value for this property is {@code false}.
     *
     * @param value A value indicating that the signer can add comments in the Sign dialog.
     */
    public void setAllowComments(boolean value) { mAllowComments = value; }

    /**
     * Gets a value indicating that sign date is shown in the signature line. Default value for this property is {@code true}.
     *
     * @return A value indicating that sign date is shown in the signature line.
     */
    public boolean getShowDate() { return mShowDate; }
    /**
     * Sets a value indicating that sign date is shown in the signature line. Default value for this property is {@code true}.
     *
     * @param value A value indicating that sign date is shown in the signature line.
     */
    public void setShowDate(boolean value) { mShowDate = value; }

    private String mSigner = "";
    private String mSignerTitle = "";
    private String mEmail = "";
    private boolean mDefaultInstructions = true;
    private String mInstructions = "";
    private boolean mAllowComments;
    private boolean mShowDate = true;
}

