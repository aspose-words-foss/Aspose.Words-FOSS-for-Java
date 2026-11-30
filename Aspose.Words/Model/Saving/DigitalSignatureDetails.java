// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 01/12/2023 by Ilya Navrotskiy

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Contains details for signing a document with a digital signature.
 */
public class DigitalSignatureDetails
{
    /**
     * Initializes a new instance of {@link com.aspose.words.DigitalSignatureDetails} class.
     *
     * @param certificateHolder A certificate holder which contains the certificate itself.
     * @param signOptions Signature options to use for signing a document.
     */
    public DigitalSignatureDetails(CertificateHolder certificateHolder, SignOptions signOptions)
    {
        setCertificateHolder(certificateHolder);
        setSignOptions(signOptions);
    }

    /// <summary>
    /// Gets <see cref="DigitalSignature"/> object corresponded to this signature details.
    /// Can be <c>null</c>, in case of <see cref="CertificateHolder"/> is <c>null</c>.
    /// </summary>
    DigitalSignature getDigitalSignature()
    {
        if (getCertificateHolder() == null)
            return null;

        DigitalSignature signature = new DigitalSignature(getCertificateHolder());

        if (getSignOptions() != null)
            getSignOptions().applyTo(signature);

        return signature;
    }

    /**
     * Gets a {@link com.aspose.words.DigitalSignatureDetails#getCertificateHolder()} / {@link com.aspose.words.DigitalSignatureDetails#setCertificateHolder(com.aspose.words.CertificateHolder)} object that contains the certificate used to sign a document.
     *
     * @return A {@link com.aspose.words.DigitalSignatureDetails#getCertificateHolder()} / {@link com.aspose.words.DigitalSignatureDetails#setCertificateHolder(com.aspose.words.CertificateHolder)} object that contains the certificate used to sign a document.
     */
    public CertificateHolder getCertificateHolder() { return mCertificateHolder; };
    /**
     * Sets a {@link com.aspose.words.DigitalSignatureDetails#getCertificateHolder()} / {@link com.aspose.words.DigitalSignatureDetails#setCertificateHolder(com.aspose.words.CertificateHolder)} object that contains the certificate used to sign a document.
     *
     * @param value A {@link com.aspose.words.DigitalSignatureDetails#getCertificateHolder()} / {@link com.aspose.words.DigitalSignatureDetails#setCertificateHolder(com.aspose.words.CertificateHolder)} object that contains the certificate used to sign a document.
     */
    public void setCertificateHolder(CertificateHolder value) { mCertificateHolder = value; };

    private CertificateHolder mCertificateHolder;

    /**
     * Gets a {@link com.aspose.words.DigitalSignatureDetails#getSignOptions()} / {@link com.aspose.words.DigitalSignatureDetails#setSignOptions(com.aspose.words.SignOptions)} object used to sign a document.
     *
     * @return A {@link com.aspose.words.DigitalSignatureDetails#getSignOptions()} / {@link com.aspose.words.DigitalSignatureDetails#setSignOptions(com.aspose.words.SignOptions)} object used to sign a document.
     */
    public SignOptions getSignOptions() { return mSignOptions; };
    /**
     * Sets a {@link com.aspose.words.DigitalSignatureDetails#getSignOptions()} / {@link com.aspose.words.DigitalSignatureDetails#setSignOptions(com.aspose.words.SignOptions)} object used to sign a document.
     *
     * @param value A {@link com.aspose.words.DigitalSignatureDetails#getSignOptions()} / {@link com.aspose.words.DigitalSignatureDetails#setSignOptions(com.aspose.words.SignOptions)} object used to sign a document.
     */
    public void setSignOptions(SignOptions value) { mSignOptions = value; };

    private SignOptions mSignOptions;
}

