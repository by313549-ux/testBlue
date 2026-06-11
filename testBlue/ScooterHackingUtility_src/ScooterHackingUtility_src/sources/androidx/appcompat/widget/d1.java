package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import d.d;
import d.f;
import d.g;
import d.i;

/* loaded from: classes.dex */
class d1 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f953a;

    /* renamed from: b  reason: collision with root package name */
    private final View f954b;

    /* renamed from: c  reason: collision with root package name */
    private final TextView f955c;

    /* renamed from: d  reason: collision with root package name */
    private final WindowManager.LayoutParams f956d;

    /* renamed from: e  reason: collision with root package name */
    private final Rect f957e = new Rect();

    /* renamed from: f  reason: collision with root package name */
    private final int[] f958f = new int[2];

    /* renamed from: g  reason: collision with root package name */
    private final int[] f959g = new int[2];

    /* INFO: Access modifiers changed from: package-private */
    public d1(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f956d = layoutParams;
        this.f953a = context;
        View inflate = LayoutInflater.from(context).inflate(g.s_res_0x7f0d001b, (ViewGroup) null);
        this.f954b = inflate;
        this.f955c = (TextView) inflate.findViewById(f.s_res_0x7f0a01c5);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = i.a_res_0x7f130005;
        layoutParams.flags = 24;
    }

    private void a(View view, int i8, int i9, boolean z7, WindowManager.LayoutParams layoutParams) {
        int i10;
        int i11;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f953a.getResources().getDimensionPixelOffset(d.m_res_0x7f07026d);
        if (view.getWidth() < dimensionPixelOffset) {
            i8 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f953a.getResources().getDimensionPixelOffset(d.l_res_0x7f07026c);
            i11 = i9 + dimensionPixelOffset2;
            i10 = i9 - dimensionPixelOffset2;
        } else {
            i11 = view.getHeight();
            i10 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f953a.getResources().getDimensionPixelOffset(z7 ? d.o_res_0x7f070270 : d.n_res_0x7f07026f);
        View b8 = b(view);
        if (b8 == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        b8.getWindowVisibleDisplayFrame(this.f957e);
        Rect rect = this.f957e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f953a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f957e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        b8.getLocationOnScreen(this.f959g);
        view.getLocationOnScreen(this.f958f);
        int[] iArr = this.f958f;
        int i12 = iArr[0];
        int[] iArr2 = this.f959g;
        iArr[0] = i12 - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (iArr[0] + i8) - (b8.getWidth() / 2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f954b.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f954b.getMeasuredHeight();
        int[] iArr3 = this.f958f;
        int i13 = ((iArr3[1] + i10) - dimensionPixelOffset3) - measuredHeight;
        int i14 = iArr3[1] + i11 + dimensionPixelOffset3;
        if (!z7 ? measuredHeight + i14 > this.f957e.height() : i13 >= 0) {
            layoutParams.y = i13;
        } else {
            layoutParams.y = i14;
        }
    }

    private static View b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c() {
        if (d()) {
            ((WindowManager) this.f953a.getSystemService("window")).removeView(this.f954b);
        }
    }

    boolean d() {
        return this.f954b.getParent() != null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(View view, int i8, int i9, boolean z7, CharSequence charSequence) {
        if (d()) {
            c();
        }
        this.f955c.setText(charSequence);
        a(view, i8, i9, z7, this.f956d);
        ((WindowManager) this.f953a.getSystemService("window")).addView(this.f954b, this.f956d);
    }
}
