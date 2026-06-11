package v0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.a0;
import java.util.Map;

/* loaded from: classes.dex */
public class c extends m {

    /* renamed from: g1  reason: collision with root package name */
    private static final String[] f10592g1 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: h1  reason: collision with root package name */
    private static final Property<Drawable, PointF> f10593h1 = new b(PointF.class, "boundsOrigin");

    /* renamed from: i1  reason: collision with root package name */
    private static final Property<k, PointF> f10594i1 = new C0152c(PointF.class, "topLeft");

    /* renamed from: j1  reason: collision with root package name */
    private static final Property<k, PointF> f10595j1 = new d(PointF.class, "bottomRight");

    /* renamed from: k1  reason: collision with root package name */
    private static final Property<View, PointF> f10596k1 = new e(PointF.class, "bottomRight");

    /* renamed from: l1  reason: collision with root package name */
    private static final Property<View, PointF> f10597l1 = new f(PointF.class, "topLeft");

    /* renamed from: m1  reason: collision with root package name */
    private static final Property<View, PointF> f10598m1 = new g(PointF.class, "position");

    /* renamed from: n1  reason: collision with root package name */
    private static k f10599n1 = new k();

    /* renamed from: d1  reason: collision with root package name */
    private int[] f10600d1 = new int[2];

    /* renamed from: e1  reason: collision with root package name */
    private boolean f10601e1 = false;

