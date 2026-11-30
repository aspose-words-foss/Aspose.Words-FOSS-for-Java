// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 18/07/2017 by Ilya Navrotskiy

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.DateTime;
import com.aspose.ms.System.Guid;


/**
 * Allows to specify options for document signing.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-digital-signatures/">
 * Work with Digital Signatures
 * </a>
 *  documentation article.
 * </p>
 */
public class SignOptions
{
    /// <summary>
    /// Applies all properties to the <paramref name="signature"/>.
    /// </summary>
    void applyTo(DigitalSignature signature)
    {
        signature.setComments(getComments());
        signature.setSignTime(getSignTimeInternal());
        signature.setSetupId(getSignatureLineIdInternal());
        signature.setImageBytes(getSignatureLineImage());
        signature.setProviderId(getProviderIdInternal());
        signature.setXmlDsigLevel(getXmlDsigLevel());
    }

    /**
     * Specifies comments on the digital signature. Default value is <b>empty string</b>.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getComments() { return mComments; }
    /**
     * Specifies comments on the digital signature. Default value is <b>empty string</b>.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setComments(String value) { mComments = value; }

    /// <summary>
    /// The date of signing.
    /// Default value is <b>current time</b><ms> (<see cref="DateTime.Now"/>)</ms><cpp> (<see cref="DateTime.Now"/>)</cpp>
    /// </summary>
    //JAVA: property accessor is internalized
	DateTime getSignTimeInternal() { return mSignTime; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * The date of signing. Default value is <b>current time</b>
	 *
	 * @return The corresponding {@link java.util.Date} value.
	 */
	public java.util.Date getSignTime() { return DateTime.toJava(getSignTimeInternal()); }
    //JAVA: property accessor is internalized
	void setSignTimeInternal(DateTime value) { mSignTime = value; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * The date of signing. Default value is <b>current time</b>
	 *
	 * @param value The corresponding {@link java.util.Date} value.
	 */
	public void setSignTime(java.util.Date value) { setSignTimeInternal(DateTime.fromJava(value)); }

    /// <summary>
    /// Signature line identifier.
    /// Default value is <b>Empty (all zeroes) Guid</b>.
    /// </summary>
    /// <remarks>
    /// When set, it associates <see cref="SignatureLine"/> with corresponding <see cref="DigitalSignature"/>.
    /// </remarks>
    //JAVA: property accessor is internalized
	Guid getSignatureLineIdInternal() { return mSignatureLineId; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Signature line identifier. Default value is <b>Empty (all zeroes) Guid</b>.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * When set, it associates {@link com.aspose.words.SignatureLine} with corresponding {@link com.aspose.words.DigitalSignature}.
	 * </p>
	 *
	 * @return The corresponding {@link java.util.UUID} value.
	 */
	public java.util.UUID getSignatureLineId() { return Guid.toJava(getSignatureLineIdInternal()); }
    //JAVA: property accessor is internalized
	void setSignatureLineIdInternal(Guid value) { mSignatureLineId = value; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Signature line identifier. Default value is <b>Empty (all zeroes) Guid</b>.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * When set, it associates {@link com.aspose.words.SignatureLine} with corresponding {@link com.aspose.words.DigitalSignature}.
	 * </p>
	 *
	 * @param value The corresponding {@link java.util.UUID} value.
	 */
	public void setSignatureLineId(java.util.UUID value) { setSignatureLineIdInternal(Guid.fromJava(value)); }

    /**
     * The image that will be shown in associated {@link com.aspose.words.SignatureLine}. Default value is {@code null}.
     *
     * @return The corresponding {@link byte[]} value.
     */
    
    public byte[] getSignatureLineImage() { return mSignatureLineImage; }
    
    /**
     * The image that will be shown in associated {@link com.aspose.words.SignatureLine}. Default value is {@code null}.
     *
     * @param value The corresponding {@link byte[]} value.
     */
    public void setSignatureLineImage(byte[] value) { mSignatureLineImage = value; }

    /**
     * The password to decrypt source document. Default value is <b>empty string</b>.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If OOXML document is encrypted, you should provide decryption password to decrypt source document before it will be signed. This is not required for documents in binary DOC format.
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getDecryptionPassword() { return mDecryptionPassword; }
    /**
     * The password to decrypt source document. Default value is <b>empty string</b>.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If OOXML document is encrypted, you should provide decryption password to decrypt source document before it will be signed. This is not required for documents in binary DOC format.
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setDecryptionPassword(String value) { mDecryptionPassword = value; }

    /// <summary>
    /// Specifies the class ID of the signature provider.
    /// Default value is <b>Empty (all zeroes) Guid</b>.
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
	Guid getProviderIdInternal() { return mProviderId; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Specifies the class ID of the signature provider. Default value is <b>Empty (all zeroes) Guid</b>.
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
	 * @return The corresponding {@link java.util.UUID} value.
	 */
	public java.util.UUID getProviderId() { return Guid.toJava(getProviderIdInternal()); }
    //JAVA: property accessor is internalized
	void setProviderIdInternal(Guid value) { mProviderId = value; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Specifies the class ID of the signature provider. Default value is <b>Empty (all zeroes) Guid</b>.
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
	 * @param value The corresponding {@link java.util.UUID} value.
	 */
	public void setProviderId(java.util.UUID value) { setProviderIdInternal(Guid.fromJava(value)); }

    /**
     * Specifies the level of a digital signature based on XML-DSig standard. The default value is {@link com.aspose.words.XmlDsigLevel#XML_D_SIG}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Different levels of XAdES signatures can be created starting from Office 2010.
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.XmlDsigLevel} constants.
     */
    public /*XmlDsigLevel*/int getXmlDsigLevel() { return mXmlDsigLevel; };
    /**
     * Specifies the level of a digital signature based on XML-DSig standard. The default value is {@link com.aspose.words.XmlDsigLevel#XML_D_SIG}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Different levels of XAdES signatures can be created starting from Office 2010.
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.XmlDsigLevel} constants.
     */
    public void setXmlDsigLevel(/*XmlDsigLevel*/int value) { mXmlDsigLevel = value; };

    private /*XmlDsigLevel*/int mXmlDsigLevel;

    private String mComments = "";
    private DateTime mSignTime = DateTime.getNow();
    private Guid mSignatureLineId = Guid.Empty;
    private Guid mProviderId = Guid.Empty;
    private byte[] mSignatureLineImage;
    private String mDecryptionPassword = "";
}

