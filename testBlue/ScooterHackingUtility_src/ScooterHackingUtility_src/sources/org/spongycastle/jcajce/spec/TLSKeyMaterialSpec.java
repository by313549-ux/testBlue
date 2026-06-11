package org.spongycastle.jcajce.spec;

import java.security.spec.KeySpec;
import v6.a;

/* loaded from: classes.dex */
public class TLSKeyMaterialSpec implements KeySpec {
    public static final String KEY_EXPANSION = "key expansion";
    public static final String MASTER_SECRET = "master secret";
    private final String label;
    private final int length;
    private final byte[] secret;
    private final byte[] seed;

    public TLSKeyMaterialSpec(byte[] bArr, String str, int i8, byte[]... bArr2) {
        this.secret = a.e(bArr);
        this.label = str;
        this.length = i8;
        this.seed = a.o(bArr2);
    }

    public String getLabel() {
        return this.label;
    }

    public int getLength() {
        return this.length;
    }

    public byte[] getSecret() {
        return a.e(this.secret);
    }

    public byte[] getSeed() {
        return a.e(this.seed);
    }
}
