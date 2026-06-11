package o;

import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes.dex */
public class i implements Comparable<i> {
    private static int K0 = 1;

    /* renamed from: a  reason: collision with root package name */
    public boolean f8923a;

    /* renamed from: c  reason: collision with root package name */
    private String f8924c;

    /* renamed from: h  reason: collision with root package name */
    public float f8928h;

    /* renamed from: n  reason: collision with root package name */
    a f8932n;

    /* renamed from: d  reason: collision with root package name */
    public int f8925d = -1;

    /* renamed from: e  reason: collision with root package name */
    int f8926e = -1;

    /* renamed from: g  reason: collision with root package name */
    public int f8927g = 0;

    /* renamed from: j  reason: collision with root package name */
    public boolean f8929j = false;

    /* renamed from: l  reason: collision with root package name */
    float[] f8930l = new float[9];

    /* renamed from: m  reason: collision with root package name */
    float[] f8931m = new float[9];

    /* renamed from: p  reason: collision with root package name */
    b[] f8933p = new b[16];

    /* renamed from: q  reason: collision with root package name */
    int f8934q = 0;

    /* renamed from: x  reason: collision with root package name */
    public int f8935x = 0;

    /* renamed from: y  reason: collision with root package name */
    boolean f8936y = false;

    /* renamed from: z  reason: collision with root package name */
    int f8937z = -1;
    float H = 0.0f;
    HashSet<b> Q = null;

    /* loaded from: classes.dex */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f8932n = aVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void c() {
        K0++;
    }

    public final void a(b bVar) {
        int i8 = 0;
        while (true) {
            int i9 = this.f8934q;
            if (i8 >= i9) {
                b[] bVarArr = this.f8933p;
                if (i9 >= bVarArr.length) {
                    this.f8933p = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f8933p;
                int i10 = this.f8934q;
                bVarArr2[i10] = bVar;
                this.f8934q = i10 + 1;
                return;
            } else if (this.f8933p[i8] != bVar) {
                i8++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public int compareTo(i iVar) {
        return this.f8925d - iVar.f8925d;
    }

    /* WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
        return;
     */
    /* WARN: Code restructure failed: missing block: B:7:0x000d, code lost:
        if (r1 >= (r0 - 1)) goto L_0x0019;
     */
    /* WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
        r5 = r4.f8933p;
        r2 = r1 + 1;
        r5[r1] = r5[r2];
        r1 = r2;
     */
    /* WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
        r4.f8934q--;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(o.b r5) {
        /*
            r4 = this;
            int r0 = r4.f8934q
            r1 = 0
        L_0x0003:
            if (r1 >= r0) goto L_0x0023
            o.b[] r2 = r4.f8933p
            r2 = r2[r1]
            if (r2 != r5) goto L_0x0020
        L_0x000b:
            int r5 = r0 + (-1)
            if (r1 >= r5) goto L_0x0019
            o.b[] r5 = r4.f8933p
            int r2 = r1 + 1
            r3 = r5[r2]
            r5[r1] = r3
            r1 = r2
            goto L_0x000b
        L_0x0019:
            int r5 = r4.f8934q
            int r5 = r5 + (-1)
            r4.f8934q = r5
            return
        L_0x0020:
            int r1 = r1 + 1
            goto L_0x0003
        L_0x0023:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.i.d(o.b):void");
    }

    public void e() {
        this.f8924c = null;
        this.f8932n = a.UNKNOWN;
        this.f8927g = 0;
        this.f8925d = -1;
        this.f8926e = -1;
        this.f8928h = 0.0f;
        this.f8929j = false;
        this.f8936y = false;
        this.f8937z = -1;
        this.H = 0.0f;
        int i8 = this.f8934q;
        for (int i9 = 0; i9 < i8; i9++) {
            this.f8933p[i9] = null;
        }
        this.f8934q = 0;
        this.f8935x = 0;
        this.f8923a = false;
        Arrays.fill(this.f8931m, 0.0f);
    }

    public void f(d dVar, float f8) {
        this.f8928h = f8;
        this.f8929j = true;
        this.f8936y = false;
        this.f8937z = -1;
        this.H = 0.0f;
        int i8 = this.f8934q;
        this.f8926e = -1;
        for (int i9 = 0; i9 < i8; i9++) {
            this.f8933p[i9].A(dVar, this, false);
        }
        this.f8934q = 0;
    }

    public void g(a aVar, String str) {
        this.f8932n = aVar;
    }

    public final void h(d dVar, b bVar) {
        int i8 = this.f8934q;
        for (int i9 = 0; i9 < i8; i9++) {
            this.f8933p[i9].B(dVar, bVar, false);
        }
        this.f8934q = 0;
    }

    public String toString() {
        StringBuilder sb;
        if (this.f8924c != null) {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f8924c);
        } else {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f8925d);
        }
        return sb.toString();
    }
}
