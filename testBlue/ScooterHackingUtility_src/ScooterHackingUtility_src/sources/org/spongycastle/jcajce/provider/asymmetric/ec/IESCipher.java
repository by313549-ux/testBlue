package org.spongycastle.jcajce.provider.asymmetric.ec;

import g5.g;
import g5.h;
import g5.j;
import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.CipherSpi;
import javax.crypto.NoSuchPaddingException;
import k5.a;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.BufferedBlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.KeyEncoder;
import org.spongycastle.crypto.engines.AESEngine;
import org.spongycastle.crypto.engines.DESedeEngine;
import org.spongycastle.crypto.engines.IESEngine;
import org.spongycastle.crypto.macs.HMac;
import org.spongycastle.crypto.modes.CBCBlockCipher;
import org.spongycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.spongycastle.crypto.params.AsymmetricKeyParameter;
import org.spongycastle.crypto.params.ECDomainParameters;
import org.spongycastle.crypto.params.ECKeyGenerationParameters;
import org.spongycastle.crypto.params.ECKeyParameters;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import org.spongycastle.crypto.params.IESWithCipherParameters;
import org.spongycastle.crypto.params.ParametersWithIV;
import org.spongycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.spongycastle.jcajce.provider.asymmetric.util.IESUtil;
import org.spongycastle.jcajce.provider.util.d;
import u5.b;
import v6.i;
import w5.k;
import y5.p;

/* loaded from: classes.dex */
public class IESCipher extends CipherSpi {
    private ByteArrayOutputStream buffer;
    private boolean dhaesMode;
    private IESEngine engine;
    private AlgorithmParameters engineParam;
    private p engineSpec;
    private final b helper;
    private int ivLength;
    private AsymmetricKeyParameter key;
    private AsymmetricKeyParameter otherKeyParameter;
    private SecureRandom random;
    private int state;

    /* loaded from: classes.dex */
    public static class ECIES extends IESCipher {
        public ECIES() {
            super(new IESEngine(new e5.b(), new j(a.a()), new HMac(a.a())));
        }
    }

    /* loaded from: classes.dex */
    public static class ECIESwithAESCBC extends ECIESwithCipher {
        public ECIESwithAESCBC() {
            super(new CBCBlockCipher(new AESEngine()), 16);
        }
    }

    /* loaded from: classes.dex */
    public static class ECIESwithCipher extends IESCipher {
        public ECIESwithCipher(BlockCipher blockCipher, int i8) {
            super(new IESEngine(new e5.b(), new j(a.a()), new HMac(a.a()), new PaddedBufferedBlockCipher(blockCipher)), i8);
        }
    }

    /* loaded from: classes.dex */
    public static class ECIESwithDESedeCBC extends ECIESwithCipher {
        public ECIESwithDESedeCBC() {
            super(new CBCBlockCipher(new DESedeEngine()), 8);
        }
    }

    public IESCipher(IESEngine iESEngine) {
        this.helper = new u5.a();
        this.state = -1;
        this.buffer = new ByteArrayOutputStream();
        this.engineParam = null;
        this.engineSpec = null;
        this.dhaesMode = false;
        this.otherKeyParameter = null;
        this.engine = iESEngine;
        this.ivLength = 0;
    }

    public IESCipher(IESEngine iESEngine, int i8) {
        this.helper = new u5.a();
        this.state = -1;
        this.buffer = new ByteArrayOutputStream();
        this.engineParam = null;
        this.engineSpec = null;
        this.dhaesMode = false;
        this.otherKeyParameter = null;
        this.engine = iESEngine;
        this.ivLength = i8;
    }

    @Override // javax.crypto.CipherSpi
    public int engineDoFinal(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        byte[] engineDoFinal = engineDoFinal(bArr, i8, i9);
        System.arraycopy(engineDoFinal, 0, bArr2, i10, engineDoFinal.length);
        return engineDoFinal.length;
    }

