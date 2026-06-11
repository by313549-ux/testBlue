package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.core.view.a0;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private TypedValue f744a;

    /* renamed from: c  reason: collision with root package name */
    private TypedValue f745c;

    /* renamed from: d  reason: collision with root package name */
    private TypedValue f746d;

    /* renamed from: e  reason: collision with root package name */
    private TypedValue f747e;

    /* renamed from: g  reason: collision with root package name */
    private TypedValue f748g;

    /* renamed from: h  reason: collision with root package name */
    private TypedValue f749h;

    /* renamed from: j  reason: collision with root package name */
    private final Rect f750j;

    /* renamed from: l  reason: collision with root package name */
    private a f751l;

    /* loaded from: classes.dex */
    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f750j = new Rect();
    }

    public void a(Rect rect) {
        fitSystemWindows(rect);
    }

    public void b(int i8, int i9, int i10, int i11) {
        this.f750j.set(i8, i9, i10, i11);
        if (a0.W(this)) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f748g == null) {
            this.f748g = new TypedValue();
        }
        return this.f748g;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f749h == null) {
            this.f749h = new TypedValue();
        }
        return this.f749h;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f746d == null) {
            this.f746d = new TypedValue();
        }
        return this.f746d;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f747e == null) {
            this.f747e = new TypedValue();
        }
        return this.f747e;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f744a == null) {
            this.f744a = new TypedValue();
        }
        return this.f744a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f745c == null) {
            this.f745c = new TypedValue();
        }
        return this.f745c;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f751l;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f751l;
        if (aVar != null) {
            aVar.onDetachedFromWindow();
        }
    }

    /* WARN: Removed duplicated region for block: B:21:0x004a  */
    /* WARN: Removed duplicated region for block: B:24:0x0063  */
    /* WARN: Removed duplicated region for block: B:37:0x0086  */
    /* WARN: Removed duplicated region for block: B:42:0x00ab  */
    /* WARN: Removed duplicated region for block: B:43:0x00ae  */
    /* WARN: Removed duplicated region for block: B:48:0x00b8  */
    /* WARN: Removed duplicated region for block: B:50:0x00be  */
    /* WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* WARN: Removed duplicated region for block: B:59:0x00de  */
    /* WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(a aVar) {
        this.f751l = aVar;
    }
}
