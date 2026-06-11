package e2;

import b2.e;
import b2.v;
import e2.k;
import j2.a;
import j2.c;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class m<T> extends v<T> {

    /* renamed from: a  reason: collision with root package name */
    private final e f6347a;

    /* renamed from: b  reason: collision with root package name */
    private final v<T> f6348b;

    /* renamed from: c  reason: collision with root package name */
    private final Type f6349c;

    /* INFO: Access modifiers changed from: package-private */
    public m(e eVar, v<T> vVar, Type type) {
        this.f6347a = eVar;
        this.f6348b = vVar;
        this.f6349c = type;
    }

    private Type e(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }

    @Override // b2.v
    public T b(a aVar) {
        return this.f6348b.b(aVar);
    }

    @Override // b2.v
    public void d(c cVar, T t8) {
        v<T> vVar = this.f6348b;
        Type e8 = e(this.f6349c, t8);
        if (e8 != this.f6349c) {
            vVar = this.f6347a.j(i2.a.b(e8));
            if (vVar instanceof k.b) {
                v<T> vVar2 = this.f6348b;
                if (!(vVar2 instanceof k.b)) {
                    vVar = vVar2;
                }
            }
        }
        vVar.d(cVar, t8);
    }
}
