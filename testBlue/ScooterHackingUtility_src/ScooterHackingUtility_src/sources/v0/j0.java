package v0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import v0.a;
import v0.m;

/* loaded from: classes.dex */
public abstract class j0 extends m {

    /* renamed from: e1  reason: collision with root package name */
    private static final String[] f10665e1 = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: d1  reason: collision with root package name */
    private int f10666d1 = 3;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f10667a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f10668b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f10669c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f10667a = viewGroup;
            this.f10668b = view;
            this.f10669c = view2;
        }

        @Override // v0.n, v0.m.f
        public void a(m mVar) {
            x.a(this.f10667a).d(this.f10668b);
        }

        @Override // v0.n, v0.m.f
        public void b(m mVar) {
            if (this.f10668b.getParent() == null) {
                x.a(this.f10667a).c(this.f10668b);
            } else {
                j0.this.f();
            }
        }

        @Override // v0.m.f
        public void c(m mVar) {
            this.f10669c.setTag(j.b_res_0x7f0a0247, null);
            x.a(this.f10667a).d(this.f10668b);
            mVar.Q(this);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends AnimatorListenerAdapter implements m.f, a.AbstractC0151a {

        /* renamed from: a  reason: collision with root package name */
        private final View f10671a;

        /* renamed from: b  reason: collision with root package name */
        private final int f10672b;

        /* renamed from: c  reason: collision with root package name */
        private final ViewGroup f10673c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f10674d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f10675e;

        /* renamed from: f  reason: collision with root package name */
        boolean f10676f = false;

        b(View view, int i8, boolean z7) {
            this.f10671a = view;
            this.f10672b = i8;
            this.f10673c = (ViewGroup) view.getParent();
            this.f10674d = z7;
            g(true);
        }

        private void f() {
            if (!this.f10676f) {
                c0.h(this.f10671a, this.f10672b);
                ViewGroup viewGroup = this.f10673c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        private void g(boolean z7) {
            ViewGroup viewGroup;
            if (this.f10674d && this.f10675e != z7 && (viewGroup = this.f10673c) != null) {
                this.f10675e = z7;
                x.c(viewGroup, z7);
            }
        }

        @Override // v0.m.f
        public void a(m mVar) {
            g(false);
        }

        @Override // v0.m.f
        public void b(m mVar) {
            g(true);
        }

        @Override // v0.m.f
        public void c(m mVar) {
            f();
            mVar.Q(this);
        }

        @Override // v0.m.f
        public void d(m mVar) {
        }

        @Override // v0.m.f
        public void e(m mVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f10676f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, v0.a.AbstractC0151a
        public void onAnimationPause(Animator animator) {
            if (!this.f10676f) {
                c0.h(this.f10671a, this.f10672b);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, v0.a.AbstractC0151a
        public void onAnimationResume(Animator animator) {
            if (!this.f10676f) {
                c0.h(this.f10671a, 0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        boolean f10677a;

        /* renamed from: b  reason: collision with root package name */
        boolean f10678b;

        /* renamed from: c  reason: collision with root package name */
        int f10679c;

        /* renamed from: d  reason: collision with root package name */
        int f10680d;

        /* renamed from: e  reason: collision with root package name */
        ViewGroup f10681e;

        /* renamed from: f  reason: collision with root package name */
        ViewGroup f10682f;

        c() {
        }
    }

    private void d0(s sVar) {
        sVar.f10732a.put("android:visibility:visibility", Integer.valueOf(sVar.f10733b.getVisibility()));
        sVar.f10732a.put("android:visibility:parent", sVar.f10733b.getParent());
        int[] iArr = new int[2];
        sVar.f10733b.getLocationOnScreen(iArr);
        sVar.f10732a.put("android:visibility:screenLocation", iArr);
    }

    /* WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
        if (r9 == 0) goto L_0x0088;
     */
    /* WARN: Code restructure failed: missing block: B:27:0x007f, code lost:
        if (r0.f10681e == null) goto L_0x0088;
     */
    /* WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
        if (r0.f10679c == 0) goto L_0x0093;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private v0.j0.c e0(v0.s r8, v0.s r9) {
        /*
            r7 = this;
            v0.j0$c r0 = new v0.j0$c
            r0.<init>()
            r1 = 0
            r0.f10677a = r1
            r0.f10678b = r1
            java.lang.String r2 = "android:visibility:parent"
            r3 = 0
            r4 = -1
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L_0x0033
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f10732a
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L_0x0033
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f10732a
            java.lang.Object r6 = r6.get(r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r0.f10679c = r6
            java.util.Map<java.lang.String, java.lang.Object> r6 = r8.f10732a
            java.lang.Object r6 = r6.get(r2)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f10681e = r6
            goto L_0x0037
        L_0x0033:
            r0.f10679c = r4
            r0.f10681e = r3
        L_0x0037:
            if (r9 == 0) goto L_0x005a
            java.util.Map<java.lang.String, java.lang.Object> r6 = r9.f10732a
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L_0x005a
            java.util.Map<java.lang.String, java.lang.Object> r3 = r9.f10732a
            java.lang.Object r3 = r3.get(r5)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r0.f10680d = r3
            java.util.Map<java.lang.String, java.lang.Object> r3 = r9.f10732a
            java.lang.Object r2 = r3.get(r2)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f10682f = r2
            goto L_0x005e
        L_0x005a:
            r0.f10680d = r4
            r0.f10682f = r3
        L_0x005e:
            r2 = 1
            if (r8 == 0) goto L_0x0082
            if (r9 == 0) goto L_0x0082
            int r8 = r0.f10679c
            int r9 = r0.f10680d
            if (r8 != r9) goto L_0x0070
            android.view.ViewGroup r3 = r0.f10681e
            android.view.ViewGroup r4 = r0.f10682f
            if (r3 != r4) goto L_0x0070
            return r0
        L_0x0070:
            if (r8 == r9) goto L_0x0078
            if (r8 != 0) goto L_0x0075
            goto L_0x0093
        L_0x0075:
            if (r9 != 0) goto L_0x0096
            goto L_0x0088
        L_0x0078:
            android.view.ViewGroup r8 = r0.f10682f
            if (r8 != 0) goto L_0x007d
            goto L_0x0093
        L_0x007d:
            android.view.ViewGroup r8 = r0.f10681e
            if (r8 != 0) goto L_0x0096
            goto L_0x0088
        L_0x0082:
            if (r8 != 0) goto L_0x008d
            int r8 = r0.f10680d
            if (r8 != 0) goto L_0x008d
        L_0x0088:
            r0.f10678b = r2
        L_0x008a:
            r0.f10677a = r2
            goto L_0x0096
        L_0x008d:
            if (r9 != 0) goto L_0x0096
            int r8 = r0.f10679c
            if (r8 != 0) goto L_0x0096
        L_0x0093:
            r0.f10678b = r1
            goto L_0x008a
        L_0x0096:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.j0.e0(v0.s, v0.s):v0.j0$c");
    }

    @Override // v0.m
    public String[] E() {
        return f10665e1;
    }

    @Override // v0.m
    public boolean G(s sVar, s sVar2) {
        if (sVar == null && sVar2 == null) {
            return false;
        }
        if (sVar != null && sVar2 != null && sVar2.f10732a.containsKey("android:visibility:visibility") != sVar.f10732a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c e02 = e0(sVar, sVar2);
        if (e02.f10677a) {
            return e02.f10679c == 0 || e02.f10680d == 0;
        }
        return false;
    }

    public abstract Animator f0(ViewGroup viewGroup, View view, s sVar, s sVar2);

    public Animator g0(ViewGroup viewGroup, s sVar, int i8, s sVar2, int i9) {
        if ((this.f10666d1 & 1) != 1 || sVar2 == null) {
            return null;
        }
        if (sVar == null) {
            View view = (View) sVar2.f10733b.getParent();
            if (e0(u(view, false), F(view, false)).f10677a) {
                return null;
            }
        }
        return f0(viewGroup, sVar2.f10733b, sVar, sVar2);
    }

    @Override // v0.m
    public void h(s sVar) {
        d0(sVar);
    }

    public abstract Animator h0(ViewGroup viewGroup, View view, s sVar, s sVar2);

    /* WARN: Code restructure failed: missing block: B:39:0x0089, code lost:
        if (r17.P0 != false) goto L_0x008b;
     */
    /* WARN: Removed duplicated region for block: B:25:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator i0(android.view.ViewGroup r18, v0.s r19, int r20, v0.s r21, int r22) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.j0.i0(android.view.ViewGroup, v0.s, int, v0.s, int):android.animation.Animator");
    }

    public void j0(int i8) {
        if ((i8 & (-4)) == 0) {
            this.f10666d1 = i8;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    @Override // v0.m
    public void k(s sVar) {
        d0(sVar);
    }

    @Override // v0.m
    public Animator o(ViewGroup viewGroup, s sVar, s sVar2) {
        c e02 = e0(sVar, sVar2);
        if (!e02.f10677a) {
            return null;
        }
        if (e02.f10681e == null && e02.f10682f == null) {
            return null;
        }
        return e02.f10678b ? g0(viewGroup, sVar, e02.f10679c, sVar2, e02.f10680d) : i0(viewGroup, sVar, e02.f10679c, sVar2, e02.f10680d);
    }
}
