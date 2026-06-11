package g;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.o0;
import g.b;
import g.d;
import n.h;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import w.i;

@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
public class a extends d implements y.b {
    private static final String M0 = a.class.getSimpleName();
    private g H;
    private int K0;
    private boolean L0;
    private int Q;

    /* renamed from: z  reason: collision with root package name */
    private c f6562z;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends g {

        /* renamed from: a  reason: collision with root package name */
        private final Animatable f6563a;

        b(Animatable animatable) {
            super();
            this.f6563a = animatable;
        }

        @Override // g.a.g
        public void c() {
            this.f6563a.start();
        }

        @Override // g.a.g
        public void d() {
            this.f6563a.stop();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c extends d.a {
        n.d<Long> K;
        h<Integer> L;

        c(c cVar, a aVar, Resources resources) {
            super(cVar, aVar, resources);
            h<Integer> hVar;
            if (cVar != null) {
                this.K = cVar.K;
                hVar = cVar.L;
            } else {
                this.K = new n.d<>();
                hVar = new h<>();
            }
            this.L = hVar;
        }

        private static long D(int i8, int i9) {
            return i9 | (i8 << 32);
        }

        int B(int[] iArr, Drawable drawable, int i8) {
            int z7 = super.z(iArr, drawable);
            this.L.j(z7, Integer.valueOf(i8));
            return z7;
        }

        int C(int i8, int i9, Drawable drawable, boolean z7) {
            int a8 = super.a(drawable);
            long D = D(i8, i9);
            long j8 = z7 ? 8589934592L : 0L;
            long j9 = a8;
            this.K.a(D, Long.valueOf(j9 | j8));
            if (z7) {
                this.K.a(D(i9, i8), Long.valueOf(4294967296L | j9 | j8));
            }
            return a8;
        }

        int E(int i8) {
            if (i8 < 0) {
                return 0;
            }
            return this.L.f(i8, 0).intValue();
        }

        int F(int[] iArr) {
            int A = super.A(iArr);
            return A >= 0 ? A : super.A(StateSet.WILD_CARD);
        }

        int G(int i8, int i9) {
            return (int) this.K.h(D(i8, i9), -1L).longValue();
        }

        boolean H(int i8, int i9) {
            return (this.K.h(D(i8, i9), -1L).longValue() & 4294967296L) != 0;
        }

        boolean I(int i8, int i9) {
            return (this.K.h(D(i8, i9), -1L).longValue() & 8589934592L) != 0;
        }

        @Override // g.d.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // g.d.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }

        @Override // g.d.a, g.b.d
        void r() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends g {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.vectordrawable.graphics.drawable.b f6564a;

        d(androidx.vectordrawable.graphics.drawable.b bVar) {
            super();
            this.f6564a = bVar;
        }

        @Override // g.a.g
        public void c() {
            this.f6564a.start();
        }

        @Override // g.a.g
        public void d() {
            this.f6564a.stop();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class e extends g {

        /* renamed from: a  reason: collision with root package name */
        private final ObjectAnimator f6565a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f6566b;

        e(AnimationDrawable animationDrawable, boolean z7, boolean z8) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i8 = z7 ? numberOfFrames - 1 : 0;
            int i9 = z7 ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z7);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i8, i9);
            if (Build.VERSION.SDK_INT >= 18) {
                h.b.a(ofInt, true);
            }
            ofInt.setDuration(fVar.a());
            ofInt.setInterpolator(fVar);
            this.f6566b = z8;
            this.f6565a = ofInt;
        }

        @Override // g.a.g
        public boolean a() {
            return this.f6566b;
        }

        @Override // g.a.g
        public void b() {
            this.f6565a.reverse();
        }

        @Override // g.a.g
        public void c() {
            this.f6565a.start();
        }

        @Override // g.a.g
        public void d() {
            this.f6565a.cancel();
        }
    }

    /* loaded from: classes.dex */
    private static class f implements TimeInterpolator {

        /* renamed from: a  reason: collision with root package name */
        private int[] f6567a;

        /* renamed from: b  reason: collision with root package name */
        private int f6568b;

        /* renamed from: c  reason: collision with root package name */
        private int f6569c;

        f(AnimationDrawable animationDrawable, boolean z7) {
            b(animationDrawable, z7);
        }

        int a() {
            return this.f6569c;
        }

        int b(AnimationDrawable animationDrawable, boolean z7) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f6568b = numberOfFrames;
            int[] iArr = this.f6567a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f6567a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f6567a;
            int i8 = 0;
            for (int i9 = 0; i9 < numberOfFrames; i9++) {
                int duration = animationDrawable.getDuration(z7 ? (numberOfFrames - i9) - 1 : i9);
                iArr2[i9] = duration;
                i8 += duration;
            }
            this.f6569c = i8;
            return i8;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f8) {
            int i8 = (int) ((f8 * this.f6569c) + 0.5f);
            int i9 = this.f6568b;
            int[] iArr = this.f6567a;
            int i10 = 0;
            while (i10 < i9 && i8 >= iArr[i10]) {
                i8 -= iArr[i10];
                i10++;
            }
            return (i10 / i9) + (i10 < i9 ? i8 / this.f6569c : 0.0f);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class g {
        private g() {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    a(c cVar, Resources resources) {
        super(null);
        this.Q = -1;
        this.K0 = -1;
        h(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    public static a m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            a aVar = new a();
            aVar.n(context, resources, xmlPullParser, attributeSet, theme);
            return aVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    private void o(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 < depth && next == 3) {
                    return;
                }
                if (next == 2 && depth2 <= depth) {
                    if (xmlPullParser.getName().equals("item")) {
                        q(context, resources, xmlPullParser, attributeSet, theme);
                    } else if (xmlPullParser.getName().equals("transition")) {
                        r(context, resources, xmlPullParser, attributeSet, theme);
                    }
                }
            } else {
                return;
            }
        }
    }

    private void p() {
        onStateChange(getState());
    }

    private int q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray k8 = i.k(resources, theme, attributeSet, h.e.f6834h);
        int resourceId = k8.getResourceId(h.e.f6835i, 0);
        int resourceId2 = k8.getResourceId(h.e.f6836j, -1);
        Drawable j8 = resourceId2 > 0 ? o0.h().j(context, resourceId2) : null;
        k8.recycle();
        int[] k9 = k(attributeSet);
        if (j8 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next == 2) {
                j8 = xmlPullParser.getName().equals("vector") ? androidx.vectordrawable.graphics.drawable.h.c(resources, xmlPullParser, attributeSet, theme) : Build.VERSION.SDK_INT >= 21 ? h.c.a(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
            } else {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
        }
        if (j8 != null) {
            return this.f6562z.B(k9, j8, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    private int r(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray k8 = i.k(resources, theme, attributeSet, h.e.f6837k);
        int resourceId = k8.getResourceId(h.e.f6840n, -1);
        int resourceId2 = k8.getResourceId(h.e.f6839m, -1);
        int resourceId3 = k8.getResourceId(h.e.f6838l, -1);
        Drawable j8 = resourceId3 > 0 ? o0.h().j(context, resourceId3) : null;
        boolean z7 = k8.getBoolean(h.e.f6841o, false);
        k8.recycle();
        if (j8 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next == 2) {
                j8 = xmlPullParser.getName().equals("animated-vector") ? androidx.vectordrawable.graphics.drawable.b.a(context, resources, xmlPullParser, attributeSet, theme) : Build.VERSION.SDK_INT >= 21 ? h.c.a(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
            } else {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
        }
        if (j8 == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        } else if (resourceId != -1 && resourceId2 != -1) {
            return this.f6562z.C(resourceId, resourceId2, j8, z7);
        } else {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
        }
    }

    private boolean s(int i8) {
        int i9;
        int G;
        g gVar;
        g gVar2 = this.H;
        if (gVar2 == null) {
            i9 = c();
        } else if (i8 == this.Q) {
            return true;
        } else {
            if (i8 != this.K0 || !gVar2.a()) {
                i9 = this.Q;
                gVar2.d();
            } else {
                gVar2.b();
                this.Q = this.K0;
                this.K0 = i8;
                return true;
            }
        }
        this.H = null;
        this.K0 = -1;
        this.Q = -1;
        c cVar = this.f6562z;
        int E = cVar.E(i9);
        int E2 = cVar.E(i8);
        if (E2 == 0 || E == 0 || (G = cVar.G(E, E2)) < 0) {
            return false;
        }
        boolean I = cVar.I(E, E2);
        g(G);
        Drawable current = getCurrent();
        if (current instanceof AnimationDrawable) {
            gVar = new e((AnimationDrawable) current, cVar.H(E, E2), I);
        } else if (current instanceof androidx.vectordrawable.graphics.drawable.b) {
            gVar = new d((androidx.vectordrawable.graphics.drawable.b) current);
        } else {
            if (current instanceof Animatable) {
                gVar = new b((Animatable) current);
            }
            return false;
        }
        gVar.c();
        this.H = gVar;
        this.K0 = i9;
        this.Q = i8;
        return true;
    }

    private void t(TypedArray typedArray) {
        c cVar = this.f6562z;
        if (Build.VERSION.SDK_INT >= 21) {
            cVar.f6587d |= h.c.b(typedArray);
        }
        cVar.x(typedArray.getBoolean(h.e.f6830d, cVar.f6592i));
        cVar.t(typedArray.getBoolean(h.e.f6831e, cVar.f6595l));
        cVar.u(typedArray.getInt(h.e.f6832f, cVar.A));
        cVar.v(typedArray.getInt(h.e.f6833g, cVar.B));
        setDither(typedArray.getBoolean(h.e.f6828b, cVar.f6607x));
    }

    @Override // g.d, g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean canApplyTheme() {
        return super.canApplyTheme();
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getHotspotBounds(Rect rect) {
        super.getHotspotBounds(rect);
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getOutline(Outline outline) {
        super.getOutline(outline);
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // g.d, g.b
    public void h(b.d dVar) {
        super.h(dVar);
        if (dVar instanceof c) {
            this.f6562z = (c) dVar;
        }
    }

    @Override // g.b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // g.d, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.H;
        if (gVar != null) {
            gVar.d();
            this.H = null;
            g(this.Q);
            this.Q = -1;
            this.K0 = -1;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public c j() {
        return new c(this.f6562z, this, null);
    }

    @Override // g.d, g.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.L0 && super.mutate() == this) {
            this.f6562z.r();
            this.L0 = true;
        }
        return this;
    }

    public void n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray k8 = i.k(resources, theme, attributeSet, h.e.f6827a);
        setVisible(k8.getBoolean(h.e.f6829c, true), true);
        t(k8);
        i(resources);
        k8.recycle();
        o(context, resources, xmlPullParser, attributeSet, theme);
        p();
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean onLayoutDirectionChanged(int i8) {
        return super.onLayoutDirectionChanged(i8);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // g.d, g.b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int F = this.f6562z.F(iArr);
        boolean z7 = F != c() && (s(F) || g(F));
        Drawable current = getCurrent();
        return current != null ? z7 | current.setState(iArr) : z7;
    }

    @Override // g.b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        super.scheduleDrawable(drawable, runnable, j8);
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i8) {
        super.setAlpha(i8);
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z7) {
        super.setAutoMirrored(z7);
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setDither(boolean z7) {
        super.setDither(z7);
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f8, float f9) {
        super.setHotspot(f8, f9);
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i8, int i9, int i10, int i11) {
        super.setHotspotBounds(i8, i9, i10, i11);
    }

    @Override // g.b, android.graphics.drawable.Drawable, y.b
    public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // g.b, android.graphics.drawable.Drawable, y.b
    public /* bridge */ /* synthetic */ void setTintMode(PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z7, boolean z8) {
        boolean visible = super.setVisible(z7, z8);
        g gVar = this.H;
        if (gVar != null && (visible || z8)) {
            if (z7) {
                gVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    @Override // g.b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        super.unscheduleDrawable(drawable, runnable);
    }
}
