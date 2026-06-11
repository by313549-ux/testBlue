package org.spongycastle.crypto.macs;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.Mac;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;
import v6.g;

/* loaded from: classes.dex */
public class Poly1305 implements Mac {
    private static final int BLOCK_SIZE = 16;
    private final BlockCipher cipher;
    private final byte[] currentBlock;
    private int currentBlockOffset;

    /* renamed from: h0  reason: collision with root package name */
    private int f9198h0;

    /* renamed from: h1  reason: collision with root package name */
    private int f9199h1;

    /* renamed from: h2  reason: collision with root package name */
    private int f9200h2;

    /* renamed from: h3  reason: collision with root package name */
    private int f9201h3;

    /* renamed from: h4  reason: collision with root package name */
    private int f9202h4;

    /* renamed from: k0  reason: collision with root package name */
    private int f9203k0;

    /* renamed from: k1  reason: collision with root package name */
    private int f9204k1;

    /* renamed from: k2  reason: collision with root package name */
    private int f9205k2;

    /* renamed from: k3  reason: collision with root package name */
    private int f9206k3;

    /* renamed from: r0  reason: collision with root package name */
    private int f9207r0;

    /* renamed from: r1  reason: collision with root package name */
    private int f9208r1;

    /* renamed from: r2  reason: collision with root package name */
    private int f9209r2;

    /* renamed from: r3  reason: collision with root package name */
    private int f9210r3;

    /* renamed from: r4  reason: collision with root package name */
    private int f9211r4;

    /* renamed from: s1  reason: collision with root package name */
    private int f9212s1;

    /* renamed from: s2  reason: collision with root package name */
    private int f9213s2;

    /* renamed from: s3  reason: collision with root package name */
    private int f9214s3;

    /* renamed from: s4  reason: collision with root package name */
    private int f9215s4;
    private final byte[] singleByte;

    public Poly1305() {
        this.singleByte = new byte[1];
        this.currentBlock = new byte[16];
        this.currentBlockOffset = 0;
        this.cipher = null;
    }

    public Poly1305(BlockCipher blockCipher) {
        this.singleByte = new byte[1];
        this.currentBlock = new byte[16];
        this.currentBlockOffset = 0;
        if (blockCipher.getBlockSize() == 16) {
            this.cipher = blockCipher;
            return;
        }
        throw new IllegalArgumentException("Poly1305 requires a 128 bit block cipher.");
    }

    private static final long mul32x32_64(int i8, int i9) {
        return (i8 & 4294967295L) * i9;
    }

