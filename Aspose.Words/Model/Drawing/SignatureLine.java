// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 22/05/2012 by Alexey Morozov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.StringUtil;
import com.aspose.ms.System.Guid;
import com.aspose.ms.System.msString;


// AM. There is one possible threat now. Word provides rendered images for both valid and invalid signature line states.
// It seems to be OK to use them as is but consider following scenario:
// Hacker injected valid image instead of invalid image into digital signature.
// Digital signature is violated of course and it will be shown in both MS Word and Aspose.Words.
// But what if user just renders such document to PDF (or any format which not support digital signatures)?
// Render engine gets SignatureLine.ImageBytesInvalid (but it is changed by hacker!),
// prints out this image and output PDF looks like valid document.
//
// The only way to avoid this situation is to render valid/invalid images by render engine and do not use Word prepared images.
// We need to get Shape.ImageData.ImageBytes as template (placeholder) and render either
// user selected signature DigitalSiagnture.ImageBytes in case signature line is valid or
// some picture that indicates that signature line is invalid.

/**
 * Provides access to signature line properties.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-digital-signatures/">
 * Work with Digital Signatures
 * </a>
 *  documentation article.
 * </p>
 */
public class SignatureLine
{
    SignatureLine(Shape parent)
    {
        mParent = parent;

        String sigSetupId = (String)mParent.getDirectShapeAttrInternal(ShapeAttr.SIG_SETUP_ID);
        if (!StringUtil.hasChars(sigSetupId))
            mParent.setShapeAttrInternal(ShapeAttr.SIG_SETUP_ID, Guid.newGuid().toString("B").toUpperCase());

        // The value {00000000-0000-0000-0000-000000000000} is Word reserved for default signature provider:
        // https://msdn.microsoft.com/en-us/library/ff531802(v=office.12).aspx
        String providerId = (String)mParent.getDirectShapeAttrInternal(ShapeAttr.SIG_SETUP_PROV_ID);
        if (!StringUtil.hasChars(providerId))
            mParent.setShapeAttrInternal(ShapeAttr.SIG_SETUP_PROV_ID, "{00000000-0000-0000-0000-000000000000}");
    }

     /// <summary>
    /// Generates new signature line image and places it into the shape.
    /// </summary>
    void updateShapeImage()
    {
    }

    /**
     * Gets suggested signer of the signature line. Default value for this property is <b>empty string</b>.
     *
     * @return Suggested signer of the signature line.
     */
    public String getSigner()
    {
        String result = (String)mParent.getDirectShapeAttrInternal(ShapeAttr.SIG_SETUP_SUGG_SIGNER);
        return (result != null) ? result : "";
    }
    /**
     * Sets suggested signer of the signature line. Default value for this property is <b>empty string</b>.
     *
     * @param value Suggested signer of the signature line.
     */
    public void setSigner(String value)
    {
        if (!msString.equals(getSigner(), value))
        {
            if (StringUtil.hasChars(value))
                mParent.setShapeAttrInternal(ShapeAttr.SIG_SETUP_SUGG_SIGNER, value);
            else
                mParent.removeShapeAttrInternal(ShapeAttr.SIG_SETUP_SUGG_SIGNER);
            updateShapeImage();
        }
    }

    /**
     * Gets suggested signer's title (for example, Manager). Default value for this property is <b>empty string</b>.
     *
     * @return Suggested signer's title (for example, Manager).
     */
    public String getSignerTitle()
    {
        String result = (String)mParent.getDirectShapeAttrInternal(ShapeAttr.SIG_SETUP_SUGG_SIGNER_2);
        return (result != null) ? result : "";
    }
    /**
     * Sets suggested signer's title (for example, Manager). Default value for this property is <b>empty string</b>.
     *
     * @param value Suggested signer's title (for example, Manager).
     */
    public void setSignerTitle(String value)
    {
        if (!msString.equals(getSignerTitle(), value))
        {
            if (StringUtil.hasChars(value))
                mParent.setShapeAttrInternal(ShapeAttr.SIG_SETUP_SUGG_SIGNER_2, value);
            else
                mParent.removeShapeAttrInternal(ShapeAttr.SIG_SETUP_SUGG_SIGNER_2);
            updateShapeImage();
        }
    }

