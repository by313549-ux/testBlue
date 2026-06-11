package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<b> f4849a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private b f4850b = null;

    /* renamed from: c  reason: collision with root package name */
    ValueAnimator f4851c = null;

    /* renamed from: d  reason: collision with root package name */
    private final Animator.AnimatorListener f4852d = new a();

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f fVar = f.this;
            if (fVar.f4851c == animator) {
                fVar.f4851c = null;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final int[] f4854a;

        /* renamed from: b  reason: collision with root package name */
        final ValueAnimator f4855b;

        b(int[] iArr, ValueAnimator valueAnimator) {
            this.f4854a = iArr;
            this.f4855b = valueAnimator;
        }
    }

    private void b() {
        ValueAnimator valueAnimator = this.f4851c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f4851c = null;
        }
    }

    private void e(b bVar) {
        ValueAnimator valueAnimator = bVar.f4855b;
        this.f4851c = valueAnimator;
        valueAnimator.start();
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f4852d);
        this.f4849a.add(bVar);
    }

    public void c() {
        ValueAnimator valueAnimator = this.f4851c;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f4851c = null;
        }
    }

    public void d(int[] iArr) {
        b bVar;
        int size = this.f4849a.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                bVar = null;
                break;
            }
            bVar = this.f4849a.get(i8);
            if (StateSet.stateSetMatches(bVar.f4854a, iArr)) {
                break;
            }
            i8++;
        }
        b bVar2 = this.f4850b;
        if (bVar != bVar2) {
            if (bVar2 != null) {
                b();
            }
            this.f4850b = bVar;
            if (bVar != null) {
                e(bVar);
            }
        }
    }
}
