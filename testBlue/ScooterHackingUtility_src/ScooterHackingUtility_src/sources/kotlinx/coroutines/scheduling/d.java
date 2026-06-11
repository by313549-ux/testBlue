package kotlinx.coroutines.scheduling;

import f3.h;
import java.util.concurrent.RejectedExecutionException;
import m3.e1;
import m3.n0;
import x2.g;

/* loaded from: classes.dex */
public class d extends e1 {

    /* renamed from: d  reason: collision with root package name */
    private a f7489d;

    /* renamed from: e  reason: collision with root package name */
    private final int f7490e;

    /* renamed from: g  reason: collision with root package name */
    private final int f7491g;

    /* renamed from: h  reason: collision with root package name */
    private final long f7492h;

    /* renamed from: j  reason: collision with root package name */
    private final String f7493j;

    public d(int i8, int i9, long j8, String str) {
        this.f7490e = i8;
        this.f7491g = i9;
        this.f7492h = j8;
        this.f7493j = str;
        this.f7489d = R();
    }

    public d(int i8, int i9, String str) {
        this(i8, i9, m.f7510e, str);
    }

    public /* synthetic */ d(int i8, int i9, String str, int i10, h hVar) {
        this((i10 & 1) != 0 ? m.f7508c : i8, (i10 & 2) != 0 ? m.f7509d : i9, (i10 & 4) != 0 ? "DefaultDispatcher" : str);
    }

    private final a R() {
        return new a(this.f7490e, this.f7491g, this.f7492h, this.f7493j);
    }

    @Override // m3.b0
    public void P(g gVar, Runnable runnable) {
        try {
            a.m(this.f7489d, runnable, null, false, 6, null);
        } catch (RejectedExecutionException unused) {
            n0.f8290l.P(gVar, runnable);
        }
    }

    public final void S(Runnable runnable, k kVar, boolean z7) {
        try {
            this.f7489d.k(runnable, kVar, z7);
        } catch (RejectedExecutionException unused) {
            n0.f8290l.h0(this.f7489d.h(runnable, kVar));
        }
    }
}
