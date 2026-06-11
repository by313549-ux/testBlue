package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.a0;
import f0.c;
import f0.f;
import k0.c;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a  reason: collision with root package name */
    k0.c f4341a;

    /* renamed from: b  reason: collision with root package name */
    c f4342b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f4343c;

    /* renamed from: e  reason: collision with root package name */
    private boolean f4345e;

    /* renamed from: d  reason: collision with root package name */
    private float f4344d = 0.0f;

    /* renamed from: f  reason: collision with root package name */
    int f4346f = 2;

    /* renamed from: g  reason: collision with root package name */
    float f4347g = 0.5f;

    /* renamed from: h  reason: collision with root package name */
    float f4348h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    float f4349i = 0.5f;

    /* renamed from: j  reason: collision with root package name */
    private final c.AbstractC0116c f4350j = new a();

    /* loaded from: classes.dex */
    class a extends c.AbstractC0116c {

        /* renamed from: a  reason: collision with root package name */
        private int f4351a;

        /* renamed from: b  reason: collision with root package name */
        private int f4352b = -1;

        a() {
        }

        private boolean n(View view, float f8) {
            int i8 = (f8 > 0.0f ? 1 : (f8 == 0.0f ? 0 : -1));
            if (i8 != 0) {
                boolean z7 = a0.F(view) == 1;
                int i9 = SwipeDismissBehavior.this.f4346f;
                if (i9 == 2) {
                    return true;
                }
                if (i9 == 0) {
                    if (z7) {
                        if (f8 >= 0.0f) {
                            return false;
                        }
                    } else if (i8 <= 0) {
                        return false;
                    }
                    return true;
                } else if (i9 != 1) {
                    return false;
                } else {
                    if (z7) {
                        if (i8 <= 0) {
                            return false;
                        }
                    } else if (f8 >= 0.0f) {
                        return false;
                    }
                    return true;
                }
            } else {
                return Math.abs(view.getLeft() - this.f4351a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f4347g);
            }
        }

        /* WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
            r5 = r2.f4351a;
            r3 = r3.getWidth() + r5;
         */
        /* WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
            if (r5 != false) goto L_0x001c;
         */
        /* WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
            if (r5 != false) goto L_0x0012;
         */
        /* WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
            r5 = r2.f4351a - r3.getWidth();
            r3 = r2.f4351a;
         */
        @Override // k0.c.AbstractC0116c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int a(android.view.View r3, int r4, int r5) {
            /*
                r2 = this;
                int r5 = androidx.core.view.a0.F(r3)
                r0 = 1
                if (r5 != r0) goto L_0x0009
                r5 = 1
                goto L_0x000a
            L_0x0009:
                r5 = 0
            L_0x000a:
                com.google.android.material.behavior.SwipeDismissBehavior r1 = com.google.android.material.behavior.SwipeDismissBehavior.this
                int r1 = r1.f4346f
                if (r1 != 0) goto L_0x0024
                if (r5 == 0) goto L_0x001c
            L_0x0012:
                int r5 = r2.f4351a
                int r3 = r3.getWidth()
                int r5 = r5 - r3
                int r3 = r2.f4351a
                goto L_0x0037
            L_0x001c:
                int r5 = r2.f4351a
                int r3 = r3.getWidth()
                int r3 = r3 + r5
                goto L_0x0037
            L_0x0024:
                if (r1 != r0) goto L_0x0029
                if (r5 == 0) goto L_0x0012
                goto L_0x001c
            L_0x0029:
                int r5 = r2.f4351a
                int r0 = r3.getWidth()
                int r5 = r5 - r0
                int r0 = r2.f4351a
                int r3 = r3.getWidth()
                int r3 = r3 + r0
            L_0x0037:
                int r3 = com.google.android.material.behavior.SwipeDismissBehavior.G(r5, r4, r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.a.a(android.view.View, int, int):int");
        }

        @Override // k0.c.AbstractC0116c
        public int b(View view, int i8, int i9) {
            return view.getTop();
        }

        @Override // k0.c.AbstractC0116c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // k0.c.AbstractC0116c
        public void i(View view, int i8) {
            this.f4352b = i8;
            this.f4351a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // k0.c.AbstractC0116c
        public void j(int i8) {
            c cVar = SwipeDismissBehavior.this.f4342b;
            if (cVar != null) {
                cVar.b(i8);
            }
        }

        @Override // k0.c.AbstractC0116c
        public void k(View view, int i8, int i9, int i10, int i11) {
            float width = this.f4351a + (view.getWidth() * SwipeDismissBehavior.this.f4348h);
            float width2 = this.f4351a + (view.getWidth() * SwipeDismissBehavior.this.f4349i);
            float f8 = i8;
            if (f8 <= width) {
                view.setAlpha(1.0f);
            } else if (f8 >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.F(0.0f, 1.0f - SwipeDismissBehavior.I(width, width2, f8), 1.0f));
            }
        }

        @Override // k0.c.AbstractC0116c
        public void l(View view, float f8, float f9) {
            boolean z7;
            int i8;
            c cVar;
            this.f4352b = -1;
            int width = view.getWidth();
            if (n(view, f8)) {
                int left = view.getLeft();
                int i9 = this.f4351a;
                i8 = left < i9 ? i9 - width : i9 + width;
                z7 = true;
            } else {
                i8 = this.f4351a;
                z7 = false;
            }
            if (SwipeDismissBehavior.this.f4341a.F(i8, view.getTop())) {
                a0.k0(view, new d(view, z7));
            } else if (z7 && (cVar = SwipeDismissBehavior.this.f4342b) != null) {
                cVar.a(view);
            }
        }

        @Override // k0.c.AbstractC0116c
        public boolean m(View view, int i8) {
            int i9 = this.f4352b;
            return (i9 == -1 || i9 == i8) && SwipeDismissBehavior.this.E(view);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements f {
        b() {
        }

        @Override // f0.f
        public boolean a(View view, f.a aVar) {
            boolean z7 = false;
            if (!SwipeDismissBehavior.this.E(view)) {
                return false;
            }
            boolean z8 = a0.F(view) == 1;
            int i8 = SwipeDismissBehavior.this.f4346f;
            if ((i8 == 0 && z8) || (i8 == 1 && !z8)) {
                z7 = true;
            }
            int width = view.getWidth();
            if (z7) {
                width = -width;
            }
            a0.c0(view, width);
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior.this.f4342b;
            if (cVar != null) {
                cVar.a(view);
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(View view);

        void b(int i8);
    }

    /* loaded from: classes.dex */
    private class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final View f4355a;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f4356c;

        d(View view, boolean z7) {
            this.f4355a = view;
            this.f4356c = z7;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            k0.c cVar2 = SwipeDismissBehavior.this.f4341a;
            if (cVar2 != null && cVar2.k(true)) {
                a0.k0(this.f4355a, this);
            } else if (this.f4356c && (cVar = SwipeDismissBehavior.this.f4342b) != null) {
                cVar.a(this.f4355a);
            }
        }
    }

    static float F(float f8, float f9, float f10) {
        return Math.min(Math.max(f8, f9), f10);
    }

    static int G(int i8, int i9, int i10) {
        return Math.min(Math.max(i8, i9), i10);
    }

    private void H(ViewGroup viewGroup) {
        if (this.f4341a == null) {
            this.f4341a = this.f4345e ? k0.c.l(viewGroup, this.f4344d, this.f4350j) : k0.c.m(viewGroup, this.f4350j);
        }
    }

    static float I(float f8, float f9, float f10) {
        return (f10 - f8) / (f9 - f8);
    }

    private void M(View view) {
        a0.m0(view, 1048576);
        if (E(view)) {
            a0.o0(view, c.a.f6477y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v7, MotionEvent motionEvent) {
        k0.c cVar = this.f4341a;
        if (cVar == null) {
            return false;
        }
        cVar.z(motionEvent);
        return true;
    }

    public boolean E(View view) {
        return true;
    }

    public void J(float f8) {
        this.f4349i = F(0.0f, f8, 1.0f);
    }

    public void K(float f8) {
        this.f4348h = F(0.0f, f8, 1.0f);
    }

    public void L(int i8) {
        this.f4346f = i8;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v7, MotionEvent motionEvent) {
        boolean z7 = this.f4343c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z7 = coordinatorLayout.B(v7, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f4343c = z7;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f4343c = false;
        }
        if (!z7) {
            return false;
        }
        H(coordinatorLayout);
        return this.f4341a.G(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v7, int i8) {
        boolean l8 = super.l(coordinatorLayout, v7, i8);
        if (a0.D(v7) == 0) {
            a0.D0(v7, 1);
            M(v7);
        }
        return l8;
    }
}
