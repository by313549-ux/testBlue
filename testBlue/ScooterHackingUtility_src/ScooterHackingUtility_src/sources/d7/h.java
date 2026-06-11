package d7;

import f3.j;
import f3.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import v2.v;

/* loaded from: classes.dex */
public final class h {
    public static final String a(byte b8) {
        q qVar = q.f6531a;
        String format = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b8)}, 1));
        j.c(format, "java.lang.String.format(format, *args)");
        return format;
    }

    public static final String b(byte[] bArr) {
        List M;
        String B;
        j.d(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b8 : bArr) {
            arrayList.add(a(b8));
        }
        M = v.M(arrayList);
        B = v.B(M, "", null, null, 0, null, null, 62, null);
        return B;
    }
}
