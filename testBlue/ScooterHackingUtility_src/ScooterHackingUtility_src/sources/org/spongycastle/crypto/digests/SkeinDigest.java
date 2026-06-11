package org.spongycastle.crypto.digests;

import org.spongycastle.crypto.ExtendedDigest;
import org.spongycastle.crypto.params.SkeinParameters;
import v6.e;

/* loaded from: classes.dex */
public class SkeinDigest implements ExtendedDigest, e {
    public static final int SKEIN_1024 = 1024;
    public static final int SKEIN_256 = 256;
    public static final int SKEIN_512 = 512;
    private SkeinEngine engine;

    public SkeinDigest(int i8, int i9) {
        this.engine = new SkeinEngine(i8, i9);
        init(null);
    }

    public SkeinDigest(SkeinDigest skeinDigest) {
        this.engine = new SkeinEngine(skeinDigest.engine);
    }

    @Override // v6.e
    public e copy() {
        return new SkeinDigest(this);
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i8) {
        return this.engine.doFinal(bArr, i8);
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "Skein-" + (this.engine.getBlockSize() * 8) + "-" + (this.engine.getOutputSize() * 8);
    }

    @Override // org.spongycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return this.engine.getBlockSize();
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return this.engine.getOutputSize();
    }

    public void init(SkeinParameters skeinParameters) {
        this.engine.init(skeinParameters);
    }

    @Override // org.spongycastle.crypto.Digest
    public void reset() {
        this.engine.reset();
    }

    @Override // v6.e
    public void reset(e eVar) {
        this.engine.reset(((SkeinDigest) eVar).engine);
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte b8) {
        this.engine.update(b8);
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte[] bArr, int i8, int i9) {
        this.engine.update(bArr, i8, i9);
    }
}
