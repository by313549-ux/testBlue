package org.spongycastle.crypto.signers;

import b5.b;
import d5.a;
import d5.c;
import d5.e;
import java.io.IOException;
import java.util.Hashtable;
import l4.n;
import l4.u0;
import org.spongycastle.crypto.AsymmetricBlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.CryptoException;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.Signer;
import org.spongycastle.crypto.encodings.PKCS1Encoding;
import org.spongycastle.crypto.engines.RSABlindedEngine;
import org.spongycastle.crypto.params.AsymmetricKeyParameter;
import org.spongycastle.crypto.params.ParametersWithRandom;

/* loaded from: classes.dex */
public class RSADigestSigner implements Signer {
    private static final Hashtable oidMap;
    private final a algId;
    private final Digest digest;
    private boolean forSigning;
    private final AsymmetricBlockCipher rsaEngine;

    static {
        Hashtable hashtable = new Hashtable();
        oidMap = hashtable;
        hashtable.put("RIPEMD128", b.f3874c);
        hashtable.put("RIPEMD160", b.f3873b);
        hashtable.put("RIPEMD256", b.f3875d);
        hashtable.put("SHA-1", e.f5793j);
        hashtable.put("SHA-224", v4.b.f10796f);
        hashtable.put("SHA-256", v4.b.f10790c);
        hashtable.put("SHA-384", v4.b.f10792d);
        hashtable.put("SHA-512", v4.b.f10794e);
        hashtable.put("SHA-512/224", v4.b.f10798g);
        hashtable.put("SHA-512/256", v4.b.f10800h);
        hashtable.put("SHA3-224", v4.b.f10802i);
        hashtable.put("SHA3-256", v4.b.f10804j);
        hashtable.put("SHA3-384", v4.b.f10805k);
        hashtable.put("SHA3-512", v4.b.f10806l);
        hashtable.put("MD2", y4.b.f11286c0);
        hashtable.put("MD4", y4.b.f11289d0);
        hashtable.put("MD5", y4.b.f11292e0);
    }

    public RSADigestSigner(Digest digest) {
        this(digest, (n) oidMap.get(digest.getAlgorithmName()));
    }

    public RSADigestSigner(Digest digest, n nVar) {
        this.rsaEngine = new PKCS1Encoding(new RSABlindedEngine());
        this.digest = digest;
        this.algId = new a(nVar, u0.f7666a);
    }

    private byte[] derEncode(byte[] bArr) {
        return new c(this.algId, bArr).e("DER");
    }

    @Override // org.spongycastle.crypto.Signer
    public byte[] generateSignature() {
        if (this.forSigning) {
            byte[] bArr = new byte[this.digest.getDigestSize()];
            this.digest.doFinal(bArr, 0);
            try {
                byte[] derEncode = derEncode(bArr);
                return this.rsaEngine.processBlock(derEncode, 0, derEncode.length);
            } catch (IOException e8) {
                throw new CryptoException("unable to encode signature: " + e8.getMessage(), e8);
            }
        } else {
            throw new IllegalStateException("RSADigestSigner not initialised for signature generation.");
        }
    }

    public String getAlgorithmName() {
        return this.digest.getAlgorithmName() + "withRSA";
    }

    @Override // org.spongycastle.crypto.Signer
    public void init(boolean z7, CipherParameters cipherParameters) {
        this.forSigning = z7;
        AsymmetricKeyParameter asymmetricKeyParameter = cipherParameters instanceof ParametersWithRandom ? (AsymmetricKeyParameter) ((ParametersWithRandom) cipherParameters).getParameters() : (AsymmetricKeyParameter) cipherParameters;
        if (z7 && !asymmetricKeyParameter.isPrivate()) {
            throw new IllegalArgumentException("signing requires private key");
        } else if (z7 || !asymmetricKeyParameter.isPrivate()) {
            reset();
            this.rsaEngine.init(z7, cipherParameters);
        } else {
            throw new IllegalArgumentException("verification requires public key");
        }
    }

    @Override // org.spongycastle.crypto.Signer
    public void reset() {
        this.digest.reset();
    }

    @Override // org.spongycastle.crypto.Signer
    public void update(byte b8) {
        this.digest.update(b8);
    }

    @Override // org.spongycastle.crypto.Signer
    public void update(byte[] bArr, int i8, int i9) {
        this.digest.update(bArr, i8, i9);
    }

    @Override // org.spongycastle.crypto.Signer
    public boolean verifySignature(byte[] bArr) {
        byte[] processBlock;
        byte[] derEncode;
        if (!this.forSigning) {
            int digestSize = this.digest.getDigestSize();
            byte[] bArr2 = new byte[digestSize];
            this.digest.doFinal(bArr2, 0);
            try {
                processBlock = this.rsaEngine.processBlock(bArr, 0, bArr.length);
                derEncode = derEncode(bArr2);
            } catch (Exception unused) {
            }
            if (processBlock.length == derEncode.length) {
                return v6.a.p(processBlock, derEncode);
            }
            if (processBlock.length == derEncode.length - 2) {
                int length = (processBlock.length - digestSize) - 2;
                int length2 = (derEncode.length - digestSize) - 2;
                derEncode[1] = (byte) (derEncode[1] - 2);
                derEncode[3] = (byte) (derEncode[3] - 2);
                int i8 = 0;
                for (int i9 = 0; i9 < digestSize; i9++) {
                    i8 |= processBlock[length + i9] ^ derEncode[length2 + i9];
                }
                for (int i10 = 0; i10 < length; i10++) {
                    i8 |= processBlock[i10] ^ derEncode[i10];
                }
                return i8 == 0;
            }
            v6.a.p(derEncode, derEncode);
            return false;
        }
        throw new IllegalStateException("RSADigestSigner not initialised for verification");
    }
}
