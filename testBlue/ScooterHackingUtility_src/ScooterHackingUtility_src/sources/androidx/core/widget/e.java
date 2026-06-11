package androidx.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private EdgeEffect f2137a;

    /* loaded from: classes.dex */
    private static class a {
        public static EdgeEffect a(Context context, AttributeSet attributeSet) {
            try {
                return new EdgeEffect(context, attributeSet);
            } catch (Throwable unused) {
                return new EdgeEffect(context);
            }
        }

        public static float b(EdgeEffect edgeEffect) {
            try {
                return edgeEffect.getDistance();
            } catch (Throwable unused) {
                return 0.0f;
            }
        }

        public static float c(EdgeEffect edgeEffect, float f8, float f9) {
            try {
                return edgeEffect.onPullDistance(f8, f9);
            } catch (Throwable unused) {
                edgeEffect.onPull(f8, f9);
                return 0.0f;
            }
        }
    }

    @Deprecated
    public e(Context context) {
        this.f2137a = new EdgeEffect(context);
    }

    public static EdgeEffect a(Context context, AttributeSet attributeSet) {
        return b0.a.c() ? a.a(context, attributeSet) : new EdgeEffect(context);
    }

    public static float c(EdgeEffect edgeEffect) {
        if (b0.a.c()) {
            return a.b(edgeEffect);
        }
        return 0.0f;
    }

    public static void e(EdgeEffect edgeEffect, float f8, float f9) {
        if (Build.VERSION.SDK_INT >= 21) {
            edgeEffect.onPull(f8, f9);
        } else {
            edgeEffect.onPull(f8);
        }
    }

    public static float g(EdgeEffect edgeEffect, float f8, float f9) {
        if (b0.a.c()) {
            return a.c(edgeEffect, f8, f9);
        }
        e(edgeEffect, f8, f9);
        return f8;
    }

    @Deprecated
    public boolean b(Canvas canvas) {
        return this.f2137a.draw(canvas);
    }

    @Deprecated
    public boolean d() {
        return this.f2137a.isFinished();
    }

    @Deprecated
    public boolean f(float f8) {
        this.f2137a.onPull(f8);
        return true;
    }

    @Deprecated
    public boolean h() {
        this.f2137a.onRelease();
        return this.f2137a.isFinished();
    }

    @Deprecated
    public void i(int i8, int i9) {
        this.f2137a.setSize(i8, i9);
    }
}
