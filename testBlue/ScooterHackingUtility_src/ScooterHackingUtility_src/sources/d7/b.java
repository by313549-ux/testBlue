package d7;

import android.util.Log;
import e3.l;
import e3.p;
import f3.j;
import f3.o;
import m3.e;
import m3.g0;
import m3.h2;
import m3.u0;
import o3.g;
import o3.h;
import sh.cfw.utility.services.SerialService;
import u2.r;
import x2.d;
import z2.f;
import z2.k;

/* loaded from: classes.dex */
public final class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private final SerialService f5817a;

    /* renamed from: b  reason: collision with root package name */
    private final g<byte[]> f5818b = h.b(20, null, null, 6, null);

    /* renamed from: c  reason: collision with root package name */
    private final g<byte[]> f5819c = h.b(4, null, null, 6, null);

    /* renamed from: d  reason: collision with root package name */
    private final g<byte[]> f5820d = h.b(256, null, null, 6, null);

    /* renamed from: e  reason: collision with root package name */
    private l<? super c, r> f5821e;

    @f(c = "sh.cfw.utility.crypto.elliptic.BleSynchImpl$callBackStateElliptic$2", f = "BleSynchImpl.kt", l = {}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class a extends k implements p<g0, d<? super r>, Object> {

        /* renamed from: g  reason: collision with root package name */
        int f5822g;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ c f5824j;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c cVar, d<? super a> dVar) {
            super(2, dVar);
            this.f5824j = cVar;
        }

        @Override // z2.a
        public final d<r> a(Object obj, d<?> dVar) {
            return new a(this.f5824j, dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            y2.d.c();
            if (this.f5822g == 0) {
                u2.l.b(obj);
                l<c, r> g8 = b.this.g();
                if (g8 == null) {
                    return null;
                }
                g8.t(this.f5824j);
                return r.f10475a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* renamed from: z */
        public final Object k(g0 g0Var, d<? super r> dVar) {
            return ((a) a(g0Var, dVar)).h(r.f10475a);
        }
    }

    @f(c = "sh.cfw.utility.crypto.elliptic.BleSynchImpl$read$2", f = "BleSynchImpl.kt", l = {58, 59, 60}, m = "invokeSuspend")
    /* renamed from: d7.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0087b extends k implements p<g0, d<? super byte[]>, Object> {

        /* renamed from: g  reason: collision with root package name */
        int f5825g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ String f5826h;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ b f5827j;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0087b(String str, b bVar, d<? super C0087b> dVar) {
            super(2, dVar);
            this.f5826h = str;
            this.f5827j = bVar;
        }

        @Override // z2.a
        public final d<r> a(Object obj, d<?> dVar) {
            return new C0087b(this.f5826h, this.f5827j, dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            Object c8;
            c8 = y2.d.c();
            int i8 = this.f5825g;
            if (i8 == 0) {
                u2.l.b(obj);
                String str = this.f5826h;
                int hashCode = str.hashCode();
                if (hashCode == -1176748098) {
                    if (str.equals("00000019-0000-1000-8000-00805f9b34fb")) {
                        g gVar = this.f5827j.f5818b;
                        this.f5825g = 1;
                        obj = gVar.a(this);
                        if (obj == c8) {
                            return c8;
                        }
                    }
                    return null;
                } else if (hashCode != 1175271221) {
                    if (hashCode == 1650148861 && str.equals("6e400003-b5a3-f393-e0a9-e50e24dcca9e")) {
                        g gVar2 = this.f5827j.f5820d;
                        this.f5825g = 3;
                        obj = gVar2.a(this);
                        if (obj == c8) {
                            return c8;
                        }
                    }
                    return null;
                } else {
                    if (str.equals("00000010-0000-1000-8000-00805f9b34fb")) {
                        g gVar3 = this.f5827j.f5819c;
                        this.f5825g = 2;
                        obj = gVar3.a(this);
                        if (obj == c8) {
                            return c8;
                        }
                    }
                    return null;
                }
            } else if (i8 == 1 || i8 == 2 || i8 == 3) {
                u2.l.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (byte[]) obj;
        }

        /* renamed from: z */
        public final Object k(g0 g0Var, d<? super byte[]> dVar) {
            return ((C0087b) a(g0Var, dVar)).h(r.f10475a);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @f(c = "sh.cfw.utility.crypto.elliptic.BleSynchImpl", f = "BleSynchImpl.kt", l = {43, 48}, m = "send")
    /* loaded from: classes.dex */
    public static final class c extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        Object f5828e;

        /* renamed from: g  reason: collision with root package name */
        Object f5829g;

        /* renamed from: h  reason: collision with root package name */
        Object f5830h;

        /* renamed from: j  reason: collision with root package name */
        Object f5831j;

        /* renamed from: l  reason: collision with root package name */
        int f5832l;

        /* renamed from: m  reason: collision with root package name */
        /* synthetic */ Object f5833m;

        /* renamed from: p  reason: collision with root package name */
        int f5835p;

        c(d<? super c> dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f5833m = obj;
            this.f5835p |= Integer.MIN_VALUE;
            return b.this.c(null, null, this);
        }
    }

    public b(SerialService serialService) {
        j.d(serialService, "service");
        this.f5817a = serialService;
        serialService.o();
    }

    @Override // d7.a
    public Object a(c cVar, d<? super r> dVar) {
        return e.c(u0.c(), new a(cVar, null), dVar);
    }

    @Override // d7.a
    public Object b(String str, long j8, d<? super byte[]> dVar) {
        return h2.c(j8, new C0087b(str, this, null), dVar);
    }

    /* WARN: Removed duplicated region for block: B:10:0x0028  */
    /* WARN: Removed duplicated region for block: B:16:0x0050  */
    /* WARN: Removed duplicated region for block: B:20:0x0059  */
    /* WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0079 -> B:24:0x007b). Please submit an issue!!! */
    @Override // d7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(byte[] r12, java.lang.String r13, x2.d<? super java.lang.Boolean> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof d7.b.c
            if (r0 == 0) goto L_0x0013
            r0 = r14
            d7.b$c r0 = (d7.b.c) r0
            int r1 = r0.f5835p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f5835p = r1
            goto L_0x0018
        L_0x0013:
            d7.b$c r0 = new d7.b$c
            r0.<init>(r14)
        L_0x0018:
            java.lang.Object r14 = r0.f5833m
            java.lang.Object r1 = y2.b.c()
            int r2 = r0.f5835p
            r3 = 20
            r5 = 20
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L_0x0050
            if (r2 == r7) goto L_0x0038
            if (r2 != r6) goto L_0x0030
            u2.l.b(r14)
            goto L_0x0098
        L_0x0030:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0038:
            int r12 = r0.f5832l
            java.lang.Object r13 = r0.f5831j
            byte[] r13 = (byte[]) r13
            java.lang.Object r2 = r0.f5830h
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r6 = r0.f5829g
            byte[] r6 = (byte[]) r6
            java.lang.Object r8 = r0.f5828e
            d7.b r8 = (d7.b) r8
            u2.l.b(r14)
            r14 = r12
            r12 = r6
            goto L_0x007b
        L_0x0050:
            u2.l.b(r14)
            int r14 = r12.length
            if (r14 <= r5) goto L_0x0086
            r8 = r11
        L_0x0057:
            if (r14 <= 0) goto L_0x0098
            int r2 = java.lang.Math.min(r14, r5)
            byte[] r6 = new byte[r2]
            int r9 = r12.length
            int r9 = r9 - r14
            r10 = 0
            java.lang.System.arraycopy(r12, r9, r6, r10, r2)
            int r14 = r14 - r2
            r0.f5828e = r8
            r0.f5829g = r12
            r0.f5830h = r13
            r0.f5831j = r6
            r0.f5832l = r14
            r0.f5835p = r7
            java.lang.Object r2 = m3.q0.a(r3, r0)
            if (r2 != r1) goto L_0x0079
            return r1
        L_0x0079:
            r2 = r13
            r13 = r6
        L_0x007b:
            sh.cfw.utility.services.SerialService r6 = r8.f5817a
            java.util.UUID r9 = java.util.UUID.fromString(r2)
            r6.y(r13, r9)
            r13 = r2
            goto L_0x0057
        L_0x0086:
            sh.cfw.utility.services.SerialService r14 = r11.f5817a
            java.util.UUID r13 = java.util.UUID.fromString(r13)
            r14.y(r12, r13)
            r0.f5835p = r6
            java.lang.Object r12 = m3.q0.a(r3, r0)
            if (r12 != r1) goto L_0x0098
            return r1
        L_0x0098:
            java.lang.Boolean r12 = z2.b.a(r7)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.b.c(byte[], java.lang.String, x2.d):java.lang.Object");
    }

    public final l<c, r> g() {
        return this.f5821e;
    }

    public final void h(String str, byte[] bArr) {
        g<byte[]> gVar;
        j.d(str, "serviceID");
        j.d(bArr, "data");
        String a8 = o.a(b.class).a();
        Log.d(a8, "read, " + h.b(bArr) + " from " + str);
        int hashCode = str.hashCode();
        if (hashCode != -1176748098) {
            if (hashCode != 1175271221) {
                if (hashCode == 1650148861 && str.equals("6e400003-b5a3-f393-e0a9-e50e24dcca9e")) {
                    gVar = this.f5820d;
                } else {
                    return;
                }
            } else if (str.equals("00000010-0000-1000-8000-00805f9b34fb")) {
                gVar = this.f5819c;
            } else {
                return;
            }
        } else if (str.equals("00000019-0000-1000-8000-00805f9b34fb")) {
            gVar = this.f5818b;
        } else {
            return;
        }
        gVar.b(bArr);
    }

    public final void i(l<? super c, r> lVar) {
        this.f5821e = lVar;
    }
}
