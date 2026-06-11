package g4;

import f3.j;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: c  reason: collision with root package name */
    private static final int f6710c;

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicReference<v>[] f6711d;

    /* renamed from: e  reason: collision with root package name */
    public static final w f6712e = new w();

    /* renamed from: a  reason: collision with root package name */
    private static final int f6708a = 65536;

    /* renamed from: b  reason: collision with root package name */
    private static final v f6709b = new v(new byte[0], 0, 0, false, false);

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f6710c = highestOneBit;
        AtomicReference<v>[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i8 = 0; i8 < highestOneBit; i8++) {
            atomicReferenceArr[i8] = new AtomicReference<>();
        }
        f6711d = atomicReferenceArr;
    }

    private w() {
    }

    private final AtomicReference<v> a() {
        Thread currentThread = Thread.currentThread();
        j.c(currentThread, "Thread.currentThread()");
        return f6711d[(int) (currentThread.getId() & (f6710c - 1))];
    }

    public static final void b(v vVar) {
        AtomicReference<v> a8;
        v vVar2;
        j.d(vVar, "segment");
        if (!(vVar.f6706f == null && vVar.f6707g == null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (!vVar.f6704d && (vVar2 = (a8 = f6712e.a()).get()) != f6709b) {
            int i8 = vVar2 != null ? vVar2.f6703c : 0;
            if (i8 < f6708a) {
                vVar.f6706f = vVar2;
                vVar.f6702b = 0;
                vVar.f6703c = i8 + 8192;
                if (!a8.compareAndSet(vVar2, vVar)) {
                    vVar.f6706f = null;
                }
            }
        }
    }

    public static final v c() {
        AtomicReference<v> a8 = f6712e.a();
        v vVar = f6709b;
        v andSet = a8.getAndSet(vVar);
        if (andSet == vVar) {
            return new v();
        }
        if (andSet == null) {
            a8.set(null);
            return new v();
        }
        a8.set(andSet.f6706f);
        andSet.f6706f = null;
        andSet.f6703c = 0;
        return andSet;
    }
}