    @Override // javax.crypto.CipherSpi
    public byte[] engineDoFinal(byte[] bArr, int i8, int i9) {
        if (i9 != 0) {
            this.buffer.write(bArr, i8, i9);
        }
        byte[] byteArray = this.buffer.toByteArray();
        this.buffer.reset();
        CipherParameters iESWithCipherParameters = new IESWithCipherParameters(this.engineSpec.b(), this.engineSpec.c(), this.engineSpec.d(), this.engineSpec.a());
        if (this.engineSpec.e() != null) {
            iESWithCipherParameters = new ParametersWithIV(iESWithCipherParameters, this.engineSpec.e());
        }
        ECDomainParameters parameters = ((ECKeyParameters) this.key).getParameters();
        AsymmetricKeyParameter asymmetricKeyParameter = this.otherKeyParameter;
        if (asymmetricKeyParameter != null) {
            try {
                int i10 = this.state;
                if (!(i10 == 1 || i10 == 3)) {
                    this.engine.init(false, this.key, asymmetricKeyParameter, iESWithCipherParameters);
                    return this.engine.processBlock(byteArray, 0, byteArray.length);
                }
                this.engine.init(true, asymmetricKeyParameter, this.key, iESWithCipherParameters);
                return this.engine.processBlock(byteArray, 0, byteArray.length);
            } catch (Exception e8) {
                throw new d("unable to process block", e8);
            }
        } else {
            int i11 = this.state;
            if (i11 == 1 || i11 == 3) {
                g gVar = new g();
                gVar.init(new ECKeyGenerationParameters(parameters, this.random));
                final boolean f8 = this.engineSpec.f();
                try {
                    this.engine.init(this.key, iESWithCipherParameters, new h(gVar, new KeyEncoder() { // from class: org.spongycastle.jcajce.provider.asymmetric.ec.IESCipher.1
                        @Override // org.spongycastle.crypto.KeyEncoder
                        public byte[] getEncoded(AsymmetricKeyParameter asymmetricKeyParameter2) {
                            return ((ECPublicKeyParameters) asymmetricKeyParameter2).getQ().l(f8);
                        }
                    }));
                    return this.engine.processBlock(byteArray, 0, byteArray.length);
                } catch (Exception e9) {
                    throw new d("unable to process block", e9);
                }
            } else if (i11 == 2 || i11 == 4) {
                try {
                    this.engine.init(this.key, iESWithCipherParameters, new i5.b(parameters));
                    return this.engine.processBlock(byteArray, 0, byteArray.length);
                } catch (InvalidCipherTextException e10) {
                    throw new d("unable to process block", e10);
                }
            } else {
                throw new IllegalStateException("cipher not initialised");
            }
        }
    }

    @Override // javax.crypto.CipherSpi
    public int engineGetBlockSize() {
        if (this.engine.getCipher() != null) {
            return this.engine.getCipher().getBlockSize();
        }
        return 0;
    }

    @Override // javax.crypto.CipherSpi
    public byte[] engineGetIV() {
        p pVar = this.engineSpec;
        if (pVar != null) {
            return pVar.e();
        }
        return null;
    }

    @Override // javax.crypto.CipherSpi
    public int engineGetKeySize(Key key) {
        if (key instanceof w5.a) {
            return ((w5.a) key).getParameters().a().t();
        }
        throw new IllegalArgumentException("not an EC key");
    }

    @Override // javax.crypto.CipherSpi
    public int engineGetOutputSize(int i8) {
        int size;
        BufferedBlockCipher bufferedBlockCipher;
        if (this.key != null) {
            int macSize = this.engine.getMac().getMacSize();
            int t8 = this.otherKeyParameter == null ? ((((ECKeyParameters) this.key).getParameters().getCurve().t() + 7) / 8) * 2 : 0;
            if (this.engine.getCipher() != null) {
                int i9 = this.state;
                if (i9 == 1 || i9 == 3) {
                    bufferedBlockCipher = this.engine.getCipher();
                } else if (i9 == 2 || i9 == 4) {
                    bufferedBlockCipher = this.engine.getCipher();
                    i8 = (i8 - macSize) - t8;
                } else {
                    throw new IllegalStateException("cipher not initialised");
                }
                i8 = bufferedBlockCipher.getOutputSize(i8);
            }
            int i10 = this.state;
            if (i10 == 1 || i10 == 3) {
                size = this.buffer.size() + macSize + 1 + t8;
            } else if (i10 == 2 || i10 == 4) {
                size = (this.buffer.size() - macSize) - t8;
            } else {
                throw new IllegalStateException("cipher not initialised");
            }
            return size + i8;
        }
        throw new IllegalStateException("cipher not initialised");
    }

