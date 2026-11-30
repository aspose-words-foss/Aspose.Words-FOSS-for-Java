package com.aspose.words;

import com.aspose.ms.System.Security.Cryptography.X509Certificates.X509Certificate2;

import java.security.cert.X509Certificate;

/**
 * An X.509 certificate together with its private key, loaded from a PKCS#12 (.pfx) file.
 * It stands where the .NET API has <code>X509Certificate2</code>;
 * {@link #getJavaCertificateInfo()} gives the certificate as a standard <code>java.security.cert.X509Certificate</code>.
 */
public class X509Certificate2Wrapper
{
    public X509Certificate2Wrapper(String fileName, String password)
    {
        mCertificate = new X509Certificate2(fileName, password);
    }

    private X509Certificate2Wrapper(X509Certificate2 certificate2)
    {
        mCertificate = certificate2;
    }

    X509Certificate2 getInternal()
    {
        return mCertificate;
    }

    static X509Certificate2 fromJava(X509Certificate2Wrapper certificate)
    {
        return certificate.getInternal();
    }

    static X509Certificate2Wrapper toJava(X509Certificate2 certificate2)
    {
        return new X509Certificate2Wrapper(certificate2);
    }

    /**
     * Returns the certificate as a <code>java.security.cert.X509Certificate</code>, for its subject, issuer,
     * validity dates and other standard fields.
     */
    public X509Certificate getJavaCertificateInfo()
    {
        return mCertificate.getJavaCertificate();
    }

    // real X509Certificate2 that wrapped by this class.
    private X509Certificate2 mCertificate;
}
