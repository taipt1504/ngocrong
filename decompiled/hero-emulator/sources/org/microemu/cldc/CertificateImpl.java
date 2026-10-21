package org.microemu.cldc;

import emu.cK968;
import java.security.cert.X509Certificate;
import javax.microedition.pki.Certificate;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/CertificateImpl.class */
public class CertificateImpl implements Certificate {
    public /* synthetic */ X509Certificate a;

    public CertificateImpl(X509Certificate llIIllIlllIlIlI) {
        this.a = llIIllIlllIlIlI;
    }

    @Override // javax.microedition.pki.Certificate
    public String getSigAlgName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getSigAlgName();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.pki.Certificate
    public String getIssuer() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getIssuerDN().getName();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.pki.Certificate
    public String getVersion() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return Integer.toString(this.a.getVersion());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.pki.Certificate
    public long getNotBefore() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getNotBefore().getTime();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.pki.Certificate
    public String getSerialNumber() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getSerialNumber().toString();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.pki.Certificate
    public String getType() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getType();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.pki.Certificate
    public String getSubject() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getSubjectDN().getName();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.pki.Certificate
    public long getNotAfter() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getNotAfter().getTime();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
