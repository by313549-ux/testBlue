package o2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import l2.b;
import n2.h;
import p2.c;

/* loaded from: classes.dex */
public class g extends RecyclerView.h<RecyclerView.e0> {

    /* renamed from: d  reason: collision with root package name */
    private final Context f8975d;

    /* renamed from: e  reason: collision with root package name */
    private final b f8976e;

    /* renamed from: f  reason: collision with root package name */
    private List<h> f8977f;

    /* renamed from: g  reason: collision with root package name */
    private LayoutInflater f8978g;

    /* loaded from: classes.dex */
    public enum a {
        Row,
        Header,
        More
    }

    public g(Context context, b bVar, List<h> list) {
        this.f8975d = context;
        this.f8976e = bVar;
        this.f8977f = list;
        this.f8978g = LayoutInflater.from(context);
    }

    private final h E(int i8) {
        return this.f8977f.get(i8);
    }

    public void F(int i8, List<h> list) {
        this.f8977f.remove(i8);
        if (list.size() == 0) {
            r(i8);
            return;
        }
        this.f8977f.addAll(i8, list);
        m(i8);
        p(i8 + 1, list.size() - 1);
    }

    public void G(List<h> list) {
        this.f8977f = list;
        l();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final int g() {
        return this.f8977f.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final int i(int i8) {
        return E(i8).b().ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void t(RecyclerView.e0 e0Var, int i8) {
        if (E(i8).b() == a.Header) {
            this.f8976e.y().b(this, this.f8975d, e0Var, (p2.b) E(i8), this.f8976e);
        } else if (E(i8).b() == a.Row) {
            this.f8976e.y().o(this, this.f8975d, e0Var, (c) E(i8), this.f8976e);
        } else if (E(i8).b() == a.More) {
            this.f8976e.y().n(this, this.f8975d, e0Var, (p2.a) E(i8), this.f8976e);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.e0 v(ViewGroup viewGroup, int i8) {
        if (i8 == a.Header.ordinal()) {
            return this.f8976e.y().j(this.f8978g, viewGroup, this.f8976e);
        }
        if (i8 == a.Row.ordinal()) {
            return this.f8976e.y().d(this.f8978g, viewGroup, this.f8976e);
        }
        if (i8 == a.More.ordinal()) {
            return this.f8976e.y().m(this.f8978g, viewGroup, this.f8976e);
        }
        throw new RuntimeException(String.format("Type not handled: %s", Integer.valueOf(i8)));
    }
}
