package c7;

import android.util.Log;
import e3.l;
import f3.j;
import f3.k;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import l3.d;
import u2.o;
import v2.g;
import v2.h;
import v2.v;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final String f4214a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f4215b;

    /* renamed from: g  reason: collision with root package name */
    private int f4220g;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f4216c = new byte[16];

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f4217d = new byte[16];

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f4218e = new byte[16];

    /* renamed from: f  reason: collision with root package name */
    private String f4219f = "";

    /* renamed from: h  reason: collision with root package name */
    private boolean f4221h = true;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a extends k implements l<Byte, CharSequence> {

        /* renamed from: c  reason: collision with root package name */
        public static final a f4222c = new a();

        a() {
            super(1);
        }

        public final CharSequence a(byte b8) {
            String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b8)}, 1));
            j.c(format, "java.lang.String.format(this, *args)");
            return format;
        }

        @Override // e3.l
        public /* bridge */ /* synthetic */ CharSequence t(Byte b8) {
            return a(b8.byteValue());
        }
    }

    public c(String str) {
        j.d(str, "_name");
        this.f4214a = str;
        byte[] bArr = {-105, -49, -72, 2, -124, 65, 67, -34, 86, 0, 43, 59, 52, 120, 10, 93};
        this.f4215b = bArr;
        Charset charset = d.f7555a;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        byte[] bytes = str.getBytes(charset);
        j.c(bytes, "(this as java.lang.String).getBytes(charset)");
        d(bytes, bArr);
    }

    private final byte[] a(byte[] bArr, byte[] bArr2) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        Cipher instance = Cipher.getInstance("AES");
        instance.init(1, secretKeySpec);
        byte[] doFinal = instance.doFinal(bArr);
        j.c(doFinal, "cipher.doFinal(fileData)");
        return doFinal;
    }

    private final byte[] b(byte[] bArr) {
        int length = bArr.length;
        long j8 = 0;
        int i8 = 0;
        while (i8 < length) {
            byte b8 = bArr[i8];
            i8++;
            j8 += b8;
        }
        long j9 = ~j8;
        return new byte[]{(byte) (j9 & 255), (byte) ((j9 >> 8) & 255)};
    }

    private final byte[] c(byte[] bArr, int i8) {
        byte[] bArr2 = new byte[16];
        int i9 = 3;
        int length = bArr.length - 3;
        byte[] bArr3 = new byte[16];
        bArr2[0] = 89;
        bArr2[1] = (byte) o.a(o.a((-16777216) & i8) >>> 24);
        bArr2[2] = (byte) o.a(o.a(16711680 & i8) >>> 16);
        bArr2[3] = (byte) o.a(o.a(65280 & i8) >>> 8);
        bArr2[4] = (byte) o.a(o.a(i8 & 255) >>> 0);
        System.arraycopy(this.f4216c, 0, bArr2, 5, 8);
        bArr2[15] = (byte) length;
        System.arraycopy(a(bArr2, this.f4218e), 0, bArr3, 0, 16);
        byte[] bArr4 = new byte[16];
        System.arraycopy(bArr, 0, bArr4, 0, 3);
        System.arraycopy(a(e(bArr4, bArr3), this.f4218e), 0, bArr3, 0, 16);
        while (length > 0) {
            int i10 = length <= 16 ? length : 16;
            byte[] bArr5 = new byte[16];
            System.arraycopy(bArr, i9, bArr5, 0, i10);
            System.arraycopy(a(e(bArr5, bArr3), this.f4218e), 0, bArr3, 0, 16);
            length -= i10;
            i9 += i10;
            bArr4 = bArr5;
        }
        bArr2[0] = 1;
        bArr2[15] = 0;
        System.arraycopy(a(bArr2, this.f4218e), 0, bArr4, 0, 4);
        System.arraycopy(bArr3, 0, bArr3, 0, 4);
        return e(bArr4, bArr3);
    }

    private final void d(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[32];
        g.e(bArr, bArr3, 0, 0, 0, 12, null);
        g.e(bArr2, bArr3, 16, 0, 0, 12, null);
        System.arraycopy(j(bArr3), 0, this.f4218e, 0, 16);
    }

    private final byte[] e(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = (byte[]) bArr.clone();
        int i8 = 0;
        for (byte b8 : bArr) {
            i8++;
            bArr3[i8] = (byte) (b8 ^ bArr2[i8]);
        }
        return bArr3;
    }

    private final byte[] f(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int length = bArr.length;
        byte[] bArr3 = new byte[16];
        byte[] bArr4 = new byte[16];
        int i8 = 0;
        while (length > 0) {
            int i9 = length <= 16 ? length : 16;
            System.arraycopy(bArr, i8, bArr3, 0, i9);
            System.arraycopy(a(this.f4215b, this.f4218e), 0, bArr4, 0, 16);
            System.arraycopy(e(bArr3, bArr4), 0, bArr2, i8, i9);
            length -= i9;
            i8 += i9;
        }
        return bArr2;
    }

    private final byte[] g(byte[] bArr, int i8) {
        byte[] bArr2 = new byte[bArr.length];
        byte[] bArr3 = new byte[16];
        for (int i9 = 0; i9 < 16; i9++) {
            bArr3[i9] = 0;
        }
        bArr3[0] = 1;
        bArr3[1] = (byte) o.a(o.a((-16777216) & i8) >>> 24);
        bArr3[2] = (byte) o.a(o.a(16711680 & i8) >>> 16);
        bArr3[3] = (byte) o.a(o.a(65280 & i8) >>> 8);
        bArr3[4] = (byte) o.a(o.a(i8 & 255) >>> 0);
        System.arraycopy(this.f4216c, 0, bArr3, 5, 8);
        bArr3[15] = 0;
        int length = bArr.length;
        byte[] bArr4 = new byte[16];
        byte[] bArr5 = new byte[16];
        int i10 = 0;
        while (length > 0) {
            bArr3[15] = (byte) (bArr3[15] + 1);
            byte b8 = bArr3[15];
            int i11 = length <= 16 ? length : 16;
            System.arraycopy(bArr, i10, bArr4, 0, i11);
            System.arraycopy(a(bArr3, this.f4218e), 0, bArr5, 0, 16);
            System.arraycopy(e(bArr4, bArr5), 0, bArr2, i10, i11);
            length -= i11;
            i10 += i11;
        }
        return bArr2;
    }

    private final byte[] j(byte[] bArr) {
        MessageDigest instance = MessageDigest.getInstance("SHA-1");
        j.c(instance, "getInstance(\"SHA-1\")");
        instance.update(bArr, 0, bArr.length);
        byte[] digest = instance.digest();
        j.c(digest, "md.digest()");
        return digest;
    }

    private final String k(byte[] bArr) {
        String v7;
        v7 = h.v(bArr, "", null, null, 0, null, a.f4222c, 30, null);
        return v7;
    }

    public final byte[] h(byte[] bArr) {
        byte[] g8;
        byte[] g9;
        int compare;
        byte[] f8;
        byte[] f9;
        j.d(bArr, "Data");
        byte[] bArr2 = new byte[bArr.length - 6];
        System.arraycopy(bArr, 0, bArr2, 0, 3);
        int a8 = o.a(o.a(this.f4220g & (-65536)) + o.a(o.a((int) ((bArr[bArr.length - 2] & 255) << 8)) + o.a(bArr[bArr.length - 1] & 255)));
        int length = bArr.length - 9;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, 3, bArr3, 0, length);
        if (a8 == 0) {
            if (!Arrays.equals(f(f(bArr3)), bArr3)) {
                System.out.println((Object) ('\\' + k(bArr3) + "\n\\" + k(f8) + "\n\\" + k(f9) + "\")"));
            }
            byte[] f10 = f(bArr3);
            System.arraycopy(f10, 0, bArr2, 3, f10.length);
            if (bArr2[0] == 90 && bArr2[1] == -91 && bArr2[2] == 30 && bArr2[3] == 33 && bArr2[4] == 62 && bArr2[5] == 91) {
                System.arraycopy(bArr2, 7, this.f4216c, 0, 16);
                String str = this.f4214a;
                Charset charset = d.f7555a;
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                byte[] bytes = str.getBytes(charset);
                j.c(bytes, "(this as java.lang.String).getBytes(charset)");
                d(bytes, this.f4216c);
            }
        } else {
            if (!Arrays.equals(g(g(bArr3, a8), a8), bArr3)) {
                System.out.println((Object) ("First Not eq \n\\" + k(bArr3) + "\n\\" + k(g8) + "\n\\" + k(g9) + "\")"));
            }
            byte[] g10 = g(bArr3, a8);
            System.arraycopy(g10, 0, bArr2, 3, g10.length);
            if (bArr2[0] == 90 && bArr2[1] == -91 && bArr2[2] == 0 && bArr2[3] == 33 && bArr2[4] == 62 && bArr2[5] == 92 && bArr2[6] == 1) {
                d(this.f4217d, this.f4216c);
            }
            compare = Integer.compare(this.f4220g ^ Integer.MIN_VALUE, a8 ^ Integer.MIN_VALUE);
            if (compare > 0) {
                this.f4220g = a8;
            }
            Log.d("ToothSErvice", j.i("contador decrypt = -> ", o.b(this.f4220g)));
        }
        return bArr2;
    }

    public final byte[] i(byte[] bArr) {
        byte[] bArr2;
        List B;
        List B2;
        j.d(bArr, "Data");
        byte[] bArr3 = new byte[152];
        System.arraycopy(bArr, 0, bArr3, 0, 3);
        int length = bArr.length - 3;
        byte[] bArr4 = new byte[length];
        System.arraycopy(bArr, 3, bArr4, 0, length);
        int i8 = this.f4220g;
        if (i8 == 0) {
            byte[] b8 = b(bArr4);
            byte[] f8 = f(bArr4);
            System.arraycopy(f8, 0, bArr3, 3, f8.length);
            bArr3[length + 3] = 0;
            bArr3[length + 4] = 0;
            bArr3[length + 5] = b8[0];
            bArr3[length + 6] = b8[1];
            bArr3[length + 7] = 0;
            bArr3[length + 8] = 0;
            B2 = h.B(bArr3, length + 9);
            bArr2 = v.K(B2);
            this.f4220g = o.a(this.f4220g + 1);
        } else {
            int a8 = o.a(i8 + 1);
            this.f4220g = a8;
            byte[] c8 = c(bArr, a8);
            byte[] g8 = g(bArr4, this.f4220g);
            System.arraycopy(g8, 0, bArr3, 3, g8.length);
            bArr3[length + 3] = c8[0];
            bArr3[length + 4] = c8[1];
            bArr3[length + 5] = c8[2];
            bArr3[length + 6] = c8[3];
            bArr3[length + 7] = (byte) o.a(o.a(this.f4220g & 65280) >>> 8);
            bArr3[length + 8] = (byte) o.a(o.a(this.f4220g & 255) >>> 0);
            B = h.B(bArr3, length + 9);
            bArr2 = v.K(B);
            if (bArr[0] == 90 && bArr[1] == -91 && bArr[2] == 16 && bArr[3] == 62 && bArr[4] == 33 && bArr[5] == 92 && bArr[6] == 0) {
                System.arraycopy(bArr, 7, this.f4217d, 0, 16);
            }
        }
        Log.d("ToothSErvice", j.i("encrypted -> ", k(bArr2)));
        return bArr2;
    }
}
