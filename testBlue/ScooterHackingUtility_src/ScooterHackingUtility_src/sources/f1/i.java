package f1;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private long f6504a;

    /* renamed from: b  reason: collision with root package name */
    private long f6505b;

    /* renamed from: c  reason: collision with root package name */
    private TimeInterpolator f6506c;

    /* renamed from: d  reason: collision with root package name */
    private int f6507d;

    /* renamed from: e  reason: collision with root package name */
    private int f6508e;

    public i(long j8, long j9) {
        this.f6504a = 0L;
        this.f6505b = 300L;
        this.f6506c = null;
        this.f6507d = 0;
        this.f6508e = 1;
        this.f6504a = j8;
        this.f6505b = j9;
    }

    public i(long j8, long j9, TimeInterpolator timeInterpolator) {
        this.f6504a = 0L;
        this.f6505b = 300L;
        this.f6506c = null;
        this.f6507d = 0;
        this.f6508e = 1;
        this.f6504a = j8;
        this.f6505b = j9;
        this.f6506c = timeInterpolator;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static i b(ValueAnimator valueAnimator) {
        i iVar = new i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), f(valueAnimator));
        iVar.f6507d = valueAnimator.getRepeatCount();
        iVar.f6508e = valueAnimator.getRepeatMode();
        return iVar;
    }

    private static TimeInterpolator f(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        return ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) ? a.f6490b : interpolator instanceof AccelerateInterpolator ? a.f6491c : interpolator instanceof DecelerateInterpolator ? a.f6492d : interpolator;
    }

    public void a(Animator animator) {
        animator.setStartDelay(c());
        animator.setDuration(d());
        animator.setInterpolator(e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(g());
            valueAnimator.setRepeatMode(h());
        }
    }

    public long c() {
        return this.f6504a;
    }

    public long d() {
        return this.f6505b;
    }

    public TimeInterpolator e() {
        TimeInterpolator timeInterpolator = this.f6506c;
        return timeInterpolator != null ? timeInterpolator : a.f6490b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (c() == iVar.c() && d() == iVar.d() && g() == iVar.g() && h() == iVar.h()) {
            return e().getClass().equals(iVar.e().getClass());
        }
        return false;
    }

    public int g() {
        return this.f6507d;
    }

    public int h() {
        return this.f6508e;
    }

    public int hashCode() {
        return (((((((((int) (c() ^ (c() >>> 32))) * 31) + ((int) (d() ^ (d() >>> 32)))) * 31) + e().getClass().hashCode()) * 31) + g()) * 31) + h();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + c() + " duration: " + d() + " interpolator: " + e().getClass() + " repeatCount: " + g() + " repeatMode: " + h() + "}\n";
    }
}
