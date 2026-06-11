package b4;

import b4.h;
import f3.m;
import f3.n;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import u2.r;

/* loaded from: classes.dex */
public final class f implements Closeable {
    private static final m V0;
    public static final c W0 = new c(null);
    private long H;
    private long K0;
    private final m L0;
    private m M0;
    private long N0;
    private long O0;
    private long P0;
    private long Q;
    private long Q0;
    private final Socket R0;
    private final j S0;
    private final e T0;
    private final Set<Integer> U0;

    /* renamed from: a */
    private final boolean f3692a;

    /* renamed from: c */
    private final d f3693c;

    /* renamed from: d */
    private final Map<Integer, i> f3694d = new LinkedHashMap();

    /* renamed from: e */
    private final String f3695e;

    /* renamed from: g */
    private int f3696g;

    /* renamed from: h */
    private int f3697h;

    /* renamed from: j */
    private boolean f3698j;

    /* renamed from: l */
    private final x3.e f3699l;

    /* renamed from: m */
    private final x3.d f3700m;

    /* renamed from: n */
    private final x3.d f3701n;

    /* renamed from: p */
    private final x3.d f3702p;

    /* renamed from: q */
    private final l f3703q;

    /* renamed from: x */
    private long f3704x;

    /* renamed from: y */
    private long f3705y;

    /* renamed from: z */
    private long f3706z;

    /* loaded from: classes.dex */
    public static final class a extends x3.a {

        /* renamed from: e */
        final /* synthetic */ String f3707e;

        /* renamed from: f */
        final /* synthetic */ f f3708f;

        /* renamed from: g */
        final /* synthetic */ long f3709g;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, f fVar, long j8) {
            super(str2, false, 2, null);
            this.f3707e = str;
            this.f3708f = fVar;
            this.f3709g = j8;
        }

