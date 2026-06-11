package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.a0;
import com.google.android.material.internal.p;
import e0.d;
import e1.f;
import f0.c;
import java.util.Calendar;
import java.util.Iterator;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MaterialCalendarGridView extends GridView {

    /* renamed from: a  reason: collision with root package name */
    private final Calendar f4587a;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f4588c;

    /* loaded from: classes.dex */
    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void g(View view, c cVar) {
            super.g(view, cVar);
            cVar.Z(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f4587a = s.k();
        if (i.r2(getContext())) {
            setNextFocusLeftId(f.a_res_0x7f0a0096);
            setNextFocusRightId(f.c_res_0x7f0a00c5);
        }
        this.f4588c = i.s2(getContext());
        a0.t0(this, new a());
    }

    private void a(int i8, Rect rect) {
        int b8;
        if (i8 == 33) {
            b8 = getAdapter2().i();
        } else if (i8 == 130) {
            b8 = getAdapter2().b();
        } else {
            super.onFocusChanged(true, i8, rect);
            return;
        }
        setSelection(b8);
    }

    private View c(int i8) {
        return getChildAt(i8 - getFirstVisiblePosition());
    }

    private static int d(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    private static boolean e(Long l8, Long l9, Long l10, Long l11) {
        return l8 == null || l9 == null || l10 == null || l11 == null || l10.longValue() > l9.longValue() || l11.longValue() < l8.longValue();
    }

    /* renamed from: b */
    public m getAdapter2() {
        return (m) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter2().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        m b8 = getAdapter2();
        d<?> dVar = b8.f4666c;
        c cVar = b8.f4668e;
        int max = Math.max(b8.b(), getFirstVisiblePosition());
        int min = Math.min(b8.i(), getLastVisiblePosition());
        Long c8 = b8.getItem(max);
        Long c9 = b8.getItem(min);
        Iterator<d<Long, Long>> it = dVar.g().iterator();
        while (it.hasNext()) {
            d<Long, Long> next = it.next();
            Long l8 = next.f5990a;
            if (l8 == null) {
                materialCalendarGridView = this;
            } else if (next.f5991b != null) {
                long longValue = l8.longValue();
                long longValue2 = next.f5991b.longValue();
                if (!e(c8, c9, Long.valueOf(longValue), Long.valueOf(longValue2))) {
                    boolean g8 = p.g(this);
                    if (longValue < c8.longValue()) {
                        if (b8.f(max)) {
                            i8 = 0;
                        } else {
                            View c10 = materialCalendarGridView.c(max - 1);
                            i8 = !g8 ? c10.getRight() : c10.getLeft();
                        }
                        i9 = max;
                    } else {
                        materialCalendarGridView.f4587a.setTimeInMillis(longValue);
                        i9 = b8.a(materialCalendarGridView.f4587a.get(5));
                        i8 = d(materialCalendarGridView.c(i9));
                    }
                    if (longValue2 > c9.longValue()) {
                        if (b8.g(min)) {
                            i10 = getWidth();
                        } else {
                            View c11 = materialCalendarGridView.c(min);
                            i10 = !g8 ? c11.getRight() : c11.getLeft();
                        }
                        i11 = min;
                    } else {
                        materialCalendarGridView.f4587a.setTimeInMillis(longValue2);
                        i11 = b8.a(materialCalendarGridView.f4587a.get(5));
                        i10 = d(materialCalendarGridView.c(i11));
                    }
                    int itemId = (int) b8.getItemId(i9);
                    int itemId2 = (int) b8.getItemId(i11);
                    while (itemId <= itemId2) {
                        int numColumns = getNumColumns() * itemId;
                        int numColumns2 = (numColumns + getNumColumns()) - 1;
                        View c12 = materialCalendarGridView.c(numColumns);
                        int top = c12.getTop() + cVar.f4608a.c();
                        int bottom = c12.getBottom() - cVar.f4608a.b();
                        if (!g8) {
                            i12 = numColumns > i9 ? 0 : i8;
                            i13 = i11 > numColumns2 ? getWidth() : i10;
                        } else {
                            i12 = i11 > numColumns2 ? 0 : i10;
                            i13 = numColumns > i9 ? getWidth() : i8;
                        }
                        canvas.drawRect(i12, top, i13, bottom, cVar.f4615h);
                        itemId++;
                        materialCalendarGridView = this;
                        itemId2 = itemId2;
                        b8 = b8;
                        it = it;
                    }
                    materialCalendarGridView = this;
                    max = max;
                    min = min;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z7, int i8, Rect rect) {
        if (z7) {
            a(i8, rect);
        } else {
            super.onFocusChanged(false, i8, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        if (!super.onKeyDown(i8, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter2().b()) {
            return true;
        }
        if (19 != i8) {
            return false;
        }
        setSelection(getAdapter2().b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i8, int i9) {
        if (this.f4588c) {
            super.onMeasure(i8, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
            getLayoutParams().height = getMeasuredHeight();
            return;
        }
        super.onMeasure(i8, i9);
    }

    @Override // android.widget.GridView, android.widget.AbsListView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof m) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), m.class.getCanonicalName()));
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i8) {
        if (i8 < getAdapter2().b()) {
            i8 = getAdapter2().b();
        }
        super.setSelection(i8);
    }
}
