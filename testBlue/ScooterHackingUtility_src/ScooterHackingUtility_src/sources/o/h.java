package o;

import java.util.Arrays;
import java.util.Comparator;
import o.b;

/* loaded from: classes.dex */
public class h extends b {

    /* renamed from: g  reason: collision with root package name */
    private int f8913g = 128;

    /* renamed from: h  reason: collision with root package name */
    private i[] f8914h = new i[128];

    /* renamed from: i  reason: collision with root package name */
    private i[] f8915i = new i[128];

    /* renamed from: j  reason: collision with root package name */
    private int f8916j = 0;

    /* renamed from: k  reason: collision with root package name */
    b f8917k = new b(this);

    /* renamed from: l  reason: collision with root package name */
    c f8918l;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Comparator<i> {
        a() {
        }

        /* renamed from: a */
        public int compare(i iVar, i iVar2) {
            return iVar.f8925d - iVar2.f8925d;
        }
    }

    /* loaded from: classes.dex */
    class b {

        /* renamed from: a  reason: collision with root package name */
        i f8920a;

        /* renamed from: b  reason: collision with root package name */
        h f8921b;

        public b(h hVar) {
            this.f8921b = hVar;
        }

        public boolean a(i iVar, float f8) {
            boolean z7 = true;
            if (this.f8920a.f8923a) {
                for (int i8 = 0; i8 < 9; i8++) {
                    float[] fArr = this.f8920a.f8931m;
                    fArr[i8] = fArr[i8] + (iVar.f8931m[i8] * f8);
                    if (Math.abs(fArr[i8]) < 1.0E-4f) {
                        this.f8920a.f8931m[i8] = 0.0f;
                    } else {
                        z7 = false;
                    }
                }
                if (z7) {
                    h.this.G(this.f8920a);
                }
                return false;
            }
            for (int i9 = 0; i9 < 9; i9++) {
                float f9 = iVar.f8931m[i9];
                if (f9 != 0.0f) {
                    float f10 = f9 * f8;
                    if (Math.abs(f10) < 1.0E-4f) {
                        f10 = 0.0f;
                    }
                    this.f8920a.f8931m[i9] = f10;
                } else {
                    this.f8920a.f8931m[i9] = 0.0f;
                }
            }
            return true;
        }

        public void b(i iVar) {
            this.f8920a = iVar;
        }

        public final boolean c() {
            for (int i8 = 8; i8 >= 0; i8--) {
                float f8 = this.f8920a.f8931m[i8];
                if (f8 > 0.0f) {
                    return false;
                }
                if (f8 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(i iVar) {
            int i8 = 8;
            while (true) {
                if (i8 < 0) {
                    break;
                }
                float f8 = iVar.f8931m[i8];
                float f9 = this.f8920a.f8931m[i8];
                if (f9 == f8) {
                    i8--;
                } else if (f9 < f8) {
                    return true;
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f8920a.f8931m, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f8920a != null) {
                for (int i8 = 0; i8 < 9; i8++) {
                    str = str + this.f8920a.f8931m[i8] + " ";
                }
            }
            return str + "] " + this.f8920a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f8918l = cVar;
    }

    private final void F(i iVar) {
        int i8;
        int i9 = this.f8916j + 1;
        i[] iVarArr = this.f8914h;
        if (i9 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f8914h = iVarArr2;
            this.f8915i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f8914h;
        int i10 = this.f8916j;
        iVarArr3[i10] = iVar;
        int i11 = i10 + 1;
        this.f8916j = i11;
        if (i11 > 1 && iVarArr3[i11 - 1].f8925d > iVar.f8925d) {
            int i12 = 0;
            while (true) {
                i8 = this.f8916j;
                if (i12 >= i8) {
                    break;
                }
                this.f8915i[i12] = this.f8914h[i12];
                i12++;
            }
            Arrays.sort(this.f8915i, 0, i8, new a());
            for (int i13 = 0; i13 < this.f8916j; i13++) {
                this.f8914h[i13] = this.f8915i[i13];
            }
        }
        iVar.f8923a = true;
        iVar.a(this);
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        r5.f8916j = r2 - 1;
        r6.f8923a = false;
     */
    /* WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        return;
     */
    /* WARN: Code restructure failed: missing block: B:7:0x000c, code lost:
        r2 = r5.f8916j;
     */
    /* WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
        if (r1 >= (r2 - 1)) goto L_0x001c;
     */
    /* WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
        r2 = r5.f8914h;
        r3 = r1 + 1;
        r2[r1] = r2[r3];
        r1 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G(o.i r6) {
        /*
            r5 = this;
            r0 = 0
            r1 = 0
        L_0x0002:
            int r2 = r5.f8916j
            if (r1 >= r2) goto L_0x0026
            o.i[] r2 = r5.f8914h
            r2 = r2[r1]
            if (r2 != r6) goto L_0x0023
        L_0x000c:
            int r2 = r5.f8916j
            int r3 = r2 + (-1)
            if (r1 >= r3) goto L_0x001c
            o.i[] r2 = r5.f8914h
            int r3 = r1 + 1
            r4 = r2[r3]
            r2[r1] = r4
            r1 = r3
            goto L_0x000c
        L_0x001c:
            int r2 = r2 + (-1)
            r5.f8916j = r2
            r6.f8923a = r0
            return
        L_0x0023:
            int r1 = r1 + 1
            goto L_0x0002
        L_0x0026:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.h.G(o.i):void");
    }

    @Override // o.b
    public void B(d dVar, b bVar, boolean z7) {
        i iVar = bVar.f8874a;
        if (iVar != null) {
            b.a aVar = bVar.f8878e;
            int k8 = aVar.k();
            for (int i8 = 0; i8 < k8; i8++) {
                i g8 = aVar.g(i8);
                float a8 = aVar.a(i8);
                this.f8917k.b(g8);
                if (this.f8917k.a(iVar, a8)) {
                    F(g8);
                }
                this.f8875b += bVar.f8875b * a8;
            }
            G(iVar);
        }
    }

    @Override // o.b, o.d.a
    public void a(i iVar) {
        this.f8917k.b(iVar);
        this.f8917k.e();
        iVar.f8931m[iVar.f8927g] = 1.0f;
        F(iVar);
    }

    @Override // o.b, o.d.a
    public i b(d dVar, boolean[] zArr) {
        int i8 = -1;
        for (int i9 = 0; i9 < this.f8916j; i9++) {
            i iVar = this.f8914h[i9];
            if (!zArr[iVar.f8925d]) {
                this.f8917k.b(iVar);
                b bVar = this.f8917k;
                if (i8 == -1) {
                    if (!bVar.c()) {
                    }
                    i8 = i9;
                } else {
                    if (!bVar.d(this.f8914h[i8])) {
                    }
                    i8 = i9;
                }
            }
        }
        if (i8 == -1) {
            return null;
        }
        return this.f8914h[i8];
    }

    @Override // o.b, o.d.a
    public void clear() {
        this.f8916j = 0;
        this.f8875b = 0.0f;
    }

    @Override // o.b, o.d.a
    public boolean isEmpty() {
        return this.f8916j == 0;
    }

    @Override // o.b
    public String toString() {
        String str = " goal -> (" + this.f8875b + ") : ";
        for (int i8 = 0; i8 < this.f8916j; i8++) {
            this.f8917k.b(this.f8914h[i8]);
            str = str + this.f8917k + " ";
        }
        return str;
    }
}