        @Override // x3.a
        public long f() {
            boolean z7;
            synchronized (this.f3708f) {
                if (this.f3708f.f3705y < this.f3708f.f3704x) {
                    z7 = true;
                } else {
                    this.f3708f.f3704x++;
                    z7 = false;
                }
            }
            f fVar = this.f3708f;
            if (z7) {
                fVar.T(null);
                return -1L;
            }
            fVar.x0(false, 1, 0);
            return this.f3709g;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a */
        public Socket f3710a;

        /* renamed from: b */
        public String f3711b;

        /* renamed from: c */
        public g4.g f3712c;

        /* renamed from: d */
        public g4.f f3713d;

        /* renamed from: e */
        private d f3714e = d.f3719a;

        /* renamed from: f */
        private l f3715f = l.f3849a;

        /* renamed from: g */
        private int f3716g;

        /* renamed from: h */
        private boolean f3717h;

        /* renamed from: i */
        private final x3.e f3718i;

        public b(boolean z7, x3.e eVar) {
            f3.j.d(eVar, "taskRunner");
            this.f3717h = z7;
            this.f3718i = eVar;
        }

        public final f a() {
            return new f(this);
        }

        public final boolean b() {
            return this.f3717h;
        }

        public final String c() {
            String str = this.f3711b;
            if (str == null) {
                f3.j.m("connectionName");
            }
            return str;
        }

        public final d d() {
            return this.f3714e;
        }

        public final int e() {
            return this.f3716g;
        }

        public final l f() {
            return this.f3715f;
        }

        public final g4.f g() {
            g4.f fVar = this.f3713d;
            if (fVar == null) {
                f3.j.m("sink");
            }
            return fVar;
        }

        public final Socket h() {
            Socket socket = this.f3710a;
            if (socket == null) {
                f3.j.m("socket");
            }
            return socket;
        }

        public final g4.g i() {
            g4.g gVar = this.f3712c;
            if (gVar == null) {
                f3.j.m("source");
            }
            return gVar;
        }

        public final x3.e j() {
            return this.f3718i;
        }

        public final b k(d dVar) {
            f3.j.d(dVar, "listener");
            this.f3714e = dVar;
            return this;
        }

        public final b l(int i8) {
            this.f3716g = i8;
            return this;
        }

        public final b m(Socket socket, String str, g4.g gVar, g4.f fVar) {
            StringBuilder sb;
            f3.j.d(socket, "socket");
            f3.j.d(str, "peerName");
            f3.j.d(gVar, "source");
            f3.j.d(fVar, "sink");
            this.f3710a = socket;
            if (this.f3717h) {
                sb = new StringBuilder();
                sb.append(u3.b.f10484i);
                sb.append(' ');
            } else {
                sb = new StringBuilder();
                sb.append("MockWebServer ");
            }
            sb.append(str);
            this.f3711b = sb.toString();
            this.f3712c = gVar;
            this.f3713d = fVar;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(f3.h hVar) {
            this();
        }

        public final m a() {
            return f.V0;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class d {

        /* renamed from: b */
        public static final b f3720b = new b(null);

        /* renamed from: a */
        public static final d f3719a = new a();

        /* loaded from: classes.dex */
        public static final class a extends d {
            a() {
            }

            @Override // b4.f.d
            public void b(i iVar) {
                f3.j.d(iVar, "stream");
                iVar.d(b.REFUSED_STREAM, null);
            }
        }

        /* loaded from: classes.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(f3.h hVar) {
                this();
            }
        }

        public void a(f fVar, m mVar) {
            f3.j.d(fVar, "connection");
            f3.j.d(mVar, "settings");
        }

        public abstract void b(i iVar);
    }

    /* loaded from: classes.dex */
    public final class e implements h.c, e3.a<r> {

        /* renamed from: a */
        private final h f3721a;

        /* renamed from: c */
        final /* synthetic */ f f3722c;

        /* loaded from: classes.dex */
        public static final class a extends x3.a {

            /* renamed from: e */
            final /* synthetic */ String f3723e;

            /* renamed from: f */
            final /* synthetic */ boolean f3724f;

            /* renamed from: g */
            final /* synthetic */ e f3725g;

            /* renamed from: h */
            final /* synthetic */ n f3726h;

            /* renamed from: i */
            final /* synthetic */ boolean f3727i;

            /* renamed from: j */
            final /* synthetic */ m f3728j;

            /* renamed from: k */
            final /* synthetic */ m f3729k;

            /* renamed from: l */
            final /* synthetic */ n f3730l;

            /* WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z7, String str2, boolean z8, e eVar, n nVar, boolean z9, m mVar, m mVar2, n nVar2) {
                super(str2, z8);
                this.f3723e = str;
                this.f3724f = z7;
                this.f3725g = eVar;
                this.f3726h = nVar;
                this.f3727i = z9;
                this.f3728j = mVar;
                this.f3729k = mVar2;
                this.f3730l = nVar2;
            }

            @Override // x3.a
            public long f() {
                this.f3725g.f3722c.X().a(this.f3725g.f3722c, (m) this.f3726h.f6528a);
                return -1L;
            }
        }

        /* loaded from: classes.dex */
        public static final class b extends x3.a {

            /* renamed from: e */
            final /* synthetic */ String f3731e;

            /* renamed from: f */
            final /* synthetic */ boolean f3732f;

            /* renamed from: g */
            final /* synthetic */ i f3733g;

            /* renamed from: h */
            final /* synthetic */ e f3734h;

            /* renamed from: i */
            final /* synthetic */ i f3735i;

            /* renamed from: j */
            final /* synthetic */ int f3736j;

            /* renamed from: k */
            final /* synthetic */ List f3737k;

            /* renamed from: l */
            final /* synthetic */ boolean f3738l;

            /* WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z7, String str2, boolean z8, i iVar, e eVar, i iVar2, int i8, List list, boolean z9) {
                super(str2, z8);
                this.f3731e = str;
                this.f3732f = z7;
                this.f3733g = iVar;
                this.f3734h = eVar;
                this.f3735i = iVar2;
                this.f3736j = i8;
                this.f3737k = list;
                this.f3738l = z9;
            }

            @Override // x3.a
            public long f() {
                try {
                    this.f3734h.f3722c.X().b(this.f3733g);
                    return -1L;
                } catch (IOException e8) {
                    c4.h g8 = c4.h.f4052c.g();
                    g8.j("Http2Connection.Listener failure for " + this.f3734h.f3722c.V(), 4, e8);
                    try {
                        this.f3733g.d(b.PROTOCOL_ERROR, e8);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* loaded from: classes.dex */
        public static final class c extends x3.a {

            /* renamed from: e */
            final /* synthetic */ String f3739e;

            /* renamed from: f */
            final /* synthetic */ boolean f3740f;

            /* renamed from: g */
            final /* synthetic */ e f3741g;

            /* renamed from: h */
            final /* synthetic */ int f3742h;

            /* renamed from: i */
            final /* synthetic */ int f3743i;

            /* WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z7, String str2, boolean z8, e eVar, int i8, int i9) {
                super(str2, z8);
                this.f3739e = str;
                this.f3740f = z7;
                this.f3741g = eVar;
                this.f3742h = i8;
                this.f3743i = i9;
            }

            @Override // x3.a
            public long f() {
                this.f3741g.f3722c.x0(true, this.f3742h, this.f3743i);
                return -1L;
            }
        }

        /* loaded from: classes.dex */
        public static final class d extends x3.a {

            /* renamed from: e */
            final /* synthetic */ String f3744e;

            /* renamed from: f */
            final /* synthetic */ boolean f3745f;

            /* renamed from: g */
            final /* synthetic */ e f3746g;

            /* renamed from: h */
            final /* synthetic */ boolean f3747h;

            /* renamed from: i */
            final /* synthetic */ m f3748i;

            /* WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, boolean z7, String str2, boolean z8, e eVar, boolean z9, m mVar) {
                super(str2, z8);
                this.f3744e = str;
                this.f3745f = z7;
                this.f3746g = eVar;
                this.f3747h = z9;
                this.f3748i = mVar;
            }

            @Override // x3.a
            public long f() {
                this.f3746g.n(this.f3747h, this.f3748i);
                return -1L;
            }
        }

        public e(f fVar, h hVar) {
            f3.j.d(hVar, "reader");
            this.f3722c = fVar;
            this.f3721a = hVar;
        }

        @Override // b4.h.c
        public void a(boolean z7, int i8, int i9, List<c> list) {
            f3.j.d(list, "headerBlock");
            if (this.f3722c.m0(i8)) {
                this.f3722c.j0(i8, list, z7);
                return;
            }
            synchronized (this.f3722c) {
                i b02 = this.f3722c.b0(i8);
                if (b02 != null) {
                    r rVar = r.f10475a;
                    b02.x(u3.b.K(list), z7);
                } else if (!this.f3722c.f3698j) {
                    if (i8 > this.f3722c.W()) {
                        if (i8 % 2 != this.f3722c.Y() % 2) {
                            i iVar = new i(i8, this.f3722c, false, z7, u3.b.K(list));
                            this.f3722c.p0(i8);
                            this.f3722c.c0().put(Integer.valueOf(i8), iVar);
                            String str = this.f3722c.V() + '[' + i8 + "] onStream";
                            this.f3722c.f3699l.i().i(new b(str, true, str, true, iVar, this, b02, i8, list, z7), 0L);
                        }
                    }
                }
            }
        }

        @Override // b4.h.c
        public void b() {
        }

        @Override // e3.a
        public /* bridge */ /* synthetic */ r c() {
            o();
            return r.f10475a;
        }

        @Override // b4.h.c
        public void d(int i8, b bVar) {
            f3.j.d(bVar, "errorCode");
            if (this.f3722c.m0(i8)) {
                this.f3722c.l0(i8, bVar);
                return;
            }
            i n02 = this.f3722c.n0(i8);
            if (n02 != null) {
                n02.y(bVar);
            }
        }

        @Override // b4.h.c
        public void f(int i8, long j8) {
            Object obj;
            if (i8 == 0) {
                Object obj2 = this.f3722c;
                synchronized (obj2) {
                    f fVar = this.f3722c;
                    fVar.Q0 = fVar.d0() + j8;
                    f fVar2 = this.f3722c;
                    if (fVar2 != null) {
                        fVar2.notifyAll();
                        r rVar = r.f10475a;
                        obj = obj2;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                    }
                }
            } else {
                i b02 = this.f3722c.b0(i8);
                if (b02 != null) {
                    synchronized (b02) {
                        b02.a(j8);
                        r rVar2 = r.f10475a;
                        obj = b02;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // b4.h.c
        public void g(int i8, b bVar, g4.h hVar) {
            int i9;
            i[] iVarArr;
            f3.j.d(bVar, "errorCode");
            f3.j.d(hVar, "debugData");
            hVar.y();
            synchronized (this.f3722c) {
                Object[] array = this.f3722c.c0().values().toArray(new i[0]);
                if (array != null) {
                    iVarArr = (i[]) array;
                    this.f3722c.f3698j = true;
                    r rVar = r.f10475a;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            for (i iVar : iVarArr) {
                if (iVar.j() > i8 && iVar.t()) {
                    iVar.y(b.REFUSED_STREAM);
                    this.f3722c.n0(iVar.j());
                }
            }
        }

        @Override // b4.h.c
        public void h(int i8, int i9, List<c> list) {
            f3.j.d(list, "requestHeaders");
            this.f3722c.k0(i9, list);
        }

        @Override // b4.h.c
        public void i(boolean z7, int i8, int i9) {
            if (z7) {
                synchronized (this.f3722c) {
                    if (i8 == 1) {
                        this.f3722c.f3705y++;
                    } else if (i8 != 2) {
                        if (i8 == 3) {
                            this.f3722c.Q++;
                            f fVar = this.f3722c;
                            if (fVar != null) {
                                fVar.notifyAll();
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                            }
                        }
                        r rVar = r.f10475a;
                    } else {
                        this.f3722c.H++;
                    }
                }
                return;
            }
            String str = this.f3722c.V() + " ping";
            this.f3722c.f3700m.i(new c(str, true, str, true, this, i8, i9), 0L);
        }

        @Override // b4.h.c
        public void j(boolean z7, m mVar) {
            f3.j.d(mVar, "settings");
            String str = this.f3722c.V() + " applyAndAckSettings";
            this.f3722c.f3700m.i(new d(str, true, str, true, this, z7, mVar), 0L);
        }

        @Override // b4.h.c
        public void l(int i8, int i9, int i10, boolean z7) {
        }

        @Override // b4.h.c
        public void m(boolean z7, int i8, g4.g gVar, int i9) {
            f3.j.d(gVar, "source");
            if (this.f3722c.m0(i8)) {
                this.f3722c.i0(i8, gVar, i9, z7);
                return;
            }
            i b02 = this.f3722c.b0(i8);
            if (b02 == null) {
                this.f3722c.z0(i8, b.PROTOCOL_ERROR);
                long j8 = i9;
                this.f3722c.u0(j8);
                gVar.skip(j8);
                return;
            }
            b02.w(gVar, i9);
            if (z7) {
                b02.x(u3.b.f10477b, true);
            }
        }

        /* WARN: Can't wrap try/catch for region: R(15:51|6|(1:8)(1:9)|10|(2:15|(10:17|21|22|49|23|24|52|25|28|29)(2:18|19))|20|21|22|49|23|24|52|25|28|29) */
        /* WARN: Code restructure failed: missing block: B:26:0x00d6, code lost:
            r0 = move-exception;
         */
        /* WARN: Code restructure failed: missing block: B:27:0x00d7, code lost:
            r21.f3722c.T(r0);
         */
        /* WARN: Multi-variable type inference failed */
        /* WARN: Type inference failed for: r2v0, types: [T, b4.m] */
        /* WARN: Type inference failed for: r2v14 */
        /* WARN: Type inference failed for: r2v15 */
        /* WARN: Unknown variable types count: 1 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void n(boolean r22, b4.m r23) {
            /*
                Method dump skipped, instructions count: 267
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: b4.f.e.n(boolean, b4.m):void");
        }

        /* WARN: Multi-variable type inference failed */
        /* WARN: Type inference failed for: r0v0, types: [b4.b] */
        /* WARN: Type inference failed for: r0v3 */
        /* WARN: Type inference failed for: r0v4, types: [b4.h, java.io.Closeable] */
        public void o() {
            Throwable th;
            b bVar;
            b bVar2 = b.INTERNAL_ERROR;
            IOException e8 = null;
            try {
                try {
                    this.f3721a.g(this);
                    while (this.f3721a.e(false, this)) {
                    }
                    b bVar3 = b.NO_ERROR;
                    try {
                        this.f3722c.S(bVar3, b.CANCEL, null);
                        bVar = bVar3;
                    } catch (IOException e9) {
                        e8 = e9;
                        b bVar4 = b.PROTOCOL_ERROR;
                        f fVar = this.f3722c;
                        fVar.S(bVar4, bVar4, e8);
                        bVar = fVar;
                        bVar2 = this.f3721a;
                        u3.b.i(bVar2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.f3722c.S(bVar, bVar2, e8);
                    u3.b.i(this.f3721a);
                    throw th;
                }
            } catch (IOException e10) {
                e8 = e10;
            } catch (Throwable th3) {
                th = th3;
                bVar = bVar2;
                this.f3722c.S(bVar, bVar2, e8);
                u3.b.i(this.f3721a);
                throw th;
            }
            bVar2 = this.f3721a;
            u3.b.i(bVar2);
        }
    }

    /* renamed from: b4.f$f */
    /* loaded from: classes.dex */
    public static final class C0054f extends x3.a {

        /* renamed from: e */
        final /* synthetic */ String f3749e;

        /* renamed from: f */
        final /* synthetic */ boolean f3750f;

        /* renamed from: g */
        final /* synthetic */ f f3751g;

        /* renamed from: h */
        final /* synthetic */ int f3752h;

        /* renamed from: i */
        final /* synthetic */ g4.e f3753i;

        /* renamed from: j */
        final /* synthetic */ int f3754j;

        /* renamed from: k */
        final /* synthetic */ boolean f3755k;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0054f(String str, boolean z7, String str2, boolean z8, f fVar, int i8, g4.e eVar, int i9, boolean z9) {
            super(str2, z8);
            this.f3749e = str;
            this.f3750f = z7;
            this.f3751g = fVar;
            this.f3752h = i8;
            this.f3753i = eVar;
            this.f3754j = i9;
            this.f3755k = z9;
        }

        @Override // x3.a
        public long f() {
            try {
                boolean d8 = this.f3751g.f3703q.d(this.f3752h, this.f3753i, this.f3754j, this.f3755k);
                if (d8) {
                    this.f3751g.e0().F(this.f3752h, b.CANCEL);
                }
                if (!d8 && !this.f3755k) {
                    return -1L;
                }
                synchronized (this.f3751g) {
                    this.f3751g.U0.remove(Integer.valueOf(this.f3752h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class g extends x3.a {

        /* renamed from: e */
        final /* synthetic */ String f3756e;

        /* renamed from: f */
        final /* synthetic */ boolean f3757f;

        /* renamed from: g */
        final /* synthetic */ f f3758g;

        /* renamed from: h */
        final /* synthetic */ int f3759h;

        /* renamed from: i */
        final /* synthetic */ List f3760i;

        /* renamed from: j */
        final /* synthetic */ boolean f3761j;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z7, String str2, boolean z8, f fVar, int i8, List list, boolean z9) {
            super(str2, z8);
            this.f3756e = str;
            this.f3757f = z7;
            this.f3758g = fVar;
            this.f3759h = i8;
            this.f3760i = list;
            this.f3761j = z9;
        }

        @Override // x3.a
        public long f() {
            boolean b8 = this.f3758g.f3703q.b(this.f3759h, this.f3760i, this.f3761j);
            if (b8) {
                try {
                    this.f3758g.e0().F(this.f3759h, b.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!b8 && !this.f3761j) {
                return -1L;
            }
            synchronized (this.f3758g) {
                this.f3758g.U0.remove(Integer.valueOf(this.f3759h));
            }
            return -1L;
        }
    }

    /* loaded from: classes.dex */
    public static final class h extends x3.a {

        /* renamed from: e */
        final /* synthetic */ String f3762e;

        /* renamed from: f */
        final /* synthetic */ boolean f3763f;

        /* renamed from: g */
        final /* synthetic */ f f3764g;

        /* renamed from: h */
        final /* synthetic */ int f3765h;

        /* renamed from: i */
        final /* synthetic */ List f3766i;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z7, String str2, boolean z8, f fVar, int i8, List list) {
            super(str2, z8);
            this.f3762e = str;
            this.f3763f = z7;
            this.f3764g = fVar;
            this.f3765h = i8;
            this.f3766i = list;
        }

        @Override // x3.a
        public long f() {
            if (!this.f3764g.f3703q.a(this.f3765h, this.f3766i)) {
                return -1L;
            }
            try {
                this.f3764g.e0().F(this.f3765h, b.CANCEL);
                synchronized (this.f3764g) {
                    this.f3764g.U0.remove(Integer.valueOf(this.f3765h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class i extends x3.a {

        /* renamed from: e */
        final /* synthetic */ String f3767e;

        /* renamed from: f */
        final /* synthetic */ boolean f3768f;

        /* renamed from: g */
        final /* synthetic */ f f3769g;

        /* renamed from: h */
        final /* synthetic */ int f3770h;

        /* renamed from: i */
        final /* synthetic */ b f3771i;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z7, String str2, boolean z8, f fVar, int i8, b bVar) {
            super(str2, z8);
            this.f3767e = str;
            this.f3768f = z7;
            this.f3769g = fVar;
            this.f3770h = i8;
            this.f3771i = bVar;
        }

        @Override // x3.a
        public long f() {
            this.f3769g.f3703q.c(this.f3770h, this.f3771i);
            synchronized (this.f3769g) {
                this.f3769g.U0.remove(Integer.valueOf(this.f3770h));
                r rVar = r.f10475a;
            }
            return -1L;
        }
    }

    /* loaded from: classes.dex */
    public static final class j extends x3.a {

        /* renamed from: e */
        final /* synthetic */ String f3772e;

        /* renamed from: f */
        final /* synthetic */ boolean f3773f;

        /* renamed from: g */
        final /* synthetic */ f f3774g;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, boolean z7, String str2, boolean z8, f fVar) {
            super(str2, z8);
            this.f3772e = str;
            this.f3773f = z7;
            this.f3774g = fVar;
        }

        @Override // x3.a
        public long f() {
            this.f3774g.x0(false, 2, 0);
            return -1L;
        }
    }

    /* loaded from: classes.dex */
    public static final class k extends x3.a {

        /* renamed from: e */
        final /* synthetic */ String f3775e;

        /* renamed from: f */
        final /* synthetic */ boolean f3776f;

        /* renamed from: g */
        final /* synthetic */ f f3777g;

        /* renamed from: h */
        final /* synthetic */ int f3778h;

        /* renamed from: i */
        final /* synthetic */ b f3779i;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z7, String str2, boolean z8, f fVar, int i8, b bVar) {
            super(str2, z8);
            this.f3775e = str;
            this.f3776f = z7;
            this.f3777g = fVar;
            this.f3778h = i8;
            this.f3779i = bVar;
        }

        @Override // x3.a
        public long f() {
            try {
                this.f3777g.y0(this.f3778h, this.f3779i);
                return -1L;
            } catch (IOException e8) {
                this.f3777g.T(e8);
                return -1L;
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class l extends x3.a {

        /* renamed from: e */
        final /* synthetic */ String f3780e;

        /* renamed from: f */
        final /* synthetic */ boolean f3781f;

        /* renamed from: g */
        final /* synthetic */ f f3782g;

        /* renamed from: h */
        final /* synthetic */ int f3783h;

        /* renamed from: i */
        final /* synthetic */ long f3784i;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z7, String str2, boolean z8, f fVar, int i8, long j8) {
            super(str2, z8);
            this.f3780e = str;
            this.f3781f = z7;
            this.f3782g = fVar;
            this.f3783h = i8;
            this.f3784i = j8;
        }

        @Override // x3.a
        public long f() {
            try {
                this.f3782g.e0().J(this.f3783h, this.f3784i);
                return -1L;
            } catch (IOException e8) {
                this.f3782g.T(e8);
                return -1L;
            }
        }
    }

    static {
        m mVar = new m();
        mVar.h(7, 65535);
        mVar.h(5, 16384);
        V0 = mVar;
    }

    public f(b bVar) {
        m mVar;
        f3.j.d(bVar, "builder");
        boolean b8 = bVar.b();
        this.f3692a = b8;
        this.f3693c = bVar.d();
        String c8 = bVar.c();
        this.f3695e = c8;
        this.f3697h = bVar.b() ? 3 : 2;
        x3.e j8 = bVar.j();
        this.f3699l = j8;
        x3.d i8 = j8.i();
        this.f3700m = i8;
        this.f3701n = j8.i();
        this.f3702p = j8.i();
        this.f3703q = bVar.f();
        m mVar2 = new m();
        if (bVar.b()) {
            mVar2.h(7, 16777216);
        }
        r rVar = r.f10475a;
        this.L0 = mVar2;
        this.M0 = V0;
        this.Q0 = mVar.c();
        this.R0 = bVar.h();
        this.S0 = new j(bVar.g(), b8);
        this.T0 = new e(this, new h(bVar.i(), b8));
        this.U0 = new LinkedHashSet();
        if (bVar.e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(bVar.e());
            String str = c8 + " ping";
            i8.i(new a(str, str, this, nanos), nanos);
        }
    }

    public final void T(IOException iOException) {
        b bVar = b.PROTOCOL_ERROR;
        S(bVar, bVar, iOException);
    }

    /* WARN: Removed duplicated region for block: B:21:0x0048 A[Catch: all -> 0x0081, TryCatch #1 {, blocks: (B:4:0x0006, B:23:0x0053, B:25:0x0056, B:26:0x005c, B:28:0x0061, B:33:0x006f, B:34:0x007a, B:5:0x0007, B:7:0x000e, B:8:0x0013, B:10:0x0017, B:12:0x002a, B:14:0x0032, B:19:0x0042, B:21:0x0048, B:22:0x0051, B:35:0x007b, B:36:0x0080), top: B:39:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final b4.i g0(int r11, java.util.List<b4.c> r12, boolean r13) {
        /*
            r10 = this;
            r6 = r13 ^ 1
            r4 = 0
            b4.j r7 = r10.S0
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: all -> 0x0084
            int r0 = r10.f3697h     // Catch: all -> 0x0081
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L_0x0013
            b4.b r0 = b4.b.REFUSED_STREAM     // Catch: all -> 0x0081
            r10.r0(r0)     // Catch: all -> 0x0081
        L_0x0013:
            boolean r0 = r10.f3698j     // Catch: all -> 0x0081
            if (r0 != 0) goto L_0x007b
            int r8 = r10.f3697h     // Catch: all -> 0x0081
            int r0 = r8 + 2
            r10.f3697h = r0     // Catch: all -> 0x0081
            b4.i r9 = new b4.i     // Catch: all -> 0x0081
            r5 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: all -> 0x0081
            r0 = 1
            if (r13 == 0) goto L_0x0041
            long r1 = r10.P0     // Catch: all -> 0x0081
            long r3 = r10.Q0     // Catch: all -> 0x0081
            int r13 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r13 >= 0) goto L_0x0041
            long r1 = r9.r()     // Catch: all -> 0x0081
            long r3 = r9.q()     // Catch: all -> 0x0081
            int r13 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r13 < 0) goto L_0x003f
            goto L_0x0041
        L_0x003f:
            r13 = 0
            goto L_0x0042
        L_0x0041:
            r13 = 1
        L_0x0042:
            boolean r1 = r9.u()     // Catch: all -> 0x0081
            if (r1 == 0) goto L_0x0051
            java.util.Map<java.lang.Integer, b4.i> r1 = r10.f3694d     // Catch: all -> 0x0081
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)     // Catch: all -> 0x0081
            r1.put(r2, r9)     // Catch: all -> 0x0081
        L_0x0051:
            u2.r r1 = u2.r.f10475a     // Catch: all -> 0x0081
            monitor-exit(r10)     // Catch: all -> 0x0084
            if (r11 != 0) goto L_0x005c
            b4.j r11 = r10.S0     // Catch: all -> 0x0084
            r11.m(r6, r8, r12)     // Catch: all -> 0x0084
            goto L_0x0066
        L_0x005c:
            boolean r1 = r10.f3692a     // Catch: all -> 0x0084
            r0 = r0 ^ r1
            if (r0 == 0) goto L_0x006f
            b4.j r0 = r10.S0     // Catch: all -> 0x0084
            r0.C(r11, r8, r12)     // Catch: all -> 0x0084
        L_0x0066:
            monitor-exit(r7)
            if (r13 == 0) goto L_0x006e
            b4.j r11 = r10.S0
            r11.flush()
        L_0x006e:
            return r9
        L_0x006f:
            java.lang.String r11 = "client streams shouldn't have associated stream IDs"
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException     // Catch: all -> 0x0084
            java.lang.String r11 = r11.toString()     // Catch: all -> 0x0084
            r12.<init>(r11)     // Catch: all -> 0x0084
            throw r12     // Catch: all -> 0x0084
        L_0x007b:
            b4.a r11 = new b4.a     // Catch: all -> 0x0081
            r11.<init>()     // Catch: all -> 0x0081
            throw r11     // Catch: all -> 0x0081
        L_0x0081:
            r11 = move-exception
            monitor-exit(r10)     // Catch: all -> 0x0084
            throw r11     // Catch: all -> 0x0084
        L_0x0084:
            r11 = move-exception
            monitor-exit(r7)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.f.g0(int, java.util.List, boolean):b4.i");
    }

    public static /* synthetic */ void t0(f fVar, boolean z7, x3.e eVar, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z7 = true;
        }
        if ((i8 & 2) != 0) {
            eVar = x3.e.f11088h;
        }
        fVar.s0(z7, eVar);
    }

    public final void A0(int i8, long j8) {
        String str = this.f3695e + '[' + i8 + "] windowUpdate";
        this.f3700m.i(new l(str, true, str, true, this, i8, j8), 0L);
    }

    public final void S(b bVar, b bVar2, IOException iOException) {
        int i8;
        f3.j.d(bVar, "connectionCode");
        f3.j.d(bVar2, "streamCode");
        if (!u3.b.f10483h || !Thread.holdsLock(this)) {
            try {
                r0(bVar);
            } catch (IOException unused) {
            }
            i[] iVarArr = null;
            synchronized (this) {
                if (!this.f3694d.isEmpty()) {
                    Object[] array = this.f3694d.values().toArray(new i[0]);
                    if (array != null) {
                        iVarArr = (i[]) array;
                        this.f3694d.clear();
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                }
                r rVar = r.f10475a;
            }
            if (iVarArr != null) {
                for (i iVar : iVarArr) {
                    try {
                        iVar.d(bVar2, iOException);
                    } catch (IOException unused2) {
                    }
                }
            }
            try {
                this.S0.close();
            } catch (IOException unused3) {
            }
            try {
                this.R0.close();
            } catch (IOException unused4) {
            }
            this.f3700m.n();
            this.f3701n.n();
            this.f3702p.n();
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        f3.j.c(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final boolean U() {
        return this.f3692a;
    }

    public final String V() {
        return this.f3695e;
    }

    public final int W() {
        return this.f3696g;
    }

    public final d X() {
        return this.f3693c;
    }

    public final int Y() {
        return this.f3697h;
    }

    public final m Z() {
        return this.L0;
    }

    public final m a0() {
        return this.M0;
    }

    public final synchronized i b0(int i8) {
        return this.f3694d.get(Integer.valueOf(i8));
    }

    public final Map<Integer, i> c0() {
        return this.f3694d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        S(b.NO_ERROR, b.CANCEL, null);
    }

    public final long d0() {
        return this.Q0;
    }

    public final j e0() {
        return this.S0;
    }

    public final synchronized boolean f0(long j8) {
        if (this.f3698j) {
            return false;
        }
        if (this.H < this.f3706z) {
            if (j8 >= this.K0) {
                return false;
            }
        }
        return true;
    }

    public final void flush() {
        this.S0.flush();
    }

    public final i h0(List<c> list, boolean z7) {
        f3.j.d(list, "requestHeaders");
        return g0(0, list, z7);
    }

    public final void i0(int i8, g4.g gVar, int i9, boolean z7) {
        f3.j.d(gVar, "source");
        g4.e eVar = new g4.e();
        long j8 = i9;
        gVar.z(j8);
        gVar.q(eVar, j8);
        String str = this.f3695e + '[' + i8 + "] onData";
        this.f3701n.i(new C0054f(str, true, str, true, this, i8, eVar, i9, z7), 0L);
    }

    public final void j0(int i8, List<c> list, boolean z7) {
        f3.j.d(list, "requestHeaders");
        String str = this.f3695e + '[' + i8 + "] onHeaders";
        this.f3701n.i(new g(str, true, str, true, this, i8, list, z7), 0L);
    }

    public final void k0(int i8, List<c> list) {
        f3.j.d(list, "requestHeaders");
        synchronized (this) {
            if (this.U0.contains(Integer.valueOf(i8))) {
                z0(i8, b.PROTOCOL_ERROR);
                return;
            }
            this.U0.add(Integer.valueOf(i8));
            String str = this.f3695e + '[' + i8 + "] onRequest";
            this.f3701n.i(new h(str, true, str, true, this, i8, list), 0L);
        }
    }

    public final void l0(int i8, b bVar) {
        f3.j.d(bVar, "errorCode");
        String str = this.f3695e + '[' + i8 + "] onReset";
        this.f3701n.i(new i(str, true, str, true, this, i8, bVar), 0L);
    }

    public final boolean m0(int i8) {
        return i8 != 0 && (i8 & 1) == 0;
    }

    public final synchronized i n0(int i8) {
        i remove;
        remove = this.f3694d.remove(Integer.valueOf(i8));
        notifyAll();
        return remove;
    }

    public final void o0() {
        synchronized (this) {
            long j8 = this.H;
            long j9 = this.f3706z;
            if (j8 >= j9) {
                this.f3706z = j9 + 1;
                this.K0 = System.nanoTime() + 1000000000;
                r rVar = r.f10475a;
                String str = this.f3695e + " ping";
                this.f3700m.i(new j(str, true, str, true, this), 0L);
            }
        }
    }

    public final void p0(int i8) {
        this.f3696g = i8;
    }

    public final void q0(m mVar) {
        f3.j.d(mVar, "<set-?>");
        this.M0 = mVar;
    }

    public final void r0(b bVar) {
        f3.j.d(bVar, "statusCode");
        synchronized (this.S0) {
            synchronized (this) {
                if (!this.f3698j) {
                    this.f3698j = true;
                    int i8 = this.f3696g;
                    r rVar = r.f10475a;
                    this.S0.k(i8, bVar, u3.b.f10476a);
                }
            }
        }
    }

    public final void s0(boolean z7, x3.e eVar) {
        f3.j.d(eVar, "taskRunner");
        if (z7) {
            this.S0.e();
            this.S0.H(this.L0);
            int c8 = this.L0.c();
            if (c8 != 65535) {
                this.S0.J(0, c8 - 65535);
            }
        }
        x3.d i8 = eVar.i();
        String str = this.f3695e;
        i8.i(new x3.c(this.T0, str, true, str, true), 0L);
    }

    public final synchronized void u0(long j8) {
        long j9 = this.N0 + j8;
        this.N0 = j9;
        long j10 = j9 - this.O0;
        if (j10 >= this.L0.c() / 2) {
            A0(0, j10);
            this.O0 += j10;
        }
    }

    /* WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        throw new java.io.IOException("stream closed");
     */
    /* WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r5 - r3), r8.S0.t());
        r6 = r3;
        r8.P0 += r6;
        r4 = u2.r.f10475a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v0(int r9, boolean r10, g4.e r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x000d
            b4.j r12 = r8.S0
            r12.g(r10, r9, r11, r0)
            return
        L_0x000d:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L_0x006c
            monitor-enter(r8)
        L_0x0012:
            long r3 = r8.P0     // Catch: all -> 0x005b, InterruptedException -> 0x005d
            long r5 = r8.Q0     // Catch: all -> 0x005b, InterruptedException -> 0x005d
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 < 0) goto L_0x0032
            java.util.Map<java.lang.Integer, b4.i> r3 = r8.f3694d     // Catch: all -> 0x005b, InterruptedException -> 0x005d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: all -> 0x005b, InterruptedException -> 0x005d
            boolean r3 = r3.containsKey(r4)     // Catch: all -> 0x005b, InterruptedException -> 0x005d
            if (r3 == 0) goto L_0x002a
            r8.wait()     // Catch: all -> 0x005b, InterruptedException -> 0x005d
            goto L_0x0012
        L_0x002a:
            java.io.IOException r9 = new java.io.IOException     // Catch: all -> 0x005b, InterruptedException -> 0x005d
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: all -> 0x005b, InterruptedException -> 0x005d
            throw r9     // Catch: all -> 0x005b, InterruptedException -> 0x005d
        L_0x0032:
            long r5 = r5 - r3
            long r3 = java.lang.Math.min(r12, r5)     // Catch: all -> 0x005b
            int r4 = (int) r3     // Catch: all -> 0x005b
            b4.j r3 = r8.S0     // Catch: all -> 0x005b
            int r3 = r3.t()     // Catch: all -> 0x005b
            int r3 = java.lang.Math.min(r4, r3)     // Catch: all -> 0x005b
            long r4 = r8.P0     // Catch: all -> 0x005b
            long r6 = (long) r3     // Catch: all -> 0x005b
            long r4 = r4 + r6
            r8.P0 = r4     // Catch: all -> 0x005b
            u2.r r4 = u2.r.f10475a     // Catch: all -> 0x005b
            monitor-exit(r8)
            long r12 = r12 - r6
            b4.j r4 = r8.S0
            if (r10 == 0) goto L_0x0056
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto L_0x0056
            r5 = 1
            goto L_0x0057
        L_0x0056:
            r5 = 0
        L_0x0057:
            r4.g(r5, r9, r11, r3)
            goto L_0x000d
        L_0x005b:
            r9 = move-exception
            goto L_0x006a
        L_0x005d:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: all -> 0x005b
            r9.interrupt()     // Catch: all -> 0x005b
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: all -> 0x005b
            r9.<init>()     // Catch: all -> 0x005b
            throw r9     // Catch: all -> 0x005b
        L_0x006a:
            monitor-exit(r8)
            throw r9
        L_0x006c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.f.v0(int, boolean, g4.e, long):void");
    }

    public final void w0(int i8, boolean z7, List<c> list) {
        f3.j.d(list, "alternating");
        this.S0.m(z7, i8, list);
    }

    public final void x0(boolean z7, int i8, int i9) {
        try {
            this.S0.w(z7, i8, i9);
        } catch (IOException e8) {
            T(e8);
        }
    }

    public final void y0(int i8, b bVar) {
        f3.j.d(bVar, "statusCode");
        this.S0.F(i8, bVar);
    }

    public final void z0(int i8, b bVar) {
        f3.j.d(bVar, "errorCode");
        String str = this.f3695e + '[' + i8 + "] writeSynReset";
        this.f3700m.i(new k(str, true, str, true, this, i8, bVar), 0L);
    }
}
