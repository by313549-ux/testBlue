package org.spongycastle.crypto.digests;

import org.spongycastle.crypto.ExtendedDigest;
import v6.e;
import v6.g;

/* loaded from: classes.dex */
public abstract class GeneralDigest implements ExtendedDigest, e {
    private static final int BYTE_LENGTH = 64;
    private long byteCount;
    private final byte[] xBuf;
    private int xBufOff;

    /* INFO: Access modifiers changed from: protected */
    public GeneralDigest() {
        this.xBuf = new byte[4];
        this.xBufOff = 0;
    }

    /* INFO: Access modifiers changed from: protected */
    public GeneralDigest(GeneralDigest generalDigest) {
        this.xBuf = new byte[4];
        copyIn(generalDigest);
    }

    /* INFO: Access modifiers changed from: protected */
    public GeneralDigest(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        this.xBuf = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.xBufOff = g.a(bArr, 4);
        this.byteCount = g.c(bArr, 8);
    }

    @Override // v6.e
    public abstract /* synthetic */ e copy();

    /* INFO: Access modifiers changed from: protected */
    public void copyIn(GeneralDigest generalDigest) {
        byte[] bArr = generalDigest.xBuf;
        System.arraycopy(bArr, 0, this.xBuf, 0, bArr.length);
        this.xBufOff = generalDigest.xBufOff;
        this.byteCount = generalDigest.byteCount;
    }

    public void finish() {
        long j8 = this.byteCount << 3;
        byte b8 = Byte.MIN_VALUE;
        while (true) {
            update(b8);
            if (this.xBufOff != 0) {
                b8 = 0;
            } else {
                processLength(j8);
                processBlock();
                return;
            }
        }
    }

    @Override // org.spongycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 64;
    }

    /* INFO: Access modifiers changed from: protected */
    public void populateState(byte[] bArr) {
        System.arraycopy(this.xBuf, 0, bArr, 0, this.xBufOff);
        g.d(this.xBufOff, bArr, 4);
        g.p(this.byteCount, bArr, 8);
    }

    protected abstract void processBlock();

    protected abstract void processLength(long j8);

    protected abstract void processWord(byte[] bArr, int i8);

    @Override // org.spongycastle.crypto.Digest
    public void reset() {
        this.byteCount = 0L;
        this.xBufOff = 0;
        int i8 = 0;
        while (true) {
            byte[] bArr = this.xBuf;
            if (i8 < bArr.length) {
                bArr[i8] = 0;
                i8++;
            } else {
                return;
            }
        }
    }

    @Override // v6.e
    public abstract /* synthetic */ void reset(e eVar);

    @Override // org.spongycastle.crypto.Digest
    public void update(byte b8) {
        byte[] bArr = this.xBuf;
        int i8 = this.xBufOff;
        int i9 = i8 + 1;
        this.xBufOff = i9;
        bArr[i8] = b8;
        if (i9 == bArr.length) {
            processWord(bArr, 0);
            this.xBufOff = 0;
        }
        this.byteCount++;
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte[] bArr, int i8, int i9) {
        int i10 = 0;
        int max = Math.max(0, i9);
        if (this.xBufOff != 0) {
            int i11 = 0;
            while (true) {
                if (i11 >= max) {
                    i10 = i11;
                    break;
                }
                byte[] bArr2 = this.xBuf;
                int i12 = this.xBufOff;
                int i13 = i12 + 1;
                this.xBufOff = i13;
                int i14 = i11 + 1;
                bArr2[i12] = bArr[i11 + i8];
                if (i13 == 4) {
                    processWord(bArr2, 0);
                    this.xBufOff = 0;
                    i10 = i14;
                    break;
                }
                i11 = i14;
            }
        }
        int i15 = ((max - i10) & (-4)) + i10;
        while (i10 < i15) {
            processWord(bArr, i8 + i10);
            i10 += 4;
        }
        while (i10 < max) {
            byte[] bArr3 = this.xBuf;
            int i16 = this.xBufOff;
            this.xBufOff = i16 + 1;
            i10++;
            bArr3[i16] = bArr[i10 + i8];
        }
        this.byteCount += max;
    }
}