    /**
     * Gets suggested signer's e-mail address. Default value for this property is <b>empty string</b>.
     *
     * @return Suggested signer's e-mail address.
     */
    public String getEmail()
    {
        String result = (String)mParent.getDirectShapeAttrInternal(ShapeAttr.SIG_SETUP_SUGG_SIGNER_EMAIL);
        return (result != null) ? result : "";
    }
    /**
     * Sets suggested signer's e-mail address. Default value for this property is <b>empty string</b>.
     *
     * @param value Suggested signer's e-mail address.
     */
    public void setEmail(String value)
    {
        if (StringUtil.hasChars(value))
            mParent.setShapeAttrInternal(ShapeAttr.SIG_SETUP_SUGG_SIGNER_EMAIL, value);
        else
            mParent.removeShapeAttrInternal(ShapeAttr.SIG_SETUP_SUGG_SIGNER_EMAIL);
    }

    /**
     * Gets a value indicating that default instructions is shown in the Sign dialog. Default value for this property is {@code true}.
     *
     * @return A value indicating that default instructions is shown in the Sign dialog.
     */
    public boolean getDefaultInstructions() { return !(/*boolean*/Boolean)mParent.fetchShapeAttrInternal(ShapeAttr.SIG_SETUP_SIGN_INST_SET); }
    /**
     * Sets a value indicating that default instructions is shown in the Sign dialog. Default value for this property is {@code true}.
     *
     * @param value A value indicating that default instructions is shown in the Sign dialog.
     */
    public void setDefaultInstructions(boolean value)
    {
        mParent.setShapeAttrInternal(ShapeAttr.SIG_SETUP_SIGN_INST_SET, !value);
        if (value)
            mParent.removeShapeAttrInternal(ShapeAttr.SIG_SETUP_SIGN_INST);
    }

    /**
     * Gets instructions to the signer that are displayed on signing the signature line. This property is ignored if {@link com.aspose.words.SignatureLine#getDefaultInstructions()} / {@link com.aspose.words.SignatureLine#setDefaultInstructions(boolean)} is set. Default value for this property is <b>empty string</b>.
     *
     * @return Instructions to the signer that are displayed on signing the signature line.
     */
    public String getInstructions()
    {
        String result = (String)mParent.getDirectShapeAttrInternal(ShapeAttr.SIG_SETUP_SIGN_INST);
        return (result != null) ? result : "";
    }
    /**
     * Sets instructions to the signer that are displayed on signing the signature line. This property is ignored if {@link com.aspose.words.SignatureLine#getDefaultInstructions()} / {@link com.aspose.words.SignatureLine#setDefaultInstructions(boolean)} is set. Default value for this property is <b>empty string</b>.
     *
     * @param value Instructions to the signer that are displayed on signing the signature line.
     */
    public void setInstructions(String value)
    {
        if (StringUtil.hasChars(value))
            mParent.setShapeAttrInternal(ShapeAttr.SIG_SETUP_SIGN_INST, value);
        else
            mParent.removeShapeAttrInternal(ShapeAttr.SIG_SETUP_SIGN_INST);
    }

    /**
     * Gets a value indicating that the signer can add comments in the Sign dialog. Default value for this property is {@code false}.
     *
     * @return A value indicating that the signer can add comments in the Sign dialog.
     */
    public boolean getAllowComments() { return (/*boolean*/Boolean)mParent.fetchShapeAttrInternal(ShapeAttr.SIG_SETUP_ALLOW_COMMENTS); }
    /**
     * Sets a value indicating that the signer can add comments in the Sign dialog. Default value for this property is {@code false}.
     *
     * @param value A value indicating that the signer can add comments in the Sign dialog.
     */
    public void setAllowComments(boolean value) { mParent.setShapeAttrInternal(ShapeAttr.SIG_SETUP_ALLOW_COMMENTS, value); }

