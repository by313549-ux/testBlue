package o;

import java.util.Arrays;
import o.b;

/* loaded from: classes.dex */
public class a implements b.a {

    /* renamed from: l  reason: collision with root package name */
    private static float f8862l = 0.001f;

    /* renamed from: b  reason: collision with root package name */
    private final b f8864b;

    /* renamed from: c  reason: collision with root package name */
    protected final c f8865c;

    /* renamed from: a  reason: collision with root package name */
    int f8863a = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f8866d = 8;

    /* renamed from: e  reason: collision with root package name */
    private i f8867e = null;

    /* renamed from: f  reason: collision with root package name */
    private int[] f8868f = new int[8];

    /* renamed from: g  reason: collision with root package name */
    private int[] f8869g = new int[8];

    /* renamed from: h  reason: collision with root package name */
    private float[] f8870h = new float[8];

    /* renamed from: i  reason: collision with root package name */
    private int f8871i = -1;

    /* renamed from: j  reason: collision with root package name */
    private int f8872j = -1;

    /* renamed from: k  reason: collision with root package name */
    private boolean f8873k = false;

    /* INFO: Access modifiers changed from: package-private */
    public a(b bVar, c cVar) {
        this.f8864b = bVar;
        this.f8865c = cVar;
    }

    @Override // o.b.a
    public float a(int i8) {
        int i9 = this.f8871i;
        for (int i10 = 0; i9 != -1 && i10 < this.f8863a; i10++) {
            if (i10 == i8) {
                return this.f8870h[i9];
            }
            i9 = this.f8869g[i9];
        }
        return 0.0f;
    }

