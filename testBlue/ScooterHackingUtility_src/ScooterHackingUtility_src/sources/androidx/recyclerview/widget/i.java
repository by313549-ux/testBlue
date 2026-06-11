package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.a0;
import androidx.recyclerview.widget.RecyclerView;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i extends RecyclerView.o implements RecyclerView.t {
    private static final int[] D = {16842919};
    private static final int[] E = new int[0];

    /* renamed from: a  reason: collision with root package name */
    private final int f3142a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3143b;

    /* renamed from: c  reason: collision with root package name */
    final StateListDrawable f3144c;

    /* renamed from: d  reason: collision with root package name */
    final Drawable f3145d;

    /* renamed from: e  reason: collision with root package name */
    private final int f3146e;

    /* renamed from: f  reason: collision with root package name */
    private final int f3147f;

    /* renamed from: g  reason: collision with root package name */
    private final StateListDrawable f3148g;

    /* renamed from: h  reason: collision with root package name */
    private final Drawable f3149h;

    /* renamed from: i  reason: collision with root package name */
    private final int f3150i;

    /* renamed from: j  reason: collision with root package name */
    private final int f3151j;

    /* renamed from: k  reason: collision with root package name */
    int f3152k;

    /* renamed from: l  reason: collision with root package name */
    int f3153l;

    /* renamed from: m  reason: collision with root package name */
    float f3154m;

    /* renamed from: n  reason: collision with root package name */
    int f3155n;

    /* renamed from: o  reason: collision with root package name */
    int f3156o;

    /* renamed from: p  reason: collision with root package name */
    float f3157p;

    /* renamed from: s  reason: collision with root package name */
    private RecyclerView f3160s;

    /* renamed from: z  reason: collision with root package name */
    final ValueAnimator f3167z;

    /* renamed from: q  reason: collision with root package name */
    private int f3158q = 0;

    /* renamed from: r  reason: collision with root package name */
    private int f3159r = 0;

    /* renamed from: t  reason: collision with root package name */
    private boolean f3161t = false;

    /* renamed from: u  reason: collision with root package name */
    private boolean f3162u = false;

    /* renamed from: v  reason: collision with root package name */
    private int f3163v = 0;

    /* renamed from: w  reason: collision with root package name */
    private int f3164w = 0;

    /* renamed from: x  reason: collision with root package name */
    private final int[] f3165x = new int[2];

    /* renamed from: y  reason: collision with root package name */
    private final int[] f3166y = new int[2];
    int A = 0;
    private final Runnable B = new a();
    private final RecyclerView.u C = new b();

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.q(500);
        }
    }

    /* loaded from: classes.dex */
    class b extends RecyclerView.u {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void b(RecyclerView recyclerView, int i8, int i9) {
            i.this.B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* loaded from: classes.dex */
    private class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f3170a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3170a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f3170a) {
                this.f3170a = false;
            } else if (((Float) i.this.f3167z.getAnimatedValue()).floatValue() == 0.0f) {
                i iVar = i.this;
                iVar.A = 0;
                iVar.y(0);
            } else {
                i iVar2 = i.this;
                iVar2.A = 2;
                iVar2.v();
            }
        }
    }

    /* loaded from: classes.dex */
    private class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            i.this.f3144c.setAlpha(floatValue);
            i.this.f3145d.setAlpha(floatValue);
            i.this.v();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public i(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i8, int i9, int i10) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f3167z = ofFloat;
        this.f3144c = stateListDrawable;
        this.f3145d = drawable;
        this.f3148g = stateListDrawable2;
        this.f3149h = drawable2;
        this.f3146e = Math.max(i8, stateListDrawable.getIntrinsicWidth());
        this.f3147f = Math.max(i8, drawable.getIntrinsicWidth());
        this.f3150i = Math.max(i8, stateListDrawable2.getIntrinsicWidth());
        this.f3151j = Math.max(i8, drawable2.getIntrinsicWidth());
        this.f3142a = i9;
        this.f3143b = i10;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new c());
        ofFloat.addUpdateListener(new d());
        j(recyclerView);
    }

    private void C(float f8) {
        int[] p8 = p();
        float max = Math.max(p8[0], Math.min(p8[1], f8));
        if (Math.abs(this.f3153l - max) >= 2.0f) {
            int x7 = x(this.f3154m, max, p8, this.f3160s.computeVerticalScrollRange(), this.f3160s.computeVerticalScrollOffset(), this.f3159r);
            if (x7 != 0) {
                this.f3160s.scrollBy(0, x7);
            }
            this.f3154m = max;
        }
    }

    private void k() {
        this.f3160s.removeCallbacks(this.B);
    }

    private void l() {
        this.f3160s.X0(this);
        this.f3160s.Y0(this);
        this.f3160s.Z0(this.C);
        k();
    }

    private void m(Canvas canvas) {
        int i8 = this.f3159r;
        int i9 = this.f3150i;
        int i10 = i8 - i9;
        int i11 = this.f3156o;
        int i12 = this.f3155n;
        int i13 = i11 - (i12 / 2);
        this.f3148g.setBounds(0, 0, i12, i9);
        this.f3149h.setBounds(0, 0, this.f3158q, this.f3151j);
        canvas.translate(0.0f, i10);
        this.f3149h.draw(canvas);
        canvas.translate(i13, 0.0f);
        this.f3148g.draw(canvas);
        canvas.translate(-i13, -i10);
    }

    private void n(Canvas canvas) {
        int i8 = this.f3158q;
        int i9 = this.f3146e;
        int i10 = i8 - i9;
        int i11 = this.f3153l;
        int i12 = this.f3152k;
        int i13 = i11 - (i12 / 2);
        this.f3144c.setBounds(0, 0, i9, i12);
        this.f3145d.setBounds(0, 0, this.f3147f, this.f3159r);
        if (s()) {
            this.f3145d.draw(canvas);
            canvas.translate(this.f3146e, i13);
            canvas.scale(-1.0f, 1.0f);
            this.f3144c.draw(canvas);
            canvas.scale(-1.0f, 1.0f);
            i10 = this.f3146e;
        } else {
            canvas.translate(i10, 0.0f);
            this.f3145d.draw(canvas);
            canvas.translate(0.0f, i13);
            this.f3144c.draw(canvas);
        }
        canvas.translate(-i10, -i13);
    }

    private int[] o() {
        int[] iArr = this.f3166y;
        int i8 = this.f3143b;
        iArr[0] = i8;
        iArr[1] = this.f3158q - i8;
        return iArr;
    }

    private int[] p() {
        int[] iArr = this.f3165x;
        int i8 = this.f3143b;
        iArr[0] = i8;
        iArr[1] = this.f3159r - i8;
        return iArr;
    }

    private void r(float f8) {
        int[] o8 = o();
        float max = Math.max(o8[0], Math.min(o8[1], f8));
        if (Math.abs(this.f3156o - max) >= 2.0f) {
            int x7 = x(this.f3157p, max, o8, this.f3160s.computeHorizontalScrollRange(), this.f3160s.computeHorizontalScrollOffset(), this.f3158q);
            if (x7 != 0) {
                this.f3160s.scrollBy(x7, 0);
            }
            this.f3157p = max;
        }
    }

    private boolean s() {
        return a0.F(this.f3160s) == 1;
    }

    private void w(int i8) {
        k();
        this.f3160s.postDelayed(this.B, i8);
    }

    private int x(float f8, float f9, int[] iArr, int i8, int i9, int i10) {
        int i11 = iArr[1] - iArr[0];
        if (i11 == 0) {
            return 0;
        }
        int i12 = i8 - i10;
        int i13 = (int) (((f9 - f8) / i11) * i12);
        int i14 = i9 + i13;
        if (i14 >= i12 || i14 < 0) {
            return 0;
        }
        return i13;
    }

    private void z() {
        this.f3160s.h(this);
        this.f3160s.k(this);
        this.f3160s.l(this.C);
    }

    public void A() {
        int i8 = this.A;
        if (i8 != 0) {
            if (i8 == 3) {
                this.f3167z.cancel();
            } else {
                return;
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f3167z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f3167z.setDuration(500L);
        this.f3167z.setStartDelay(0L);
        this.f3167z.start();
    }

    void B(int i8, int i9) {
        int computeVerticalScrollRange = this.f3160s.computeVerticalScrollRange();
        int i10 = this.f3159r;
        this.f3161t = computeVerticalScrollRange - i10 > 0 && i10 >= this.f3142a;
        int computeHorizontalScrollRange = this.f3160s.computeHorizontalScrollRange();
        int i11 = this.f3158q;
        boolean z7 = computeHorizontalScrollRange - i11 > 0 && i11 >= this.f3142a;
        this.f3162u = z7;
        boolean z8 = this.f3161t;
        if (z8 || z7) {
            if (z8) {
                float f8 = i10;
                this.f3153l = (int) ((f8 * (i9 + (f8 / 2.0f))) / computeVerticalScrollRange);
                this.f3152k = Math.min(i10, (i10 * i10) / computeVerticalScrollRange);
            }
            if (this.f3162u) {
                float f9 = i11;
                this.f3156o = (int) ((f9 * (i8 + (f9 / 2.0f))) / computeHorizontalScrollRange);
                this.f3155n = Math.min(i11, (i11 * i11) / computeHorizontalScrollRange);
            }
            int i12 = this.f3163v;
            if (i12 == 0 || i12 == 1) {
                y(1);
            }
        } else if (this.f3163v != 0) {
            y(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public boolean a(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i8 = this.f3163v;
        if (i8 == 1) {
            boolean u8 = u(motionEvent.getX(), motionEvent.getY());
            boolean t8 = t(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!u8 && !t8) {
                return false;
            }
            if (t8) {
                this.f3164w = 1;
                this.f3157p = (int) motionEvent.getX();
            } else if (u8) {
                this.f3164w = 2;
                this.f3154m = (int) motionEvent.getY();
            }
            y(2);
        } else if (i8 != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void b(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f3163v != 0) {
            if (motionEvent.getAction() == 0) {
                boolean u8 = u(motionEvent.getX(), motionEvent.getY());
                boolean t8 = t(motionEvent.getX(), motionEvent.getY());
                if (u8 || t8) {
                    if (t8) {
                        this.f3164w = 1;
                        this.f3157p = (int) motionEvent.getX();
                    } else if (u8) {
                        this.f3164w = 2;
                        this.f3154m = (int) motionEvent.getY();
                    }
                    y(2);
                }
            } else if (motionEvent.getAction() == 1 && this.f3163v == 2) {
                this.f3154m = 0.0f;
                this.f3157p = 0.0f;
                y(1);
                this.f3164w = 0;
            } else if (motionEvent.getAction() == 2 && this.f3163v == 2) {
                A();
                if (this.f3164w == 1) {
                    r(motionEvent.getX());
                }
                if (this.f3164w == 2) {
                    C(motionEvent.getY());
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void c(boolean z7) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.b0 b0Var) {
        if (this.f3158q != this.f3160s.getWidth() || this.f3159r != this.f3160s.getHeight()) {
            this.f3158q = this.f3160s.getWidth();
            this.f3159r = this.f3160s.getHeight();
            y(0);
        } else if (this.A != 0) {
            if (this.f3161t) {
                n(canvas);
            }
            if (this.f3162u) {
                m(canvas);
            }
        }
    }

    public void j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3160s;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                l();
            }
            this.f3160s = recyclerView;
            if (recyclerView != null) {
                z();
            }
        }
    }

    void q(int i8) {
        int i9 = this.A;
        if (i9 == 1) {
            this.f3167z.cancel();
        } else if (i9 != 2) {
            return;
        }
        this.A = 3;
        ValueAnimator valueAnimator = this.f3167z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f3167z.setDuration(i8);
        this.f3167z.start();
    }

    boolean t(float f8, float f9) {
        if (f9 >= this.f3159r - this.f3150i) {
            int i8 = this.f3156o;
            int i9 = this.f3155n;
            if (f8 >= i8 - (i9 / 2) && f8 <= i8 + (i9 / 2)) {
                return true;
            }
        }
        return false;
    }

    boolean u(float f8, float f9) {
        if (!s() ? f8 >= this.f3158q - this.f3146e : f8 <= this.f3146e) {
            int i8 = this.f3153l;
            int i9 = this.f3152k;
            if (f9 >= i8 - (i9 / 2) && f9 <= i8 + (i9 / 2)) {
                return true;
            }
        }
        return false;
    }

    void v() {
        this.f3160s.invalidate();
    }

    void y(int i8) {
        int i9;
        if (i8 == 2 && this.f3163v != 2) {
            this.f3144c.setState(D);
            k();
        }
        if (i8 == 0) {
            v();
        } else {
            A();
        }
        if (this.f3163v != 2 || i8 == 2) {
            if (i8 == 1) {
                i9 = 1500;
            }
            this.f3163v = i8;
        }
        this.f3144c.setState(E);
        i9 = 1200;
        w(i9);
        this.f3163v = i8;
    }
}
