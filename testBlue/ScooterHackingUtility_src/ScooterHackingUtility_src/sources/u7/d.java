package u7;

import a7.f;
import android.os.Handler;
import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import no.nordicsemi.android.support.v18.scanner.s;

/* loaded from: classes.dex */
public class d extends LiveData<List<f>> {

    /* renamed from: l  reason: collision with root package name */
    private final e f10543l;

    /* renamed from: o  reason: collision with root package name */
    private boolean f10546o;

    /* renamed from: m  reason: collision with root package name */
    private final List<f> f10544m = new ArrayList();

    /* renamed from: n  reason: collision with root package name */
    private List<f> f10545n = null;

    /* renamed from: p  reason: collision with root package name */
    private final Handler f10547p = new Handler();

    /* renamed from: q  reason: collision with root package name */
    private final HashMap<f, Date> f10548q = new HashMap<>();

    /* renamed from: r  reason: collision with root package name */
    private final int f10549r = 3000;

    /* INFO: Access modifiers changed from: package-private */
    public d(boolean z7, e eVar) {
        this.f10546o = z7;
        this.f10543l = eVar;
    }

    private void r(final f fVar, Date date) {
        if (date.before(new Date(System.currentTimeMillis() - 5000))) {
            this.f10544m.remove(fVar);
            j(this.f10544m);
            if (this.f10544m.size() == 0) {
                this.f10543l.p();
                return;
            }
            return;
        }
        this.f10547p.postDelayed(new Runnable() { // from class: u7.a
            @Override // java.lang.Runnable
            public final void run() {
                d.this.w(fVar);
            }
        }, 3000L);
    }

    private int v(s sVar) {
        int i8 = 0;
        for (f fVar : this.f10544m) {
            if (fVar.y(sVar)) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(f fVar) {
        r(fVar, this.f10548q.get(fVar));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(f fVar) {
        r(fVar, this.f10548q.get(fVar));
    }

    /* INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(f fVar) {
        r(fVar, this.f10548q.get(fVar));
    }

    private boolean z(int i8) {
        return !this.f10546o || i8 >= -80;
    }

    /* INFO: Access modifiers changed from: package-private */
    public synchronized boolean q() {
        ArrayList arrayList = new ArrayList();
        for (f fVar : this.f10544m) {
            fVar.w();
            if (z(fVar.t())) {
                arrayList.add(fVar);
            }
        }
        this.f10545n = arrayList;
        j(arrayList);
        return !this.f10545n.isEmpty();
    }

    /* INFO: Access modifiers changed from: package-private */
    public synchronized void s() {
        this.f10544m.clear();
        this.f10545n = null;
        j(null);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Code restructure failed: missing block: B:17:0x0071, code lost:
        if (z(r1.t()) != false) goto L_0x0073;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean t(no.nordicsemi.android.support.v18.scanner.s r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            b7.m r0 = new b7.m     // Catch: all -> 0x0076
            no.nordicsemi.android.support.v18.scanner.r r1 = r6.t()     // Catch: all -> 0x0076
            byte[] r1 = r1.b()     // Catch: all -> 0x0076
            r0.<init>(r1)     // Catch: all -> 0x0076
            java.lang.String r1 = r0.d()     // Catch: all -> 0x0076
            java.lang.String r2 = "unknown"
            boolean r1 = r1.equals(r2)     // Catch: all -> 0x0076
            r2 = 0
            if (r1 == 0) goto L_0x001d
            monitor-exit(r5)
            return r2
        L_0x001d:
            int r1 = r5.v(r6)     // Catch: all -> 0x0076
            r3 = -1
            if (r1 != r3) goto L_0x002f
            a7.f r1 = new a7.f     // Catch: all -> 0x0076
            r1.<init>(r6, r0)     // Catch: all -> 0x0076
            java.util.List<a7.f> r0 = r5.f10544m     // Catch: all -> 0x0076
            r0.add(r1)     // Catch: all -> 0x0076
            goto L_0x0038
        L_0x002f:
            java.util.List<a7.f> r0 = r5.f10544m     // Catch: all -> 0x0076
            java.lang.Object r0 = r0.get(r1)     // Catch: all -> 0x0076
            r1 = r0
            a7.f r1 = (a7.f) r1     // Catch: all -> 0x0076
        L_0x0038:
            r1.z(r6)     // Catch: all -> 0x0076
            java.util.HashMap<a7.f, java.util.Date> r6 = r5.f10548q     // Catch: all -> 0x0076
            java.util.Date r0 = new java.util.Date     // Catch: all -> 0x0076
            long r3 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0076
            r0.<init>(r3)     // Catch: all -> 0x0076
            r6.put(r1, r0)     // Catch: all -> 0x0076
            android.os.Handler r6 = r5.f10547p     // Catch: all -> 0x0076
            u7.c r0 = new u7.c     // Catch: all -> 0x0076
            r0.<init>()     // Catch: all -> 0x0076
            r6.removeCallbacks(r0)     // Catch: all -> 0x0076
            android.os.Handler r6 = r5.f10547p     // Catch: all -> 0x0076
            u7.b r0 = new u7.b     // Catch: all -> 0x0076
            r0.<init>()     // Catch: all -> 0x0076
            r3 = 3000(0xbb8, double:1.482E-320)
            r6.postDelayed(r0, r3)     // Catch: all -> 0x0076
            java.util.List<a7.f> r6 = r5.f10545n     // Catch: all -> 0x0076
            if (r6 == 0) goto L_0x0069
            boolean r6 = r6.contains(r1)     // Catch: all -> 0x0076
            if (r6 != 0) goto L_0x0073
        L_0x0069:
            int r6 = r1.t()     // Catch: all -> 0x0076
            boolean r6 = r5.z(r6)     // Catch: all -> 0x0076
            if (r6 == 0) goto L_0x0074
        L_0x0073:
            r2 = 1
        L_0x0074:
            monitor-exit(r5)
            return r2
        L_0x0076:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: u7.d.t(no.nordicsemi.android.support.v18.scanner.s):boolean");
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean u(boolean z7) {
        this.f10546o = z7;
        return q();
    }
}
