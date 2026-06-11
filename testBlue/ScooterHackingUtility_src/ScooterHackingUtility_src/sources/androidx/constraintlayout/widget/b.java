package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import r.e;
import r.h;

/* loaded from: classes.dex */
public abstract class b extends View {

    /* renamed from: a  reason: collision with root package name */
    protected int[] f1444a;

    /* renamed from: c  reason: collision with root package name */
    protected int f1445c;

    /* renamed from: d  reason: collision with root package name */
    protected Context f1446d;

    /* renamed from: e  reason: collision with root package name */
    protected h f1447e;

    /* renamed from: g  reason: collision with root package name */
    protected boolean f1448g;

    /* renamed from: h  reason: collision with root package name */
    protected String f1449h;

    /* renamed from: j  reason: collision with root package name */
    protected String f1450j;

    /* renamed from: l  reason: collision with root package name */
    private View[] f1451l;

    /* renamed from: m  reason: collision with root package name */
    protected HashMap<Integer, String> f1452m;

    public b(Context context) {
        super(context);
        this.f1444a = new int[32];
        this.f1448g = false;
        this.f1451l = null;
        this.f1452m = new HashMap<>();
        this.f1446d = context;
        m(null);
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1444a = new int[32];
        this.f1448g = false;
        this.f1451l = null;
        this.f1452m = new HashMap<>();
        this.f1446d = context;
        m(attributeSet);
    }

    private void d(String str) {
        if (str != null && str.length() != 0 && this.f1446d != null) {
            String trim = str.trim();
            if (getParent() instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
            }
            int k8 = k(trim);
            if (k8 != 0) {
                this.f1452m.put(Integer.valueOf(k8), trim);
                e(k8);
                return;
            }
            Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
        }
    }

    private void e(int i8) {
        if (i8 != getId()) {
            int i9 = this.f1445c + 1;
            int[] iArr = this.f1444a;
            if (i9 > iArr.length) {
                this.f1444a = Arrays.copyOf(iArr, iArr.length * 2);
            }
            int[] iArr2 = this.f1444a;
            int i10 = this.f1445c;
            iArr2[i10] = i8;
            this.f1445c = i10 + 1;
        }
    }

    private void f(String str) {
        if (!(str == null || str.length() == 0 || this.f1446d == null)) {
            String trim = str.trim();
            ConstraintLayout constraintLayout = null;
            if (getParent() instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) getParent();
            }
            if (constraintLayout == null) {
                Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
                return;
            }
            int childCount = constraintLayout.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = constraintLayout.getChildAt(i8);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if ((layoutParams instanceof ConstraintLayout.b) && trim.equals(((ConstraintLayout.b) layoutParams).f1373c0)) {
                    if (childAt.getId() == -1) {
                        Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                    } else {
                        e(childAt.getId());
                    }
                }
            }
        }
    }

    private int j(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        if (str == null || constraintLayout == null || (resources = this.f1446d.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = constraintLayout.getChildAt(i8);
            if (childAt.getId() != -1) {
                String str2 = null;
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int k(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i8 = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object h8 = constraintLayout.h(0, str);
            if (h8 instanceof Integer) {
                i8 = ((Integer) h8).intValue();
            }
        }
        if (i8 == 0 && constraintLayout != null) {
            i8 = j(constraintLayout, str);
        }
        if (i8 == 0) {
            try {
                i8 = h.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i8 == 0 ? this.f1446d.getResources().getIdentifier(str, "id", this.f1446d.getPackageName()) : i8;
    }

    /* INFO: Access modifiers changed from: protected */
    public void g() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            h((ConstraintLayout) parent);
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f1444a, this.f1445c);
    }

    /* INFO: Access modifiers changed from: protected */
    public void h(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
        for (int i8 = 0; i8 < this.f1445c; i8++) {
            View l8 = constraintLayout.l(this.f1444a[i8]);
            if (l8 != null) {
                l8.setVisibility(visibility);
                if (elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                    l8.setTranslationZ(l8.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public void i(ConstraintLayout constraintLayout) {
    }

    /* INFO: Access modifiers changed from: protected */
    public View[] l(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f1451l;
        if (viewArr == null || viewArr.length != this.f1445c) {
            this.f1451l = new View[this.f1445c];
        }
        for (int i8 = 0; i8 < this.f1445c; i8++) {
            this.f1451l[i8] = constraintLayout.l(this.f1444a[i8]);
        }
        return this.f1451l;
    }

    /* INFO: Access modifiers changed from: protected */
    public void m(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f1702n1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                if (index == i.f1806z1) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f1449h = string;
                    setIds(string);
                } else if (index == i.A1) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f1450j = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void n(e eVar, boolean z7) {
    }

    public void o(ConstraintLayout constraintLayout) {
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f1449h;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f1450j;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        if (this.f1448g) {
            super.onMeasure(i8, i9);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void p(ConstraintLayout constraintLayout) {
    }

    public void q(ConstraintLayout constraintLayout) {
    }

    public void r(ConstraintLayout constraintLayout) {
        String str;
        int j8;
        if (isInEditMode()) {
            setIds(this.f1449h);
        }
        h hVar = this.f1447e;
        if (hVar != null) {
            hVar.b();
            for (int i8 = 0; i8 < this.f1445c; i8++) {
                int i9 = this.f1444a[i8];
                View l8 = constraintLayout.l(i9);
                if (l8 == null && (j8 = j(constraintLayout, (str = this.f1452m.get(Integer.valueOf(i9))))) != 0) {
                    this.f1444a[i8] = j8;
                    this.f1452m.put(Integer.valueOf(j8), str);
                    l8 = constraintLayout.l(j8);
                }
                if (l8 != null) {
                    this.f1447e.c(constraintLayout.p(l8));
                }
            }
            this.f1447e.a(constraintLayout.f1354d);
        }
    }

    public void s() {
        if (this.f1447e != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                ((ConstraintLayout.b) layoutParams).f1411v0 = (e) this.f1447e;
            }
        }
    }

    protected void setIds(String str) {
        this.f1449h = str;
        if (str != null) {
            int i8 = 0;
            this.f1445c = 0;
            while (true) {
                int indexOf = str.indexOf(44, i8);
                if (indexOf == -1) {
                    d(str.substring(i8));
                    return;
                } else {
                    d(str.substring(i8, indexOf));
                    i8 = indexOf + 1;
                }
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f1450j = str;
        if (str != null) {
            int i8 = 0;
            this.f1445c = 0;
            while (true) {
                int indexOf = str.indexOf(44, i8);
                if (indexOf == -1) {
                    f(str.substring(i8));
                    return;
                } else {
                    f(str.substring(i8, indexOf));
                    i8 = indexOf + 1;
                }
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f1449h = null;
        this.f1445c = 0;
        for (int i8 : iArr) {
            e(i8);
        }
    }

    @Override // android.view.View
    public void setTag(int i8, Object obj) {
        super.setTag(i8, obj);
        if (obj == null && this.f1449h == null) {
            e(i8);
        }
    }
}
