package n3;

import android.os.Handler;
import android.os.Looper;
import e3.l;
import f3.h;
import f3.j;
import f3.k;
import m3.i;
import m3.v0;
import u2.r;
import x2.g;

/* loaded from: classes.dex */
public final class a extends b {
    private volatile a _immediate;

    /* renamed from: c  reason: collision with root package name */
    private final a f8609c;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f8610d;

    /* renamed from: e  reason: collision with root package name */
    private final String f8611e;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f8612g;

    /* renamed from: n3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0129a implements v0 {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Runnable f8614c;

        C0129a(Runnable runnable) {
            this.f8614c = runnable;
        }

        @Override // m3.v0
        public void d() {
            a.this.f8610d.removeCallbacks(this.f8614c);
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements Runnable {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ i f8616c;

        public b(i iVar) {
            this.f8616c = iVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f8616c.o(a.this, r.f10475a);
        }
    }

    /* loaded from: classes.dex */
    static final class c extends k implements l<Throwable, r> {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Runnable f8618d;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Runnable runnable) {
            super(1);
            this.f8618d = runnable;
        }

        public final void a(Throwable th) {
            a.this.f8610d.removeCallbacks(this.f8618d);
        }

        @Override // e3.l
        public /* bridge */ /* synthetic */ r t(Throwable th) {
            a(th);
            return r.f10475a;
        }
    }

    public a(Handler handler, String str) {
        this(handler, str, false);
    }

    public /* synthetic */ a(Handler handler, String str, int i8, h hVar) {
        this(handler, (i8 & 2) != 0 ? null : str);
    }

    /* WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Handler handler, String str, boolean z7) {
        super(null);
        a aVar = null;
        this.f8610d = handler;
        this.f8611e = str;
        this.f8612g = z7;
        this._immediate = z7 ? this : aVar;
        a aVar2 = this._immediate;
        if (aVar2 == null) {
            aVar2 = new a(handler, str, true);
            this._immediate = aVar2;
            r rVar = r.f10475a;
        }
        this.f8609c = aVar2;
    }

    @Override // n3.b, m3.p0
    public v0 J(long j8, Runnable runnable, g gVar) {
        long e8;
        Handler handler = this.f8610d;
        e8 = i3.i.e(j8, 4611686018427387903L);
        handler.postDelayed(runnable, e8);
        return new C0129a(runnable);
    }

    @Override // m3.b0
    public void P(g gVar, Runnable runnable) {
        this.f8610d.post(runnable);
    }

    @Override // m3.b0
    public boolean Q(g gVar) {
        return !this.f8612g || (j.a(Looper.myLooper(), this.f8610d.getLooper()) ^ true);
    }

    /* renamed from: U */
    public a R() {
        return this.f8609c;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && ((a) obj).f8610d == this.f8610d;
    }

    public int hashCode() {
        return System.identityHashCode(this.f8610d);
    }

    @Override // m3.p0
    public void j(long j8, i<? super r> iVar) {
        long e8;
        b bVar = new b(iVar);
        Handler handler = this.f8610d;
        e8 = i3.i.e(j8, 4611686018427387903L);
        handler.postDelayed(bVar, e8);
        iVar.r(new c(bVar));
    }

    @Override // m3.v1, m3.b0
    public String toString() {
        String S = S();
        if (S != null) {
            return S;
        }
        String str = this.f8611e;
        if (str == null) {
            str = this.f8610d.toString();
        }
        if (!this.f8612g) {
            return str;
        }
        return str + ".immediate";
    }
}