    @Override // o.b.a
    public void b(i iVar, float f8, boolean z7) {
        float f9 = f8862l;
        if (f8 <= (-f9) || f8 >= f9) {
            int i8 = this.f8871i;
            if (i8 == -1) {
                this.f8871i = 0;
                this.f8870h[0] = f8;
                this.f8868f[0] = iVar.f8925d;
                this.f8869g[0] = -1;
                iVar.f8935x++;
                iVar.a(this.f8864b);
                this.f8863a++;
                if (!this.f8873k) {
                    int i9 = this.f8872j + 1;
                    this.f8872j = i9;
                    int[] iArr = this.f8868f;
                    if (i9 >= iArr.length) {
                        this.f8873k = true;
                        this.f8872j = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i10 = -1;
            for (int i11 = 0; i8 != -1 && i11 < this.f8863a; i11++) {
                int[] iArr2 = this.f8868f;
                int i12 = iArr2[i8];
                int i13 = iVar.f8925d;
                if (i12 == i13) {
                    float[] fArr = this.f8870h;
                    float f10 = fArr[i8] + f8;
                    float f11 = f8862l;
                    if (f10 > (-f11) && f10 < f11) {
                        f10 = 0.0f;
                    }
                    fArr[i8] = f10;
                    if (f10 == 0.0f) {
                        if (i8 == this.f8871i) {
                            this.f8871i = this.f8869g[i8];
                        } else {
                            int[] iArr3 = this.f8869g;
                            iArr3[i10] = iArr3[i8];
                        }
                        if (z7) {
                            iVar.d(this.f8864b);
                        }
                        if (this.f8873k) {
                            this.f8872j = i8;
                        }
                        iVar.f8935x--;
                        this.f8863a--;
                        return;
                    }
                    return;
                }
                if (iArr2[i8] < i13) {
                    i10 = i8;
                }
                i8 = this.f8869g[i8];
            }
            int i14 = this.f8872j;
            i14++;
            if (this.f8873k) {
                int[] iArr4 = this.f8868f;
                if (iArr4[i14] != -1) {
                    i14 = iArr4.length;
                }
            }
            int[] iArr5 = this.f8868f;
            if (i14 >= iArr5.length && this.f8863a < iArr5.length) {
                int i15 = 0;
                while (true) {
                    int[] iArr6 = this.f8868f;
                    if (i15 >= iArr6.length) {
                        break;
                    } else if (iArr6[i15] == -1) {
                        i14 = i15;
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            int[] iArr7 = this.f8868f;
            if (i14 >= iArr7.length) {
                i14 = iArr7.length;
                int i16 = this.f8866d * 2;
                this.f8866d = i16;
                this.f8873k = false;
                this.f8872j = i14 - 1;
                this.f8870h = Arrays.copyOf(this.f8870h, i16);
                this.f8868f = Arrays.copyOf(this.f8868f, this.f8866d);
                this.f8869g = Arrays.copyOf(this.f8869g, this.f8866d);
            }
            this.f8868f[i14] = iVar.f8925d;
            this.f8870h[i14] = f8;
            int[] iArr8 = this.f8869g;
            if (i10 != -1) {
                iArr8[i14] = iArr8[i10];
                iArr8[i10] = i14;
            } else {
                iArr8[i14] = this.f8871i;
                this.f8871i = i14;
            }
            iVar.f8935x++;
            iVar.a(this.f8864b);
            this.f8863a++;
            if (!this.f8873k) {
                this.f8872j++;
            }
            int i17 = this.f8872j;
            int[] iArr9 = this.f8868f;
            if (i17 >= iArr9.length) {
                this.f8873k = true;
                this.f8872j = iArr9.length - 1;
            }
        }
    }

    @Override // o.b.a
    public boolean c(i iVar) {
        int i8 = this.f8871i;
        if (i8 == -1) {
            return false;
        }
        for (int i9 = 0; i8 != -1 && i9 < this.f8863a; i9++) {
            if (this.f8868f[i8] == iVar.f8925d) {
                return true;
            }
            i8 = this.f8869g[i8];
        }
        return false;
    }

    @Override // o.b.a
    public final void clear() {
        int i8 = this.f8871i;
        for (int i9 = 0; i8 != -1 && i9 < this.f8863a; i9++) {
            i iVar = this.f8865c.f8883d[this.f8868f[i8]];
            if (iVar != null) {
                iVar.d(this.f8864b);
            }
            i8 = this.f8869g[i8];
        }
        this.f8871i = -1;
        this.f8872j = -1;
        this.f8873k = false;
        this.f8863a = 0;
    }

    @Override // o.b.a
    public float d(b bVar, boolean z7) {
        float f8 = f(bVar.f8874a);
        i(bVar.f8874a, z7);
        b.a aVar = bVar.f8878e;
        int k8 = aVar.k();
        for (int i8 = 0; i8 < k8; i8++) {
            i g8 = aVar.g(i8);
            b(g8, aVar.f(g8) * f8, z7);
        }
        return f8;
    }

    @Override // o.b.a
    public final void e(i iVar, float f8) {
        if (f8 == 0.0f) {
            i(iVar, true);
            return;
        }
        int i8 = this.f8871i;
        if (i8 == -1) {
            this.f8871i = 0;
            this.f8870h[0] = f8;
            this.f8868f[0] = iVar.f8925d;
            this.f8869g[0] = -1;
            iVar.f8935x++;
            iVar.a(this.f8864b);
            this.f8863a++;
            if (!this.f8873k) {
                int i9 = this.f8872j + 1;
                this.f8872j = i9;
                int[] iArr = this.f8868f;
                if (i9 >= iArr.length) {
                    this.f8873k = true;
                    this.f8872j = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i10 = -1;
        for (int i11 = 0; i8 != -1 && i11 < this.f8863a; i11++) {
            int[] iArr2 = this.f8868f;
            int i12 = iArr2[i8];
            int i13 = iVar.f8925d;
            if (i12 == i13) {
                this.f8870h[i8] = f8;
                return;
            }
            if (iArr2[i8] < i13) {
                i10 = i8;
            }
            i8 = this.f8869g[i8];
        }
        int i14 = this.f8872j;
        i14++;
        if (this.f8873k) {
            int[] iArr3 = this.f8868f;
            if (iArr3[i14] != -1) {
                i14 = iArr3.length;
            }
        }
        int[] iArr4 = this.f8868f;
        if (i14 >= iArr4.length && this.f8863a < iArr4.length) {
            int i15 = 0;
            while (true) {
                int[] iArr5 = this.f8868f;
                if (i15 >= iArr5.length) {
                    break;
                } else if (iArr5[i15] == -1) {
                    i14 = i15;
                    break;
                } else {
                    i15++;
                }
            }
        }
        int[] iArr6 = this.f8868f;
        if (i14 >= iArr6.length) {
            i14 = iArr6.length;
            int i16 = this.f8866d * 2;
            this.f8866d = i16;
            this.f8873k = false;
            this.f8872j = i14 - 1;
            this.f8870h = Arrays.copyOf(this.f8870h, i16);
            this.f8868f = Arrays.copyOf(this.f8868f, this.f8866d);
            this.f8869g = Arrays.copyOf(this.f8869g, this.f8866d);
        }
        this.f8868f[i14] = iVar.f8925d;
        this.f8870h[i14] = f8;
        int[] iArr7 = this.f8869g;
        if (i10 != -1) {
            iArr7[i14] = iArr7[i10];
            iArr7[i10] = i14;
        } else {
            iArr7[i14] = this.f8871i;
            this.f8871i = i14;
        }
        iVar.f8935x++;
        iVar.a(this.f8864b);
        int i17 = this.f8863a + 1;
        this.f8863a = i17;
        if (!this.f8873k) {
            this.f8872j++;
        }
        int[] iArr8 = this.f8868f;
        if (i17 >= iArr8.length) {
            this.f8873k = true;
        }
        if (this.f8872j >= iArr8.length) {
            this.f8873k = true;
            this.f8872j = iArr8.length - 1;
        }
    }

    @Override // o.b.a
    public final float f(i iVar) {
        int i8 = this.f8871i;
        for (int i9 = 0; i8 != -1 && i9 < this.f8863a; i9++) {
            if (this.f8868f[i8] == iVar.f8925d) {
                return this.f8870h[i8];
            }
            i8 = this.f8869g[i8];
        }
        return 0.0f;
    }

    @Override // o.b.a
    public i g(int i8) {
        int i9 = this.f8871i;
        for (int i10 = 0; i9 != -1 && i10 < this.f8863a; i10++) {
            if (i10 == i8) {
                return this.f8865c.f8883d[this.f8868f[i9]];
            }
            i9 = this.f8869g[i9];
        }
        return null;
    }

    @Override // o.b.a
    public void h(float f8) {
        int i8 = this.f8871i;
        for (int i9 = 0; i8 != -1 && i9 < this.f8863a; i9++) {
            float[] fArr = this.f8870h;
            fArr[i8] = fArr[i8] / f8;
            i8 = this.f8869g[i8];
        }
    }

    @Override // o.b.a
    public final float i(i iVar, boolean z7) {
        if (this.f8867e == iVar) {
            this.f8867e = null;
        }
        int i8 = this.f8871i;
        if (i8 == -1) {
            return 0.0f;
        }
        int i9 = 0;
        int i10 = -1;
        while (i8 != -1 && i9 < this.f8863a) {
            if (this.f8868f[i8] == iVar.f8925d) {
                if (i8 == this.f8871i) {
                    this.f8871i = this.f8869g[i8];
                } else {
                    int[] iArr = this.f8869g;
                    iArr[i10] = iArr[i8];
                }
                if (z7) {
                    iVar.d(this.f8864b);
                }
                iVar.f8935x--;
                this.f8863a--;
                this.f8868f[i8] = -1;
                if (this.f8873k) {
                    this.f8872j = i8;
                }
                return this.f8870h[i8];
            }
            i8 = this.f8869g[i8];
            i9++;
            i10 = i8;
        }
        return 0.0f;
    }

    @Override // o.b.a
    public void j() {
        int i8 = this.f8871i;
        for (int i9 = 0; i8 != -1 && i9 < this.f8863a; i9++) {
            float[] fArr = this.f8870h;
            fArr[i8] = fArr[i8] * (-1.0f);
            i8 = this.f8869g[i8];
        }
    }

    @Override // o.b.a
    public int k() {
        return this.f8863a;
    }

    public String toString() {
        int i8 = this.f8871i;
        String str = "";
        for (int i9 = 0; i8 != -1 && i9 < this.f8863a; i9++) {
            str = ((str + " -> ") + this.f8870h[i8] + " : ") + this.f8865c.f8883d[this.f8868f[i8]];
            i8 = this.f8869g[i8];
        }
        return str;
    }
}
