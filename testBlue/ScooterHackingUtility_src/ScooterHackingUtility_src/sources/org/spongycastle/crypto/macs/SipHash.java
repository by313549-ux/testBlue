package org.spongycastle.crypto.macs;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.Mac;
import org.spongycastle.crypto.params.KeyParameter;
import v6.g;

/* loaded from: classes.dex */
public class SipHash implements Mac {

    /* renamed from: c  reason: collision with root package name */
    protected final int f9216c;

    /* renamed from: d  reason: collision with root package name */
    protected final int f9217d;

    /* renamed from: k0  reason: collision with root package name */
    protected long f9218k0;

    /* renamed from: k1  reason: collision with root package name */
    protected long f9219k1;

    /* renamed from: m  reason: collision with root package name */
    protected long f9220m;

    /* renamed from: v0  reason: collision with root package name */
    protected long f9221v0;

    /* renamed from: v1  reason: collision with root package name */
    protected long f9222v1;

    /* renamed from: v2  reason: collision with root package name */
    protected long f9223v2;

    /* renamed from: v3  reason: collision with root package name */
    protected long f9224v3;
    protected int wordCount;
    protected int wordPos;

    public SipHash() {
        this.f9220m = 0L;
        this.wordPos = 0;
        this.wordCount = 0;
        this.f9216c = 2;
        this.f9217d = 4;
    }

    public SipHash(int i8, int i9) {
        this.f9220m = 0L;
        this.wordPos = 0;
        this.wordCount = 0;
        this.f9216c = i8;
        this.f9217d = i9;
    }

    protected static long rotateLeft(long j8, int i8) {
        return (j8 >>> (-i8)) | (j8 << i8);
    }

    protected void applySipRounds(int i8) {
        long j8 = this.f9221v0;
        long j9 = this.f9222v1;
        long j10 = this.f9223v2;
        long j11 = this.f9224v3;
        for (int i9 = 0; i9 < i8; i9++) {
            long j12 = j8 + j9;
            long j13 = j10 + j11;
            long rotateLeft = rotateLeft(j9, 13) ^ j12;
            long rotateLeft2 = rotateLeft(j11, 16) ^ j13;
            long j14 = j13 + rotateLeft;
            j8 = rotateLeft(j12, 32) + rotateLeft2;
            j9 = rotateLeft(rotateLeft, 17) ^ j14;
            j11 = rotateLeft(rotateLeft2, 21) ^ j8;
            j10 = rotateLeft(j14, 32);
        }
        this.f9221v0 = j8;
        this.f9222v1 = j9;
        this.f9223v2 = j10;
        this.f9224v3 = j11;
    }

    @Override // org.spongycastle.crypto.Mac
    public int doFinal(byte[] bArr, int i8) {
        g.r(doFinal(), bArr, i8);
        return 8;
    }

    public long doFinal() {
        int i8;
        long j8 = this.f9220m >>> ((7 - this.wordPos) << 3);
        this.f9220m = j8;
        long j9 = j8 >>> 8;
        this.f9220m = j9;
        this.f9220m = j9 | ((((this.wordCount << 3) + i8) & 255) << 56);
        processMessageWord();
        this.f9223v2 ^= 255;
        applySipRounds(this.f9217d);
        long j10 = ((this.f9221v0 ^ this.f9222v1) ^ this.f9223v2) ^ this.f9224v3;
        reset();
        return j10;
    }

    @Override // org.spongycastle.crypto.Mac
    public String getAlgorithmName() {
        return "SipHash-" + this.f9216c + "-" + this.f9217d;
    }

    @Override // org.spongycastle.crypto.Mac
    public int getMacSize() {
        return 8;
    }

    @Override // org.spongycastle.crypto.Mac
    public void init(CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            byte[] key = ((KeyParameter) cipherParameters).getKey();
            if (key.length == 16) {
                this.f9218k0 = g.m(key, 0);
                this.f9219k1 = g.m(key, 8);
                reset();
                return;
            }
            throw new IllegalArgumentException("'params' must be a 128-bit key");
        }
        throw new IllegalArgumentException("'params' must be an instance of KeyParameter");
    }

    protected void processMessageWord() {
        this.wordCount++;
        this.f9224v3 ^= this.f9220m;
        applySipRounds(this.f9216c);
        this.f9221v0 ^= this.f9220m;
    }

    @Override // org.spongycastle.crypto.Mac
    public void reset() {
        long j8 = this.f9218k0;
        this.f9221v0 = 8317987319222330741L ^ j8;
        long j9 = this.f9219k1;
        this.f9222v1 = 7237128888997146477L ^ j9;
        this.f9223v2 = j8 ^ 7816392313619706465L;
        this.f9224v3 = 8387220255154660723L ^ j9;
        this.f9220m = 0L;
        this.wordPos = 0;
        this.wordCount = 0;
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte b8) {
        long j8 = this.f9220m >>> 8;
        this.f9220m = j8;
        this.f9220m = j8 | ((b8 & 255) << 56);
        int i8 = this.wordPos + 1;
        this.wordPos = i8;
        if (i8 == 8) {
            processMessageWord();
            this.wordPos = 0;
        }
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte[] bArr, int i8, int i9) {
        int i10 = i9 & (-8);
        int i11 = this.wordPos;
        int i12 = 0;
        if (i11 == 0) {
            while (i12 < i10) {
                this.f9220m = g.m(bArr, i8 + i12);
                processMessageWord();
                i12 += 8;
            }
            while (i12 < i9) {
                long j8 = this.f9220m >>> 8;
                this.f9220m = j8;
                this.f9220m = j8 | ((bArr[i8 + i12] & 255) << 56);
                i12++;
            }
            this.wordPos = i9 - i10;
            return;
        }
        int i13 = i11 << 3;
        int i14 = 0;
        while (i14 < i10) {
            long m8 = g.m(bArr, i8 + i14);
            this.f9220m = (this.f9220m >>> (-i13)) | (m8 << i13);
            processMessageWord();
            this.f9220m = m8;
            i14 += 8;
        }
        while (i14 < i9) {
            long j9 = this.f9220m >>> 8;
            this.f9220m = j9;
            this.f9220m = j9 | ((bArr[i8 + i14] & 255) << 56);
            int i15 = this.wordPos + 1;
            this.wordPos = i15;
            if (i15 == 8) {
                processMessageWord();
                this.wordPos = 0;
            }
            i14++;
        }
    }
}
