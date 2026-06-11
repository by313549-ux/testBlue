package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.core.view.w;
import androidx.fragment.app.x;
import b0.b;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class f {

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f2430a;

        a(Fragment fragment) {
            this.f2430a = fragment;
        }

        @Override // b0.b.a
        public void a() {
            if (this.f2430a.l() != null) {
                View l8 = this.f2430a.l();
                this.f2430a.v1(null);
                l8.clearAnimation();
            }
            this.f2430a.x1(null);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f2431a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Fragment f2432b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ x.g f2433c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b0.b f2434d;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f2432b.l() != null) {
                    b.this.f2432b.v1(null);
                    b bVar = b.this;
                    bVar.f2433c.b(bVar.f2432b, bVar.f2434d);
                }
            }
        }

        b(ViewGroup viewGroup, Fragment fragment, x.g gVar, b0.b bVar) {
            this.f2431a = viewGroup;
            this.f2432b = fragment;
            this.f2433c = gVar;
            this.f2434d = bVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f2431a.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f2436a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f2437b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Fragment f2438c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ x.g f2439d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b0.b f2440e;

        c(ViewGroup viewGroup, View view, Fragment fragment, x.g gVar, b0.b bVar) {
            this.f2436a = viewGroup;
            this.f2437b = view;
            this.f2438c = fragment;
            this.f2439d = gVar;
            this.f2440e = bVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2436a.endViewTransition(this.f2437b);
            Animator m8 = this.f2438c.m();
            this.f2438c.x1(null);
            if (m8 != null && this.f2436a.indexOfChild(this.f2437b) < 0) {
                this.f2439d.b(this.f2438c, this.f2440e);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final Animation f2441a;

        /* renamed from: b  reason: collision with root package name */
        public final Animator f2442b;

        d(Animator animator) {
            this.f2441a = null;
            this.f2442b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }

        d(Animation animation) {
            this.f2441a = animation;
            this.f2442b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e extends AnimationSet implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final ViewGroup f2443a;

        /* renamed from: c  reason: collision with root package name */
        private final View f2444c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f2445d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f2446e;

        /* renamed from: g  reason: collision with root package name */
        private boolean f2447g = true;

        /* INFO: Access modifiers changed from: package-private */
        public e(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f2443a = viewGroup;
            this.f2444c = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j8, Transformation transformation) {
            this.f2447g = true;
            if (this.f2445d) {
                return !this.f2446e;
            }
            if (!super.getTransformation(j8, transformation)) {
                this.f2445d = true;
                w.a(this.f2443a, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j8, Transformation transformation, float f8) {
            this.f2447g = true;
            if (this.f2445d) {
                return !this.f2446e;
            }
            if (!super.getTransformation(j8, transformation, f8)) {
                this.f2445d = true;
                w.a(this.f2443a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2445d || !this.f2447g) {
                this.f2443a.endViewTransition(this.f2444c);
                this.f2446e = true;
                return;
            }
            this.f2447g = false;
            this.f2443a.post(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void a(Fragment fragment, d dVar, x.g gVar) {
        View view = fragment.f2247a1;
        ViewGroup viewGroup = fragment.Z0;
        viewGroup.startViewTransition(view);
        b0.b bVar = new b0.b();
        bVar.c(new a(fragment));
        gVar.a(fragment, bVar);
        if (dVar.f2441a != null) {
            e eVar = new e(dVar.f2441a, viewGroup, view);
            fragment.v1(fragment.f2247a1);
            eVar.setAnimationListener(new b(viewGroup, fragment, gVar, bVar));
            fragment.f2247a1.startAnimation(eVar);
            return;
        }
        Animator animator = dVar.f2442b;
        fragment.x1(animator);
        animator.addListener(new c(viewGroup, view, fragment, gVar, bVar));
        animator.setTarget(fragment.f2247a1);
        animator.start();
    }

    private static int b(Fragment fragment, boolean z7, boolean z8) {
        return z8 ? z7 ? fragment.H() : fragment.I() : z7 ? fragment.r() : fragment.u();
    }

    /* INFO: Access modifiers changed from: package-private */
    public static d c(Context context, Fragment fragment, boolean z7, boolean z8) {
        int D = fragment.D();
        int b8 = b(fragment, z7, z8);
        boolean z9 = false;
        fragment.w1(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.Z0;
        if (viewGroup != null) {
            int i8 = n0.b.c_res_0x7f0a031b;
            if (viewGroup.getTag(i8) != null) {
                fragment.Z0.setTag(i8, null);
            }
        }
        ViewGroup viewGroup2 = fragment.Z0;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation r02 = fragment.r0(D, z7, b8);
        if (r02 != null) {
            return new d(r02);
        }
        Animator s02 = fragment.s0(D, z7, b8);
        if (s02 != null) {
            return new d(s02);
        }
        if (b8 == 0 && D != 0) {
            b8 = d(D, z7);
        }
        if (b8 != 0) {
            boolean equals = "anim".equals(context.getResources().getResourceTypeName(b8));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, b8);
                    if (loadAnimation != null) {
                        return new d(loadAnimation);
                    }
                    z9 = true;
                } catch (Resources.NotFoundException e8) {
                    throw e8;
                } catch (RuntimeException unused) {
                }
            }
            if (!z9) {
                try {
                    Animator loadAnimator = AnimatorInflater.loadAnimator(context, b8);
                    if (loadAnimator != null) {
                        return new d(loadAnimator);
                    }
                } catch (RuntimeException e9) {
                    if (!equals) {
                        Animation loadAnimation2 = AnimationUtils.loadAnimation(context, b8);
                        if (loadAnimation2 != null) {
                            return new d(loadAnimation2);
                        }
                    } else {
                        throw e9;
                    }
                }
            }
        }
        return null;
    }

    private static int d(int i8, boolean z7) {
        if (i8 == 4097) {
            return z7 ? n0.a.f8595e : n0.a.f8596f;
        }
        if (i8 == 4099) {
            return z7 ? n0.a.c_res_0x7f020005 : n0.a.d_res_0x7f020006;
        }
        if (i8 != 8194) {
            return -1;
        }
        return z7 ? n0.a.a_res_0x7f020003 : n0.a.b_res_0x7f020004;
    }
}
