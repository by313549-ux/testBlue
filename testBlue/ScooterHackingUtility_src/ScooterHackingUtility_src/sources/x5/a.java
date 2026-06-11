package x5;

import d5.d;
import g6.e;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;
import l4.n;
import org.spongycastle.jcajce.provider.util.c;
import s5.b;
import s6.f;
import s6.g;

/* loaded from: classes.dex */
public final class a extends Provider implements s5.a {

    /* renamed from: a  reason: collision with root package name */
    private static String f11114a = "BouncyCastle Security Provider v1.58";

    /* renamed from: c  reason: collision with root package name */
    public static final b f11115c = new b();

    /* renamed from: d  reason: collision with root package name */
    private static final Map f11116d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private static final String[] f11117e = {"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF"};

    /* renamed from: g  reason: collision with root package name */
    private static final String[] f11118g = {"SipHash", "Poly1305"};

    /* renamed from: h  reason: collision with root package name */
    private static final String[] f11119h = {"AES", "ARC4", "ARIA", "Blowfish", "Camellia", "CAST5", "CAST6", "ChaCha", "DES", "DESede", "GOST28147", "Grainv1", "Grain128", "HC128", "HC256", "IDEA", "Noekeon", "RC2", "RC5", "RC6", "Rijndael", "Salsa20", "SEED", "Serpent", "Shacal2", "Skipjack", "SM4", "TEA", "Twofish", "Threefish", "VMPC", "VMPCKSA3", "XTEA", "XSalsa20", "OpenSSLPBKDF", "DSTU7624"};

    /* renamed from: j  reason: collision with root package name */
    private static final String[] f11120j = {"X509", "IES"};

    /* renamed from: l  reason: collision with root package name */
    private static final String[] f11121l = {"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM"};

