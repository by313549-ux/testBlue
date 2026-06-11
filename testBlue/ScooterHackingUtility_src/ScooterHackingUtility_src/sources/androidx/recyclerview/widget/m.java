package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.e0;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.h;
import java.util.List;

/* loaded from: classes.dex */
public abstract class m<T, VH extends RecyclerView.e0> extends RecyclerView.h<VH> {

    /* renamed from: d  reason: collision with root package name */
    final d<T> f3205d;

    /* renamed from: e  reason: collision with root package name */
    private final d.b<T> f3206e;

    /* loaded from: classes.dex */
    class a implements d.b<T> {
        a() {
        }

        @Override // androidx.recyclerview.widget.d.b
        public void a(List<T> list, List<T> list2) {
            m.this.F(list, list2);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public m(h.f<T> fVar) {
        a aVar = new a();
        this.f3206e = aVar;
        d<T> dVar = new d<>(new b(this), new c.a(fVar).a());
        this.f3205d = dVar;
        dVar.a(aVar);
    }

    /* INFO: Access modifiers changed from: protected */
    public T E(int i8) {
        return this.f3205d.b().get(i8);
    }

    public void F(List<T> list, List<T> list2) {
    }

    public void G(List<T> list) {
        this.f3205d.e(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int g() {
        return this.f3205d.b().size();
    }
}
