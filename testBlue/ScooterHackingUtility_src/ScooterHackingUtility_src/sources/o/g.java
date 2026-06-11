package o;

/* loaded from: classes.dex */
class g<T> implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Object[] f8911a;

    /* renamed from: b  reason: collision with root package name */
    private int f8912b;

    /* INFO: Access modifiers changed from: package-private */
    public g(int i8) {
        if (i8 > 0) {
            this.f8911a = new Object[i8];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    @Override // o.f
    public boolean a(T t8) {
        int i8 = this.f8912b;
        Object[] objArr = this.f8911a;
        if (i8 >= objArr.length) {
            return false;
        }
        objArr[i8] = t8;
        this.f8912b = i8 + 1;
        return true;
    }

    @Override // o.f
    public T b() {
        int i8 = this.f8912b;
        if (i8 <= 0) {
            return null;
        }
        int i9 = i8 - 1;
        Object[] objArr = this.f8911a;
        T t8 = (T) objArr[i9];
        objArr[i9] = null;
        this.f8912b = i8 - 1;
        return t8;
    }

    @Override // o.f
    public void c(T[] tArr, int i8) {
        if (i8 > tArr.length) {
            i8 = tArr.length;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            T t8 = tArr[i9];
            int i10 = this.f8912b;
            Object[] objArr = this.f8911a;
            if (i10 < objArr.length) {
                objArr[i10] = t8;
                this.f8912b = i10 + 1;
            }
        }
    }
}
