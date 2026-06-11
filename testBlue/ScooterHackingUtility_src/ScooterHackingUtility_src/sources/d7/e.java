package d7;

import f3.j;
import i3.c;
import i3.f;
import i3.i;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PublicKey;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import l3.d;
import org.spongycastle.crypto.digests.SHA256Digest;
import org.spongycastle.crypto.params.HKDFParameters;
import v2.a0;
import v2.g;
import v2.h;
import v2.o;
import v2.v;
import v5.b;
import x5.a;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f5843a = new e();

    static {
        Security.addProvider(new a());
    }

    private e() {
    }

    public static /* synthetic */ byte[] b(e eVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, String str, int i8, Object obj) {
        return eVar.a(bArr, bArr2, bArr3, (i8 & 8) != 0 ? null : bArr4, (i8 & 16) != 0 ? null : str);
    }

    public static /* synthetic */ byte[] d(e eVar, byte[] bArr, byte[] bArr2, byte[] bArr3, String str, int i8, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            str = null;
        }
        return eVar.c(bArr, bArr2, bArr3, str, (i9 & 16) != 0 ? 32 : i8);
    }

    private final String l(int i8) {
        List D;
        int n8;
        String B;
        Object G;
        D = v.D(new c('a', 'z'), new c('0', '9'));
        f fVar = new f(1, i8);
        n8 = o.n(fVar, 10);
        ArrayList arrayList = new ArrayList(n8);
        Iterator<Integer> it = fVar.iterator();
        while (it.hasNext()) {
            ((a0) it).b();
            G = v.G(D, h3.c.f6867c);
            arrayList.add(Character.valueOf(((Character) G).charValue()));
        }
        B = v.B(arrayList, "", null, null, 0, null, null, 62, null);
        return B;
    }

    public static /* synthetic */ byte[] n(e eVar, byte[] bArr, byte[] bArr2, String str, int i8, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            i8 = 64;
        }
        return eVar.m(bArr, bArr2, str, i8);
    }

    public final byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, String str) {
        byte[] bArr5;
        byte[] k8;
        if (bArr == null || bArr2 == null) {
            return null;
        }
        if (bArr3 != null) {
            try {
                Cipher instance = Cipher.getInstance("AES/CCM/NoPadding");
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                int i8 = 0;
                if (bArr4 != null) {
                    i8 = bArr4.length * 8;
                }
                instance.init(2, secretKeySpec, new GCMParameterSpec(i8, bArr2));
                if (str != null) {
                    byte[] bytes = str.getBytes(d.f7555a);
                    j.c(bytes, "(this as java.lang.String).getBytes(charset)");
                    instance.updateAAD(bytes);
                }
                if (bArr4 != null) {
                    k8 = g.k(bArr3, bArr4);
                    bArr5 = instance.doFinal(k8);
                } else {
                    bArr5 = instance.doFinal(bArr3);
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return bArr5;
    }

    public final byte[] c(byte[] bArr, byte[] bArr2, byte[] bArr3, String str, int i8) {
        Cipher instance;
        if (bArr == null) {
            return null;
        }
        if (bArr2 != null) {
            try {
                instance = Cipher.getInstance("AES/CCM/NoPadding");
                instance.init(1, new SecretKeySpec(bArr, "AES"), new GCMParameterSpec(i8, bArr2));
                if (str != null) {
                    byte[] bytes = str.getBytes(d.f7555a);
                    j.c(bytes, "(this as java.lang.String).getBytes(charset)");
                    instance.updateAAD(bytes);
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return instance.doFinal(bArr3);
    }

    public final byte[] e(KeyPair keyPair, w5.c cVar) {
        KeyAgreement instance;
        if (keyPair == null) {
            return null;
        }
        if (cVar != null) {
            try {
                instance = KeyAgreement.getInstance("ECDH");
                instance.init(keyPair.getPrivate());
                instance.doPhase(cVar, true);
            } catch (Throwable unused) {
                return null;
            }
        }
        return instance.generateSecret();
    }

    public final byte[] f(byte[] bArr) {
        j.d(bArr, "data");
        int length = bArr.length;
        int i8 = 0;
        short s8 = 0;
        while (i8 < length) {
            byte b8 = bArr[i8];
            i8++;
            s8 = (short) (s8 + (b8 & 255));
        }
        short s9 = (short) (~s8);
        return new byte[]{(byte) (s9 & 255), (byte) ((s9 >> 8) & 255)};
    }

    public final byte[] g() {
        byte[] k8;
        String i8 = j.i("blt.4.159", l(10));
        Charset charset = d.f7555a;
        Objects.requireNonNull(i8, "null cannot be cast to non-null type java.lang.String");
        byte[] bytes = i8.getBytes(charset);
        j.c(bytes, "(this as java.lang.String).getBytes(charset)");
        k8 = g.k(new byte[]{0}, bytes);
        return k8;
    }

    public final KeyPair h() {
        try {
            KeyPairGenerator instance = KeyPairGenerator.getInstance("ECDH");
            instance.initialize(b.a("secp256r1"));
            return instance.generateKeyPair();
        } catch (Throwable unused) {
            return null;
        }
    }

    public final w5.c i(byte[] bArr) {
        byte[] k8;
        PublicKey generatePublic;
        if (bArr != null) {
            try {
                KeyFactory instance = KeyFactory.getInstance("ECDH");
                y5.c a8 = b.a("secp256r1");
                z5.d a9 = a8.a();
                k8 = g.k(new byte[]{4}, bArr);
                generatePublic = instance.generatePublic(new y5.g(a9.j(k8), a8));
                if (generatePublic == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.spongycastle.jce.interfaces.ECPublicKey");
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return (w5.c) generatePublic;
    }

    public final byte[] j(int i8) {
        return h3.c.f6867c.c(i8);
    }

    public final byte[] k(KeyPair keyPair) {
        f i8;
        byte[] y7;
        if (keyPair != null) {
            try {
                PublicKey publicKey = keyPair.getPublic();
                if (publicKey != null) {
                    byte[] l8 = ((w5.c) publicKey).getQ().l(false);
                    j.c(l8, "pubKeyData");
                    i8 = i.i(1, l8.length);
                    y7 = h.y(l8, i8);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type org.spongycastle.jce.interfaces.ECPublicKey");
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return y7;
    }

    public final byte[] m(byte[] bArr, byte[] bArr2, String str, int i8) {
        j.d(str, "info");
        if (bArr == null || bArr2 == null) {
            return null;
        }
        try {
            g5.i iVar = new g5.i(new SHA256Digest());
            byte[] bytes = str.getBytes(d.f7555a);
            j.c(bytes, "(this as java.lang.String).getBytes(charset)");
            iVar.init(new HKDFParameters(bArr, bArr2, bytes));
            byte[] bArr3 = new byte[i8];
            iVar.generateBytes(bArr3, 0, i8);
            return bArr3;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final byte[] o(byte[] bArr, byte[] bArr2) {
        Mac instance;
        if (bArr == null) {
            return null;
        }
        if (bArr2 != null) {
            try {
                instance = Mac.getInstance("HmacSHA256");
                instance.init(new SecretKeySpec(bArr, "HmacSHA256"));
            } catch (Throwable unused) {
                return null;
            }
        }
        return instance.doFinal(bArr2);
    }
}
