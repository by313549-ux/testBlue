package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.a0;
import f0.c;
import f0.d;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class r extends androidx.core.view.a {

    /* renamed from: d  reason: collision with root package name */
    final RecyclerView f3215d;

    /* renamed from: e  reason: collision with root package name */
    private final a f3216e;

    /* loaded from: classes.dex */
    public static class a extends androidx.core.view.a {

        /* renamed from: d  reason: collision with root package name */
        final r f3217d;

        /* renamed from: e  reason: collision with root package name */
        private Map<View, androidx.core.view.a> f3218e = new WeakHashMap();

        public a(r rVar) {
            this.f3217d = rVar;
        }

        @Override // androidx.core.view.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f3218e.get(view);
            return aVar != null ? aVar.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        public d b(View view) {
            androidx.core.view.a aVar = this.f3218e.get(view);
            return aVar != null ? aVar.b(view) : super.b(view);
        }

        @Override // androidx.core.view.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f3218e.get(view);
            if (aVar != null) {
                aVar.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.a
        public void g(View view, c cVar) {
            if (!this.f3217d.o() && this.f3217d.f3215d.getLayoutManager() != null) {
                this.f3217d.f3215d.getLayoutManager().O0(view, cVar);
                androidx.core.view.a aVar = this.f3218e.get(view);
                if (aVar != null) {
                    aVar.g(view, cVar);
                    return;
                }
            }
            super.g(view, cVar);
        }

        @Override // androidx.core.view.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f3218e.get(view);
            if (aVar != null) {
                aVar.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f3218e.get(viewGroup);
            return aVar != null ? aVar.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i8, Bundle bundle) {
            if (this.f3217d.o() || this.f3217d.f3215d.getLayoutManager() == null) {
                return super.j(view, i8, bundle);
            }
            androidx.core.view.a aVar = this.f3218e.get(view);
            if (aVar != null) {
                if (aVar.j(view, i8, bundle)) {
                    return true;
                }
            } else if (super.j(view, i8, bundle)) {
                return true;
            }
            return this.f3217d.f3215d.getLayoutManager().i1(view, i8, bundle);
        }

        @Override // androidx.core.view.a
        public void l(View view, int i8) {
            androidx.core.view.a aVar = this.f3218e.get(view);
            if (aVar != null) {
                aVar.l(view, i8);
            } else {
                super.l(view, i8);
            }
        }

        @Override // androidx.core.view.a
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f3218e.get(view);
            if (aVar != null) {
                aVar.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        public androidx.core.view.a n(View view) {
            return this.f3218e.remove(view);
        }

        /* INFO: Access modifiers changed from: package-private */
        public void o(View view) {
            androidx.core.view.a o8 = a0.o(view);
            if (o8 != null && o8 != this) {
                this.f3218e.put(view, o8);
            }
        }
    }

    public r(RecyclerView recyclerView) {
        this.f3215d = recyclerView;
        androidx.core.view.a n8 = n();
        this.f3216e = (n8 == null || !(n8 instanceof a)) ? new a(this) : (a) n8;
    }

    @Override // androidx.core.view.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !o()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().K0(accessibilityEvent);
            }
        }
    }

    @Override // androidx.core.view.a
    public void g(View view, c cVar) {
        super.g(view, cVar);
        if (!o() && this.f3215d.getLayoutManager() != null) {
            this.f3215d.getLayoutManager().N0(cVar);
        }
    }

    @Override // androidx.core.view.a
    public boolean j(View view, int i8, Bundle bundle) {
        if (super.j(view, i8, bundle)) {
            return true;
        }
        if (o() || this.f3215d.getLayoutManager() == null) {
            return false;
        }
        return this.f3215d.getLayoutManager().g1(i8, bundle);
    }

    public androidx.core.view.a n() {
        return this.f3216e;
    }

    boolean o() {
        return this.f3215d.m0();
    }
}