    /**
     * Gets a value indicating that sign date is shown in the signature line. Default value for this property is {@code true}.
     *
     * @return A value indicating that sign date is shown in the signature line.
     */
    public boolean getShowDate() { return (/*boolean*/Boolean)mParent.fetchShapeAttrInternal(ShapeAttr.SIG_SETUP_SHOW_SIGN_DATE); }
    /**
     * Sets a value indicating that sign date is shown in the signature line. Default value for this property is {@code true}.
     *
     * @param value A value indicating that sign date is shown in the signature line.
     */
    public void setShowDate(boolean value) { mParent.setShapeAttrInternal(ShapeAttr.SIG_SETUP_SHOW_SIGN_DATE, value); }

    /// <summary>
    /// Gets or sets identifier for this signature line.
    /// <p>This identifier can be associated with a digital signature, when signing document using <see cref="DigitalSignatureUtil"/>.
    /// This value must be unique and by default it is randomly generated new Guid
    /// <ms> (<see cref="Guid.NewGuid"/>)</ms>
    /// <cpp> (<see cref="Guid.NewGuid"/>)</cpp>.</p>
    /// </summary>
    //JAVA: property accessor is internalized
	Guid getIdInternal()
    {
        String sigSetupId = (String)mParent.getDirectShapeAttrInternal(ShapeAttr.SIG_SETUP_ID);
        return new Guid(sigSetupId);
    }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Gets identifier for this signature line.
	 * <p>
	 * This identifier can be associated with a digital signature, when signing document using {@link com.aspose.words.DigitalSignatureUtil}. This value must be unique and by default it is randomly generated new Guid.
	 * </p>
	 *
	 * @return Identifier for this signature line.
	 */
	public java.util.UUID getId() { return Guid.toJava(getIdInternal()); }
    //JAVA: property accessor is internalized
	void setIdInternal(Guid value)
    {
        mParent.setShapeAttrInternal(ShapeAttr.SIG_SETUP_ID, value.toString("B").toUpperCase());
    }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Sets identifier for this signature line.
	 * <p>
	 * This identifier can be associated with a digital signature, when signing document using {@link com.aspose.words.DigitalSignatureUtil}. This value must be unique and by default it is randomly generated new Guid.
	 * </p>
	 *
	 * @param value Identifier for this signature line.
	 */
	public void setId(java.util.UUID value) { setIdInternal(Guid.fromJava(value)); }

