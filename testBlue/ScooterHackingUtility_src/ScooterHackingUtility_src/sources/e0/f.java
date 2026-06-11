package e0;

/* loaded from: classes.dex */
public class f<T> implements e<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Object[] f5992a;

    /* renamed from: b  reason: collision with root package name */
    private int f5993b;

    public f(int i8) {
        if (i8 > 0) {
            this.f5992a = new Object[i8];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    private boolean c(T t8) {
        for (int i8 = 0; i8 < this.f5993b; i8++) {
            if (this.f5992a[i8] == t8) {
                return true;
            }
        }
        return false;
    }

    @Override // e0.e
    public boolean a(T t8) {
        if (!c(t8)) {
            int i8 = this.f5993b;
            Object[] objArr = this.f5992a;
            if (i8 >= objArr.length) {
                return false;
            }
            objArr[i8] = t8;
            this.f5993b = i8 + 1;
            return true;
        }
        throw new IllegalStateException("Already in the pool!");
    }

    @Override // e0.e
    public T b() {
        int i8 = this.f5993b;
        if (i8 <= 0) {
            return null;
        }
        int i9 = i8 - 1;
        Object[] objArr = this.f5992a;
        T t8 = (T) objArr[i9];
        objArr[i9] = null;
        this.f5993b = i8 - 1;
        return t8;
    }
}
