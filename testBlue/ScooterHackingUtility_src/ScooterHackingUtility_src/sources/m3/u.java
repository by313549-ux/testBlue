package m3;

import f3.h;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public class u {

    /* renamed from: b  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f8323b = AtomicIntegerFieldUpdater.newUpdater(u.class, "_handled");
    private volatile /* synthetic */ int _handled;

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f8324a;

    public u(Throwable th, boolean z7) {
        this.f8324a = th;
        this._handled = z7 ? 1 : 0;
    }

    public /* synthetic */ u(Throwable th, boolean z7, int i8, h hVar) {
        this(th, (i8 & 2) != 0 ? false : z7);
    }

    /* WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean a() {
        return this._handled;
    }

    public final boolean b() {
        return f8323b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return m0.a(this) + '[' + this.f8324a + ']';
    }
}
