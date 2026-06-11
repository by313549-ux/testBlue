package org.spongycastle.crypto.params;

import v6.a;

/* loaded from: classes.dex */
public class DSAValidationParameters {
    private int counter;
    private byte[] seed;
    private int usageIndex;

    public DSAValidationParameters(byte[] bArr, int i8) {
        this(bArr, i8, -1);
    }

    public DSAValidationParameters(byte[] bArr, int i8, int i9) {
        this.seed = bArr;
        this.counter = i8;
        this.usageIndex = i9;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAValidationParameters)) {
            return false;
        }
        DSAValidationParameters dSAValidationParameters = (DSAValidationParameters) obj;
        if (dSAValidationParameters.counter != this.counter) {
            return false;
        }
        return a.a(this.seed, dSAValidationParameters.seed);
    }

    public int getCounter() {
        return this.counter;
    }

    public byte[] getSeed() {
        return this.seed;
    }

    public int getUsageIndex() {
        return this.usageIndex;
    }

    public int hashCode() {
        return this.counter ^ a.w(this.seed);
    }
}
