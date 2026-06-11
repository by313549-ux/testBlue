package o6;

import g6.e;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import l4.o;
import l4.w0;
import v6.g;
import y4.c;

/* loaded from: classes.dex */
public class a implements Key, PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private final i6.a f9040a;

    public a(c cVar) {
        this.f9040a = new i6.a(a(o.m(cVar.i()).o()));
    }

    private static short[] a(byte[] bArr) {
        int length = bArr.length / 2;
        short[] sArr = new short[length];
        for (int i8 = 0; i8 != length; i8++) {
            sArr[i8] = g.o(bArr, i8 * 2);
        }
        return sArr;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        return v6.a.d(this.f9040a.a(), ((a) obj).f9040a.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            d5.a aVar = new d5.a(e.f6781v);
            short[] a8 = this.f9040a.a();
            byte[] bArr = new byte[a8.length * 2];
            for (int i8 = 0; i8 != a8.length; i8++) {
                g.u(a8[i8], bArr, i8 * 2);
            }
            return new c(aVar, new w0(bArr)).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return v6.a.B(this.f9040a.a());
    }
}
