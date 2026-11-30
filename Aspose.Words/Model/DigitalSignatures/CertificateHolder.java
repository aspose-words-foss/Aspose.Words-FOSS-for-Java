// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 30/11/2014 by Konstantin Sidorenko

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Security.Cryptography.X509Certificates.X509Certificate2;
import com.aspose.CertificateHolderInternal;



/**
 * Represents a holder of <b>X509Certificate2</b> instance.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-digital-signatures/">
 * Work with Digital Signatures
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * <p>
 * {@link com.aspose.words.CertificateHolder} can be created by static factory methods only. It contains an instance of <b>X509Certificate2</b> which is used to introduce private, public keys and certificate chains into the system. <b>X509Certificate2</b> as parameters.
 * </p>
 * </p>
 */
public class CertificateHolder
{

    /// <summary>
    /// Returns the instance of <java><b>X509Certificate2Wrapper</b> that holds </java><b>X509Certificate2</b> which holds private, public keys and certificate chain.
    /// </summary>
    /// <returns><see cref="X509Certificate2"/>
    /// <cpp><see cref="X509Certificate2"/></cpp> instance</returns>
    //JAVA: property accessor is internalized
	X509Certificate2 getCertificateInternal() { return mCertificateHolder != null ? mCertificateHolder.getCertificateNative() : null; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Returns the instance of <b>X509Certificate2Wrapper</b> that holds <b>X509Certificate2</b> which holds private, public keys and certificate chain.
	 *
	 * @return {@link X509Certificate2Wrapper} instance
	 */
	public com.aspose.words.X509Certificate2Wrapper getCertificate() { return X509Certificate2Wrapper.toJava(getCertificateInternal()); }

    /**
     * Creates {@link com.aspose.words.CertificateHolder} object using byte array of PKCS12 store and its password.
     *
     * @throws java.security.InvalidParameterException Thrown if {@code certBytes} is {@code null}
     * @throws java.security.InvalidParameterException Thrown if {@code password} is {@code null}
     * @throws java.lang.SecurityException Thrown if PKCS12 store contains no aliases
     * @throws java.io.IOException Thrown if there is wrong password or corrupted file.
     * @param certBytes A byte array that contains data from an X.509 certificate.
     * @param password The password required to access the X.509 certificate data.
     * @return An instance of {@link com.aspose.words.CertificateHolder}
     */
    public static CertificateHolder create(byte[] certBytes, String password) throws Exception
    {
        return new CertificateHolder(CertificateHolderInternal.create(certBytes, password));
    }

    /**
     * Creates {@link com.aspose.words.CertificateHolder} object using path to PKCS12 store and its password.
     *
     * @throws java.security.InvalidParameterException Thrown if {@code fileName} is {@code null}
     * @throws java.security.InvalidParameterException Thrown if {@code password} is {@code null}
     * @throws java.lang.SecurityException Thrown if PKCS12 store contains no aliases
     * @throws java.io.IOException Thrown if there is wrong password or corrupted file.
     * @param fileName The name of a certificate file.
     * @param password The password required to access the X.509 certificate data.
     * @return An instance of {@link com.aspose.words.CertificateHolder}
     */
    public static CertificateHolder create(String fileName, String password) throws Exception
    {
        return new CertificateHolder(CertificateHolderInternal.create(fileName, password));
    }

    /**
     * Creates {@link com.aspose.words.CertificateHolder} object using path to PKCS12 store, its password and the alias by using which private key and certificate will be found.
     *
     * @throws java.security.InvalidParameterException Thrown if {@code fileName} is {@code null}
     * @throws java.security.InvalidParameterException Thrown if {@code password} is {@code null}
     * @throws java.lang.SecurityException Thrown if PKCS12 store contains no aliases
     * @throws java.io.IOException Thrown if there is wrong password or corrupted file.
     * @throws java.lang.SecurityException Thrown if there is no private key with the given alias
     * @param fileName The name of a certificate file.
     * @param password The password required to access the X.509 certificate data.
     * @param alias The associated alias for a certificate and its private key
     * @return An instance of {@link com.aspose.words.CertificateHolder}
     */
    public static CertificateHolder create(String fileName, String password, String alias) throws Exception
    {
        return new CertificateHolder(CertificateHolderInternal.create(fileName, password, alias));
    }

    /// <summary>
    /// Converts CertificateHolder to <see cref="CertificateHolderInternal"/> for internal use.
    /// </summary>
    CertificateHolderInternal toInternal()
    {
        return mCertificateHolder;
    }

    /// <summary>
    /// Internal constructor.
    /// </summary>
    CertificateHolder(CertificateHolderInternal holderInternal)
    {
        mCertificateHolder = holderInternal;
    }

    private /*final*/ CertificateHolderInternal mCertificateHolder;
}

