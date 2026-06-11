package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import d.j;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class ViewStubCompat extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f839a;

    /* renamed from: c  reason: collision with root package name */
    private int f840c;

    /* renamed from: d  reason: collision with root package name */
    private WeakReference<View> f841d;

    /* renamed from: e  reason: collision with root package name */
    private LayoutInflater f842e;

    /* renamed from: g  reason: collision with root package name */
    private a f843g;

    /* loaded from: classes.dex */
    public interface a {
        void a(ViewStubCompat viewStubCompat, View view);
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f839a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.C3, i8, 0);
        this.f840c = obtainStyledAttributes.getResourceId(j.F3, -1);
        this.f839a = obtainStyledAttributes.getResourceId(j.E3, 0);
        setId(obtainStyledAttributes.getResourceId(j.D3, -1));
        obtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    public View a() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        } else if (this.f839a != 0) {
            ViewGroup viewGroup = (ViewGroup) parent;
            LayoutInflater layoutInflater = this.f842e;
            if (layoutInflater == null) {
                layoutInflater = LayoutInflater.from(getContext());
            }
            View inflate = layoutInflater.inflate(this.f839a, viewGroup, false);
            int i8 = this.f840c;
            if (i8 != -1) {
                inflate.setId(i8);
            }
            int indexOfChild = viewGroup.indexOfChild(this);
            viewGroup.removeViewInLayout(this);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                viewGroup.addView(inflate, indexOfChild, layoutParams);
            } else {
                viewGroup.addView(inflate, indexOfChild);
            }
            this.f841d = new WeakReference<>(inflate);
            a aVar = this.f843g;
            if (aVar != null) {
                aVar.a(this, inflate);
            }
            return inflate;
        } else {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f840c;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f842e;
    }

    public int getLayoutResource() {
        return this.f839a;
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i8) {
        this.f840c = i8;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f842e = layoutInflater;
    }

    public void setLayoutResource(int i8) {
        this.f839a = i8;
    }

    public void setOnInflateListener(a aVar) {
        this.f843g = aVar;
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        WeakReference<View> weakReference = this.f841d;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view != null) {
                view.setVisibility(i8);
                return;
            }
            throw new IllegalStateException("setVisibility called on un-referenced view");
        }
        super.setVisibility(i8);
        if (i8 == 0 || i8 == 4) {
            a();
        }
    }
}
