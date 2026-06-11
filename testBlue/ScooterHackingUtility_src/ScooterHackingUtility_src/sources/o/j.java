package o;

import java.util.Arrays;
import o.b;

/* loaded from: classes.dex */
public class j implements b.a {

    /* renamed from: n  reason: collision with root package name */
    private static float f8944n = 0.001f;

    /* renamed from: a  reason: collision with root package name */
    private final int f8945a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f8946b = 16;

    /* renamed from: c  reason: collision with root package name */
    private int f8947c = 16;

    /* renamed from: d  reason: collision with root package name */
    int[] f8948d = new int[16];

    /* renamed from: e  reason: collision with root package name */
    int[] f8949e = new int[16];

    /* renamed from: f  reason: collision with root package name */
    int[] f8950f = new int[16];

    /* renamed from: g  reason: collision with root package name */
    float[] f8951g = new float[16];

    /* renamed from: h  reason: collision with root package name */
    int[] f8952h = new int[16];

    /* renamed from: i  reason: collision with root package name */
    int[] f8953i = new int[16];

    /* renamed from: j  reason: collision with root package name */
    int f8954j = 0;

    /* renamed from: k  reason: collision with root package name */
    int f8955k = -1;

    /* renamed from: l  reason: collision with root package name */
    private final b f8956l;

    /* renamed from: m  reason: collision with root package name */
    protected final c f8957m;

    /* INFO: Access modifiers changed from: package-private */
    public j(b bVar, c cVar) {
        this.f8956l = bVar;
        this.f8957m = cVar;
        clear();
    }

    private void l(i iVar, int i8) {
        int[] iArr;
        int i9 = iVar.f8925d % this.f8947c;
        int[] iArr2 = this.f8948d;
        int i10 = iArr2[i9];
        if (i10 == -1) {
            iArr2[i9] = i8;
        } else {
            while (true) {
                iArr = this.f8949e;
                if (iArr[i10] == -1) {
                    break;
                }
                i10 = iArr[i10];
            }
            iArr[i10] = i8;
        }
        this.f8949e[i8] = -1;
    }

    private void m(int i8, i iVar, float f8) {
        this.f8950f[i8] = iVar.f8925d;
        this.f8951g[i8] = f8;
        this.f8952h[i8] = -1;
        this.f8953i[i8] = -1;
        iVar.a(this.f8956l);
        iVar.f8935x++;
        this.f8954j++;
    }

    private int n() {
        for (int i8 = 0; i8 < this.f8946b; i8++) {
            if (this.f8950f[i8] == -1) {
                return i8;
            }
        }
        return -1;
    }

    private void o() {
        int i8 = this.f8946b * 2;
        this.f8950f = Arrays.copyOf(this.f8950f, i8);
        this.f8951g = Arrays.copyOf(this.f8951g, i8);
        this.f8952h = Arrays.copyOf(this.f8952h, i8);
        this.f8953i = Arrays.copyOf(this.f8953i, i8);
        this.f8949e = Arrays.copyOf(this.f8949e, i8);
        for (int i9 = this.f8946b; i9 < i8; i9++) {
            this.f8950f[i9] = -1;
            this.f8949e[i9] = -1;
        }
        this.f8946b = i8;
    }

    private void q(int i8, i iVar, float f8) {
        int n8 = n();
        m(n8, iVar, f8);
        if (i8 != -1) {
            this.f8952h[n8] = i8;
            int[] iArr = this.f8953i;
            iArr[n8] = iArr[i8];
            iArr[i8] = n8;
        } else {
            this.f8952h[n8] = -1;
            if (this.f8954j > 0) {
                this.f8953i[n8] = this.f8955k;
                this.f8955k = n8;
            } else {
                this.f8953i[n8] = -1;
            }
        }
        int[] iArr2 = this.f8953i;
        if (iArr2[n8] != -1) {
            this.f8952h[iArr2[n8]] = n8;
        }
        l(iVar, n8);
    }

