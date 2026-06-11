package androidx.appcompat.widget;

/* loaded from: classes.dex */
class q0 {

    /* renamed from: a  reason: collision with root package name */
    private int f1102a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f1103b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f1104c = Integer.MIN_VALUE;

    /* renamed from: d  reason: collision with root package name */
    private int f1105d = Integer.MIN_VALUE;

    /* renamed from: e  reason: collision with root package name */
    private int f1106e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f1107f = 0;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1108g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1109h = false;

    public int a() {
        return this.f1108g ? this.f1102a : this.f1103b;
    }

    public int b() {
        return this.f1102a;
    }

    public int c() {
        return this.f1103b;
    }

    public int d() {
        return this.f1108g ? this.f1103b : this.f1102a;
    }

    public void e(int i8, int i9) {
        this.f1109h = false;
        if (i8 != Integer.MIN_VALUE) {
            this.f1106e = i8;
            this.f1102a = i8;
        }
        if (i9 != Integer.MIN_VALUE) {
            this.f1107f = i9;
            this.f1103b = i9;
        }
    }

    /* WARN: Code restructure failed: missing block: B:13:0x001a, code lost:
        if (r2 != Integer.MIN_VALUE) goto L_0x0031;
     */
    /* WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
        if (r2 != Integer.MIN_VALUE) goto L_0x0031;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(boolean r2) {
        /*
            r1 = this;
            boolean r0 = r1.f1108g
            if (r2 != r0) goto L_0x0005
            return
        L_0x0005:
            r1.f1108g = r2
            boolean r0 = r1.f1109h
            if (r0 == 0) goto L_0x002b
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == 0) goto L_0x001d
            int r2 = r1.f1105d
            if (r2 == r0) goto L_0x0014
            goto L_0x0016
        L_0x0014:
            int r2 = r1.f1106e
        L_0x0016:
            r1.f1102a = r2
            int r2 = r1.f1104c
            if (r2 == r0) goto L_0x002f
            goto L_0x0031
        L_0x001d:
            int r2 = r1.f1104c
            if (r2 == r0) goto L_0x0022
            goto L_0x0024
        L_0x0022:
            int r2 = r1.f1106e
        L_0x0024:
            r1.f1102a = r2
            int r2 = r1.f1105d
            if (r2 == r0) goto L_0x002f
            goto L_0x0031
        L_0x002b:
            int r2 = r1.f1106e
            r1.f1102a = r2
        L_0x002f:
            int r2 = r1.f1107f
        L_0x0031:
            r1.f1103b = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.q0.f(boolean):void");
    }

    public void g(int i8, int i9) {
        this.f1104c = i8;
        this.f1105d = i9;
        this.f1109h = true;
        if (this.f1108g) {
            if (i9 != Integer.MIN_VALUE) {
                this.f1102a = i9;
            }
            if (i8 != Integer.MIN_VALUE) {
                this.f1103b = i8;
                return;
            }
            return;
        }
        if (i8 != Integer.MIN_VALUE) {
            this.f1102a = i8;
        }
        if (i9 != Integer.MIN_VALUE) {
            this.f1103b = i9;
        }
    }
}