    private void processBlock() {
        int i8 = this.currentBlockOffset;
        if (i8 < 16) {
            this.currentBlock[i8] = 1;
            for (int i9 = i8 + 1; i9 < 16; i9++) {
                this.currentBlock[i9] = 0;
            }
        }
        long j8 = g.j(this.currentBlock, 0) & 4294967295L;
        long j9 = g.j(this.currentBlock, 4) & 4294967295L;
        long j10 = g.j(this.currentBlock, 8) & 4294967295L;
        long j11 = 4294967295L & g.j(this.currentBlock, 12);
        int i10 = (int) (this.f9198h0 + (j8 & 67108863));
        this.f9198h0 = i10;
        this.f9199h1 = (int) (this.f9199h1 + ((((j9 << 32) | j8) >>> 26) & 67108863));
        this.f9200h2 = (int) (this.f9200h2 + (((j9 | (j10 << 32)) >>> 20) & 67108863));
        this.f9201h3 = (int) (this.f9201h3 + ((((j11 << 32) | j10) >>> 14) & 67108863));
        int i11 = (int) (this.f9202h4 + (j11 >>> 8));
        this.f9202h4 = i11;
        if (this.currentBlockOffset == 16) {
            this.f9202h4 = i11 + 16777216;
        }
        long mul32x32_64 = mul32x32_64(i10, this.f9207r0) + mul32x32_64(this.f9199h1, this.f9215s4) + mul32x32_64(this.f9200h2, this.f9214s3) + mul32x32_64(this.f9201h3, this.f9213s2) + mul32x32_64(this.f9202h4, this.f9212s1);
        long mul32x32_642 = mul32x32_64(this.f9198h0, this.f9208r1) + mul32x32_64(this.f9199h1, this.f9207r0) + mul32x32_64(this.f9200h2, this.f9215s4) + mul32x32_64(this.f9201h3, this.f9214s3) + mul32x32_64(this.f9202h4, this.f9213s2);
        long mul32x32_643 = mul32x32_64(this.f9198h0, this.f9209r2) + mul32x32_64(this.f9199h1, this.f9208r1) + mul32x32_64(this.f9200h2, this.f9207r0) + mul32x32_64(this.f9201h3, this.f9215s4) + mul32x32_64(this.f9202h4, this.f9214s3);
        long mul32x32_644 = mul32x32_64(this.f9198h0, this.f9210r3) + mul32x32_64(this.f9199h1, this.f9209r2) + mul32x32_64(this.f9200h2, this.f9208r1) + mul32x32_64(this.f9201h3, this.f9207r0) + mul32x32_64(this.f9202h4, this.f9215s4);
        long mul32x32_645 = mul32x32_64(this.f9198h0, this.f9211r4) + mul32x32_64(this.f9199h1, this.f9210r3) + mul32x32_64(this.f9200h2, this.f9209r2) + mul32x32_64(this.f9201h3, this.f9208r1) + mul32x32_64(this.f9202h4, this.f9207r0);
        int i12 = ((int) mul32x32_64) & 67108863;
        this.f9198h0 = i12;
        long j12 = mul32x32_642 + (mul32x32_64 >>> 26);
        int i13 = ((int) j12) & 67108863;
        this.f9199h1 = i13;
        long j13 = mul32x32_643 + (j12 >>> 26);
        this.f9200h2 = ((int) j13) & 67108863;
        long j14 = mul32x32_644 + (j13 >>> 26);
        this.f9201h3 = ((int) j14) & 67108863;
        long j15 = mul32x32_645 + (j14 >>> 26);
        this.f9202h4 = ((int) j15) & 67108863;
        int i14 = i12 + (((int) (j15 >>> 26)) * 5);
        this.f9198h0 = i14;
        this.f9199h1 = i13 + (i14 >>> 26);
        this.f9198h0 = i14 & 67108863;
    }

    private void setKey(byte[] bArr, byte[] bArr2) {
        if (bArr.length == 32) {
            int i8 = 16;
            if (this.cipher == null || (bArr2 != null && bArr2.length == 16)) {
                int j8 = g.j(bArr, 0);
                int j9 = g.j(bArr, 4);
                int j10 = g.j(bArr, 8);
                int j11 = g.j(bArr, 12);
                this.f9207r0 = 67108863 & j8;
                int i9 = ((j8 >>> 26) | (j9 << 6)) & 67108611;
                this.f9208r1 = i9;
                int i10 = ((j9 >>> 20) | (j10 << 12)) & 67092735;
                this.f9209r2 = i10;
                int i11 = ((j10 >>> 14) | (j11 << 18)) & 66076671;
                this.f9210r3 = i11;
                int i12 = (j11 >>> 8) & 1048575;
                this.f9211r4 = i12;
                this.f9212s1 = i9 * 5;
                this.f9213s2 = i10 * 5;
                this.f9214s3 = i11 * 5;
                this.f9215s4 = i12 * 5;
                BlockCipher blockCipher = this.cipher;
                if (blockCipher != null) {
                    byte[] bArr3 = new byte[16];
                    blockCipher.init(true, new KeyParameter(bArr, 16, 16));
                    this.cipher.processBlock(bArr2, 0, bArr3, 0);
                    bArr = bArr3;
                    i8 = 0;
                }
                this.f9203k0 = g.j(bArr, i8 + 0);
                this.f9204k1 = g.j(bArr, i8 + 4);
                this.f9205k2 = g.j(bArr, i8 + 8);
                this.f9206k3 = g.j(bArr, i8 + 12);
                return;
            }
            throw new IllegalArgumentException("Poly1305 requires a 128 bit IV.");
        }
        throw new IllegalArgumentException("Poly1305 key must be 256 bits.");
    }

