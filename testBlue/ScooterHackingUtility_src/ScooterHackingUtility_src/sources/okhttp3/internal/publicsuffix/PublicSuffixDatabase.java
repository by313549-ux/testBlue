package okhttp3.internal.publicsuffix;

import f3.h;
import f3.j;
import g4.g;
import g4.l;
import g4.o;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import k3.e;
import k3.k;
import l3.q;
import u2.r;
import u3.b;
import v2.m;
import v2.v;

/* loaded from: classes.dex */
public final class PublicSuffixDatabase {

    /* renamed from: f  reason: collision with root package name */
    private static final List<String> f9053f;

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f9056a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private final CountDownLatch f9057b = new CountDownLatch(1);

    /* renamed from: c  reason: collision with root package name */
    private byte[] f9058c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f9059d;

    /* renamed from: h  reason: collision with root package name */
    public static final a f9055h = new a(null);

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f9052e = {(byte) 42};

    /* renamed from: g  reason: collision with root package name */
    private static final PublicSuffixDatabase f9054g = new PublicSuffixDatabase();

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        /* INFO: Access modifiers changed from: private */
        public final String b(byte[] bArr, byte[][] bArr2, int i8) {
            int i9;
            int i10;
            int b8;
            int length = bArr.length;
            int i11 = 0;
            while (i11 < length) {
                int i12 = (i11 + length) / 2;
                while (i12 > -1 && bArr[i12] != ((byte) 10)) {
                    i12--;
                }
                int i13 = i12 + 1;
                int i14 = 1;
                while (true) {
                    i9 = i13 + i14;
                    if (bArr[i9] == ((byte) 10)) {
                        break;
                    }
                    i14++;
                }
                int i15 = i9 - i13;
                int i16 = i8;
                boolean z7 = false;
                int i17 = 0;
                int i18 = 0;
                while (true) {
                    if (z7) {
                        i10 = 46;
                        z7 = false;
                    } else {
                        i10 = b.b(bArr2[i16][i17], 255);
                        z7 = z7;
                    }
                    b8 = i10 - b.b(bArr[i13 + i18], 255);
                    if (b8 != 0) {
                        break;
                    }
                    i18++;
                    i17++;
                    if (i18 == i15) {
                        break;
                    } else if (bArr2[i16].length == i17) {
                        if (i16 == bArr2.length - 1) {
                            break;
                        }
                        i16++;
                        z7 = true;
                        i17 = -1;
                    }
                }
                if (b8 >= 0) {
                    if (b8 <= 0) {
                        int i19 = i15 - i18;
                        int length2 = bArr2[i16].length - i17;
                        int length3 = bArr2.length;
                        for (int i20 = i16 + 1; i20 < length3; i20++) {
                            length2 += bArr2[i20].length;
                        }
                        if (length2 >= i19) {
                            if (length2 <= i19) {
                                Charset charset = StandardCharsets.UTF_8;
                                j.c(charset, "UTF_8");
                                return new String(bArr, i13, i15, charset);
                            }
                        }
                    }
                    i11 = i9 + 1;
                }
                length = i13 - 1;
            }
            return null;
        }

        public final PublicSuffixDatabase c() {
            return PublicSuffixDatabase.f9054g;
        }
    }

    static {
        List<String> b8;
        b8 = m.b("*");
        f9053f = b8;
    }

    /* WARN: Code restructure failed: missing block: B:57:0x00e0, code lost:
        r4 = l3.q.g0(r8, new char[]{'.'}, false, 0, 6, null);
     */
    /* WARN: Code restructure failed: missing block: B:61:0x00f7, code lost:
        r1 = l3.q.g0(r5, new char[]{'.'}, false, 0, 6, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.util.List<java.lang.String> b(java.util.List<java.lang.String> r18) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.b(java.util.List):java.util.List");
    }

    private final void d() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream != null) {
            g b8 = o.b(new l(o.e(resourceAsStream)));
            th = null;
            try {
                byte[] I = b8.I(b8.r());
                byte[] I2 = b8.I(b8.r());
                r rVar = r.f10475a;
                synchronized (this) {
                    j.b(I);
                    this.f9058c = I;
                    j.b(I2);
                    this.f9059d = I2;
                }
                this.f9057b.countDown();
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    private final void e() {
        boolean z7 = false;
        while (true) {
            try {
                try {
                    d();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z7 = true;
                } catch (IOException e8) {
                    c4.h.f4052c.g().j("Failed to read public suffix list", 5, e8);
                    if (z7) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z7) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z7) {
            Thread.currentThread().interrupt();
        }
    }

    private final List<String> f(String str) {
        List<String> g02;
        Object C;
        List<String> t8;
        g02 = q.g0(str, new char[]{'.'}, false, 0, 6, null);
        C = v.C(g02);
        if (!j.a((String) C, "")) {
            return g02;
        }
        t8 = v.t(g02, 1);
        return t8;
    }

    public final String c(String str) {
        e s8;
        e e8;
        String h8;
        j.d(str, "domain");
        String unicode = IDN.toUnicode(str);
        j.c(unicode, "unicodeDomain");
        List<String> f8 = f(unicode);
        List<String> b8 = b(f8);
        if (f8.size() == b8.size() && b8.get(0).charAt(0) != '!') {
            return null;
        }
        char charAt = b8.get(0).charAt(0);
        int size = f8.size();
        int size2 = b8.size();
        if (charAt != '!') {
            size2++;
        }
        s8 = v.s(f(str));
        e8 = k.e(s8, size - size2);
        h8 = k.h(e8, ".", null, null, 0, null, null, 62, null);
        return h8;
    }
}
