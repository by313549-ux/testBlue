package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class b implements n {

    /* renamed from: a  reason: collision with root package name */
    private final RecyclerView.h f3030a;

    public b(RecyclerView.h hVar) {
        this.f3030a = hVar;
    }

    @Override // androidx.recyclerview.widget.n
    public void a(int i8, int i9) {
        this.f3030a.q(i8, i9);
    }

    @Override // androidx.recyclerview.widget.n
    public void b(int i8, int i9) {
        this.f3030a.p(i8, i9);
    }

    @Override // androidx.recyclerview.widget.n
    public void c(int i8, int i9) {
        this.f3030a.n(i8, i9);
    }

    @Override // androidx.recyclerview.widget.n
    public void d(int i8, int i9, Object obj) {
        this.f3030a.o(i8, i9, obj);
    }
}
