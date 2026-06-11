package b4;

import f3.h;
import f3.j;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: c  reason: collision with root package name */
    public static final a f3851c = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private int f3852a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f3853b = new int[10];

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    public final int a(int i8) {
        return this.f3853b[i8];
    }

    public final int b() {
        if ((this.f3852a & 2) != 0) {
            return this.f3853b[1];
        }
        return -1;
    }

    public final int c() {
        if ((this.f3852a & 128) != 0) {
            return this.f3853b[7];
        }
        return 65535;
    }

    public final int d() {
        if ((this.f3852a & 16) != 0) {
            return this.f3853b[4];
        }
        return Integer.MAX_VALUE;
    }

    public final int e(int i8) {
        return (this.f3852a & 32) != 0 ? this.f3853b[5] : i8;
    }

    public final boolean f(int i8) {
        return ((1 << i8) & this.f3852a) != 0;
    }

    public final void g(m mVar) {
        j.d(mVar, "other");
        for (int i8 = 0; i8 < 10; i8++) {
            if (mVar.f(i8)) {
                h(i8, mVar.a(i8));
            }
        }
    }

    public final m h(int i8, int i9) {
        if (i8 >= 0) {
            int[] iArr = this.f3853b;
            if (i8 < iArr.length) {
                this.f3852a = (1 << i8) | this.f3852a;
                iArr[i8] = i9;
            }
        }
        return this;
    }

    public final int i() {
        return Integer.bitCount(this.f3852a);
    }
}
