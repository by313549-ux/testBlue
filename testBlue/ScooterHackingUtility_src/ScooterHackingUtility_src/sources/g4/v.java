package g4;

import f3.h;
import f3.j;
import v2.g;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: h  reason: collision with root package name */
    public static final a f6700h = new a(null);

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f6701a;

    /* renamed from: b  reason: collision with root package name */
    public int f6702b;

    /* renamed from: c  reason: collision with root package name */
    public int f6703c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f6704d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6705e;

    /* renamed from: f  reason: collision with root package name */
    public v f6706f;

    /* renamed from: g  reason: collision with root package name */
    public v f6707g;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    public v() {
        this.f6701a = new byte[8192];
        this.f6705e = true;
        this.f6704d = false;
    }

    public v(byte[] bArr, int i8, int i9, boolean z7, boolean z8) {
        j.d(bArr, "data");
        this.f6701a = bArr;
        this.f6702b = i8;
        this.f6703c = i9;
        this.f6704d = z7;
        this.f6705e = z8;
    }

    public final void a() {
        v vVar = this.f6707g;
        int i8 = 0;
        if (vVar != this) {
            j.b(vVar);
            if (vVar.f6705e) {
                int i9 = this.f6703c - this.f6702b;
                v vVar2 = this.f6707g;
                j.b(vVar2);
                int i10 = 8192 - vVar2.f6703c;
                v vVar3 = this.f6707g;
                j.b(vVar3);
                if (!vVar3.f6704d) {
                    v vVar4 = this.f6707g;
                    j.b(vVar4);
                    i8 = vVar4.f6702b;
                }
                if (i9 <= i10 + i8) {
                    v vVar5 = this.f6707g;
                    j.b(vVar5);
                    f(vVar5, i9);
                    b();
                    w.b(this);
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("cannot compact".toString());
    }

    public final v b() {
        v vVar = this.f6706f;
        if (vVar == this) {
            vVar = null;
        }
        v vVar2 = this.f6707g;
        j.b(vVar2);
        vVar2.f6706f = this.f6706f;
        v vVar3 = this.f6706f;
        j.b(vVar3);
        vVar3.f6707g = this.f6707g;
        this.f6706f = null;
        this.f6707g = null;
        return vVar;
    }

    public final v c(v vVar) {
        j.d(vVar, "segment");
        vVar.f6707g = this;
        vVar.f6706f = this.f6706f;
        v vVar2 = this.f6706f;
        j.b(vVar2);
        vVar2.f6707g = vVar;
        this.f6706f = vVar;
        return vVar;
    }

    public final v d() {
        this.f6704d = true;
        return new v(this.f6701a, this.f6702b, this.f6703c, true, false);
    }

    public final v e(int i8) {
        v vVar;
        if (i8 > 0 && i8 <= this.f6703c - this.f6702b) {
            if (i8 >= 1024) {
                vVar = d();
            } else {
                vVar = w.c();
                byte[] bArr = this.f6701a;
                byte[] bArr2 = vVar.f6701a;
                int i9 = this.f6702b;
                g.e(bArr, bArr2, 0, i9, i9 + i8, 2, null);
            }
            vVar.f6703c = vVar.f6702b + i8;
            this.f6702b += i8;
            v vVar2 = this.f6707g;
            j.b(vVar2);
            vVar2.c(vVar);
            return vVar;
        }
        throw new IllegalArgumentException("byteCount out of range".toString());
    }

    public final void f(v vVar, int i8) {
        j.d(vVar, "sink");
        if (vVar.f6705e) {
            int i9 = vVar.f6703c;
            if (i9 + i8 > 8192) {
                if (!vVar.f6704d) {
                    int i10 = vVar.f6702b;
                    if ((i9 + i8) - i10 <= 8192) {
                        byte[] bArr = vVar.f6701a;
                        g.e(bArr, bArr, 0, i10, i9, 2, null);
                        vVar.f6703c -= vVar.f6702b;
                        vVar.f6702b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            byte[] bArr2 = this.f6701a;
            byte[] bArr3 = vVar.f6701a;
            int i11 = vVar.f6703c;
            int i12 = this.f6702b;
            g.c(bArr2, bArr3, i11, i12, i12 + i8);
            vVar.f6703c += i8;
            this.f6702b += i8;
            return;
        }
        throw new IllegalStateException("only owner can write".toString());
    }
}
