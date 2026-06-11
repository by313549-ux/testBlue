package org.spongycastle.crypto.params;

import org.spongycastle.crypto.DerivationParameters;
import v6.a;

/* loaded from: classes.dex */
public final class KDFFeedbackParameters implements DerivationParameters {
    private static final int UNUSED_R = -1;
    private final byte[] fixedInputData;
    private final byte[] iv;
    private final byte[] ki;

    /* renamed from: r  reason: collision with root package name */
    private final int f9277r;
    private final boolean useCounter;

    private KDFFeedbackParameters(byte[] bArr, byte[] bArr2, byte[] bArr3, int i8, boolean z7) {
        if (bArr != null) {
            this.ki = a.e(bArr);
            if (bArr3 == null) {
                this.fixedInputData = new byte[0];
            } else {
                this.fixedInputData = a.e(bArr3);
            }
            this.f9277r = i8;
            if (bArr2 == null) {
                this.iv = new byte[0];
            } else {
                this.iv = a.e(bArr2);
            }
            this.useCounter = z7;
            return;
        }
        throw new IllegalArgumentException("A KDF requires Ki (a seed) as input");
    }

    public static KDFFeedbackParameters createWithCounter(byte[] bArr, byte[] bArr2, byte[] bArr3, int i8) {
        if (i8 == 8 || i8 == 16 || i8 == 24 || i8 == 32) {
            return new KDFFeedbackParameters(bArr, bArr2, bArr3, i8, true);
        }
        throw new IllegalArgumentException("Length of counter should be 8, 16, 24 or 32");
    }

    public static KDFFeedbackParameters createWithoutCounter(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return new KDFFeedbackParameters(bArr, bArr2, bArr3, UNUSED_R, false);
    }

    public byte[] getFixedInputData() {
        return a.e(this.fixedInputData);
    }

    public byte[] getIV() {
        return this.iv;
    }

    public byte[] getKI() {
        return this.ki;
    }

    public int getR() {
        return this.f9277r;
    }

    public boolean useCounter() {
        return this.useCounter;
    }
}
