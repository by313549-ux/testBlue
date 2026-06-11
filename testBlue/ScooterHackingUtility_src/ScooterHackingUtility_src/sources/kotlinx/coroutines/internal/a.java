package kotlinx.coroutines.internal;

import java.util.Objects;
import v2.g;

/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private Object[] f7391a = new Object[16];

    /* renamed from: b  reason: collision with root package name */
    private int f7392b;

    /* renamed from: c  reason: collision with root package name */
    private int f7393c;

    private final void b() {
        Object[] objArr = this.f7391a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        g.f(objArr, objArr2, 0, this.f7392b, 0, 10, null);
        Object[] objArr3 = this.f7391a;
        int length2 = objArr3.length;
        int i8 = this.f7392b;
        g.f(objArr3, objArr2, length2 - i8, 0, i8, 4, null);
        this.f7391a = objArr2;
        this.f7392b = 0;
        this.f7393c = length;
    }

    public final void a(T t8) {
        Object[] objArr = this.f7391a;
        int i8 = this.f7393c;
        objArr[i8] = t8;
        int length = (objArr.length - 1) & (i8 + 1);
        this.f7393c = length;
        if (length == this.f7392b) {
            b();
        }
    }

    public final boolean c() {
        return this.f7392b == this.f7393c;
    }

    public final T d() {
        int i8 = this.f7392b;
        if (i8 == this.f7393c) {
            return null;
        }
        Object[] objArr = this.f7391a;
        T t8 = (T) objArr[i8];
        objArr[i8] = null;
        this.f7392b = (i8 + 1) & (objArr.length - 1);
        Objects.requireNonNull(t8, "null cannot be cast to non-null type T");
        return t8;
    }
}
