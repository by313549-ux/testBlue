package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
class k {

    /* renamed from: b  reason: collision with root package name */
    int f3189b;

    /* renamed from: c  reason: collision with root package name */
    int f3190c;

    /* renamed from: d  reason: collision with root package name */
    int f3191d;

    /* renamed from: e  reason: collision with root package name */
    int f3192e;

    /* renamed from: h  reason: collision with root package name */
    boolean f3195h;

    /* renamed from: i  reason: collision with root package name */
    boolean f3196i;

    /* renamed from: a  reason: collision with root package name */
    boolean f3188a = true;

    /* renamed from: f  reason: collision with root package name */
    int f3193f = 0;

    /* renamed from: g  reason: collision with root package name */
    int f3194g = 0;

    /* INFO: Access modifiers changed from: package-private */
    public boolean a(RecyclerView.b0 b0Var) {
        int i8 = this.f3190c;
        return i8 >= 0 && i8 < b0Var.b();
    }

    /* INFO: Access modifiers changed from: package-private */
    public View b(RecyclerView.w wVar) {
        View o8 = wVar.o(this.f3190c);
        this.f3190c += this.f3191d;
        return o8;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f3189b + ", mCurrentPosition=" + this.f3190c + ", mItemDirection=" + this.f3191d + ", mLayoutDirection=" + this.f3192e + ", mStartLine=" + this.f3193f + ", mEndLine=" + this.f3194g + '}';
    }
}
