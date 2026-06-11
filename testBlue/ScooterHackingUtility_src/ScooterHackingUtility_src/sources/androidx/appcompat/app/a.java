package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import d.j;
import i.b;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: androidx.appcompat.app.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0014a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f351a;

        public C0014a(int i8, int i9) {
            super(i8, i9);
            this.f351a = 0;
            this.f351a = 8388627;
        }

        public C0014a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f351a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f5558t);
            this.f351a = obtainStyledAttributes.getInt(j.f5563u, 0);
            obtainStyledAttributes.recycle();
        }

        public C0014a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f351a = 0;
        }

        public C0014a(C0014a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f351a = 0;
            this.f351a = aVar.f351a;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(boolean z7);
    }

    @Deprecated
    /* loaded from: classes.dex */
    public static abstract class c {
        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract CharSequence d();

        public abstract void e();
    }

    public boolean g() {
        return false;
    }

    public abstract boolean h();

    public abstract void i(boolean z7);

    public abstract int j();

    public abstract Context k();

    public boolean l() {
        return false;
    }

    public void m(Configuration configuration) {
    }

    /* INFO: Access modifiers changed from: package-private */
    public void n() {
    }

    public abstract boolean o(int i8, KeyEvent keyEvent);

    public boolean p(KeyEvent keyEvent) {
        return false;
    }

    public boolean q() {
        return false;
    }

    public abstract void r(boolean z7);

    public abstract void s(boolean z7);

    public abstract void t(boolean z7);

    public abstract void u(boolean z7);

    public abstract void v(CharSequence charSequence);

    public abstract void w(CharSequence charSequence);

    public i.b x(b.a aVar) {
        return null;
    }
}
