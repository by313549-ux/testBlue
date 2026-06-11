package org.spongycastle.jcajce.provider.asymmetric.util;

import f5.c;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import javax.crypto.KeyAgreementSpi;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;
import l4.n;
import org.spongycastle.crypto.DerivationFunction;
import org.spongycastle.crypto.DerivationParameters;
import org.spongycastle.crypto.params.DESParameters;
import org.spongycastle.crypto.params.KDFParameters;
import v4.b;
import v6.d;
import v6.i;
import w4.a;

/* loaded from: classes.dex */
public abstract class BaseAgreementSpi extends KeyAgreementSpi {
    private static final Map<String, n> defaultOids;
    private static final Hashtable des;
    private static final Map<String, Integer> keySizes;
    private static final Map<String, String> nameTable;
    private static final Hashtable oids;
    private final String kaAlgorithm;
    private final DerivationFunction kdf;
    protected byte[] ukmParameters;

    static {
        HashMap hashMap = new HashMap();
        defaultOids = hashMap;
        HashMap hashMap2 = new HashMap();
        keySizes = hashMap2;
        HashMap hashMap3 = new HashMap();
        nameTable = hashMap3;
        Hashtable hashtable = new Hashtable();
        oids = hashtable;
        Hashtable hashtable2 = new Hashtable();
        des = hashtable2;
        Integer b8 = d.b(64);
        Integer b9 = d.b(128);
        Integer b10 = d.b(192);
        Integer b11 = d.b(256);
        hashMap2.put("DES", b8);
        hashMap2.put("DESEDE", b10);
        hashMap2.put("BLOWFISH", b9);
        hashMap2.put("AES", b11);
        hashMap2.put(b.f10814t.q(), b9);
        hashMap2.put(b.B.q(), b10);
        hashMap2.put(b.J.q(), b11);
        hashMap2.put(b.f10815u.q(), b9);
        hashMap2.put(b.C.q(), b10);
        n nVar = b.K;
        hashMap2.put(nVar.q(), b11);
        hashMap2.put(b.f10817w.q(), b9);
        hashMap2.put(b.E.q(), b10);
        hashMap2.put(b.M.q(), b11);
        hashMap2.put(b.f10816v.q(), b9);
        hashMap2.put(b.D.q(), b10);
        hashMap2.put(b.L.q(), b11);
        n nVar2 = b.f10818x;
        hashMap2.put(nVar2.q(), b9);
        hashMap2.put(b.F.q(), b10);
        hashMap2.put(b.N.q(), b11);
        n nVar3 = b.f10820z;
        hashMap2.put(nVar3.q(), b9);
        hashMap2.put(b.H.q(), b10);
        hashMap2.put(b.P.q(), b11);
        hashMap2.put(b.f10819y.q(), b9);
        hashMap2.put(b.G.q(), b10);
        hashMap2.put(b.O.q(), b11);
        n nVar4 = a.f11025d;
        hashMap2.put(nVar4.q(), b9);
        n nVar5 = a.f11026e;
        hashMap2.put(nVar5.q(), b10);
        n nVar6 = a.f11027f;
        hashMap2.put(nVar6.q(), b11);
        n nVar7 = t4.a.f10416d;
        hashMap2.put(nVar7.q(), b9);
        n nVar8 = y4.b.f11297f2;
        hashMap2.put(nVar8.q(), b10);
        n nVar9 = y4.b.Y;
        hashMap2.put(nVar9.q(), b10);
        n nVar10 = x4.b.f11106e;
        hashMap2.put(nVar10.q(), b8);
        n nVar11 = p4.a.f9342f;
        hashMap2.put(nVar11.q(), b11);
        hashMap2.put(p4.a.f9340d.q(), b11);
        hashMap2.put(p4.a.f9341e.q(), b11);
        n nVar12 = y4.b.f11295f0;
        hashMap2.put(nVar12.q(), d.b(160));
        n nVar13 = y4.b.f11301h0;
        hashMap2.put(nVar13.q(), b11);
        n nVar14 = y4.b.f11304i0;
        hashMap2.put(nVar14.q(), d.b(384));
        n nVar15 = y4.b.f11307j0;
        hashMap2.put(nVar15.q(), d.b(512));
        hashMap.put("DESEDE", nVar9);
        hashMap.put("AES", nVar);
        n nVar16 = a.f11024c;
        hashMap.put("CAMELLIA", nVar16);
        n nVar17 = t4.a.f10413a;
        hashMap.put("SEED", nVar17);
        hashMap.put("DES", nVar10);
        hashMap3.put(u4.a.f10508u.q(), "CAST5");
        hashMap3.put(u4.a.f10509v.q(), "IDEA");
        hashMap3.put(u4.a.f10512y.q(), "Blowfish");
        hashMap3.put(u4.a.f10513z.q(), "Blowfish");
        hashMap3.put(u4.a.A.q(), "Blowfish");
        hashMap3.put(u4.a.B.q(), "Blowfish");
        hashMap3.put(x4.b.f11105d.q(), "DES");
        hashMap3.put(nVar10.q(), "DES");
        hashMap3.put(x4.b.f11108g.q(), "DES");
        hashMap3.put(x4.b.f11107f.q(), "DES");
        hashMap3.put(x4.b.f11109h.q(), "DESede");
        hashMap3.put(nVar9.q(), "DESede");
        hashMap3.put(nVar8.q(), "DESede");
        hashMap3.put(y4.b.f11300g2.q(), "RC2");
        hashMap3.put(nVar12.q(), "HmacSHA1");
        hashMap3.put(y4.b.f11298g0.q(), "HmacSHA224");
        hashMap3.put(nVar13.q(), "HmacSHA256");
        hashMap3.put(nVar14.q(), "HmacSHA384");
        hashMap3.put(nVar15.q(), "HmacSHA512");
        hashMap3.put(a.f11022a.q(), "Camellia");
        hashMap3.put(a.f11023b.q(), "Camellia");
        hashMap3.put(nVar16.q(), "Camellia");
        hashMap3.put(nVar4.q(), "Camellia");
        hashMap3.put(nVar5.q(), "Camellia");
        hashMap3.put(nVar6.q(), "Camellia");
        hashMap3.put(nVar7.q(), "SEED");
        hashMap3.put(nVar17.q(), "SEED");
        hashMap3.put(t4.a.f10414b.q(), "SEED");
        hashMap3.put(nVar11.q(), "GOST28147");
        hashMap3.put(nVar2.q(), "AES");
        hashMap3.put(nVar3.q(), "AES");
        hashMap3.put(nVar3.q(), "AES");
        hashtable.put("DESEDE", nVar9);
        hashtable.put("AES", nVar);
        hashtable.put("DES", nVar10);
        hashtable2.put("DES", "DES");
        hashtable2.put("DESEDE", "DES");
        hashtable2.put(nVar10.q(), "DES");
        hashtable2.put(nVar9.q(), "DES");
        hashtable2.put(nVar8.q(), "DES");
    }

