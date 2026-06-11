package org.spongycastle.crypto.params;

import org.spongycastle.crypto.DerivationParameters;
import v6.a;

/* loaded from: classes.dex */
public final class KDFCounterParameters implements DerivationParameters {
    private byte[] fixedInputDataCounterPrefix;
    private byte[] fixedInputDataCounterSuffix;
    private byte[] ki;

    /* renamed from: r  reason: collision with root package name */
    private int f9275r;

    public KDFCounterParameters(byte[] bArr, byte[] bArr2, int i8) {
        this(bArr, null, bArr2, i8);
    }

    public KDFCounterParameters(byte[] bArr, byte[] bArr2, byte[] bArr3, int i8) {
        if (bArr != null) {
            this.ki = a.e(bArr);
            if (bArr2 == null) {
                this.fixedInputDataCounterPrefix = new byte[0];
            } else {
                this.fixedInputDataCounterPrefix = a.e(bArr2);
            }
            if (bArr3 == null) {
                this.fixedInputDataCounterSuffix = new byte[0];
            } else {
                this.fixedInputDataCounterSuffix = a.e(bArr3);
            }
            if (i8 == 8 || i8 == 16 || i8 == 24 || i8 == 32) {
                this.f9275r = i8;
                return;
            }
            throw new IllegalArgumentException("Length of counter should be 8, 16, 24 or 32");
        }
        throw new IllegalArgumentException("A KDF requires Ki (a seed) as input");
    }

    public byte[] getFixedInputData() {
        return a.e(this.fixedInputDataCounterSuffix);
    }

    public byte[] getFixedInputDataCounterPrefix() {
        return a.e(this.fixedInputDataCounterPrefix);
    }

    public byte[] getFixedInputDataCounterSuffix() {
        return a.e(this.fixedInputDataCounterSuffix);
    }

    public byte[] getKI() {
        return this.ki;
    }

    public int getR() {
        return this.f9275r;
    }
}