    /// <summary>
    /// Gets or sets signature provider identifier for this signature line.
    /// Default value is "{00000000-0000-0000-0000-000000000000}".
    /// </summary>
    /// <remarks>
    /// <para>The cryptographic service provider (CSP) is an independent software module that actually performs
    /// cryptography algorithms for authentication, encoding, and encryption. MS Office reserves the value
    /// of {00000000-0000-0000-0000-000000000000} for its default signature provider.</para>
    /// <para>The GUID of the additionally installed provider should be obtained from the documentation shipped with the provider.</para>
    /// <para>In addition, all the installed cryptographic providers are enumerated in windows registry.
    /// It can be found in the following path: HKLM\SOFTWARE\Microsoft\Cryptography\Defaults\Provider.
    /// There is a key name "CP Service UUID" which corresponds to a GUID of signature provider.</para>
    /// </remarks>
    //JAVA: property accessor is internalized
	Guid getProviderIdInternal()
    {
        String sigSetupProvId = (String)mParent.getDirectShapeAttrInternal(ShapeAttr.SIG_SETUP_PROV_ID);
        return new Guid(sigSetupProvId);
    }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Gets signature provider identifier for this signature line. Default value is "{00000000-0000-0000-0000-000000000000}".
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * The cryptographic service provider (CSP) is an independent software module that actually performs cryptography algorithms for authentication, encoding, and encryption. MS Office reserves the value of {00000000-0000-0000-0000-000000000000} for its default signature provider.
	 * </p>
	 * <p>
	 * The GUID of the additionally installed provider should be obtained from the documentation shipped with the provider.
	 * </p>
	 * <p>
	 * In addition, all the installed cryptographic providers are enumerated in windows registry. It can be found in the following path: HKLM\SOFTWARE\Microsoft\Cryptography\Defaults\Provider. There is a key name "CP Service UUID" which corresponds to a GUID of signature provider.
	 * </p>
	 * </p>
	 *
	 * @return Signature provider identifier for this signature line.
	 */
	public java.util.UUID getProviderId() { return Guid.toJava(getProviderIdInternal()); }
    //JAVA: property accessor is internalized
	void setProviderIdInternal(Guid value)
    {
        mParent.setShapeAttrInternal(ShapeAttr.SIG_SETUP_PROV_ID, value.toString("B").toUpperCase());
    }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Sets signature provider identifier for this signature line. Default value is "{00000000-0000-0000-0000-000000000000}".
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * The cryptographic service provider (CSP) is an independent software module that actually performs cryptography algorithms for authentication, encoding, and encryption. MS Office reserves the value of {00000000-0000-0000-0000-000000000000} for its default signature provider.
	 * </p>
	 * <p>
	 * The GUID of the additionally installed provider should be obtained from the documentation shipped with the provider.
	 * </p>
	 * <p>
	 * In addition, all the installed cryptographic providers are enumerated in windows registry. It can be found in the following path: HKLM\SOFTWARE\Microsoft\Cryptography\Defaults\Provider. There is a key name "CP Service UUID" which corresponds to a GUID of signature provider.
	 * </p>
	 * </p>
	 *
	 * @param value Signature provider identifier for this signature line.
	 */
	public void setProviderId(java.util.UUID value) { setProviderIdInternal(Guid.fromJava(value)); }

    /// <summary>
    /// Digital signature used to sign this signature line or <c>null</c> if signature line is not signed.
    /// </summary>
    /// <remarks>
    /// Don't be confused here. DigitalSignature and SignatureLine are different things.
    /// SignatureLine is just placeholder that can be signed and till it's not signed this property is null.
    /// DigitalSignature is real digital signature that signs document content and linked to this SignatureLine.
    ///
    /// AM.  I think this won't be accessed often, I didn't implement caching.
    /// </remarks>
    DigitalSignature getDigitalSignature()
    {
        Document doc = ((Document)mParent.getDocument());
        String setupId = (String)mParent.getDirectShapeAttrInternal(ShapeAttr.SIG_SETUP_ID);

        return doc.getDigitalSignatures().getBySetupId(setupId);
    }

    /**
     * Indicates that signature line is signed by digital signature.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isSigned() { return getDigitalSignature() != null; }

    /**
     * Indicates that signature line is signed by digital signature and this digital signature is valid.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isValid() { return isSigned() && getDigitalSignature().isValid(); }

    /// <summary>
    /// Returns image bytes depending on signature line state.
    /// </summary>
    byte[] getImageBytes() throws Exception
    {
        if (isValid())
        {
            // Signed and valid signature line.
            byte[] image = getDigitalSignature().getImageBytesValid();
            return image;
        }
        else if (isSigned())
        {
            throw new UnsupportedOperationException("FOSS");
        }
        else
        {
            // Not signed signature line. Return parent's image bytes.
            return mParent.getImageData().getImageBytes();
        }
    }

    /// <summary>
    /// Returns parent shape of this signature line.
    /// </summary>
    Shape getParent() { return mParent; }

    private /*final*/ Shape mParent;
}


