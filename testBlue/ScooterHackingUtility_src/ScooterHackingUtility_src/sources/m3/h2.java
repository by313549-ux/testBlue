package m3;

import e3.p;
import p3.b;
import z2.d;
import z2.f;

/* loaded from: classes.dex */
public final class h2 {

    /* INFO: Access modifiers changed from: package-private */
    @f(c = "kotlinx.coroutines.TimeoutKt", f = "Timeout.kt", l = {101}, m = "withTimeoutOrNull")
    /* loaded from: classes.dex */
    public static final class a extends d {

        /* renamed from: e  reason: collision with root package name */
        /* synthetic */ Object f8253e;

        /* renamed from: g  reason: collision with root package name */
        int f8254g;

        /* renamed from: h  reason: collision with root package name */
        long f8255h;

        /* renamed from: j  reason: collision with root package name */
        Object f8256j;

        /* renamed from: l  reason: collision with root package name */
        Object f8257l;

        a(x2.d dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f8253e = obj;
            this.f8254g |= Integer.MIN_VALUE;
            return h2.c(0L, null, this);
        }
    }

    public static final f2 a(long j8, l1 l1Var) {
        return new f2("Timed out waiting for " + j8 + " ms", l1Var);
    }

    private static final <U, T extends U> Object b(g2<U, ? super T> g2Var, p<? super g0, ? super x2.d<? super T>, ? extends Object> pVar) {
        p1.c(g2Var, q0.b(g2Var.f7456e.d()).J(g2Var.f8251g, g2Var, g2Var.d()));
        return b.c(g2Var, g2Var, pVar);
    }

    /* WARN: Removed duplicated region for block: B:10:0x0024  */
    /* WARN: Removed duplicated region for block: B:16:0x003c  */
    /* WARN: Removed duplicated region for block: B:31:0x0078 A[RETURN] */
    /* WARN: Removed duplicated region for block: B:32:0x0079  */
    /* WARN: Type inference failed for: r2v1, types: [m3.g2, T] */
    /* WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object c(long r7, e3.p<? super m3.g0, ? super x2.d<? super T>, ? extends java.lang.Object> r9, x2.d<? super T> r10) {
        /*
            boolean r0 = r10 instanceof m3.h2.a
            if (r0 == 0) goto L_0x0013
            r0 = r10
            m3.h2$a r0 = (m3.h2.a) r0
            int r1 = r0.f8254g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f8254g = r1
            goto L_0x0018
        L_0x0013:
            m3.h2$a r0 = new m3.h2$a
            r0.<init>(r10)
        L_0x0018:
            java.lang.Object r10 = r0.f8253e
            java.lang.Object r1 = y2.b.c()
            int r2 = r0.f8254g
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            java.lang.Object r7 = r0.f8257l
            f3.n r7 = (f3.n) r7
            java.lang.Object r8 = r0.f8256j
            e3.p r8 = (e3.p) r8
            u2.l.b(r10)     // Catch: f2 -> 0x0032
            goto L_0x006d
        L_0x0032:
            r8 = move-exception
            goto L_0x0070
        L_0x0034:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003c:
            u2.l.b(r10)
            r5 = 0
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 > 0) goto L_0x0046
            return r4
        L_0x0046:
            f3.n r10 = new f3.n
            r10.<init>()
            r10.f6528a = r4
            r0.f8256j = r9     // Catch: f2 -> 0x006e
            r0.f8257l = r10     // Catch: f2 -> 0x006e
            r0.f8255h = r7     // Catch: f2 -> 0x006e
            r0.f8254g = r3     // Catch: f2 -> 0x006e
            m3.g2 r2 = new m3.g2     // Catch: f2 -> 0x006e
            r2.<init>(r7, r0)     // Catch: f2 -> 0x006e
            r10.f6528a = r2     // Catch: f2 -> 0x006e
            java.lang.Object r7 = b(r2, r9)     // Catch: f2 -> 0x006e
            java.lang.Object r8 = y2.b.c()     // Catch: f2 -> 0x006e
            if (r7 != r8) goto L_0x0069
            z2.h.c(r0)     // Catch: f2 -> 0x006e
        L_0x0069:
            if (r7 != r1) goto L_0x006c
            return r1
        L_0x006c:
            r10 = r7
        L_0x006d:
            return r10
        L_0x006e:
            r8 = move-exception
            r7 = r10
        L_0x0070:
            m3.l1 r9 = r8.f8250a
            T r7 = r7.f6528a
            m3.g2 r7 = (m3.g2) r7
            if (r9 != r7) goto L_0x0079
            return r4
        L_0x0079:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.h2.c(long, e3.p, x2.d):java.lang.Object");
    }
}
