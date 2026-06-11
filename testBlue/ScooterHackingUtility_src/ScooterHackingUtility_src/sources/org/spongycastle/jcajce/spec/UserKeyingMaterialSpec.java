package org.spongycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import v6.a;

/* loaded from: classes.dex */
public class UserKeyingMaterialSpec implements AlgorithmParameterSpec {
    private final byte[] userKeyingMaterial;

    public UserKeyingMaterialSpec(byte[] bArr) {
        this.userKeyingMaterial = a.e(bArr);
    }

    public byte[] getUserKeyingMaterial() {
        return a.e(this.userKeyingMaterial);
    }
}
