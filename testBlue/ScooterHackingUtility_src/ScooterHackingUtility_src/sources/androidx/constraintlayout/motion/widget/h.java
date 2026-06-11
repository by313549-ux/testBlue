package androidx.constraintlayout.motion.widget;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.j;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import androidx.constraintlayout.widget.i;

/* loaded from: classes.dex */
public class h extends b implements j.d {

    /* renamed from: n  reason: collision with root package name */
    private boolean f1288n;

    /* renamed from: p  reason: collision with root package name */
    private boolean f1289p;

    /* renamed from: q  reason: collision with root package name */
    private float f1290q;

    /* renamed from: x  reason: collision with root package name */
    protected View[] f1291x;

    @Override // androidx.constraintlayout.motion.widget.j.d
    public void a(j jVar, int i8, int i9) {
    }

    @Override // androidx.constraintlayout.motion.widget.j.d
    public void b(j jVar, int i8, int i9, float f8) {
    }

    @Override // androidx.constraintlayout.motion.widget.j.d
    public void c(j jVar, int i8) {
    }

    public float getProgress() {
        return this.f1290q;
    }

    @Override // androidx.constraintlayout.widget.b
    protected void m(AttributeSet attributeSet) {
        super.m(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.B6);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                if (index == i.D6) {
                    this.f1288n = obtainStyledAttributes.getBoolean(index, this.f1288n);
                } else if (index == i.C6) {
                    this.f1289p = obtainStyledAttributes.getBoolean(index, this.f1289p);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f8) {
        this.f1290q = f8;
        int i8 = 0;
        if (this.f1445c > 0) {
            this.f1291x = l((ConstraintLayout) getParent());
            while (i8 < this.f1445c) {
                x(this.f1291x[i8], f8);
                i8++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i8 < childCount) {
            View childAt = viewGroup.getChildAt(i8);
            if (!(childAt instanceof h)) {
                x(childAt, f8);
            }
            i8++;
        }
    }

    public boolean t() {
        return false;
    }

    public boolean u() {
        return this.f1289p;
    }

    public boolean v() {
        return this.f1288n;
    }

    public void w(Canvas canvas) {
    }

    public void x(View view, float f8) {
    }
}