    /* renamed from: m  reason: collision with root package name */
    private static final String[] f11122m = {"GOST3411", "Keccak", "MD2", "MD4", "MD5", "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "DSTU7564"};

    /* renamed from: n  reason: collision with root package name */
    private static final String[] f11123n = {"BC", "BCFKS", "PKCS12"};

    /* renamed from: p  reason: collision with root package name */
    private static final String[] f11124p = {"DRBG"};

    /* renamed from: x5.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0161a implements PrivilegedAction {
        C0161a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            a.this.t();
            return null;
        }
    }

    public a() {
        super("SC", 1.58d, f11114a);
        AccessController.doPrivileged(new C0161a());
    }

    private static c k(n nVar) {
        c cVar;
        Map map = f11116d;
        synchronized (map) {
            cVar = (c) map.get(nVar);
        }
        return cVar;
    }

    public static PrivateKey l(y4.c cVar) {
        c k8 = k(cVar.h().f());
        if (k8 == null) {
            return null;
        }
        return k8.generatePrivate(cVar);
    }

    public static PublicKey m(d dVar) {
        c k8 = k(dVar.f().f());
        if (k8 == null) {
            return null;
        }
        return k8.generatePublic(dVar);
    }

    private void o(String str, String[] strArr) {
        for (int i8 = 0; i8 != strArr.length; i8++) {
            Class a8 = t5.a.a(a.class, str + strArr[i8] + "$Mappings");
            if (a8 != null) {
                try {
                    ((org.spongycastle.jcajce.provider.util.a) a8.newInstance()).configure(this);
                } catch (Exception e8) {
                    throw new InternalError("cannot create instance of " + str + strArr[i8] + "$Mappings : " + e8);
                }
            }
        }
    }

    private void r() {
        a(e.f6777r, new q6.c());
        a(e.f6781v, new o6.c());
        a(e.f6782w, new f());
        a(e.B, new g());
        a(e.f6772m, new n6.f());
        a(e.f6773n, new n6.e());
        a(e.f6760a, new p6.c());
    }

    /* INFO: Access modifiers changed from: private */
    public void t() {
        o("org.spongycastle.jcajce.provider.digest.", f11122m);
        o("org.spongycastle.jcajce.provider.symmetric.", f11117e);
        o("org.spongycastle.jcajce.provider.symmetric.", f11118g);
        o("org.spongycastle.jcajce.provider.symmetric.", f11119h);
        o("org.spongycastle.jcajce.provider.asymmetric.", f11120j);
        o("org.spongycastle.jcajce.provider.asymmetric.", f11121l);
        o("org.spongycastle.jcajce.provider.keystore.", f11123n);
        o("org.spongycastle.jcajce.provider.drbg.", f11124p);
        r();
        put("X509Store.CERTIFICATE/COLLECTION", "org.spongycastle.jce.provider.X509StoreCertCollection");
        put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.spongycastle.jce.provider.X509StoreAttrCertCollection");
        put("X509Store.CRL/COLLECTION", "org.spongycastle.jce.provider.X509StoreCRLCollection");
        put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.spongycastle.jce.provider.X509StoreCertPairCollection");
        put("X509Store.CERTIFICATE/LDAP", "org.spongycastle.jce.provider.X509StoreLDAPCerts");
        put("X509Store.CRL/LDAP", "org.spongycastle.jce.provider.X509StoreLDAPCRLs");
        put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.spongycastle.jce.provider.X509StoreLDAPAttrCerts");
        put("X509Store.CERTIFICATEPAIR/LDAP", "org.spongycastle.jce.provider.X509StoreLDAPCertPairs");
        put("X509StreamParser.CERTIFICATE", "org.spongycastle.jce.provider.X509CertParser");
        put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.spongycastle.jce.provider.X509AttrCertParser");
        put("X509StreamParser.CRL", "org.spongycastle.jce.provider.X509CRLParser");
        put("X509StreamParser.CERTIFICATEPAIR", "org.spongycastle.jce.provider.X509CertPairParser");
        put("Cipher.BROKENPBEWITHMD5ANDDES", "org.spongycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
        put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.spongycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
        put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.spongycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
        put("CertPathValidator.RFC3281", "org.spongycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
        put("CertPathBuilder.RFC3281", "org.spongycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
        put("CertPathValidator.RFC3280", "org.spongycastle.jce.provider.PKIXCertPathValidatorSpi");
        put("CertPathBuilder.RFC3280", "org.spongycastle.jce.provider.PKIXCertPathBuilderSpi");
        put("CertPathValidator.PKIX", "org.spongycastle.jce.provider.PKIXCertPathValidatorSpi");
        put("CertPathBuilder.PKIX", "org.spongycastle.jce.provider.PKIXCertPathBuilderSpi");
        put("CertStore.Collection", "org.spongycastle.jce.provider.CertStoreCollectionSpi");
        put("CertStore.LDAP", "org.spongycastle.jce.provider.X509LDAPCertStoreSpi");
        put("CertStore.Multi", "org.spongycastle.jce.provider.MultiCertStoreSpi");
        put("Alg.Alias.CertStore.X509LDAP", "LDAP");
    }

    @Override // s5.a
    public void a(n nVar, c cVar) {
        Map map = f11116d;
        synchronized (map) {
            map.put(nVar, cVar);
        }
    }

    @Override // s5.a
    public void c(String str, String str2) {
        if (!containsKey(str)) {
            put(str, str2);
            return;
        }
        throw new IllegalStateException("duplicate provider key (" + str + ") found");
    }

    @Override // s5.a
    public void d(String str, Map<String, String> map) {
        for (String str2 : map.keySet()) {
            String str3 = str + " " + str2;
            if (!containsKey(str3)) {
                put(str3, map.get(str2));
            } else {
                throw new IllegalStateException("duplicate provider attribute key (" + str3 + ") found");
            }
        }
    }

    @Override // s5.a
    public boolean e(String str, String str2) {
        if (!containsKey(str + "." + str2)) {
            if (!containsKey("Alg.Alias." + str + "." + str2)) {
                return false;
            }
        }
        return true;
    }

    @Override // s5.a
    public void h(String str, n nVar, String str2) {
        c(str + "." + nVar, str2);
        c(str + ".OID." + nVar, str2);
    }
}