    @Override // javax.crypto.CipherSpi
    public AlgorithmParameters engineGetParameters() {
        if (this.engineParam == null && this.engineSpec != null) {
            try {
                AlgorithmParameters a8 = this.helper.a("IES");
                this.engineParam = a8;
                a8.init(this.engineSpec);
            } catch (Exception e8) {
                throw new RuntimeException(e8.toString());
            }
        }
        return this.engineParam;
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i8, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) {
        AlgorithmParameterSpec parameterSpec;
        if (algorithmParameters != null) {
            try {
                parameterSpec = algorithmParameters.getParameterSpec(p.class);
            } catch (Exception e8) {
                throw new InvalidAlgorithmParameterException("cannot recognise parameters: " + e8.toString());
            }
        } else {
            parameterSpec = null;
        }
        this.engineParam = algorithmParameters;
        engineInit(i8, key, parameterSpec, secureRandom);
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i8, Key key, SecureRandom secureRandom) {
        try {
            engineInit(i8, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e8) {
            throw new IllegalArgumentException("cannot handle supplied parameter spec: " + e8.getMessage());
        }
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i8, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) {
        p pVar;
        AsymmetricKeyParameter asymmetricKeyParameter;
        PrivateKey s8;
        byte[] bArr = null;
        this.otherKeyParameter = null;
        if (algorithmParameterSpec == null) {
            int i9 = this.ivLength;
            if (i9 != 0 && i8 == 1) {
                bArr = new byte[i9];
                secureRandom.nextBytes(bArr);
            }
            pVar = IESUtil.guessParameterSpec(this.engine.getCipher(), bArr);
        } else if (algorithmParameterSpec instanceof p) {
            pVar = (p) algorithmParameterSpec;
        } else {
            throw new InvalidAlgorithmParameterException("must be passed IES parameters");
        }
        this.engineSpec = pVar;
        byte[] e8 = this.engineSpec.e();
        int i10 = this.ivLength;
        if (i10 == 0 || (e8 != null && e8.length == i10)) {
            if (i8 == 1 || i8 == 3) {
                if (key instanceof PublicKey) {
                    asymmetricKeyParameter = ECUtils.generatePublicKeyParameter((PublicKey) key);
                } else if (key instanceof k) {
                    k kVar = (k) key;
                    this.key = ECUtils.generatePublicKeyParameter(kVar.p());
                    this.otherKeyParameter = ECUtil.generatePrivateKeyParameter(kVar.s());
                    this.random = secureRandom;
                    this.state = i8;
                    this.buffer.reset();
                    return;
                } else {
                    throw new InvalidKeyException("must be passed recipient's public EC key for encryption");
                }
            } else if (i8 == 2 || i8 == 4) {
                if (key instanceof PrivateKey) {
                    s8 = (PrivateKey) key;
                } else if (key instanceof k) {
                    k kVar2 = (k) key;
                    this.otherKeyParameter = ECUtils.generatePublicKeyParameter(kVar2.p());
                    s8 = kVar2.s();
                } else {
                    throw new InvalidKeyException("must be passed recipient's private EC key for decryption");
                }
                asymmetricKeyParameter = ECUtil.generatePrivateKeyParameter(s8);
            } else {
                throw new InvalidKeyException("must be passed EC key");
            }
            this.key = asymmetricKeyParameter;
            this.random = secureRandom;
            this.state = i8;
            this.buffer.reset();
            return;
        }
        throw new InvalidAlgorithmParameterException("NONCE in IES Parameters needs to be " + this.ivLength + " bytes long");
    }

    @Override // javax.crypto.CipherSpi
    public void engineSetMode(String str) {
        boolean z7;
        String i8 = i.i(str);
        if (i8.equals("NONE")) {
            z7 = false;
        } else if (i8.equals("DHAES")) {
            z7 = true;
        } else {
            throw new IllegalArgumentException("can't support mode " + str);
        }
        this.dhaesMode = z7;
    }

    @Override // javax.crypto.CipherSpi
    public void engineSetPadding(String str) {
        String i8 = i.i(str);
        if (!i8.equals("NOPADDING") && !i8.equals("PKCS5PADDING") && !i8.equals("PKCS7PADDING")) {
            throw new NoSuchPaddingException("padding not available with IESCipher");
        }
    }

    @Override // javax.crypto.CipherSpi
    public int engineUpdate(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        this.buffer.write(bArr, i8, i9);
        return 0;
    }

    @Override // javax.crypto.CipherSpi
    public byte[] engineUpdate(byte[] bArr, int i8, int i9) {
        this.buffer.write(bArr, i8, i9);
        return null;
    }
}
