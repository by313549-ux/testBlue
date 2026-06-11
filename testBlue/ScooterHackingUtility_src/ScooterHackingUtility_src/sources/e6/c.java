package e6;

import v6.a;

/* loaded from: classes.dex */
class c implements e {

    /* renamed from: a  reason: collision with root package name */
    protected final int[] f6402a;

    /* INFO: Access modifiers changed from: package-private */
    public c(int[] iArr) {
        this.f6402a = a.g(iArr);
    }

    @Override // e6.e
    public int[] a() {
        return a.g(this.f6402a);
    }

    @Override // e6.e
    public int b() {
        int[] iArr = this.f6402a;
        return iArr[iArr.length - 1];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return a.c(this.f6402a, ((c) obj).f6402a);
    }

    public int hashCode() {
        return a.y(this.f6402a);
    }
}
