package f0;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import f0.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class c {

    /* renamed from: d  reason: collision with root package name */
    private static int f6453d;

    /* renamed from: a  reason: collision with root package name */
    private final AccessibilityNodeInfo f6454a;

    /* renamed from: b  reason: collision with root package name */
    public int f6455b = -1;

    /* renamed from: c  reason: collision with root package name */
    private int f6456c = -1;

    /* loaded from: classes.dex */
    public static class a {
        public static final a A;
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;
        public static final a H;
        public static final a I;
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        public static final a Q;

        /* renamed from: e  reason: collision with root package name */
        public static final a f6457e = new a(1, null);

        /* renamed from: f  reason: collision with root package name */
        public static final a f6458f = new a(2, null);

        /* renamed from: g  reason: collision with root package name */
        public static final a f6459g = new a(4, null);

        /* renamed from: h  reason: collision with root package name */
        public static final a f6460h = new a(8, null);

        /* renamed from: i  reason: collision with root package name */
        public static final a f6461i = new a(16, null);

        /* renamed from: j  reason: collision with root package name */
        public static final a f6462j = new a(32, null);

        /* renamed from: k  reason: collision with root package name */
        public static final a f6463k = new a(64, null);

        /* renamed from: l  reason: collision with root package name */
        public static final a f6464l = new a(128, null);

        /* renamed from: m  reason: collision with root package name */
        public static final a f6465m = new a(256, (CharSequence) null, f.b.class);

        /* renamed from: n  reason: collision with root package name */
        public static final a f6466n = new a(512, (CharSequence) null, f.b.class);

        /* renamed from: o  reason: collision with root package name */
        public static final a f6467o = new a(1024, (CharSequence) null, f.c.class);

        /* renamed from: p  reason: collision with root package name */
        public static final a f6468p = new a(2048, (CharSequence) null, f.c.class);

        /* renamed from: q  reason: collision with root package name */
        public static final a f6469q = new a(4096, null);

        /* renamed from: r  reason: collision with root package name */
        public static final a f6470r = new a(8192, null);

        /* renamed from: s  reason: collision with root package name */
        public static final a f6471s = new a(16384, null);

        /* renamed from: t  reason: collision with root package name */
        public static final a f6472t = new a(32768, null);

        /* renamed from: u  reason: collision with root package name */
        public static final a f6473u = new a(65536, null);

        /* renamed from: v  reason: collision with root package name */
        public static final a f6474v = new a(131072, (CharSequence) null, f.g.class);

        /* renamed from: w  reason: collision with root package name */
        public static final a f6475w = new a(262144, null);

        /* renamed from: x  reason: collision with root package name */
        public static final a f6476x = new a(524288, null);

        /* renamed from: y  reason: collision with root package name */
        public static final a f6477y = new a(1048576, null);

        /* renamed from: z  reason: collision with root package name */
        public static final a f6478z = new a(2097152, (CharSequence) null, f.h.class);

        /* renamed from: a  reason: collision with root package name */
        final Object f6479a;

        /* renamed from: b  reason: collision with root package name */
        private final int f6480b;

        /* renamed from: c  reason: collision with root package name */
        private final Class<? extends f.a> f6481c;

        /* renamed from: d  reason: collision with root package name */
        protected final f f6482d;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = null;
            int i8 = Build.VERSION.SDK_INT;
            A = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, 16908342, null, null, null);
            B = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, 16908343, null, null, f.e.class);
            C = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, 16908344, null, null, null);
            D = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, 16908345, null, null, null);
            E = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, 16908346, null, null, null);
            F = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, 16908347, null, null, null);
            G = new a(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, 16908358, null, null, null);
            H = new a(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, 16908359, null, null, null);
            I = new a(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, 16908360, null, null, null);
            J = new a(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, 16908361, null, null, null);
            K = new a(i8 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, 16908348, null, null, null);
            L = new a(i8 >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, 16908349, null, null, f.C0094f.class);
            M = new a(i8 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, 16908354, null, null, f.d.class);
            N = new a(i8 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, 16908356, null, null, null);
            O = new a(i8 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, 16908357, null, null, null);
            P = new a(i8 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, 16908362, null, null, null);
            if (i8 >= 30) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
            }
            Q = new a(accessibilityAction, 16908372, null, null, null);
        }

        public a(int i8, CharSequence charSequence) {
            this(null, i8, charSequence, null, null);
        }

        public a(int i8, CharSequence charSequence, f fVar) {
            this(null, i8, charSequence, fVar, null);
        }

        private a(int i8, CharSequence charSequence, Class<? extends f.a> cls) {
            this(null, i8, charSequence, null, cls);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        a(Object obj, int i8, CharSequence charSequence, f fVar, Class<? extends f.a> cls) {
            this.f6480b = i8;
            this.f6482d = fVar;
            if (Build.VERSION.SDK_INT >= 21 && obj == null) {
                obj = new AccessibilityNodeInfo.AccessibilityAction(i8, charSequence);
            }
            this.f6479a = obj;
            this.f6481c = cls;
        }

        public a a(CharSequence charSequence, f fVar) {
            return new a(null, this.f6480b, charSequence, fVar, this.f6481c);
        }

        public int b() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f6479a).getId();
            }
            return 0;
        }

        public CharSequence c() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f6479a).getLabel();
            }
            return null;
        }

        public boolean d(View view, Bundle bundle) {
            Exception e8;
            f.a aVar;
            if (this.f6482d == null) {
                return false;
            }
            f.a aVar2 = null;
            Class<? extends f.a> cls = this.f6481c;
            if (cls != null) {
                try {
                    aVar = (f.a) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e9) {
                    e8 = e9;
                }
                try {
                    aVar.a(bundle);
                    aVar2 = aVar;
                } catch (Exception e10) {
                    e8 = e10;
                    aVar2 = aVar;
                    Class<? extends f.a> cls2 = this.f6481c;
                    String name = cls2 == null ? "null" : cls2.getName();
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + name, e8);
                    return this.f6482d.a(view, aVar2);
                }
            }
            return this.f6482d.a(view, aVar2);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            Object obj2 = this.f6479a;
            Object obj3 = ((a) obj).f6479a;
            return obj2 == null ? obj3 == null : obj2.equals(obj3);
        }

        public int hashCode() {
            Object obj = this.f6479a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final Object f6483a;

        b(Object obj) {
            this.f6483a = obj;
        }

        public static b a(int i8, int i9, boolean z7, int i10) {
            int i11 = Build.VERSION.SDK_INT;
            return i11 >= 21 ? new b(AccessibilityNodeInfo.CollectionInfo.obtain(i8, i9, z7, i10)) : i11 >= 19 ? new b(AccessibilityNodeInfo.CollectionInfo.obtain(i8, i9, z7)) : new b(null);
        }
    }

    /* renamed from: f0.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0093c {

        /* renamed from: a  reason: collision with root package name */
        final Object f6484a;

        C0093c(Object obj) {
            this.f6484a = obj;
        }

        public static C0093c a(int i8, int i9, int i10, int i11, boolean z7, boolean z8) {
            int i12 = Build.VERSION.SDK_INT;
            return i12 >= 21 ? new C0093c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i8, i9, i10, i11, z7, z8)) : i12 >= 19 ? new C0093c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i8, i9, i10, i11, z7)) : new C0093c(null);
        }
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        final Object f6485a;

        d(Object obj) {
            this.f6485a = obj;
        }

        public static d a(int i8, float f8, float f9, float f10) {
            return Build.VERSION.SDK_INT >= 19 ? new d(AccessibilityNodeInfo.RangeInfo.obtain(i8, f8, f9, f10)) : new d(null);
        }
    }

    private c(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f6454a = accessibilityNodeInfo;
    }

    public static c K() {
        return y0(AccessibilityNodeInfo.obtain());
    }

    public static c L(View view) {
        return y0(AccessibilityNodeInfo.obtain(view));
    }

    public static c M(c cVar) {
        return y0(AccessibilityNodeInfo.obtain(cVar.f6454a));
    }

    private void Q(View view) {
        SparseArray<WeakReference<ClickableSpan>> u8 = u(view);
        if (u8 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i8 = 0; i8 < u8.size(); i8++) {
                if (u8.valueAt(i8).get() == null) {
                    arrayList.add(Integer.valueOf(i8));
                }
            }
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                u8.remove(((Integer) arrayList.get(i9)).intValue());
            }
        }
    }

    private void S(int i8, boolean z7) {
        Bundle r8 = r();
        if (r8 != null) {
            int i9 = r8.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i8);
            if (!z7) {
                i8 = 0;
            }
            r8.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i8 | i9);
        }
    }

    private void d(ClickableSpan clickableSpan, Spanned spanned, int i8) {
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i8));
    }

    private void f() {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f6454a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            this.f6454a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            this.f6454a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            this.f6454a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        }
    }

    private List<Integer> g(String str) {
        if (Build.VERSION.SDK_INT < 19) {
            return new ArrayList();
        }
        ArrayList<Integer> integerArrayList = this.f6454a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f6454a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    private static String i(int i8) {
        if (i8 == 1) {
            return "ACTION_FOCUS";
        }
        if (i8 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i8) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case 16908354:
                return "ACTION_MOVE_WINDOW";
            case 16908372:
                return "ACTION_IME_ENTER";
            default:
                switch (i8) {
                    case 16908342:
                        return "ACTION_SHOW_ON_SCREEN";
                    case 16908343:
                        return "ACTION_SCROLL_TO_POSITION";
                    case 16908344:
                        return "ACTION_SCROLL_UP";
                    case 16908345:
                        return "ACTION_SCROLL_LEFT";
                    case 16908346:
                        return "ACTION_SCROLL_DOWN";
                    case 16908347:
                        return "ACTION_SCROLL_RIGHT";
                    case 16908348:
                        return "ACTION_CONTEXT_CLICK";
                    case 16908349:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i8) {
                            case 16908356:
                                return "ACTION_SHOW_TOOLTIP";
                            case 16908357:
                                return "ACTION_HIDE_TOOLTIP";
                            case 16908358:
                                return "ACTION_PAGE_UP";
                            case 16908359:
                                return "ACTION_PAGE_DOWN";
                            case 16908360:
                                return "ACTION_PAGE_LEFT";
                            case 16908361:
                                return "ACTION_PAGE_RIGHT";
                            case 16908362:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                return "ACTION_UNKNOWN";
                        }
                }
        }
    }

    private boolean k(int i8) {
        Bundle r8 = r();
        return r8 != null && (r8.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i8) == i8;
    }

    public static ClickableSpan[] p(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray<WeakReference<ClickableSpan>> s(View view) {
        SparseArray<WeakReference<ClickableSpan>> u8 = u(view);
        if (u8 != null) {
            return u8;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(v.b.I_res_0x7f0a02a2, sparseArray);
        return sparseArray;
    }

    private SparseArray<WeakReference<ClickableSpan>> u(View view) {
        return (SparseArray) view.getTag(v.b.I_res_0x7f0a02a2);
    }

    private boolean x() {
        return !g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private int y(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i8 = 0; i8 < sparseArray.size(); i8++) {
                if (clickableSpan.equals(sparseArray.valueAt(i8).get())) {
                    return sparseArray.keyAt(i8);
                }
            }
        }
        int i9 = f6453d;
        f6453d = i9 + 1;
        return i9;
    }

    public static c y0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new c(accessibilityNodeInfo);
    }

    public boolean A() {
        return this.f6454a.isChecked();
    }

    public boolean B() {
        return this.f6454a.isClickable();
    }

    public boolean C() {
        return this.f6454a.isEnabled();
    }

    public boolean D() {
        return this.f6454a.isFocusable();
    }

    public boolean E() {
        return this.f6454a.isFocused();
    }

    public boolean F() {
        return this.f6454a.isLongClickable();
    }

    public boolean G() {
        return this.f6454a.isPassword();
    }

    public boolean H() {
        return this.f6454a.isScrollable();
    }

    public boolean I() {
        return this.f6454a.isSelected();
    }

    public boolean J() {
        return Build.VERSION.SDK_INT >= 26 ? this.f6454a.isShowingHintText() : k(4);
    }

    public boolean N(int i8, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f6454a.performAction(i8, bundle);
        }
        return false;
    }

    public void O() {
        this.f6454a.recycle();
    }

    public boolean P(a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f6454a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f6479a);
        }
        return false;
    }

    public void R(boolean z7) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f6454a.setAccessibilityFocused(z7);
        }
    }

    @Deprecated
    public void T(Rect rect) {
        this.f6454a.setBoundsInParent(rect);
    }

    public void U(Rect rect) {
        this.f6454a.setBoundsInScreen(rect);
    }

    public void V(boolean z7) {
        this.f6454a.setCheckable(z7);
    }

    public void W(boolean z7) {
        this.f6454a.setChecked(z7);
    }

    public void X(CharSequence charSequence) {
        this.f6454a.setClassName(charSequence);
    }

    public void Y(boolean z7) {
        this.f6454a.setClickable(z7);
    }

    public void Z(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f6454a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((b) obj).f6483a);
        }
    }

    public void a(int i8) {
        this.f6454a.addAction(i8);
    }

    public void a0(Object obj) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f6454a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((C0093c) obj).f6484a);
        }
    }

    public void b(a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f6454a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f6479a);
        }
    }

    public void b0(CharSequence charSequence) {
        this.f6454a.setContentDescription(charSequence);
    }

    public void c(View view, int i8) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f6454a.addChild(view, i8);
        }
    }

    public void c0(boolean z7) {
        this.f6454a.setEnabled(z7);
    }

    public void d0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f6454a.setError(charSequence);
        }
    }

    public void e(CharSequence charSequence, View view) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 19 && i8 < 26) {
            f();
            Q(view);
            ClickableSpan[] p8 = p(charSequence);
            if (p8 != null && p8.length > 0) {
                r().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", v.b.a_res_0x7f0a0012);
                SparseArray<WeakReference<ClickableSpan>> s8 = s(view);
                for (int i9 = 0; i9 < p8.length; i9++) {
                    int y7 = y(p8[i9], s8);
                    s8.put(y7, new WeakReference<>(p8[i9]));
                    d(p8[i9], (Spanned) charSequence, y7);
                }
            }
        }
    }

    public void e0(boolean z7) {
        this.f6454a.setFocusable(z7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f6454a;
        if (accessibilityNodeInfo == null) {
            if (cVar.f6454a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(cVar.f6454a)) {
            return false;
        }
        return this.f6456c == cVar.f6456c && this.f6455b == cVar.f6455b;
    }

    public void f0(boolean z7) {
        this.f6454a.setFocused(z7);
    }

    public void g0(boolean z7) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f6454a.setHeading(z7);
        } else {
            S(2, z7);
        }
    }

    public List<a> h() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = Build.VERSION.SDK_INT >= 21 ? this.f6454a.getActionList() : null;
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i8 = 0; i8 < size; i8++) {
            arrayList.add(new a(actionList.get(i8)));
        }
        return arrayList;
    }

    public void h0(CharSequence charSequence) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            this.f6454a.setHintText(charSequence);
        } else if (i8 >= 19) {
            this.f6454a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f6454a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void i0(int i8) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f6454a.setMaxTextLength(i8);
        }
    }

    public int j() {
        return this.f6454a.getActions();
    }

    public void j0(CharSequence charSequence) {
        this.f6454a.setPackageName(charSequence);
    }

    public void k0(CharSequence charSequence) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 28) {
            this.f6454a.setPaneTitle(charSequence);
        } else if (i8 >= 19) {
            this.f6454a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    @Deprecated
    public void l(Rect rect) {
        this.f6454a.getBoundsInParent(rect);
    }

    public void l0(View view) {
        this.f6455b = -1;
        this.f6454a.setParent(view);
    }

    public void m(Rect rect) {
        this.f6454a.getBoundsInScreen(rect);
    }

    public void m0(View view, int i8) {
        this.f6455b = i8;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f6454a.setParent(view, i8);
        }
    }

    public int n() {
        return this.f6454a.getChildCount();
    }

    public void n0(d dVar) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f6454a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) dVar.f6485a);
        }
    }

    public CharSequence o() {
        return this.f6454a.getClassName();
    }

    public void o0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f6454a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
        }
    }

    public void p0(boolean z7) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f6454a.setScreenReaderFocusable(z7);
        } else {
            S(1, z7);
        }
    }

    public CharSequence q() {
        return this.f6454a.getContentDescription();
    }

    public void q0(boolean z7) {
        this.f6454a.setScrollable(z7);
    }

    public Bundle r() {
        return Build.VERSION.SDK_INT >= 19 ? this.f6454a.getExtras() : new Bundle();
    }

    public void r0(boolean z7) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f6454a.setShowingHintText(z7);
        } else {
            S(4, z7);
        }
    }

    public void s0(View view, int i8) {
        this.f6456c = i8;
        if (Build.VERSION.SDK_INT >= 16) {
            this.f6454a.setSource(view, i8);
        }
    }

    public CharSequence t() {
        return this.f6454a.getPackageName();
    }

    public void t0(CharSequence charSequence) {
        if (b0.a.b()) {
            this.f6454a.setStateDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 19) {
            this.f6454a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        l(rect);
        sb.append("; boundsInParent: " + rect);
        m(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(t());
        sb.append("; className: ");
        sb.append(o());
        sb.append("; text: ");
        sb.append(v());
        sb.append("; contentDescription: ");
        sb.append(q());
        sb.append("; viewId: ");
        sb.append(w());
        sb.append("; checkable: ");
        sb.append(z());
        sb.append("; checked: ");
        sb.append(A());
        sb.append("; focusable: ");
        sb.append(D());
        sb.append("; focused: ");
        sb.append(E());
        sb.append("; selected: ");
        sb.append(I());
        sb.append("; clickable: ");
        sb.append(B());
        sb.append("; longClickable: ");
        sb.append(F());
        sb.append("; enabled: ");
        sb.append(C());
        sb.append("; password: ");
        sb.append(G());
        sb.append("; scrollable: " + H());
        sb.append("; [");
        if (Build.VERSION.SDK_INT >= 21) {
            List<a> h8 = h();
            for (int i8 = 0; i8 < h8.size(); i8++) {
                a aVar = h8.get(i8);
                String i9 = i(aVar.b());
                if (i9.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                    i9 = aVar.c().toString();
                }
                sb.append(i9);
                if (i8 != h8.size() - 1) {
                    sb.append(", ");
                }
            }
        } else {
            int j8 = j();
            while (j8 != 0) {
                int numberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(j8);
                j8 &= ~numberOfTrailingZeros;
                sb.append(i(numberOfTrailingZeros));
                if (j8 != 0) {
                    sb.append(", ");
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void u0(CharSequence charSequence) {
        this.f6454a.setText(charSequence);
    }

    public CharSequence v() {
        if (!x()) {
            return this.f6454a.getText();
        }
        List<Integer> g8 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> g9 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> g10 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> g11 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f6454a.getText(), 0, this.f6454a.getText().length()));
        for (int i8 = 0; i8 < g8.size(); i8++) {
            spannableString.setSpan(new a(g11.get(i8).intValue(), this, r().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), g8.get(i8).intValue(), g9.get(i8).intValue(), g10.get(i8).intValue());
        }
        return spannableString;
    }

    public void v0(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f6454a.setTraversalAfter(view);
        }
    }

    public String w() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f6454a.getViewIdResourceName();
        }
        return null;
    }

    public void w0(boolean z7) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f6454a.setVisibleToUser(z7);
        }
    }

    public AccessibilityNodeInfo x0() {
        return this.f6454a;
    }

    public boolean z() {
        return this.f6454a.isCheckable();
    }
}
