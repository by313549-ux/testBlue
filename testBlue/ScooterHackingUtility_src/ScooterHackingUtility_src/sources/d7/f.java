package d7;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import d7.c;
import e3.l;
import e3.p;
import f3.j;
import f3.o;
import m3.e;
import m3.g0;
import m3.h0;
import m3.l1;
import m3.u0;
import m3.v1;
import sh.cfw.utility.services.SerialService;
import u2.r;
import z2.k;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private l<? super c, r> f5844a;

    /* renamed from: b  reason: collision with root package name */
    private l1 f5845b;

    /* renamed from: c  reason: collision with root package name */
    private b f5846c;

    /* renamed from: d  reason: collision with root package name */
    private j f5847d;

    @z2.f(c = "sh.cfw.utility.crypto.elliptic.ElipticVM$initialize$1", f = "ElipticVM.kt", l = {}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class a extends k implements p<g0, x2.d<? super r>, Object> {

        /* renamed from: g  reason: collision with root package name */
        int f5848g;

        /* renamed from: h  reason: collision with root package name */
        private /* synthetic */ Object f5849h;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ Context f5850j;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f f5851l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f5852m;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, f fVar, String str, x2.d<? super a> dVar) {
            super(2, dVar);
            this.f5850j = context;
            this.f5851l = fVar;
            this.f5852m = str;
        }

        @Override // z2.a
        public final x2.d<r> a(Object obj, x2.d<?> dVar) {
            a aVar = new a(this.f5850j, this.f5851l, this.f5852m, dVar);
            aVar.f5849h = obj;
            return aVar;
        }

        @Override // z2.a
        public final Object h(Object obj) {
            y2.d.c();
            if (this.f5848g == 0) {
                u2.l.b(obj);
                g0 g0Var = (g0) this.f5849h;
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f5850j);
                try {
                    f fVar = this.f5851l;
                    j.c(defaultSharedPreferences, "preferences");
                    fVar.f5847d = new j(new g(defaultSharedPreferences, this.f5852m), this.f5851l.f5846c);
                    this.f5851l.g();
                } catch (Exception e8) {
                    l lVar = this.f5851l.f5844a;
                    if (lVar != null) {
                        String stackTraceString = Log.getStackTraceString(e8);
                        j.c(stackTraceString, "getStackTraceString(e)");
                        lVar.t(new c.C0088c(stackTraceString));
                    }
                    Log.d(o.a(g0Var.getClass()).a(), Log.getStackTraceString(e8));
                }
                return r.f10475a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* renamed from: z */
        public final Object k(g0 g0Var, x2.d<? super r> dVar) {
            return ((a) a(g0Var, dVar)).h(r.f10475a);
        }
    }

    /* loaded from: classes.dex */
    static final class b extends f3.k implements l<c, r> {
        b() {
            super(1);
        }

        public final void a(c cVar) {
            j.d(cVar, "it");
            l lVar = f.this.f5844a;
            if (lVar != null) {
                lVar.t(cVar);
            }
        }

        @Override // e3.l
        public /* bridge */ /* synthetic */ r t(c cVar) {
            a(cVar);
            return r.f10475a;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.ElipticVM$login$1", f = "ElipticVM.kt", l = {72}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class c extends k implements p<g0, x2.d<? super r>, Object> {

        /* renamed from: g  reason: collision with root package name */
        int f5854g;

        c(x2.d<? super c> dVar) {
            super(2, dVar);
        }

        @Override // z2.a
        public final x2.d<r> a(Object obj, x2.d<?> dVar) {
            return new c(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            Object c8;
            c8 = y2.d.c();
            int i8 = this.f5854g;
            try {
            } catch (Exception e8) {
                l lVar = f.this.f5844a;
                if (lVar != null) {
                    String stackTraceString = Log.getStackTraceString(e8);
                    j.c(stackTraceString, "getStackTraceString(e)");
                    lVar.t(new c.C0088c(stackTraceString));
                }
            }
            if (i8 == 0) {
                u2.l.b(obj);
                j jVar = f.this.f5847d;
                if (jVar == null) {
                    return r.f10475a;
                }
                this.f5854g = 1;
                obj = jVar.E(this);
                if (obj == c8) {
                    return c8;
                }
            } else if (i8 == 1) {
                u2.l.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Boolean bool = (Boolean) obj;
            return r.f10475a;
        }

        /* renamed from: z */
        public final Object k(g0 g0Var, x2.d<? super r> dVar) {
            return ((c) a(g0Var, dVar)).h(r.f10475a);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.ElipticVM$register$1", f = "ElipticVM.kt", l = {48}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class d extends k implements p<g0, x2.d<? super r>, Object> {

        /* renamed from: g  reason: collision with root package name */
        int f5856g;

        /* INFO: Access modifiers changed from: package-private */
        @z2.f(c = "sh.cfw.utility.crypto.elliptic.ElipticVM$register$1$1$1", f = "ElipticVM.kt", l = {56}, m = "invokeSuspend")
        /* loaded from: classes.dex */
        public static final class a extends k implements p<g0, x2.d<? super r>, Object> {

            /* renamed from: g  reason: collision with root package name */
            int f5858g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ boolean f5859h;

            /* renamed from: j  reason: collision with root package name */
            final /* synthetic */ f f5860j;

            /* INFO: Access modifiers changed from: package-private */
            @z2.f(c = "sh.cfw.utility.crypto.elliptic.ElipticVM$register$1$1$1$1", f = "ElipticVM.kt", l = {}, m = "invokeSuspend")
            /* renamed from: d7.f$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0089a extends k implements p<g0, x2.d<? super r>, Object> {

                /* renamed from: g  reason: collision with root package name */
                int f5861g;

                /* renamed from: h  reason: collision with root package name */
                final /* synthetic */ f f5862h;

                /* WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0089a(f fVar, x2.d<? super C0089a> dVar) {
                    super(2, dVar);
                    this.f5862h = fVar;
                }

                @Override // z2.a
                public final x2.d<r> a(Object obj, x2.d<?> dVar) {
                    return new C0089a(this.f5862h, dVar);
                }

                @Override // z2.a
                public final Object h(Object obj) {
                    y2.d.c();
                    if (this.f5861g == 0) {
                        u2.l.b(obj);
                        l lVar = this.f5862h.f5844a;
                        if (lVar == null) {
                            return null;
                        }
                        lVar.t(new c.b("REG_VERIFY_FAIL"));
                        return r.f10475a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                /* renamed from: z */
                public final Object k(g0 g0Var, x2.d<? super r> dVar) {
                    return ((C0089a) a(g0Var, dVar)).h(r.f10475a);
                }
            }

            /* WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(boolean z7, f fVar, x2.d<? super a> dVar) {
                super(2, dVar);
                this.f5859h = z7;
                this.f5860j = fVar;
            }

            @Override // z2.a
            public final x2.d<r> a(Object obj, x2.d<?> dVar) {
                return new a(this.f5859h, this.f5860j, dVar);
            }

            @Override // z2.a
            public final Object h(Object obj) {
                Object c8;
                c8 = y2.d.c();
                int i8 = this.f5858g;
                if (i8 == 0) {
                    u2.l.b(obj);
                    if (this.f5859h) {
                        this.f5860j.k();
                        l lVar = this.f5860j.f5844a;
                        if (lVar != null) {
                            lVar.t(new c.C0088c(j.i("device register = ", z2.b.a(this.f5859h))));
                        }
                    } else {
                        v1 c9 = u0.c();
                        C0089a aVar = new C0089a(this.f5860j, null);
                        this.f5858g = 1;
                        if (e.c(c9, aVar, this) == c8) {
                            return c8;
                        }
                    }
                } else if (i8 == 1) {
                    u2.l.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return r.f10475a;
            }

            /* renamed from: z */
            public final Object k(g0 g0Var, x2.d<? super r> dVar) {
                return ((a) a(g0Var, dVar)).h(r.f10475a);
            }
        }

        d(x2.d<? super d> dVar) {
            super(2, dVar);
        }

        @Override // z2.a
        public final x2.d<r> a(Object obj, x2.d<?> dVar) {
            return new d(dVar);
        }

        /* WARN: Removed duplicated region for block: B:18:0x0034  */
        /* WARN: Removed duplicated region for block: B:19:0x0035 A[Catch: Exception -> 0x0010, TryCatch #0 {Exception -> 0x0010, blocks: (B:5:0x000c, B:10:0x001d, B:13:0x0027, B:16:0x0030, B:19:0x0035, B:23:0x004b), top: B:29:0x0008 }] */
        @Override // z2.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object h(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = y2.b.c()
                int r1 = r10.f5856g
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L_0x001a
                if (r1 != r3) goto L_0x0012
                u2.l.b(r11)     // Catch: Exception -> 0x0010
                goto L_0x0030
            L_0x0010:
                r11 = move-exception
                goto L_0x0054
            L_0x0012:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L_0x001a:
                u2.l.b(r11)
                d7.f r11 = d7.f.this     // Catch: Exception -> 0x0010
                d7.j r11 = d7.f.d(r11)     // Catch: Exception -> 0x0010
                if (r11 != 0) goto L_0x0027
                r11 = r2
                goto L_0x0032
            L_0x0027:
                r10.f5856g = r3     // Catch: Exception -> 0x0010
                java.lang.Object r11 = r11.K(r10)     // Catch: Exception -> 0x0010
                if (r11 != r0) goto L_0x0030
                return r0
            L_0x0030:
                java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: Exception -> 0x0010
            L_0x0032:
                if (r11 != 0) goto L_0x0035
                goto L_0x006e
            L_0x0035:
                d7.f r0 = d7.f.this     // Catch: Exception -> 0x0010
                boolean r11 = r11.booleanValue()     // Catch: Exception -> 0x0010
                m3.b0 r1 = m3.u0.b()     // Catch: Exception -> 0x0010
                m3.g0 r4 = m3.h0.a(r1)     // Catch: Exception -> 0x0010
                r5 = 0
                r6 = 0
                d7.f$d$a r7 = new d7.f$d$a     // Catch: Exception -> 0x0010
                if (r11 == 0) goto L_0x004a
                goto L_0x004b
            L_0x004a:
                r3 = 0
            L_0x004b:
                r7.<init>(r3, r0, r2)     // Catch: Exception -> 0x0010
                r8 = 3
                r9 = 0
                m3.e.b(r4, r5, r6, r7, r8, r9)     // Catch: Exception -> 0x0010
                goto L_0x006e
            L_0x0054:
                d7.f r0 = d7.f.this
                e3.l r0 = d7.f.b(r0)
                if (r0 != 0) goto L_0x005d
                goto L_0x006e
            L_0x005d:
                d7.c$c r1 = new d7.c$c
                java.lang.String r11 = android.util.Log.getStackTraceString(r11)
                java.lang.String r2 = "getStackTraceString(e)"
                f3.j.c(r11, r2)
                r1.<init>(r11)
                r0.t(r1)
            L_0x006e:
                u2.r r11 = u2.r.f10475a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: d7.f.d.h(java.lang.Object):java.lang.Object");
        }

        /* renamed from: z */
        public final Object k(g0 g0Var, x2.d<? super r> dVar) {
            return ((d) a(g0Var, dVar)).h(r.f10475a);
        }
    }

    public f(SerialService serialService, l<? super c, r> lVar) {
        j.d(serialService, "service");
        this.f5844a = lVar;
        this.f5846c = new b(serialService);
    }

    /* INFO: Access modifiers changed from: private */
    public final void g() {
        j jVar = this.f5847d;
        boolean z7 = false;
        if (jVar != null && jVar.M()) {
            z7 = true;
        }
        if (z7) {
            k();
        } else {
            m();
        }
    }

    /* INFO: Access modifiers changed from: private */
    public final void k() {
        l1 b8;
        b8 = m3.f.b(h0.a(u0.b()), null, null, new c(null), 3, null);
        this.f5845b = b8;
    }

    private final void m() {
        l1 b8;
        b8 = m3.f.b(h0.a(u0.b()), null, null, new d(null), 3, null);
        this.f5845b = b8;
    }

    public final byte[] h(byte[] bArr) {
        j.d(bArr, "command");
        j jVar = this.f5847d;
        if (jVar == null) {
            return null;
        }
        return jVar.z(bArr);
    }

    public final byte[] i(byte[] bArr) {
        j.d(bArr, "command");
        j jVar = this.f5847d;
        if (jVar == null) {
            return null;
        }
        return jVar.y(bArr);
    }

    public final void j(String str, Context context) {
        l1 b8;
        j.d(str, "ssid");
        j.d(context, "context");
        b8 = m3.f.b(h0.a(u0.b()), null, null, new a(context, this, str, null), 3, null);
        this.f5845b = b8;
        this.f5846c.i(new b());
    }

    public final void l(String str, byte[] bArr) {
        j.d(str, "uuid");
        j.d(bArr, "data");
        this.f5846c.h(str, bArr);
    }
}
