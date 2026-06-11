package kotlinx.coroutines.internal;

import m3.i;
import m3.p0;
import m3.v0;
import m3.v1;
import u2.d;
import u2.r;
import x2.g;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class s extends v1 implements p0 {

    /* renamed from: c  reason: collision with root package name */
    private final Throwable f7450c;

    /* renamed from: d  reason: collision with root package name */
    private final String f7451d;

    public s(Throwable th, String str) {
        this.f7450c = th;
        this.f7451d = str;
    }

    /* WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
        if (r1 != null) goto L_0x0028;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Void U() {
        /*
            r4 = this;
            java.lang.Throwable r0 = r4.f7450c
            if (r0 == 0) goto L_0x0037
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Module with the Main dispatcher had failed to initialize"
            r0.append(r1)
            java.lang.String r1 = r4.f7451d
            if (r1 == 0) goto L_0x0026
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = ". "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            if (r1 == 0) goto L_0x0026
            goto L_0x0028
        L_0x0026:
            java.lang.String r1 = ""
        L_0x0028:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.Throwable r2 = r4.f7450c
            r1.<init>(r0, r2)
            throw r1
        L_0x0037:
            kotlinx.coroutines.internal.r.c()
            u2.d r0 = new u2.d
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.s.U():java.lang.Void");
    }

    @Override // m3.p0
    public v0 J(long j8, Runnable runnable, g gVar) {
        U();
        throw new d();
    }

    @Override // m3.b0
    public boolean Q(g gVar) {
        U();
        throw new d();
    }

    @Override // m3.v1
    public v1 R() {
        return this;
    }

    /* renamed from: T */
    public Void P(g gVar, Runnable runnable) {
        U();
        throw new d();
    }

    /* renamed from: V */
    public Void j(long j8, i<? super r> iVar) {
        U();
        throw new d();
    }

    @Override // m3.v1, m3.b0
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Dispatchers.Main[missing");
        if (this.f7450c != null) {
            str = ", cause=" + this.f7450c;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(']');
        return sb.toString();
    }
}
