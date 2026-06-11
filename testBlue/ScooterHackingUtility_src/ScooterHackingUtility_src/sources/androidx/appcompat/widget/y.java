package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.b;
import androidx.core.view.a0;

/* loaded from: classes.dex */
public class y extends Spinner implements androidx.core.view.y {

    /* renamed from: m  reason: collision with root package name */
    private static final int[] f1175m = {16843505};

    /* renamed from: a  reason: collision with root package name */
    private final e f1176a;

    /* renamed from: c  reason: collision with root package name */
    private final Context f1177c;

    /* renamed from: d  reason: collision with root package name */
    private j0 f1178d;

    /* renamed from: e  reason: collision with root package name */
    private SpinnerAdapter f1179e;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f1180g;

    /* renamed from: h  reason: collision with root package name */
    private g f1181h;

    /* renamed from: j  reason: collision with root package name */
    int f1182j;

    /* renamed from: l  reason: collision with root package name */
    final Rect f1183l;

    /* loaded from: classes.dex */
    class a extends j0 {

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ e f1184n;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, e eVar) {
            super(view);
            this.f1184n = eVar;
        }

        @Override // androidx.appcompat.widget.j0
        public j.e b() {
            return this.f1184n;
        }

        @Override // androidx.appcompat.widget.j0
        @SuppressLint({"SyntheticAccessor"})
        public boolean c() {
            if (y.this.getInternalPopup().b()) {
                return true;
            }
            y.this.b();
            return true;
        }
    }

    /* loaded from: classes.dex */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!y.this.getInternalPopup().b()) {
                y.this.b();
            }
            ViewTreeObserver viewTreeObserver = y.this.getViewTreeObserver();
            if (viewTreeObserver == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 16) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            } else {
                viewTreeObserver.removeGlobalOnLayoutListener(this);
            }
        }
    }

    /* loaded from: classes.dex */
    class c implements g, DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        androidx.appcompat.app.b f1187a;

        /* renamed from: c  reason: collision with root package name */
        private ListAdapter f1188c;

        /* renamed from: d  reason: collision with root package name */
        private CharSequence f1189d;

        c() {
        }

        @Override // androidx.appcompat.widget.y.g
        public boolean b() {
            androidx.appcompat.app.b bVar = this.f1187a;
            if (bVar != null) {
                return bVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.y.g
        public void c(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.y.g
        public void d(int i8) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.y.g
        public void dismiss() {
            androidx.appcompat.app.b bVar = this.f1187a;
            if (bVar != null) {
                bVar.dismiss();
                this.f1187a = null;
            }
        }

        @Override // androidx.appcompat.widget.y.g
        public int e() {
            return 0;
        }

        @Override // androidx.appcompat.widget.y.g
        public void f(int i8, int i9) {
            if (this.f1188c != null) {
                b.a aVar = new b.a(y.this.getPopupContext());
                CharSequence charSequence = this.f1189d;
                if (charSequence != null) {
                    aVar.o(charSequence);
                }
                androidx.appcompat.app.b a8 = aVar.m(this.f1188c, y.this.getSelectedItemPosition(), this).a();
                this.f1187a = a8;
                ListView f8 = a8.f();
                if (Build.VERSION.SDK_INT >= 17) {
                    f8.setTextDirection(i8);
                    f8.setTextAlignment(i9);
                }
                this.f1187a.show();
            }
        }

        @Override // androidx.appcompat.widget.y.g
        public int h() {
            return 0;
        }

        @Override // androidx.appcompat.widget.y.g
        public Drawable j() {
            return null;
        }

        @Override // androidx.appcompat.widget.y.g
        public CharSequence k() {
            return this.f1189d;
        }

        @Override // androidx.appcompat.widget.y.g
        public void m(CharSequence charSequence) {
            this.f1189d = charSequence;
        }

        @Override // androidx.appcompat.widget.y.g
        public void n(int i8) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.y.g
        public void o(ListAdapter listAdapter) {
            this.f1188c = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i8) {
            y.this.setSelection(i8);
            if (y.this.getOnItemClickListener() != null) {
                y.this.performItemClick(null, i8, this.f1188c.getItemId(i8));
            }
            dismiss();
        }

        @Override // androidx.appcompat.widget.y.g
        public void p(int i8) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d implements ListAdapter, SpinnerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private SpinnerAdapter f1191a;

        /* renamed from: c  reason: collision with root package name */
        private ListAdapter f1192c;

        public d(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f1191a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f1192c = (ListAdapter) spinnerAdapter;
            }
            if (theme == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23 && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                if (themedSpinnerAdapter.getDropDownViewTheme() != theme) {
                    themedSpinnerAdapter.setDropDownViewTheme(theme);
                }
            } else if (spinnerAdapter instanceof u0) {
                u0 u0Var = (u0) spinnerAdapter;
                if (u0Var.getDropDownViewTheme() == null) {
                    u0Var.setDropDownViewTheme(theme);
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f1192c;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f1191a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i8, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f1191a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i8, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i8) {
            SpinnerAdapter spinnerAdapter = this.f1191a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i8);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i8) {
            SpinnerAdapter spinnerAdapter = this.f1191a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i8);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i8) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i8, View view, ViewGroup viewGroup) {
            return getDropDownView(i8, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f1191a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i8) {
            ListAdapter listAdapter = this.f1192c;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i8);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1191a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1191a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* loaded from: classes.dex */
    class e extends l0 implements g {

        /* renamed from: c1  reason: collision with root package name */
        private CharSequence f1193c1;

        /* renamed from: d1  reason: collision with root package name */
        ListAdapter f1194d1;

        /* renamed from: e1  reason: collision with root package name */
        private final Rect f1195e1 = new Rect();

        /* renamed from: f1  reason: collision with root package name */
        private int f1196f1;

        /* loaded from: classes.dex */
        class a implements AdapterView.OnItemClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ y f1198a;

            a(y yVar) {
                this.f1198a = yVar;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i8, long j8) {
                y.this.setSelection(i8);
                if (y.this.getOnItemClickListener() != null) {
                    e eVar = e.this;
                    y.this.performItemClick(view, i8, eVar.f1194d1.getItemId(i8));
                }
                e.this.dismiss();
            }
        }

        /* loaded from: classes.dex */
        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                e eVar = e.this;
                if (!eVar.U(y.this)) {
                    e.this.dismiss();
                    return;
                }
                e.this.S();
                e.super.g();
            }
        }

        /* loaded from: classes.dex */
        class c implements PopupWindow.OnDismissListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f1201a;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f1201a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = y.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f1201a);
                }
            }
        }

        public e(Context context, AttributeSet attributeSet, int i8) {
            super(context, attributeSet, i8);
            D(y.this);
            J(true);
            O(0);
            L(new a(y.this));
        }

        /* WARN: Removed duplicated region for block: B:23:0x008d  */
        /* WARN: Removed duplicated region for block: B:24:0x009a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void S() {
            /*
                r8 = this;
                android.graphics.drawable.Drawable r0 = r8.j()
                r1 = 0
                if (r0 == 0) goto L_0x0026
                androidx.appcompat.widget.y r1 = androidx.appcompat.widget.y.this
                android.graphics.Rect r1 = r1.f1183l
                r0.getPadding(r1)
                androidx.appcompat.widget.y r0 = androidx.appcompat.widget.y.this
                boolean r0 = androidx.appcompat.widget.f1.b(r0)
                if (r0 == 0) goto L_0x001d
                androidx.appcompat.widget.y r0 = androidx.appcompat.widget.y.this
                android.graphics.Rect r0 = r0.f1183l
                int r0 = r0.right
                goto L_0x0024
            L_0x001d:
                androidx.appcompat.widget.y r0 = androidx.appcompat.widget.y.this
                android.graphics.Rect r0 = r0.f1183l
                int r0 = r0.left
                int r0 = -r0
            L_0x0024:
                r1 = r0
                goto L_0x002e
            L_0x0026:
                androidx.appcompat.widget.y r0 = androidx.appcompat.widget.y.this
                android.graphics.Rect r0 = r0.f1183l
                r0.right = r1
                r0.left = r1
            L_0x002e:
                androidx.appcompat.widget.y r0 = androidx.appcompat.widget.y.this
                int r0 = r0.getPaddingLeft()
                androidx.appcompat.widget.y r2 = androidx.appcompat.widget.y.this
                int r2 = r2.getPaddingRight()
                androidx.appcompat.widget.y r3 = androidx.appcompat.widget.y.this
                int r3 = r3.getWidth()
                androidx.appcompat.widget.y r4 = androidx.appcompat.widget.y.this
                int r5 = r4.f1182j
                r6 = -2
                if (r5 != r6) goto L_0x0078
                android.widget.ListAdapter r5 = r8.f1194d1
                android.widget.SpinnerAdapter r5 = (android.widget.SpinnerAdapter) r5
                android.graphics.drawable.Drawable r6 = r8.j()
                int r4 = r4.a(r5, r6)
                androidx.appcompat.widget.y r5 = androidx.appcompat.widget.y.this
                android.content.Context r5 = r5.getContext()
                android.content.res.Resources r5 = r5.getResources()
                android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
                int r5 = r5.widthPixels
                androidx.appcompat.widget.y r6 = androidx.appcompat.widget.y.this
                android.graphics.Rect r6 = r6.f1183l
                int r7 = r6.left
                int r5 = r5 - r7
                int r6 = r6.right
                int r5 = r5 - r6
                if (r4 <= r5) goto L_0x0070
                r4 = r5
            L_0x0070:
                int r5 = r3 - r0
                int r5 = r5 - r2
                int r4 = java.lang.Math.max(r4, r5)
                goto L_0x007e
            L_0x0078:
                r4 = -1
                if (r5 != r4) goto L_0x0082
                int r4 = r3 - r0
                int r4 = r4 - r2
            L_0x007e:
                r8.F(r4)
                goto L_0x0085
            L_0x0082:
                r8.F(r5)
            L_0x0085:
                androidx.appcompat.widget.y r4 = androidx.appcompat.widget.y.this
                boolean r4 = androidx.appcompat.widget.f1.b(r4)
                if (r4 == 0) goto L_0x009a
                int r3 = r3 - r2
                int r0 = r8.z()
                int r3 = r3 - r0
                int r0 = r8.T()
                int r3 = r3 - r0
                int r1 = r1 + r3
                goto L_0x00a0
            L_0x009a:
                int r2 = r8.T()
                int r0 = r0 + r2
                int r1 = r1 + r0
            L_0x00a0:
                r8.d(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.y.e.S():void");
        }

        public int T() {
            return this.f1196f1;
        }

        boolean U(View view) {
            return a0.V(view) && view.getGlobalVisibleRect(this.f1195e1);
        }

        @Override // androidx.appcompat.widget.y.g
        public void f(int i8, int i9) {
            ViewTreeObserver viewTreeObserver;
            boolean b8 = b();
            S();
            I(2);
            super.g();
            ListView l8 = l();
            l8.setChoiceMode(1);
            if (Build.VERSION.SDK_INT >= 17) {
                l8.setTextDirection(i8);
                l8.setTextAlignment(i9);
            }
            P(y.this.getSelectedItemPosition());
            if (!b8 && (viewTreeObserver = y.this.getViewTreeObserver()) != null) {
                b bVar = new b();
                viewTreeObserver.addOnGlobalLayoutListener(bVar);
                K(new c(bVar));
            }
        }

        @Override // androidx.appcompat.widget.y.g
        public CharSequence k() {
            return this.f1193c1;
        }

        @Override // androidx.appcompat.widget.y.g
        public void m(CharSequence charSequence) {
            this.f1193c1 = charSequence;
        }

        @Override // androidx.appcompat.widget.l0, androidx.appcompat.widget.y.g
        public void o(ListAdapter listAdapter) {
            super.o(listAdapter);
            this.f1194d1 = listAdapter;
        }

        @Override // androidx.appcompat.widget.y.g
        public void p(int i8) {
            this.f1196f1 = i8;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class f extends View.BaseSavedState {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        boolean f1203a;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<f> {
            a() {
            }

            /* renamed from: a */
            public f createFromParcel(Parcel parcel) {
                return new f(parcel);
            }

            /* renamed from: b */
            public f[] newArray(int i8) {
                return new f[i8];
            }
        }

        f(Parcel parcel) {
            super(parcel);
            this.f1203a = parcel.readByte() != 0;
        }

        f(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeByte(this.f1203a ? (byte) 1 : (byte) 0);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface g {
        boolean b();

        void c(Drawable drawable);

        void d(int i8);

        void dismiss();

        int e();

        void f(int i8, int i9);

        int h();

        Drawable j();

        CharSequence k();

        void m(CharSequence charSequence);

        void n(int i8);

        void o(ListAdapter listAdapter);

        void p(int i8);
    }

    public y(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, d.a.K_res_0x7f040374);
    }

    public y(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, -1);
    }

    public y(Context context, AttributeSet attributeSet, int i8, int i9) {
        this(context, attributeSet, i8, i9, null);
    }

    /* WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
        if (r11 == null) goto L_0x0069;
     */
    /* WARN: Multi-variable type inference failed */
    /* WARN: Removed duplicated region for block: B:30:0x006c  */
    /* WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* WARN: Removed duplicated region for block: B:35:0x00be  */
    /* WARN: Removed duplicated region for block: B:38:0x00d7  */
    /* WARN: Removed duplicated region for block: B:45:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* WARN: Type inference failed for: r11v1 */
    /* WARN: Type inference failed for: r11v11 */
    /* WARN: Type inference failed for: r11v12 */
    /* WARN: Type inference failed for: r11v13 */
    /* WARN: Type inference failed for: r11v5, types: [android.content.res.TypedArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public y(android.content.Context r7, android.util.AttributeSet r8, int r9, int r10, android.content.res.Resources.Theme r11) {
        /*
            r6 = this;
            r6.<init>(r7, r8, r9)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r6.f1183l = r0
            android.content.Context r0 = r6.getContext()
            androidx.appcompat.widget.t0.a(r6, r0)
            int[] r0 = d.j.f5581x2
            r1 = 0
            androidx.appcompat.widget.y0 r0 = androidx.appcompat.widget.y0.v(r7, r8, r0, r9, r1)
            androidx.appcompat.widget.e r2 = new androidx.appcompat.widget.e
            r2.<init>(r6)
            r6.f1176a = r2
            if (r11 == 0) goto L_0x0029
            i.d r2 = new i.d
            r2.<init>(r7, r11)
        L_0x0026:
            r6.f1177c = r2
            goto L_0x0039
        L_0x0029:
            int r11 = d.j.C2
            int r11 = r0.n(r11, r1)
            if (r11 == 0) goto L_0x0037
            i.d r2 = new i.d
            r2.<init>(r7, r11)
            goto L_0x0026
        L_0x0037:
            r6.f1177c = r7
        L_0x0039:
            r11 = -1
            r2 = 0
            if (r10 != r11) goto L_0x0069
            int[] r11 = androidx.appcompat.widget.y.f1175m     // Catch: all -> 0x0053, Exception -> 0x0055
            android.content.res.TypedArray r11 = r7.obtainStyledAttributes(r8, r11, r9, r1)     // Catch: all -> 0x0053, Exception -> 0x0055
            boolean r3 = r11.hasValue(r1)     // Catch: Exception -> 0x0051, all -> 0x0061
            if (r3 == 0) goto L_0x004d
            int r10 = r11.getInt(r1, r1)     // Catch: Exception -> 0x0051, all -> 0x0061
        L_0x004d:
            r11.recycle()
            goto L_0x0069
        L_0x0051:
            r3 = move-exception
            goto L_0x0057
        L_0x0053:
            r7 = move-exception
            goto L_0x0063
        L_0x0055:
            r3 = move-exception
            r11 = r2
        L_0x0057:
            java.lang.String r4 = "AppCompatSpinner"
            java.lang.String r5 = "Could not read android:spinnerMode"
            android.util.Log.i(r4, r5, r3)     // Catch: all -> 0x0061
            if (r11 == 0) goto L_0x0069
            goto L_0x004d
        L_0x0061:
            r7 = move-exception
            r2 = r11
        L_0x0063:
            if (r2 == 0) goto L_0x0068
            r2.recycle()
        L_0x0068:
            throw r7
        L_0x0069:
            r11 = 1
            if (r10 == 0) goto L_0x00a6
            if (r10 == r11) goto L_0x006f
            goto L_0x00b6
        L_0x006f:
            androidx.appcompat.widget.y$e r10 = new androidx.appcompat.widget.y$e
            android.content.Context r3 = r6.f1177c
            r10.<init>(r3, r8, r9)
            android.content.Context r3 = r6.f1177c
            int[] r4 = d.j.f5581x2
            androidx.appcompat.widget.y0 r1 = androidx.appcompat.widget.y0.v(r3, r8, r4, r9, r1)
            int r3 = d.j.B2
            r4 = -2
            int r3 = r1.m(r3, r4)
            r6.f1182j = r3
            int r3 = d.j.f5591z2
            android.graphics.drawable.Drawable r3 = r1.g(r3)
            r10.c(r3)
            int r3 = d.j.A2
            java.lang.String r3 = r0.o(r3)
            r10.m(r3)
            r1.w()
            r6.f1181h = r10
            androidx.appcompat.widget.y$a r1 = new androidx.appcompat.widget.y$a
            r1.<init>(r6, r10)
            r6.f1178d = r1
            goto L_0x00b6
        L_0x00a6:
            androidx.appcompat.widget.y$c r10 = new androidx.appcompat.widget.y$c
            r10.<init>()
            r6.f1181h = r10
            int r1 = d.j.A2
            java.lang.String r1 = r0.o(r1)
            r10.m(r1)
        L_0x00b6:
            int r10 = d.j.f5586y2
            java.lang.CharSequence[] r10 = r0.q(r10)
            if (r10 == 0) goto L_0x00ce
            android.widget.ArrayAdapter r1 = new android.widget.ArrayAdapter
            r3 = 17367048(0x1090008, float:2.5162948E-38)
            r1.<init>(r7, r3, r10)
            int r7 = d.g.f5462t
            r1.setDropDownViewResource(r7)
            r6.setAdapter(r1)
        L_0x00ce:
            r0.w()
            r6.f1180g = r11
            android.widget.SpinnerAdapter r7 = r6.f1179e
            if (r7 == 0) goto L_0x00dc
            r6.setAdapter(r7)
            r6.f1179e = r2
        L_0x00dc:
            androidx.appcompat.widget.e r7 = r6.f1176a
            r7.e(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.y.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }

    int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i8 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i9 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i8) {
                view = null;
                i8 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i9 = Math.max(i9, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i9;
        }
        drawable.getPadding(this.f1183l);
        Rect rect = this.f1183l;
        return i9 + rect.left + rect.right;
    }

    void b() {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f1181h.f(getTextDirection(), getTextAlignment());
        } else {
            this.f1181h.f(-1, -1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f1176a;
        if (eVar != null) {
            eVar.b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        g gVar = this.f1181h;
        if (gVar != null) {
            return gVar.e();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownHorizontalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        g gVar = this.f1181h;
        if (gVar != null) {
            return gVar.h();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownVerticalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.f1181h != null) {
            return this.f1182j;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownWidth();
        }
        return 0;
    }

    final g getInternalPopup() {
        return this.f1181h;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        g gVar = this.f1181h;
        if (gVar != null) {
            return gVar.j();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getPopupBackground();
        }
        return null;
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f1177c;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        g gVar = this.f1181h;
        return gVar != null ? gVar.k() : super.getPrompt();
    }

    @Override // androidx.core.view.y
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f1176a;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // androidx.core.view.y
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f1176a;
        if (eVar != null) {
            return eVar.d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g gVar = this.f1181h;
        if (gVar != null && gVar.b()) {
            this.f1181h.dismiss();
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        if (this.f1181h != null && View.MeasureSpec.getMode(i8) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i8)), getMeasuredHeight());
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.getSuperState());
        if (fVar.f1203a && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new b());
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        g gVar = this.f1181h;
        fVar.f1203a = gVar != null && gVar.b();
        return fVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        j0 j0Var = this.f1178d;
        if (j0Var == null || !j0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        g gVar = this.f1181h;
        if (gVar == null) {
            return super.performClick();
        }
        if (gVar.b()) {
            return true;
        }
        b();
        return true;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f1180g) {
            this.f1179e = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f1181h != null) {
            Context context = this.f1177c;
            if (context == null) {
                context = getContext();
            }
            this.f1181h.o(new d(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f1176a;
        if (eVar != null) {
            eVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        e eVar = this.f1176a;
        if (eVar != null) {
            eVar.g(i8);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i8) {
        g gVar = this.f1181h;
        if (gVar != null) {
            gVar.p(i8);
            this.f1181h.d(i8);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownHorizontalOffset(i8);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i8) {
        g gVar = this.f1181h;
        if (gVar != null) {
            gVar.n(i8);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownVerticalOffset(i8);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i8) {
        if (this.f1181h != null) {
            this.f1182j = i8;
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownWidth(i8);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        g gVar = this.f1181h;
        if (gVar != null) {
            gVar.c(drawable);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i8) {
        setPopupBackgroundDrawable(f.a.b(getPopupContext(), i8));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        g gVar = this.f1181h;
        if (gVar != null) {
            gVar.m(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // androidx.core.view.y
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f1176a;
        if (eVar != null) {
            eVar.i(colorStateList);
        }
    }

    @Override // androidx.core.view.y
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f1176a;
        if (eVar != null) {
            eVar.j(mode);
        }
    }
}
