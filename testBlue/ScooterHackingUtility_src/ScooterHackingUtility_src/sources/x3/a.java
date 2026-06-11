package x3;

import f3.h;
import f3.j;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private d f11075a;

    /* renamed from: b  reason: collision with root package name */
    private long f11076b;

    /* renamed from: c  reason: collision with root package name */
    private final String f11077c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f11078d;

    public a(String str, boolean z7) {
        j.d(str, "name");
        this.f11077c = str;
        this.f11078d = z7;
        this.f11076b = -1L;
    }

    public /* synthetic */ a(String str, boolean z7, int i8, h hVar) {
        this(str, (i8 & 2) != 0 ? true : z7);
    }

    public final boolean a() {
        return this.f11078d;
    }

    public final String b() {
        return this.f11077c;
    }

    public final long c() {
        return this.f11076b;
    }

    public final d d() {
        return this.f11075a;
    }

    public final void e(d dVar) {
        j.d(dVar, "queue");
        d dVar2 = this.f11075a;
        if (dVar2 != dVar) {
            if (dVar2 == null) {
                this.f11075a = dVar;
                return;
            }
            throw new IllegalStateException("task is in multiple queues".toString());
        }
    }

    public abstract long f();

    public final void g(long j8) {
        this.f11076b = j8;
    }

    public String toString() {
        return this.f11077c;
    }
}
