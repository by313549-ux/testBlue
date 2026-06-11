package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.core.view.a0;
import d.j;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c0 {

    /* renamed from: l  reason: collision with root package name */
    private static final RectF f919l = new RectF();
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: m  reason: collision with root package name */
    private static ConcurrentHashMap<String, Method> f920m = new ConcurrentHashMap<>();
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: n  reason: collision with root package name */
    private static ConcurrentHashMap<String, Field> f921n = new ConcurrentHashMap<>();

    /* renamed from: a  reason: collision with root package name */
    private int f922a = 0;

    /* renamed from: b  reason: collision with root package name */
    private boolean f923b = false;

    /* renamed from: c  reason: collision with root package name */
    private float f924c = -1.0f;

    /* renamed from: d  reason: collision with root package name */
    private float f925d = -1.0f;

    /* renamed from: e  reason: collision with root package name */
    private float f926e = -1.0f;

    /* renamed from: f  reason: collision with root package name */
    private int[] f927f = new int[0];

    /* renamed from: g  reason: collision with root package name */
    private boolean f928g = false;

    /* renamed from: h  reason: collision with root package name */
    private TextPaint f929h;

    /* renamed from: i  reason: collision with root package name */
    private final TextView f930i;

    /* renamed from: j  reason: collision with root package name */
    private final Context f931j;

    /* renamed from: k  reason: collision with root package name */
    private final c f932k;

    /* loaded from: classes.dex */
    private static class a extends c {
        a() {
        }

        @Override // androidx.appcompat.widget.c0.c
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) c0.r(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* loaded from: classes.dex */
    private static class b extends a {
        b() {
        }

        @Override // androidx.appcompat.widget.c0.a, androidx.appcompat.widget.c0.c
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.c0.c
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {
        c() {
        }

        void a(StaticLayout.Builder builder, TextView textView) {
        }

        boolean b(TextView textView) {
            return ((Boolean) c0.r(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public c0(TextView textView) {
        this.f930i = textView;
        this.f931j = textView.getContext();
        int i8 = Build.VERSION.SDK_INT;
        this.f932k = i8 >= 29 ? new b() : i8 >= 23 ? new a() : new c();
    }

    private void A(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i8 = 0; i8 < length; i8++) {
                iArr[i8] = typedArray.getDimensionPixelSize(i8, -1);
            }
            this.f927f = c(iArr);
            B();
        }
    }

    private boolean B() {
        int[] iArr = this.f927f;
        int length = iArr.length;
        boolean z7 = length > 0;
        this.f928g = z7;
        if (z7) {
            this.f922a = 1;
            this.f925d = iArr[0];
            this.f926e = iArr[length - 1];
            this.f924c = -1.0f;
        }
        return z7;
    }

    private boolean C(int i8, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f930i.getText();
        TransformationMethod transformationMethod = this.f930i.getTransformationMethod();
        if (!(transformationMethod == null || (transformation = transformationMethod.getTransformation(text, this.f930i)) == null)) {
            text = transformation;
        }
        int maxLines = Build.VERSION.SDK_INT >= 16 ? this.f930i.getMaxLines() : -1;
        q(i8);
        StaticLayout e8 = e(text, (Layout.Alignment) r(this.f930i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (e8.getLineCount() <= maxLines && e8.getLineEnd(e8.getLineCount() - 1) == text.length())) && ((float) e8.getHeight()) <= rectF.bottom;
    }

    private boolean D() {
        return !(this.f930i instanceof k);
    }

    private void E(float f8, float f9, float f10) {
        if (f8 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f8 + "px) is less or equal to (0px)");
        } else if (f9 <= f8) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f9 + "px) is less or equal to minimum auto-size text size (" + f8 + "px)");
        } else if (f10 > 0.0f) {
            this.f922a = 1;
            this.f925d = f8;
            this.f926e = f9;
            this.f924c = f10;
            this.f928g = false;
        } else {
            throw new IllegalArgumentException("The auto-size step granularity (" + f10 + "px) is less or equal to (0px)");
        }
    }

    private static <T> T a(Object obj, String str, T t8) {
        try {
            Field o8 = o(str);
            return o8 == null ? t8 : (T) o8.get(obj);
        } catch (IllegalAccessException e8) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e8);
            return t8;
        }
    }

    private int[] c(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i8 : iArr) {
            if (i8 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i8)) < 0) {
                arrayList.add(Integer.valueOf(i8));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i9 = 0; i9 < size; i9++) {
            iArr2[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        return iArr2;
    }

    private void d() {
        this.f922a = 0;
        this.f925d = -1.0f;
        this.f926e = -1.0f;
        this.f924c = -1.0f;
        this.f927f = new int[0];
        this.f923b = false;
    }

    private StaticLayout f(CharSequence charSequence, Layout.Alignment alignment, int i8, int i9) {
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f929h, i8);
        StaticLayout.Builder hyphenationFrequency = obtain.setAlignment(alignment).setLineSpacing(this.f930i.getLineSpacingExtra(), this.f930i.getLineSpacingMultiplier()).setIncludePad(this.f930i.getIncludeFontPadding()).setBreakStrategy(this.f930i.getBreakStrategy()).setHyphenationFrequency(this.f930i.getHyphenationFrequency());
        if (i9 == -1) {
            i9 = Integer.MAX_VALUE;
        }
        hyphenationFrequency.setMaxLines(i9);
        try {
            this.f932k.a(obtain, this.f930i);
        } catch (ClassCastException unused) {
            Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
        }
        return obtain.build();
    }

    private StaticLayout g(CharSequence charSequence, Layout.Alignment alignment, int i8) {
        return new StaticLayout(charSequence, this.f929h, i8, alignment, ((Float) a(this.f930i, "mSpacingMult", Float.valueOf(1.0f))).floatValue(), ((Float) a(this.f930i, "mSpacingAdd", Float.valueOf(0.0f))).floatValue(), ((Boolean) a(this.f930i, "mIncludePad", Boolean.TRUE)).booleanValue());
    }

    private StaticLayout h(CharSequence charSequence, Layout.Alignment alignment, int i8) {
        return new StaticLayout(charSequence, this.f929h, i8, alignment, this.f930i.getLineSpacingMultiplier(), this.f930i.getLineSpacingExtra(), this.f930i.getIncludeFontPadding());
    }

    private int i(RectF rectF) {
        int length = this.f927f.length;
        if (length != 0) {
            int i8 = length - 1;
            int i9 = 1;
            int i10 = 0;
            while (i9 <= i8) {
                int i11 = (i9 + i8) / 2;
                if (C(this.f927f[i11], rectF)) {
                    i9 = i11 + 1;
                    i10 = i9;
                } else {
                    i10 = i11 - 1;
                    i8 = i10;
                }
            }
            return this.f927f[i10];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    private static Field o(String str) {
        try {
            Field field = f921n.get(str);
            if (field == null && (field = TextView.class.getDeclaredField(str)) != null) {
                field.setAccessible(true);
                f921n.put(str, field);
            }
            return field;
        } catch (NoSuchFieldException e8) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e8);
            return null;
        }
    }

    private static Method p(String str) {
        try {
            Method method = f920m.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                f920m.put(str, method);
            }
            return method;
        } catch (Exception e8) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e8);
            return null;
        }
    }

    static <T> T r(Object obj, String str, T t8) {
        try {
            return (T) p(str).invoke(obj, new Object[0]);
        } catch (Exception e8) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e8);
            return t8;
        }
    }

    private void x(float f8) {
        if (f8 != this.f930i.getPaint().getTextSize()) {
            this.f930i.getPaint().setTextSize(f8);
            boolean isInLayout = Build.VERSION.SDK_INT >= 18 ? this.f930i.isInLayout() : false;
            if (this.f930i.getLayout() != null) {
                this.f923b = false;
                try {
                    Method p8 = p("nullLayouts");
                    if (p8 != null) {
                        p8.invoke(this.f930i, new Object[0]);
                    }
                } catch (Exception e8) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e8);
                }
                if (!isInLayout) {
                    this.f930i.requestLayout();
                } else {
                    this.f930i.forceLayout();
                }
                this.f930i.invalidate();
            }
        }
    }

    private boolean z() {
        if (!D() || this.f922a != 1) {
            this.f923b = false;
        } else {
            if (!this.f928g || this.f927f.length == 0) {
                int floor = ((int) Math.floor((this.f926e - this.f925d) / this.f924c)) + 1;
                int[] iArr = new int[floor];
                for (int i8 = 0; i8 < floor; i8++) {
                    iArr[i8] = Math.round(this.f925d + (i8 * this.f924c));
                }
                this.f927f = c(iArr);
            }
            this.f923b = true;
        }
        return this.f923b;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b() {
        if (s()) {
            if (this.f923b) {
                if (this.f930i.getMeasuredHeight() > 0 && this.f930i.getMeasuredWidth() > 0) {
                    int measuredWidth = this.f932k.b(this.f930i) ? 1048576 : (this.f930i.getMeasuredWidth() - this.f930i.getTotalPaddingLeft()) - this.f930i.getTotalPaddingRight();
                    int height = (this.f930i.getHeight() - this.f930i.getCompoundPaddingBottom()) - this.f930i.getCompoundPaddingTop();
                    if (measuredWidth > 0 && height > 0) {
                        RectF rectF = f919l;
                        synchronized (rectF) {
                            rectF.setEmpty();
                            rectF.right = measuredWidth;
                            rectF.bottom = height;
                            float i8 = i(rectF);
                            if (i8 != this.f930i.getTextSize()) {
                                y(0, i8);
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f923b = true;
        }
    }

    StaticLayout e(CharSequence charSequence, Layout.Alignment alignment, int i8, int i9) {
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 23 ? f(charSequence, alignment, i8, i9) : i10 >= 16 ? h(charSequence, alignment, i8) : g(charSequence, alignment, i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int j() {
        return Math.round(this.f926e);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int k() {
        return Math.round(this.f925d);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int l() {
        return Math.round(this.f924c);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int[] m() {
        return this.f927f;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int n() {
        return this.f922a;
    }

    void q(int i8) {
        TextPaint textPaint = this.f929h;
        if (textPaint == null) {
            this.f929h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f929h.set(this.f930i.getPaint());
        this.f929h.setTextSize(i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean s() {
        return D() && this.f922a != 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void t(AttributeSet attributeSet, int i8) {
        int resourceId;
        Context context = this.f931j;
        int[] iArr = j.f5494g0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i8, 0);
        TextView textView = this.f930i;
        a0.r0(textView, textView.getContext(), iArr, attributeSet, obtainStyledAttributes, i8, 0);
        int i9 = j.f5519l0;
        if (obtainStyledAttributes.hasValue(i9)) {
            this.f922a = obtainStyledAttributes.getInt(i9, 0);
        }
        int i10 = j.f5514k0;
        float dimension = obtainStyledAttributes.hasValue(i10) ? obtainStyledAttributes.getDimension(i10, -1.0f) : -1.0f;
        int i11 = j.f5504i0;
        float dimension2 = obtainStyledAttributes.hasValue(i11) ? obtainStyledAttributes.getDimension(i11, -1.0f) : -1.0f;
        int i12 = j.f5499h0;
        float dimension3 = obtainStyledAttributes.hasValue(i12) ? obtainStyledAttributes.getDimension(i12, -1.0f) : -1.0f;
        int i13 = j.f5509j0;
        if (obtainStyledAttributes.hasValue(i13) && (resourceId = obtainStyledAttributes.getResourceId(i13, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            A(obtainTypedArray);
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!D()) {
            this.f922a = 0;
        } else if (this.f922a == 1) {
            if (!this.f928g) {
                DisplayMetrics displayMetrics = this.f931j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                E(dimension2, dimension3, dimension);
            }
            z();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void u(int i8, int i9, int i10, int i11) {
        if (D()) {
            DisplayMetrics displayMetrics = this.f931j.getResources().getDisplayMetrics();
            E(TypedValue.applyDimension(i11, i8, displayMetrics), TypedValue.applyDimension(i11, i9, displayMetrics), TypedValue.applyDimension(i11, i10, displayMetrics));
            if (z()) {
                b();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void v(int[] iArr, int i8) {
        if (D()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i8 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f931j.getResources().getDisplayMetrics();
                    for (int i9 = 0; i9 < length; i9++) {
                        iArr2[i9] = Math.round(TypedValue.applyDimension(i8, iArr[i9], displayMetrics));
                    }
                }
                this.f927f = c(iArr2);
                if (!B()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f928g = false;
            }
            if (z()) {
                b();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void w(int i8) {
        if (!D()) {
            return;
        }
        if (i8 == 0) {
            d();
        } else if (i8 == 1) {
            DisplayMetrics displayMetrics = this.f931j.getResources().getDisplayMetrics();
            E(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (z()) {
                b();
            }
        } else {
            throw new IllegalArgumentException("Unknown auto-size text type: " + i8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void y(int i8, float f8) {
        Context context = this.f931j;
        x(TypedValue.applyDimension(i8, f8, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
