package i3;

import f3.j;
import i3.d;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i extends h {
    public static int b(int i8, int i9) {
        return i8 < i9 ? i9 : i8;
    }

    public static long c(long j8, long j9) {
        return j8 < j9 ? j9 : j8;
    }

    public static int d(int i8, int i9) {
        return i8 > i9 ? i9 : i8;
    }

    public static long e(long j8, long j9) {
        return j8 > j9 ? j9 : j8;
    }

    public static int f(int i8, int i9, int i10) {
        if (i9 <= i10) {
            return i8 < i9 ? i9 : i8 > i10 ? i10 : i8;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i10 + " is less than minimum " + i9 + '.');
    }

    public static d g(int i8, int i9) {
        return d.f6998e.a(i8, i9, -1);
    }

    public static d h(d dVar, int i8) {
        j.d(dVar, "$this$step");
        h.a(i8 > 0, Integer.valueOf(i8));
        d.a aVar = d.f6998e;
        int a8 = dVar.a();
        int b8 = dVar.b();
        if (dVar.c() <= 0) {
            i8 = -i8;
        }
        return aVar.a(a8, b8, i8);
    }

    public static f i(int i8, int i9) {
        return i9 <= Integer.MIN_VALUE ? f.f7007h.a() : new f(i8, i9 - 1);
    }
}
