package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.a0;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SearchView extends k0 implements i.c {
    static final n G1;
    private final View.OnClickListener A1;
    View.OnKeyListener B1;
    private final TextView.OnEditorActionListener C1;
    private final AdapterView.OnItemClickListener D1;
    private final AdapterView.OnItemSelectedListener E1;
    private TextWatcher F1;
    final SearchAutoComplete H;
    private final View K0;
    private final View L0;
    final ImageView M0;
    final ImageView N0;
    final ImageView O0;
    final ImageView P0;
    private final View Q;
    private final View Q0;
    private p R0;
    private Rect S0;
    private Rect T0;
    private int[] U0;
    private int[] V0;
    private final ImageView W0;
    private final Drawable X0;
    private final int Y0;
    private final int Z0;

    /* renamed from: a1  reason: collision with root package name */
    private final Intent f754a1;

    /* renamed from: b1  reason: collision with root package name */
    private final Intent f755b1;

    /* renamed from: c1  reason: collision with root package name */
    private final CharSequence f756c1;

    /* renamed from: d1  reason: collision with root package name */
    private l f757d1;

    /* renamed from: e1  reason: collision with root package name */
    private k f758e1;

    /* renamed from: f1  reason: collision with root package name */
    View.OnFocusChangeListener f759f1;

    /* renamed from: g1  reason: collision with root package name */
    private m f760g1;

    /* renamed from: h1  reason: collision with root package name */
    private View.OnClickListener f761h1;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f762i1;

    /* renamed from: j1  reason: collision with root package name */
    private boolean f763j1;

    /* renamed from: k1  reason: collision with root package name */
    i0.a f764k1;

    /* renamed from: l1  reason: collision with root package name */
    private boolean f765l1;

    /* renamed from: m1  reason: collision with root package name */
    private CharSequence f766m1;

    /* renamed from: n1  reason: collision with root package name */
    private boolean f767n1;

    /* renamed from: o1  reason: collision with root package name */
    private boolean f768o1;

    /* renamed from: p1  reason: collision with root package name */
    private int f769p1;

    /* renamed from: q1  reason: collision with root package name */
    private boolean f770q1;

    /* renamed from: r1  reason: collision with root package name */
    private CharSequence f771r1;

    /* renamed from: s1  reason: collision with root package name */
    private CharSequence f772s1;

    /* renamed from: t1  reason: collision with root package name */
    private boolean f773t1;

    /* renamed from: u1  reason: collision with root package name */
    private int f774u1;

    /* renamed from: v1  reason: collision with root package name */
    SearchableInfo f775v1;

    /* renamed from: w1  reason: collision with root package name */
    private Bundle f776w1;

    /* renamed from: x1  reason: collision with root package name */
    private final Runnable f777x1;

    /* renamed from: y1  reason: collision with root package name */
    private Runnable f778y1;

    /* renamed from: z1  reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f779z1;

    /* loaded from: classes.dex */
    public static class SearchAutoComplete extends d {

        /* renamed from: g  reason: collision with root package name */
        private int f780g;

        /* renamed from: h  reason: collision with root package name */
        private SearchView f781h;

        /* renamed from: j  reason: collision with root package name */
        private boolean f782j;

        /* renamed from: l  reason: collision with root package name */
        final Runnable f783l;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, d.a.f5437p);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i8) {
            super(context, attributeSet, i8);
            this.f783l = new a();
            this.f780g = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i8 = configuration.screenWidthDp;
            int i9 = configuration.screenHeightDp;
            if (i8 >= 960 && i9 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i8 < 600) {
                return (i8 < 640 || i9 < 480) ? 160 : 192;
            }
            return 192;
        }

        void b() {
            if (Build.VERSION.SDK_INT >= 29) {
                setInputMethodMode(1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            SearchView.G1.c(this);
        }

        boolean c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        void d() {
            if (this.f782j) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f782j = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f780g <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.d, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f782j) {
                removeCallbacks(this.f783l);
                post(this.f783l);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z7, int i8, Rect rect) {
            super.onFocusChanged(z7, i8, rect);
            this.f781h.Z();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i8, KeyEvent keyEvent) {
            if (i8 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                } else if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f781h.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i8, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z7) {
            super.onWindowFocusChanged(z7);
            if (z7 && this.f781h.hasFocus() && getVisibility() == 0) {
                this.f782j = true;
                if (SearchView.M(getContext())) {
                    b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        void setImeVisibility(boolean z7) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z7) {
                this.f782j = false;
                removeCallbacks(this.f783l);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (inputMethodManager.isActive(this)) {
                this.f782j = false;
                removeCallbacks(this.f783l);
                inputMethodManager.showSoftInput(this, 0);
            } else {
                this.f782j = true;
            }
        }

        void setSearchView(SearchView searchView) {
            this.f781h = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i8) {
            super.setThreshold(i8);
            this.f780g = i8;
        }
    }

    /* loaded from: classes.dex */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
            SearchView.this.Y(charSequence);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.f0();
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i0.a aVar = SearchView.this.f764k1;
            if (aVar instanceof s0) {
                aVar.b(null);
            }
        }
    }

    /* loaded from: classes.dex */
    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z7) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f759f1;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z7);
            }
        }
    }

    /* loaded from: classes.dex */
    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
            SearchView.this.B();
        }
    }

    /* loaded from: classes.dex */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.M0) {
                searchView.V();
            } else if (view == searchView.O0) {
                searchView.R();
            } else if (view == searchView.N0) {
                searchView.W();
            } else if (view == searchView.P0) {
                searchView.a0();
            } else if (view == searchView.H) {
                searchView.H();
            }
        }
    }

    /* loaded from: classes.dex */
    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i8, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f775v1 == null) {
                return false;
            }
            if (searchView.H.isPopupShowing() && SearchView.this.H.getListSelection() != -1) {
                return SearchView.this.X(view, i8, keyEvent);
            }
            if (SearchView.this.H.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i8 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.P(0, null, searchView2.H.getText().toString());
            return true;
        }
    }

    /* loaded from: classes.dex */
    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i8, KeyEvent keyEvent) {
            SearchView.this.W();
            return true;
        }
    }

    /* loaded from: classes.dex */
    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i8, long j8) {
            SearchView.this.S(i8, 0, null);
        }
    }

    /* loaded from: classes.dex */
    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i8, long j8) {
            SearchView.this.T(i8);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* loaded from: classes.dex */
    public interface k {
        boolean a();
    }

    /* loaded from: classes.dex */
    public interface l {
        boolean a(String str);

        boolean b(String str);
    }

    /* loaded from: classes.dex */
    public interface m {
        boolean a(int i8);

        boolean b(int i8);
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class n {

        /* renamed from: a  reason: collision with root package name */
        private Method f795a;

        /* renamed from: b  reason: collision with root package name */
        private Method f796b;

        /* renamed from: c  reason: collision with root package name */
        private Method f797c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        n() {
            this.f795a = null;
            this.f796b = null;
            this.f797c = null;
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f795a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f796b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f797c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f796b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f795a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f797c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class o extends j0.a {
        public static final Parcelable.Creator<o> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        boolean f798d;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<o> {
            a() {
            }

            /* renamed from: a */
            public o createFromParcel(Parcel parcel) {
                return new o(parcel, null);
            }

            /* renamed from: b */
            public o createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new o(parcel, classLoader);
            }

            /* renamed from: c */
            public o[] newArray(int i8) {
                return new o[i8];
            }
        }

        public o(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f798d = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        o(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f798d + "}";
        }

        @Override // j0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeValue(Boolean.valueOf(this.f798d));
        }
    }

    /* loaded from: classes.dex */
    private static class p extends TouchDelegate {

        /* renamed from: a  reason: collision with root package name */
        private final View f799a;

        /* renamed from: e  reason: collision with root package name */
        private final int f803e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f804f;

        /* renamed from: b  reason: collision with root package name */
        private final Rect f800b = new Rect();

        /* renamed from: d  reason: collision with root package name */
        private final Rect f802d = new Rect();

        /* renamed from: c  reason: collision with root package name */
        private final Rect f801c = new Rect();

        public p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f803e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            a(rect, rect2);
            this.f799a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f800b.set(rect);
            this.f802d.set(rect);
            Rect rect3 = this.f802d;
            int i8 = this.f803e;
            rect3.inset(-i8, -i8);
            this.f801c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z7;
            int i8;
            float f8;
            int x7 = (int) motionEvent.getX();
            int y7 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z8 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z8 = this.f804f;
                    if (z8 && !this.f802d.contains(x7, y7)) {
                        z8 = z8;
                        z7 = false;
                    }
                } else {
                    if (action == 3) {
                        z8 = this.f804f;
                        this.f804f = false;
                    }
                    z7 = true;
                    z8 = false;
                }
                z7 = true;
            } else {
                if (this.f800b.contains(x7, y7)) {
                    this.f804f = true;
                    z7 = true;
                }
                z7 = true;
                z8 = false;
            }
            if (!z8) {
                return false;
            }
            if (!z7 || this.f801c.contains(x7, y7)) {
                Rect rect = this.f801c;
                f8 = x7 - rect.left;
                i8 = y7 - rect.top;
            } else {
                f8 = this.f799a.getWidth() / 2;
                i8 = this.f799a.getHeight() / 2;
            }
            motionEvent.setLocation(f8, i8);
            return this.f799a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        G1 = Build.VERSION.SDK_INT < 29 ? new n() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, d.a.I_res_0x7f04034a);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.S0 = new Rect();
        this.T0 = new Rect();
        this.U0 = new int[2];
        this.V0 = new int[2];
        this.f777x1 = new b();
        this.f778y1 = new c();
        this.f779z1 = new WeakHashMap<>();
        f fVar = new f();
        this.A1 = fVar;
        this.B1 = new g();
        h hVar = new h();
        this.C1 = hVar;
        i iVar = new i();
        this.D1 = iVar;
        j jVar = new j();
        this.E1 = jVar;
        this.F1 = new a();
        int[] iArr = d.j.f5491f2;
        y0 v7 = y0.v(context, attributeSet, iArr, i8, 0);
        a0.r0(this, context, iArr, attributeSet, v7.r(), i8, 0);
        LayoutInflater.from(context).inflate(v7.n(d.j.f5541p2, d.g.r_res_0x7f0d0019), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(d.f.D_res_0x7f0a025c);
        this.H = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.Q = findViewById(d.f.z_res_0x7f0a0258);
        View findViewById = findViewById(d.f.C_res_0x7f0a025b);
        this.K0 = findViewById;
        View findViewById2 = findViewById(d.f.J_res_0x7f0a0299);
        this.L0 = findViewById2;
        ImageView imageView = (ImageView) findViewById(d.f.x_res_0x7f0a0256);
        this.M0 = imageView;
        ImageView imageView2 = (ImageView) findViewById(d.f.A_res_0x7f0a0259);
        this.N0 = imageView2;
        ImageView imageView3 = (ImageView) findViewById(d.f.y_res_0x7f0a0257);
        this.O0 = imageView3;
        ImageView imageView4 = (ImageView) findViewById(d.f.E_res_0x7f0a025d);
        this.P0 = imageView4;
        ImageView imageView5 = (ImageView) findViewById(d.f.B_res_0x7f0a025a);
        this.W0 = imageView5;
        a0.x0(findViewById, v7.g(d.j.f5546q2));
        a0.x0(findViewById2, v7.g(d.j.f5566u2));
        int i9 = d.j.f5561t2;
        imageView.setImageDrawable(v7.g(i9));
        imageView2.setImageDrawable(v7.g(d.j.f5531n2));
        imageView3.setImageDrawable(v7.g(d.j.f5516k2));
        imageView4.setImageDrawable(v7.g(d.j.f5576w2));
        imageView5.setImageDrawable(v7.g(i9));
        this.X0 = v7.g(d.j.f5556s2);
        b1.a(imageView, getResources().getString(d.h.l_res_0x7f120015));
        this.Y0 = v7.n(d.j.f5571v2, d.g.q_res_0x7f0d0018);
        this.Z0 = v7.n(d.j.f5521l2, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.F1);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.B1);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(v7.a(d.j.f5536o2, true));
        int f8 = v7.f(d.j.f5501h2, -1);
        if (f8 != -1) {
            setMaxWidth(f8);
        }
        this.f756c1 = v7.p(d.j.f5526m2);
        this.f766m1 = v7.p(d.j.f5551r2);
        int k8 = v7.k(d.j.f5511j2, -1);
        if (k8 != -1) {
            setImeOptions(k8);
        }
        int k9 = v7.k(d.j.f5506i2, -1);
        if (k9 != -1) {
            setInputType(k9);
        }
        setFocusable(v7.a(d.j.f5496g2, true));
        v7.w();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f754a1 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f755b1 = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.Q0 = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new e());
        }
        k0(this.f762i1);
        g0();
    }

    private Intent C(String str, Uri uri, String str2, String str3, int i8, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f772s1);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f776w1;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i8 != 0) {
            intent.putExtra("action_key", i8);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f775v1.getSearchActivity());
        return intent;
    }

    private Intent D(Cursor cursor, int i8, String str) {
        int i9;
        String o8;
        try {
            String o9 = s0.o(cursor, "suggest_intent_action");
            if (o9 == null) {
                o9 = this.f775v1.getSuggestIntentAction();
            }
            if (o9 == null) {
                o9 = "android.intent.action.SEARCH";
            }
            String o10 = s0.o(cursor, "suggest_intent_data");
            if (o10 == null) {
                o10 = this.f775v1.getSuggestIntentData();
            }
            if (!(o10 == null || (o8 = s0.o(cursor, "suggest_intent_data_id")) == null)) {
                o10 = o10 + "/" + Uri.encode(o8);
            }
            return C(o9, o10 == null ? null : Uri.parse(o10), s0.o(cursor, "suggest_intent_extra_data"), s0.o(cursor, "suggest_intent_query"), i8, str);
        } catch (RuntimeException e8) {
            try {
                i9 = cursor.getPosition();
            } catch (RuntimeException unused) {
                i9 = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + i9 + " returned exception.", e8);
            return null;
        }
    }

    private Intent E(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f776w1;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        int i8 = 1;
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String str = null;
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        if (searchableInfo.getVoiceMaxResults() != 0) {
            i8 = searchableInfo.getVoiceMaxResults();
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", i8);
        if (searchActivity != null) {
            str = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", str);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent F(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void G() {
        this.H.dismissDropDown();
    }

    private void I(View view, Rect rect) {
        view.getLocationInWindow(this.U0);
        getLocationInWindow(this.V0);
        int[] iArr = this.U0;
        int i8 = iArr[1];
        int[] iArr2 = this.V0;
        int i9 = i8 - iArr2[1];
        int i10 = iArr[0] - iArr2[0];
        rect.set(i10, i9, view.getWidth() + i10, view.getHeight() + i9);
    }

    private CharSequence J(CharSequence charSequence) {
        if (!this.f762i1 || this.X0 == null) {
            return charSequence;
        }
        int textSize = (int) (this.H.getTextSize() * 1.25d);
        this.X0.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.X0), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean K() {
        SearchableInfo searchableInfo = this.f775v1;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        Intent intent = null;
        if (this.f775v1.getVoiceSearchLaunchWebSearch()) {
            intent = this.f754a1;
        } else if (this.f775v1.getVoiceSearchLaunchRecognizer()) {
            intent = this.f755b1;
        }
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    static boolean M(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean N() {
        return (this.f765l1 || this.f770q1) && !L();
    }

    private void O(Intent intent) {
        if (intent != null) {
            try {
                getContext().startActivity(intent);
            } catch (RuntimeException e8) {
                Log.e("SearchView", "Failed launch activity: " + intent, e8);
            }
        }
    }

    private boolean Q(int i8, int i9, String str) {
        Cursor c8 = this.f764k1.c();
        if (c8 == null || !c8.moveToPosition(i8)) {
            return false;
        }
        O(D(c8, i9, str));
        return true;
    }

    private void b0() {
        post(this.f777x1);
    }

    private void c0(int i8) {
        CharSequence a8;
        Editable text = this.H.getText();
        Cursor c8 = this.f764k1.c();
        if (c8 != null) {
            if (!c8.moveToPosition(i8) || (a8 = this.f764k1.a(c8)) == null) {
                setQuery(text);
            } else {
                setQuery(a8);
            }
        }
    }

    private void e0() {
        boolean z7 = true;
        boolean z8 = !TextUtils.isEmpty(this.H.getText());
        int i8 = 0;
        if (!z8 && (!this.f762i1 || this.f773t1)) {
            z7 = false;
        }
        ImageView imageView = this.O0;
        if (!z7) {
            i8 = 8;
        }
        imageView.setVisibility(i8);
        Drawable drawable = this.O0.getDrawable();
        if (drawable != null) {
            drawable.setState(z8 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void g0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.H;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(J(queryHint));
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(d.d.g_res_0x7f070036);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(d.d.h_res_0x7f070037);
    }

    private void h0() {
        this.H.setThreshold(this.f775v1.getSuggestThreshold());
        this.H.setImeOptions(this.f775v1.getImeOptions());
        int inputType = this.f775v1.getInputType();
        int i8 = 1;
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f775v1.getSuggestAuthority() != null) {
                inputType = inputType | 65536 | 524288;
            }
        }
        this.H.setInputType(inputType);
        i0.a aVar = this.f764k1;
        if (aVar != null) {
            aVar.b(null);
        }
        if (this.f775v1.getSuggestAuthority() != null) {
            s0 s0Var = new s0(getContext(), this, this.f775v1, this.f779z1);
            this.f764k1 = s0Var;
            this.H.setAdapter(s0Var);
            s0 s0Var2 = (s0) this.f764k1;
            if (this.f767n1) {
                i8 = 2;
            }
            s0Var2.x(i8);
        }
    }

    private void i0() {
        this.L0.setVisibility((!N() || !(this.N0.getVisibility() == 0 || this.P0.getVisibility() == 0)) ? 8 : 0);
    }

    private void j0(boolean z7) {
        this.N0.setVisibility((!this.f765l1 || !N() || !hasFocus() || (!z7 && this.f770q1)) ? 8 : 0);
    }

    private void k0(boolean z7) {
        this.f763j1 = z7;
        int i8 = 0;
        int i9 = z7 ? 0 : 8;
        boolean z8 = !TextUtils.isEmpty(this.H.getText());
        this.M0.setVisibility(i9);
        j0(z8);
        this.Q.setVisibility(z7 ? 8 : 0);
        if (this.W0.getDrawable() == null || this.f762i1) {
            i8 = 8;
        }
        this.W0.setVisibility(i8);
        e0();
        l0(!z8);
        i0();
    }

    private void l0(boolean z7) {
        int i8 = 8;
        if (this.f770q1 && !L() && z7) {
            this.N0.setVisibility(8);
            i8 = 0;
        }
        this.P0.setVisibility(i8);
    }

    private void setQuery(CharSequence charSequence) {
        this.H.setText(charSequence);
        this.H.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    void B() {
        if (this.Q0.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.K0.getPaddingLeft();
            Rect rect = new Rect();
            boolean b8 = f1.b(this);
            int dimensionPixelSize = this.f762i1 ? resources.getDimensionPixelSize(d.d.e_res_0x7f070029) + resources.getDimensionPixelSize(d.d.f_res_0x7f07002a) : 0;
            this.H.getDropDownBackground().getPadding(rect);
            int i8 = rect.left;
            this.H.setDropDownHorizontalOffset(b8 ? -i8 : paddingLeft - (i8 + dimensionPixelSize));
            this.H.setDropDownWidth((((this.Q0.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    void H() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.H.refreshAutoCompleteResults();
            return;
        }
        n nVar = G1;
        nVar.b(this.H);
        nVar.a(this.H);
    }

    public boolean L() {
        return this.f763j1;
    }

    void P(int i8, String str, String str2) {
        getContext().startActivity(C("android.intent.action.SEARCH", null, null, str2, i8, str));
    }

    void R() {
        if (!TextUtils.isEmpty(this.H.getText())) {
            this.H.setText("");
            this.H.requestFocus();
            this.H.setImeVisibility(true);
        } else if (this.f762i1) {
            k kVar = this.f758e1;
            if (kVar == null || !kVar.a()) {
                clearFocus();
                k0(true);
            }
        }
    }

    boolean S(int i8, int i9, String str) {
        m mVar = this.f760g1;
        if (mVar != null && mVar.b(i8)) {
            return false;
        }
        Q(i8, 0, null);
        this.H.setImeVisibility(false);
        G();
        return true;
    }

    boolean T(int i8) {
        m mVar = this.f760g1;
        if (mVar != null && mVar.a(i8)) {
            return false;
        }
        c0(i8);
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void U(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void V() {
        k0(false);
        this.H.requestFocus();
        this.H.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f761h1;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void W() {
        Editable text = this.H.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            l lVar = this.f757d1;
            if (lVar == null || !lVar.b(text.toString())) {
                if (this.f775v1 != null) {
                    P(0, null, text.toString());
                }
                this.H.setImeVisibility(false);
                G();
            }
        }
    }

    boolean X(View view, int i8, KeyEvent keyEvent) {
        if (this.f775v1 != null && this.f764k1 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i8 == 66 || i8 == 84 || i8 == 61) {
                return S(this.H.getListSelection(), 0, null);
            }
            if (i8 == 21 || i8 == 22) {
                this.H.setSelection(i8 == 21 ? 0 : this.H.length());
                this.H.setListSelection(0);
                this.H.clearListSelection();
                this.H.b();
                return true;
            } else if (i8 == 19) {
                this.H.getListSelection();
                return false;
            }
        }
        return false;
    }

    void Y(CharSequence charSequence) {
        Editable text = this.H.getText();
        this.f772s1 = text;
        boolean z7 = !TextUtils.isEmpty(text);
        j0(z7);
        l0(!z7);
        e0();
        i0();
        if (this.f757d1 != null && !TextUtils.equals(charSequence, this.f771r1)) {
            this.f757d1.a(charSequence.toString());
        }
        this.f771r1 = charSequence.toString();
    }

    void Z() {
        k0(L());
        b0();
        if (this.H.hasFocus()) {
            H();
        }
    }

    void a0() {
        Intent E;
        SearchableInfo searchableInfo = this.f775v1;
        if (searchableInfo != null) {
            try {
                if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    E = F(this.f754a1, searchableInfo);
                } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                    E = E(this.f755b1, searchableInfo);
                } else {
                    return;
                }
                getContext().startActivity(E);
            } catch (ActivityNotFoundException unused) {
                Log.w("SearchView", "Could not find voice search activity");
            }
        }
    }

    @Override // i.c
    public void c() {
        if (!this.f773t1) {
            this.f773t1 = true;
            int imeOptions = this.H.getImeOptions();
            this.f774u1 = imeOptions;
            this.H.setImeOptions(imeOptions | 33554432);
            this.H.setText("");
            setIconified(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f768o1 = true;
        super.clearFocus();
        this.H.clearFocus();
        this.H.setImeVisibility(false);
        this.f768o1 = false;
    }

    public void d0(CharSequence charSequence, boolean z7) {
        this.H.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.H;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f772s1 = charSequence;
        }
        if (z7 && !TextUtils.isEmpty(charSequence)) {
            W();
        }
    }

    @Override // i.c
    public void f() {
        d0("", false);
        clearFocus();
        k0(true);
        this.H.setImeOptions(this.f774u1);
        this.f773t1 = false;
    }

    void f0() {
        int[] iArr = this.H.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.K0.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.L0.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.H.getImeOptions();
    }

    public int getInputType() {
        return this.H.getInputType();
    }

    public int getMaxWidth() {
        return this.f769p1;
    }

    public CharSequence getQuery() {
        return this.H.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f766m1;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f775v1;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f756c1 : getContext().getText(this.f775v1.getHintId());
    }

    /* INFO: Access modifiers changed from: package-private */
    public int getSuggestionCommitIconResId() {
        return this.Z0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int getSuggestionRowLayout() {
        return this.Y0;
    }

    public i0.a getSuggestionsAdapter() {
        return this.f764k1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f777x1);
        post(this.f778y1);
        super.onDetachedFromWindow();
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.k0, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        super.onLayout(z7, i8, i9, i10, i11);
        if (z7) {
            I(this.H, this.S0);
            Rect rect = this.T0;
            Rect rect2 = this.S0;
            rect.set(rect2.left, 0, rect2.right, i11 - i9);
            p pVar = this.R0;
            if (pVar == null) {
                p pVar2 = new p(this.T0, this.S0, this.H);
                this.R0 = pVar2;
                setTouchDelegate(pVar2);
                return;
            }
            pVar.a(this.T0, this.S0);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    /* WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        if (r0 <= 0) goto L_0x0039;
     */
    /* WARN: Removed duplicated region for block: B:21:0x0043  */
    /* WARN: Removed duplicated region for block: B:23:0x004b  */
    @Override // androidx.appcompat.widget.k0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r4, int r5) {
        /*
            r3 = this;
            boolean r0 = r3.L()
            if (r0 == 0) goto L_0x000a
            super.onMeasure(r4, r5)
            return
        L_0x000a:
            int r0 = android.view.View.MeasureSpec.getMode(r4)
            int r4 = android.view.View.MeasureSpec.getSize(r4)
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 == r1) goto L_0x002c
            if (r0 == 0) goto L_0x0022
            if (r0 == r2) goto L_0x001d
            goto L_0x0039
        L_0x001d:
            int r0 = r3.f769p1
            if (r0 <= 0) goto L_0x0039
            goto L_0x0030
        L_0x0022:
            int r4 = r3.f769p1
            if (r4 <= 0) goto L_0x0027
            goto L_0x0039
        L_0x0027:
            int r4 = r3.getPreferredWidth()
            goto L_0x0039
        L_0x002c:
            int r0 = r3.f769p1
            if (r0 <= 0) goto L_0x0031
        L_0x0030:
            goto L_0x0035
        L_0x0031:
            int r0 = r3.getPreferredWidth()
        L_0x0035:
            int r4 = java.lang.Math.min(r0, r4)
        L_0x0039:
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            if (r0 == r1) goto L_0x004b
            if (r0 == 0) goto L_0x0046
            goto L_0x0053
        L_0x0046:
            int r5 = r3.getPreferredHeight()
            goto L_0x0053
        L_0x004b:
            int r0 = r3.getPreferredHeight()
            int r5 = java.lang.Math.min(r0, r5)
        L_0x0053:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r2)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r2)
            super.onMeasure(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.onMeasure(int, int):void");
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof o)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        o oVar = (o) parcelable;
        super.onRestoreInstanceState(oVar.r());
        k0(oVar.f798d);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        o oVar = new o(super.onSaveInstanceState());
        oVar.f798d = L();
        return oVar;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z7) {
        super.onWindowFocusChanged(z7);
        b0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i8, Rect rect) {
        if (this.f768o1 || !isFocusable()) {
            return false;
        }
        if (L()) {
            return super.requestFocus(i8, rect);
        }
        boolean requestFocus = this.H.requestFocus(i8, rect);
        if (requestFocus) {
            k0(false);
        }
        return requestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f776w1 = bundle;
    }

    public void setIconified(boolean z7) {
        if (z7) {
            R();
        } else {
            V();
        }
    }

    public void setIconifiedByDefault(boolean z7) {
        if (this.f762i1 != z7) {
            this.f762i1 = z7;
            k0(z7);
            g0();
        }
    }

    public void setImeOptions(int i8) {
        this.H.setImeOptions(i8);
    }

    public void setInputType(int i8) {
        this.H.setInputType(i8);
    }

    public void setMaxWidth(int i8) {
        this.f769p1 = i8;
        requestLayout();
    }

    public void setOnCloseListener(k kVar) {
        this.f758e1 = kVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f759f1 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(l lVar) {
        this.f757d1 = lVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f761h1 = onClickListener;
    }

    public void setOnSuggestionListener(m mVar) {
        this.f760g1 = mVar;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f766m1 = charSequence;
        g0();
    }

    public void setQueryRefinementEnabled(boolean z7) {
        this.f767n1 = z7;
        i0.a aVar = this.f764k1;
        if (aVar instanceof s0) {
            ((s0) aVar).x(z7 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f775v1 = searchableInfo;
        if (searchableInfo != null) {
            h0();
            g0();
        }
        boolean K = K();
        this.f770q1 = K;
        if (K) {
            this.H.setPrivateImeOptions("nm");
        }
        k0(L());
    }

    public void setSubmitButtonEnabled(boolean z7) {
        this.f765l1 = z7;
        k0(L());
    }

    public void setSuggestionsAdapter(i0.a aVar) {
        this.f764k1 = aVar;
        this.H.setAdapter(aVar);
    }
}
