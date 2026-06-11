package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;
import androidx.core.widget.c;
import y.a;

/* loaded from: classes.dex */
class h {

    /* renamed from: a  reason: collision with root package name */
    private final CheckedTextView f980a;

    /* renamed from: b  reason: collision with root package name */
    private ColorStateList f981b = null;

    /* renamed from: c  reason: collision with root package name */
    private PorterDuff.Mode f982c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f983d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f984e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f985f;

    /* INFO: Access modifiers changed from: package-private */
    public h(CheckedTextView checkedTextView) {
        this.f980a = checkedTextView;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void a() {
        Drawable a8 = c.a(this.f980a);
        if (a8 == null) {
            return;
        }
        if (this.f983d || this.f984e) {
            Drawable mutate = a.r(a8).mutate();
            if (this.f983d) {
                a.o(mutate, this.f981b);
            }
            if (this.f984e) {
                a.p(mutate, this.f982c);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.f980a.getDrawableState());
            }
            this.f980a.setCheckMarkDrawable(mutate);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public ColorStateList b() {
        return this.f981b;
    }

    /* INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode c() {
        return this.f982c;
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Removed duplicated region for block: B:11:0x003d A[Catch: all -> 0x0084, TRY_ENTER, TryCatch #1 {all -> 0x0084, blocks: (B:3:0x001d, B:5:0x0025, B:7:0x002b, B:11:0x003d, B:13:0x0045, B:15:0x004b, B:16:0x0058, B:18:0x0060, B:19:0x0069, B:21:0x0071), top: B:30:0x001d }] */
    /* WARN: Removed duplicated region for block: B:18:0x0060 A[Catch: all -> 0x0084, TryCatch #1 {all -> 0x0084, blocks: (B:3:0x001d, B:5:0x0025, B:7:0x002b, B:11:0x003d, B:13:0x0045, B:15:0x004b, B:16:0x0058, B:18:0x0060, B:19:0x0069, B:21:0x0071), top: B:30:0x001d }] */
    /* WARN: Removed duplicated region for block: B:21:0x0071 A[Catch: all -> 0x0084, TRY_LEAVE, TryCatch #1 {all -> 0x0084, blocks: (B:3:0x001d, B:5:0x0025, B:7:0x002b, B:11:0x003d, B:13:0x0045, B:15:0x004b, B:16:0x0058, B:18:0x0060, B:19:0x0069, B:21:0x0071), top: B:30:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(android.util.AttributeSet r10, int r11) {
        /*
            r9 = this;
            android.widget.CheckedTextView r0 = r9.f980a
            android.content.Context r0 = r0.getContext()
            int[] r3 = d.j.P0
            r8 = 0
            androidx.appcompat.widget.y0 r0 = androidx.appcompat.widget.y0.v(r0, r10, r3, r11, r8)
            android.widget.CheckedTextView r1 = r9.f980a
            android.content.Context r2 = r1.getContext()
            android.content.res.TypedArray r5 = r0.r()
            r7 = 0
            r4 = r10
            r6 = r11
            androidx.core.view.a0.r0(r1, r2, r3, r4, r5, r6, r7)
            int r10 = d.j.R0     // Catch: all -> 0x0084
            boolean r11 = r0.s(r10)     // Catch: all -> 0x0084
            if (r11 == 0) goto L_0x003a
            int r10 = r0.n(r10, r8)     // Catch: all -> 0x0084
            if (r10 == 0) goto L_0x003a
            android.widget.CheckedTextView r11 = r9.f980a     // Catch: NotFoundException -> 0x003a, all -> 0x0084
            android.content.Context r1 = r11.getContext()     // Catch: NotFoundException -> 0x003a, all -> 0x0084
            android.graphics.drawable.Drawable r10 = f.a.b(r1, r10)     // Catch: NotFoundException -> 0x003a, all -> 0x0084
            r11.setCheckMarkDrawable(r10)     // Catch: NotFoundException -> 0x003a, all -> 0x0084
            r10 = 1
            goto L_0x003b
        L_0x003a:
            r10 = 0
        L_0x003b:
            if (r10 != 0) goto L_0x0058
            int r10 = d.j.Q0     // Catch: all -> 0x0084
            boolean r11 = r0.s(r10)     // Catch: all -> 0x0084
            if (r11 == 0) goto L_0x0058
            int r10 = r0.n(r10, r8)     // Catch: all -> 0x0084
            if (r10 == 0) goto L_0x0058
            android.widget.CheckedTextView r11 = r9.f980a     // Catch: all -> 0x0084
            android.content.Context r1 = r11.getContext()     // Catch: all -> 0x0084
            android.graphics.drawable.Drawable r10 = f.a.b(r1, r10)     // Catch: all -> 0x0084
            r11.setCheckMarkDrawable(r10)     // Catch: all -> 0x0084
        L_0x0058:
            int r10 = d.j.S0     // Catch: all -> 0x0084
            boolean r11 = r0.s(r10)     // Catch: all -> 0x0084
            if (r11 == 0) goto L_0x0069
            android.widget.CheckedTextView r11 = r9.f980a     // Catch: all -> 0x0084
            android.content.res.ColorStateList r10 = r0.c(r10)     // Catch: all -> 0x0084
            androidx.core.widget.c.b(r11, r10)     // Catch: all -> 0x0084
        L_0x0069:
            int r10 = d.j.T0     // Catch: all -> 0x0084
            boolean r11 = r0.s(r10)     // Catch: all -> 0x0084
            if (r11 == 0) goto L_0x0080
            android.widget.CheckedTextView r11 = r9.f980a     // Catch: all -> 0x0084
            r1 = -1
            int r10 = r0.k(r10, r1)     // Catch: all -> 0x0084
            r1 = 0
            android.graphics.PorterDuff$Mode r10 = androidx.appcompat.widget.g0.d(r10, r1)     // Catch: all -> 0x0084
            androidx.core.widget.c.c(r11, r10)     // Catch: all -> 0x0084
        L_0x0080:
            r0.w()
            return
        L_0x0084:
            r10 = move-exception
            r0.w()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.h.d(android.util.AttributeSet, int):void");
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e() {
        if (this.f985f) {
            this.f985f = false;
            return;
        }
        this.f985f = true;
        a();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void f(ColorStateList colorStateList) {
        this.f981b = colorStateList;
        this.f983d = true;
        a();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void g(PorterDuff.Mode mode) {
        this.f982c = mode;
        this.f984e = true;
        a();
    }
}