    public BaseAgreementSpi(String str, DerivationFunction derivationFunction) {
        this.kaAlgorithm = str;
        this.kdf = derivationFunction;
    }

    protected static String getAlgorithm(String str) {
        if (str.indexOf(91) > 0) {
            return str.substring(0, str.indexOf(91));
        }
        if (str.startsWith(b.f10813s.q())) {
            return "AES";
        }
        if (str.startsWith(s4.a.f9945i.q())) {
            return "Serpent";
        }
        String str2 = nameTable.get(i.i(str));
        return str2 != null ? str2 : str;
    }

    protected static int getKeySize(String str) {
        if (str.indexOf(91) > 0) {
            return Integer.parseInt(str.substring(str.indexOf(91) + 1, str.indexOf(93)));
        }
        String i8 = i.i(str);
        Map<String, Integer> map = keySizes;
        if (!map.containsKey(i8)) {
            return -1;
        }
        return map.get(i8).intValue();
    }

    /* INFO: Access modifiers changed from: protected */
    public static byte[] trimZeroes(byte[] bArr) {
        if (bArr[0] != 0) {
            return bArr;
        }
        int i8 = 0;
        while (i8 < bArr.length && bArr[i8] == 0) {
            i8++;
        }
        int length = bArr.length - i8;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, i8, bArr2, 0, length);
        return bArr2;
    }

    protected abstract byte[] calcSecret();

    /* INFO: Access modifiers changed from: protected */
    @Override // javax.crypto.KeyAgreementSpi
    public int engineGenerateSecret(byte[] bArr, int i8) {
        byte[] engineGenerateSecret = engineGenerateSecret();
        if (bArr.length - i8 >= engineGenerateSecret.length) {
            System.arraycopy(engineGenerateSecret, 0, bArr, i8, engineGenerateSecret.length);
            return engineGenerateSecret.length;
        }
        throw new ShortBufferException(this.kaAlgorithm + " key agreement: need " + engineGenerateSecret.length + " bytes");
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // javax.crypto.KeyAgreementSpi
    public SecretKey engineGenerateSecret(String str) {
        DerivationParameters bVar;
        byte[] calcSecret = calcSecret();
        String i8 = i.i(str);
        Hashtable hashtable = oids;
        String q8 = hashtable.containsKey(i8) ? ((n) hashtable.get(i8)).q() : str;
        int keySize = getKeySize(q8);
        DerivationFunction derivationFunction = this.kdf;
        if (derivationFunction != null) {
            if (keySize >= 0) {
                int i9 = keySize / 8;
                byte[] bArr = new byte[i9];
                if (derivationFunction instanceof c) {
                    try {
                        bVar = new f5.b(new n(q8), keySize, calcSecret, this.ukmParameters);
                    } catch (IllegalArgumentException unused) {
                        throw new NoSuchAlgorithmException("no OID for algorithm: " + q8);
                    }
                } else {
                    bVar = new KDFParameters(calcSecret, this.ukmParameters);
                }
                this.kdf.init(bVar);
                this.kdf.generateBytes(bArr, 0, i9);
                calcSecret = bArr;
            } else {
                throw new NoSuchAlgorithmException("unknown algorithm encountered: " + q8);
            }
        } else if (keySize > 0) {
            int i10 = keySize / 8;
            byte[] bArr2 = new byte[i10];
            System.arraycopy(calcSecret, 0, bArr2, 0, i10);
            calcSecret = bArr2;
        }
        String algorithm = getAlgorithm(str);
        if (des.containsKey(algorithm)) {
            DESParameters.setOddParity(calcSecret);
        }
        return new SecretKeySpec(calcSecret, algorithm);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // javax.crypto.KeyAgreementSpi
    public byte[] engineGenerateSecret() {
        if (this.kdf == null) {
            return calcSecret();
        }
        throw new UnsupportedOperationException("KDF can only be used when algorithm is known");
    }
}
