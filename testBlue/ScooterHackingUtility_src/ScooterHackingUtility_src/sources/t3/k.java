package t3;

import f3.j;
import java.util.concurrent.TimeUnit;
import x3.e;
import y3.h;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final h f10311a;

    public k() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    /* WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(int i8, long j8, TimeUnit timeUnit) {
        this(new h(e.f11088h, i8, j8, timeUnit));
        j.d(timeUnit, "timeUnit");
    }

    public k(h hVar) {
        j.d(hVar, "delegate");
        this.f10311a = hVar;
    }

    public final h a() {
        return this.f10311a;
    }
}