    /* renamed from: f1  reason: collision with root package name */
    private boolean f10602f1 = false;

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f10603a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f10604b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f10605c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f10606d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f8) {
            this.f10603a = viewGroup;
            this.f10604b = bitmapDrawable;
            this.f10605c = view;
            this.f10606d = f8;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c0.b(this.f10603a).b(this.f10604b);
            c0.g(this.f10605c, this.f10606d);
        }
    }

    /* loaded from: classes.dex */
    static class b extends Property<Drawable, PointF> {

        /* renamed from: a  reason: collision with root package name */
        private Rect f10608a = new Rect();

        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f10608a);
            Rect rect = this.f10608a;
            return new PointF(rect.left, rect.top);
        }

        /* renamed from: b */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f10608a);
            this.f10608a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f10608a);
        }
    }

    /* renamed from: v0.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0152c extends Property<k, PointF> {
        C0152c(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        /* renamed from: b */
        public void set(k kVar, PointF pointF) {
            kVar.c(pointF);
        }
    }

    /* loaded from: classes.dex */
    static class d extends Property<k, PointF> {
        d(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        /* renamed from: b */
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    /* loaded from: classes.dex */
    static class e extends Property<View, PointF> {
        e(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: b */
        public void set(View view, PointF pointF) {
            c0.f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* loaded from: classes.dex */
    static class f extends Property<View, PointF> {
        f(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: b */
        public void set(View view, PointF pointF) {
            c0.f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* loaded from: classes.dex */
    static class g extends Property<View, PointF> {
        g(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        /* renamed from: b */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            c0.f(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* loaded from: classes.dex */
    class h extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f10609a;
        private k mViewBounds;

        h(k kVar) {
            this.f10609a = kVar;
            this.mViewBounds = kVar;
        }
    }

    /* loaded from: classes.dex */
    class i extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10611a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f10612b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Rect f10613c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f10614d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f10615e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f10616f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ int f10617g;

        i(View view, Rect rect, int i8, int i9, int i10, int i11) {
            this.f10612b = view;
            this.f10613c = rect;
            this.f10614d = i8;
            this.f10615e = i9;
            this.f10616f = i10;
            this.f10617g = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f10611a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f10611a) {
                a0.A0(this.f10612b, this.f10613c);
                c0.f(this.f10612b, this.f10614d, this.f10615e, this.f10616f, this.f10617g);
            }
        }
    }

    /* loaded from: classes.dex */
    class j extends n {

        /* renamed from: a  reason: collision with root package name */
        boolean f10619a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f10620b;

        j(ViewGroup viewGroup) {
            this.f10620b = viewGroup;
        }

        @Override // v0.n, v0.m.f
        public void a(m mVar) {
            x.c(this.f10620b, false);
        }

        @Override // v0.n, v0.m.f
        public void b(m mVar) {
            x.c(this.f10620b, true);
        }

        @Override // v0.m.f
        public void c(m mVar) {
            if (!this.f10619a) {
                x.c(this.f10620b, false);
            }
            mVar.Q(this);
        }

        @Override // v0.n, v0.m.f
        public void d(m mVar) {
            x.c(this.f10620b, false);
            this.f10619a = true;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class k {

        /* renamed from: a  reason: collision with root package name */
        private int f10622a;

        /* renamed from: b  reason: collision with root package name */
        private int f10623b;

        /* renamed from: c  reason: collision with root package name */
        private int f10624c;

        /* renamed from: d  reason: collision with root package name */
        private int f10625d;

        /* renamed from: e  reason: collision with root package name */
        private View f10626e;

        /* renamed from: f  reason: collision with root package name */
        private int f10627f;

        /* renamed from: g  reason: collision with root package name */
        private int f10628g;

        k(View view) {
            this.f10626e = view;
        }

        private void b() {
            c0.f(this.f10626e, this.f10622a, this.f10623b, this.f10624c, this.f10625d);
            this.f10627f = 0;
            this.f10628g = 0;
        }

        void a(PointF pointF) {
            this.f10624c = Math.round(pointF.x);
            this.f10625d = Math.round(pointF.y);
            int i8 = this.f10628g + 1;
            this.f10628g = i8;
            if (this.f10627f == i8) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f10622a = Math.round(pointF.x);
            this.f10623b = Math.round(pointF.y);
            int i8 = this.f10627f + 1;
            this.f10627f = i8;
            if (i8 == this.f10628g) {
                b();
            }
        }
    }

    private void d0(s sVar) {
        View view = sVar.f10733b;
        if (a0.W(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            sVar.f10732a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            sVar.f10732a.put("android:changeBounds:parent", sVar.f10733b.getParent());
            if (this.f10602f1) {
                sVar.f10733b.getLocationInWindow(this.f10600d1);
                sVar.f10732a.put("android:changeBounds:windowX", Integer.valueOf(this.f10600d1[0]));
                sVar.f10732a.put("android:changeBounds:windowY", Integer.valueOf(this.f10600d1[1]));
            }
            if (this.f10601e1) {
                sVar.f10732a.put("android:changeBounds:clip", a0.x(view));
            }
        }
    }

    private boolean e0(View view, View view2) {
        if (!this.f10602f1) {
            return true;
        }
        s u8 = u(view, true);
        if (u8 == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == u8.f10733b) {
            return true;
        }
        return false;
    }

    @Override // v0.m
    public String[] E() {
        return f10592g1;
    }

    @Override // v0.m
    public void h(s sVar) {
        d0(sVar);
    }

    @Override // v0.m
    public void k(s sVar) {
        d0(sVar);
    }

    @Override // v0.m
    public Animator o(ViewGroup viewGroup, s sVar, s sVar2) {
        int i8;
        View view;
        Animator animator;
        int i9;
        Rect rect;
        ObjectAnimator objectAnimator;
        Property<View, PointF> property;
        Path path;
        if (sVar == null || sVar2 == null) {
            return null;
        }
        Map<String, Object> map = sVar.f10732a;
        Map<String, Object> map2 = sVar2.f10732a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = sVar2.f10733b;
        if (e0(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) sVar.f10732a.get("android:changeBounds:bounds");
            Rect rect3 = (Rect) sVar2.f10732a.get("android:changeBounds:bounds");
            int i10 = rect2.left;
            int i11 = rect3.left;
            int i12 = rect2.top;
            int i13 = rect3.top;
            int i14 = rect2.right;
            int i15 = rect3.right;
            int i16 = rect2.bottom;
            int i17 = rect3.bottom;
            int i18 = i14 - i10;
            int i19 = i16 - i12;
            int i20 = i15 - i11;
            int i21 = i17 - i13;
            Rect rect4 = (Rect) sVar.f10732a.get("android:changeBounds:clip");
            Rect rect5 = (Rect) sVar2.f10732a.get("android:changeBounds:clip");
            if ((i18 == 0 || i19 == 0) && (i20 == 0 || i21 == 0)) {
                i8 = 0;
            } else {
                i8 = (i10 == i11 && i12 == i13) ? 0 : 1;
                if (!(i14 == i15 && i16 == i17)) {
                    i8++;
                }
            }
            if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
                i8++;
            }
            if (i8 <= 0) {
                return null;
            }
            if (!this.f10601e1) {
                view = view2;
                c0.f(view, i10, i12, i14, i16);
                if (i8 == 2) {
                    if (i18 == i20 && i19 == i21) {
                        path = w().a(i10, i12, i11, i13);
                        property = f10598m1;
                    } else {
                        k kVar = new k(view);
                        ObjectAnimator a8 = f.a(kVar, f10594i1, w().a(i10, i12, i11, i13));
                        ObjectAnimator a9 = f.a(kVar, f10595j1, w().a(i14, i16, i15, i17));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(a8, a9);
                        animatorSet.addListener(new h(kVar));
                        animator = animatorSet;
                    }
                } else if (i10 == i11 && i12 == i13) {
                    path = w().a(i14, i16, i15, i17);
                    property = f10596k1;
                } else {
                    path = w().a(i10, i12, i11, i13);
                    property = f10597l1;
                }
                animator = f.a(view, property, path);
            } else {
                view = view2;
                c0.f(view, i10, i12, Math.max(i18, i20) + i10, Math.max(i19, i21) + i12);
                ObjectAnimator a10 = (i10 == i11 && i12 == i13) ? null : f.a(view, f10598m1, w().a(i10, i12, i11, i13));
                if (rect4 == null) {
                    i9 = 0;
                    rect = new Rect(0, 0, i18, i19);
                } else {
                    i9 = 0;
                    rect = rect4;
                }
                Rect rect6 = rect5 == null ? new Rect(i9, i9, i20, i21) : rect5;
                if (!rect.equals(rect6)) {
                    a0.A0(view, rect);
                    k kVar2 = f10599n1;
                    Object[] objArr = new Object[2];
                    objArr[i9] = rect;
                    objArr[1] = rect6;
                    ObjectAnimator ofObject = ObjectAnimator.ofObject(view, "clipBounds", kVar2, objArr);
                    ofObject.addListener(new i(view, rect5, i11, i13, i15, i17));
                    objectAnimator = ofObject;
                } else {
                    objectAnimator = null;
                }
                animator = r.c(a10, objectAnimator);
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                x.c(viewGroup4, true);
                a(new j(viewGroup4));
            }
            return animator;
        }
        int intValue = ((Integer) sVar.f10732a.get("android:changeBounds:windowX")).intValue();
        int intValue2 = ((Integer) sVar.f10732a.get("android:changeBounds:windowY")).intValue();
        int intValue3 = ((Integer) sVar2.f10732a.get("android:changeBounds:windowX")).intValue();
        int intValue4 = ((Integer) sVar2.f10732a.get("android:changeBounds:windowY")).intValue();
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        viewGroup.getLocationInWindow(this.f10600d1);
        Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
        float c8 = c0.c(view2);
        c0.g(view2, 0.0f);
        c0.b(viewGroup).a(bitmapDrawable);
        g w7 = w();
        int[] iArr = this.f10600d1;
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, i.a(f10593h1, w7.a(intValue - iArr[0], intValue2 - iArr[1], intValue3 - iArr[0], intValue4 - iArr[1])));
        ofPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, c8));
        return ofPropertyValuesHolder;
    }
}
