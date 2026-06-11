package org.spongycastle.jcajce.spec;

import javax.crypto.spec.IvParameterSpec;
import v6.a;

/* loaded from: classes.dex */
public class AEADParameterSpec extends IvParameterSpec {
    private final byte[] associatedData;
    private final int macSizeInBits;

    public AEADParameterSpec(byte[] bArr, int i8) {
        this(bArr, i8, null);
    }

    public AEADParameterSpec(byte[] bArr, int i8, byte[] bArr2) {
        super(bArr);
        this.macSizeInBits = i8;
        this.associatedData = a.e(bArr2);
    }

    public byte[] getAssociatedData() {
        return a.e(this.associatedData);
    }

    public int getMacSizeInBits() {
        return this.macSizeInBits;
    }

    public byte[] getNonce() {
        return getIV();
    }
}