    private void r(i iVar) {
        int[] iArr;
        int i8 = iVar.f8925d;
        int i9 = i8 % this.f8947c;
        int[] iArr2 = this.f8948d;
        int i10 = iArr2[i9];
        if (i10 != -1) {
            if (this.f8950f[i10] == i8) {
                int[] iArr3 = this.f8949e;
                iArr2[i9] = iArr3[i10];
                iArr3[i10] = -1;
                return;
            }
            while (true) {
                iArr = this.f8949e;
                if (iArr[i10] == -1 || this.f8950f[iArr[i10]] == i8) {
                    break;
                }
                i10 = iArr[i10];
            }
            int i11 = iArr[i10];
            if (i11 != -1 && this.f8950f[i11] == i8) {
                iArr[i10] = iArr[i11];
                iArr[i11] = -1;
            }
        }
    }

    @Override // o.b.a
    public float a(int i8) {
        int i9 = this.f8954j;
        int i10 = this.f8955k;
        for (int i11 = 0; i11 < i9; i11++) {
            if (i11 == i8) {
                return this.f8951g[i10];
            }
            i10 = this.f8953i[i10];
            if (i10 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // o.b.a
    public void b(i iVar, float f8, boolean z7) {
        float f9 = f8944n;
        if (f8 <= (-f9) || f8 >= f9) {
            int p8 = p(iVar);
            if (p8 == -1) {
                e(iVar, f8);
                return;
            }
            float[] fArr = this.f8951g;
            fArr[p8] = fArr[p8] + f8;
            float f10 = fArr[p8];
            float f11 = f8944n;
            if (f10 > (-f11) && fArr[p8] < f11) {
                fArr[p8] = 0.0f;
                i(iVar, z7);
            }
        }
    }

    @Override // o.b.a
    public boolean c(i iVar) {
        return p(iVar) != -1;
    }

    @Override // o.b.a
    public void clear() {
        int i8 = this.f8954j;
        for (int i9 = 0; i9 < i8; i9++) {
            i g8 = g(i9);
            if (g8 != null) {
                g8.d(this.f8956l);
            }
        }
        for (int i10 = 0; i10 < this.f8946b; i10++) {
            this.f8950f[i10] = -1;
            this.f8949e[i10] = -1;
        }
        for (int i11 = 0; i11 < this.f8947c; i11++) {
            this.f8948d[i11] = -1;
        }
        this.f8954j = 0;
        this.f8955k = -1;
    }

    @Override // o.b.a
    public float d(b bVar, boolean z7) {
        float f8 = f(bVar.f8874a);
        i(bVar.f8874a, z7);
        j jVar = (j) bVar.f8878e;
        int k8 = jVar.k();
        int i8 = 0;
        int i9 = 0;
        while (i8 < k8) {
            int[] iArr = jVar.f8950f;
            if (iArr[i9] != -1) {
                b(this.f8957m.f8883d[iArr[i9]], jVar.f8951g[i9] * f8, z7);
                i8++;
            }
            i9++;
        }
        return f8;
    }

    @Override // o.b.a
    public void e(i iVar, float f8) {
        float f9 = f8944n;
        if (f8 <= (-f9) || f8 >= f9) {
            if (this.f8954j == 0) {
                m(0, iVar, f8);
                l(iVar, 0);
                this.f8955k = 0;
                return;
            }
            int p8 = p(iVar);
            if (p8 != -1) {
                this.f8951g[p8] = f8;
                return;
            }
            if (this.f8954j + 1 >= this.f8946b) {
                o();
            }
            int i8 = this.f8954j;
            int i9 = this.f8955k;
            int i10 = -1;
            for (int i11 = 0; i11 < i8; i11++) {
                int[] iArr = this.f8950f;
                int i12 = iArr[i9];
                int i13 = iVar.f8925d;
                if (i12 == i13) {
                    this.f8951g[i9] = f8;
                    return;
                }
                if (iArr[i9] < i13) {
                    i10 = i9;
                }
                i9 = this.f8953i[i9];
                if (i9 == -1) {
                    break;
                }
            }
            q(i10, iVar, f8);
            return;
        }
        i(iVar, true);
    }

    @Override // o.b.a
    public float f(i iVar) {
        int p8 = p(iVar);
        if (p8 != -1) {
            return this.f8951g[p8];
        }
        return 0.0f;
    }

    @Override // o.b.a
    public i g(int i8) {
        int i9 = this.f8954j;
        if (i9 == 0) {
            return null;
        }
        int i10 = this.f8955k;
        for (int i11 = 0; i11 < i9; i11++) {
            if (i11 == i8 && i10 != -1) {
                return this.f8957m.f8883d[this.f8950f[i10]];
            }
            i10 = this.f8953i[i10];
            if (i10 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // o.b.a
    public void h(float f8) {
        int i8 = this.f8954j;
        int i9 = this.f8955k;
        for (int i10 = 0; i10 < i8; i10++) {
            float[] fArr = this.f8951g;
            fArr[i9] = fArr[i9] / f8;
            i9 = this.f8953i[i9];
            if (i9 == -1) {
                return;
            }
        }
    }

    @Override // o.b.a
    public float i(i iVar, boolean z7) {
        int p8 = p(iVar);
        if (p8 == -1) {
            return 0.0f;
        }
        r(iVar);
        float f8 = this.f8951g[p8];
        if (this.f8955k == p8) {
            this.f8955k = this.f8953i[p8];
        }
        this.f8950f[p8] = -1;
        int[] iArr = this.f8952h;
        if (iArr[p8] != -1) {
            int[] iArr2 = this.f8953i;
            iArr2[iArr[p8]] = iArr2[p8];
        }
        int[] iArr3 = this.f8953i;
        if (iArr3[p8] != -1) {
            iArr[iArr3[p8]] = iArr[p8];
        }
        this.f8954j--;
        iVar.f8935x--;
        if (z7) {
            iVar.d(this.f8956l);
        }
        return f8;
    }

    @Override // o.b.a
    public void j() {
        int i8 = this.f8954j;
        int i9 = this.f8955k;
        for (int i10 = 0; i10 < i8; i10++) {
            float[] fArr = this.f8951g;
            fArr[i9] = fArr[i9] * (-1.0f);
            i9 = this.f8953i[i9];
            if (i9 == -1) {
                return;
            }
        }
    }

    @Override // o.b.a
    public int k() {
        return this.f8954j;
    }

    public int p(i iVar) {
        int[] iArr;
        if (!(this.f8954j == 0 || iVar == null)) {
            int i8 = iVar.f8925d;
            int i9 = this.f8948d[i8 % this.f8947c];
            if (i9 == -1) {
                return -1;
            }
            if (this.f8950f[i9] == i8) {
                return i9;
            }
            while (true) {
                iArr = this.f8949e;
                if (iArr[i9] == -1 || this.f8950f[iArr[i9]] == i8) {
                    break;
                }
                i9 = iArr[i9];
            }
            if (iArr[i9] != -1 && this.f8950f[iArr[i9]] == i8) {
                return iArr[i9];
            }
        }
        return -1;
    }

    public String toString() {
        StringBuilder sb;
        String str = hashCode() + " { ";
        int i8 = this.f8954j;
        for (int i9 = 0; i9 < i8; i9++) {
            i g8 = g(i9);
            if (g8 != null) {
                String str2 = str + g8 + " = " + a(i9) + " ";
                int p8 = p(g8);
                String str3 = str2 + "[p: ";
                if (this.f8952h[p8] != -1) {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(this.f8957m.f8883d[this.f8950f[this.f8952h[p8]]]);
                } else {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append("none");
                }
                String str4 = sb.toString() + ", n: ";
                str = (this.f8953i[p8] != -1 ? str4 + this.f8957m.f8883d[this.f8950f[this.f8953i[p8]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