    @Override // org.spongycastle.crypto.Mac
    public int doFinal(byte[] bArr, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        if (i8 + 16 <= bArr.length) {
            if (this.currentBlockOffset > 0) {
                processBlock();
            }
            int i14 = this.f9199h1;
            int i15 = this.f9198h0;
            int i16 = i14 + (i15 >>> 26);
            this.f9199h1 = i16;
            int i17 = i15 & 67108863;
            this.f9198h0 = i17;
            int i18 = this.f9200h2 + (i16 >>> 26);
            this.f9200h2 = i18;
            int i19 = i16 & 67108863;
            this.f9199h1 = i19;
            int i20 = this.f9201h3 + (i18 >>> 26);
            this.f9201h3 = i20;
            int i21 = i18 & 67108863;
            this.f9200h2 = i21;
            int i22 = this.f9202h4 + (i20 >>> 26);
            this.f9202h4 = i22;
            int i23 = i20 & 67108863;
            this.f9201h3 = i23;
            int i24 = i17 + ((i22 >>> 26) * 5);
            this.f9198h0 = i24;
            int i25 = i22 & 67108863;
            this.f9202h4 = i25;
            int i26 = i19 + (i24 >>> 26);
            this.f9199h1 = i26;
            int i27 = i24 & 67108863;
            this.f9198h0 = i27;
            int i28 = i27 + 5;
            int i29 = (i28 >>> 26) + i26;
            int i30 = (i29 >>> 26) + i21;
            int i31 = (i30 >>> 26) + i23;
            int i32 = 67108863 & i31;
            int i33 = ((i31 >>> 26) + i25) - 67108864;
            int i34 = (i33 >>> 31) - 1;
            int i35 = ~i34;
            this.f9198h0 = (i27 & i35) | (i28 & 67108863 & i34);
            this.f9199h1 = (i26 & i35) | (i29 & 67108863 & i34);
            this.f9200h2 = (i21 & i35) | (i30 & 67108863 & i34);
            this.f9201h3 = (i32 & i34) | (i23 & i35);
            this.f9202h4 = (i25 & i35) | (i33 & i34);
            long j8 = ((i9 | (i10 << 26)) & 4294967295L) + (this.f9203k0 & 4294967295L);
            g.h((int) j8, bArr, i8);
            long j9 = (((i10 >>> 6) | (i11 << 20)) & 4294967295L) + (this.f9204k1 & 4294967295L) + (j8 >>> 32);
            g.h((int) j9, bArr, i8 + 4);
            long j10 = (((i11 >>> 12) | (i12 << 14)) & 4294967295L) + (this.f9205k2 & 4294967295L) + (j9 >>> 32);
            g.h((int) j10, bArr, i8 + 8);
            g.h((int) ((((i12 >>> 18) | (i13 << 8)) & 4294967295L) + (4294967295L & this.f9206k3) + (j10 >>> 32)), bArr, i8 + 12);
            reset();
            return 16;
        }
        throw new OutputLengthException("Output buffer is too short.");
    }

    @Override // org.spongycastle.crypto.Mac
    public String getAlgorithmName() {
        if (this.cipher == null) {
            return "Poly1305";
        }
        return "Poly1305-" + this.cipher.getAlgorithmName();
    }

    @Override // org.spongycastle.crypto.Mac
    public int getMacSize() {
        return 16;
    }

    @Override // org.spongycastle.crypto.Mac
    public void init(CipherParameters cipherParameters) {
        byte[] bArr;
        if (this.cipher == null) {
            bArr = null;
        } else if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            bArr = parametersWithIV.getIV();
            cipherParameters = parametersWithIV.getParameters();
        } else {
            throw new IllegalArgumentException("Poly1305 requires an IV when used with a block cipher.");
        }
        if (cipherParameters instanceof KeyParameter) {
            setKey(((KeyParameter) cipherParameters).getKey(), bArr);
            reset();
            return;
        }
        throw new IllegalArgumentException("Poly1305 requires a key.");
    }

    @Override // org.spongycastle.crypto.Mac
    public void reset() {
        this.currentBlockOffset = 0;
        this.f9202h4 = 0;
        this.f9201h3 = 0;
        this.f9200h2 = 0;
        this.f9199h1 = 0;
        this.f9198h0 = 0;
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte b8) {
        byte[] bArr = this.singleByte;
        bArr[0] = b8;
        update(bArr, 0, 1);
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte[] bArr, int i8, int i9) {
        int i10 = 0;
        while (i9 > i10) {
            if (this.currentBlockOffset == 16) {
                processBlock();
                this.currentBlockOffset = 0;
            }
            int min = Math.min(i9 - i10, 16 - this.currentBlockOffset);
            System.arraycopy(bArr, i10 + i8, this.currentBlock, this.currentBlockOffset, min);
            i10 += min;
            this.currentBlockOffset += min;
        }
    }
}
