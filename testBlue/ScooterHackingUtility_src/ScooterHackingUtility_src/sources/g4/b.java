package g4;

import f3.j;
import l3.d;

/* loaded from: classes.dex */
public final class b {
    public static final byte[] a(String str) {
        j.d(str, "$this$asUtf8ToByteArray");
        byte[] bytes = str.getBytes(d.f7555a);
        j.c(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final String b(byte[] bArr) {
        j.d(bArr, "$this$toUtf8String");
        return new String(bArr, d.f7555a);
    }
}
