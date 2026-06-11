package v0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.a0;

/* loaded from: classes.dex */
public class d extends j0 {

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f10632a;

        a(View view) {
            this.f10632a = view;
        }

        @Override // v0.m.f
        public void c(m mVar) {
            c0.g(this.f10632a, 1.0f);
            c0.a(this.f10632a);
            mVar.Q(this);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final View f10634a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f10635b = false;

        b(View view) {
            this.f10634a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c0.g(this.f10634a, 1.0f);
            if (this.f10635b) {
                this.f10634a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (a0.S(this.f10634a) && this.f10634a.getLayerType() == 0) {
                this.f10635b = true;
                this.f10634a.setLayerType(2, null);
            }
        }
    }

    public d() {
    }

    public d(int i8) {
        j0(i8);
    }

    private Animator k0(View view, float f8, float f9) {
        if (f8 == f9) {
            return null;
        }
        c0.g(view, f8);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, c0.f10630b, f9);
        ofFloat.addListener(new b(view));
        a(new a(view));
        return ofFloat;
    }

    private static float l0(s sVar, float f8) {
        Float f9;
        return (sVar == null || (f9 = (Float) sVar.f10732a.get("android:fade:transitionAlpha")) == null) ? f8 : f9.floatValue();
    }

    @Override // v0.j0
    public Animator f0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        float f8 = 0.0f;
        float l02 = l0(sVar, 0.0f);
        if (l02 != 1.0f) {
            f8 = l02;
        }
        return k0(view, f8, 1.0f);
    }

    @Override // v0.j0
    public Animator h0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        c0.e(view);
        return k0(view, l0(sVar, 1.0f), 0.0f);
    }

    @Override // v0.j0, v0.m
    public void k(s sVar) {
        super.k(sVar);
        sVar.f10732a.put("android:fade:transitionAlpha", Float.valueOf(c0.c(sVar.f10733b)));
    }
}
