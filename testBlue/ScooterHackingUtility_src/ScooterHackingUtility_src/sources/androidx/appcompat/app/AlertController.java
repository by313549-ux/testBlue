package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.widget.k0;
import androidx.core.view.a0;
import androidx.core.widget.NestedScrollView;
import d.j;
import java.lang.ref.WeakReference;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class AlertController {
    NestedScrollView A;
    private Drawable C;
    private ImageView D;
    private TextView E;
    private TextView F;
    private View G;
    ListAdapter H;
    private int J;
    private int K;
    int L;
    int M;
    int N;
    int O;
    private boolean P;
    Handler R;

    /* renamed from: a  reason: collision with root package name */
    private final Context f271a;

    /* renamed from: b  reason: collision with root package name */
    final e.b f272b;

    /* renamed from: c  reason: collision with root package name */
    private final Window f273c;

    /* renamed from: d  reason: collision with root package name */
    private final int f274d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f275e;

    /* renamed from: f  reason: collision with root package name */
    private CharSequence f276f;

    /* renamed from: g  reason: collision with root package name */
    ListView f277g;

    /* renamed from: h  reason: collision with root package name */
    private View f278h;

    /* renamed from: i  reason: collision with root package name */
    private int f279i;

    /* renamed from: j  reason: collision with root package name */
    private int f280j;

    /* renamed from: k  reason: collision with root package name */
    private int f281k;

    /* renamed from: l  reason: collision with root package name */
    private int f282l;

    /* renamed from: m  reason: collision with root package name */
    private int f283m;

    /* renamed from: o  reason: collision with root package name */
    Button f285o;

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f286p;

    /* renamed from: q  reason: collision with root package name */
    Message f287q;

    /* renamed from: r  reason: collision with root package name */
    private Drawable f288r;

    /* renamed from: s  reason: collision with root package name */
    Button f289s;

    /* renamed from: t  reason: collision with root package name */
    private CharSequence f290t;

    /* renamed from: u  reason: collision with root package name */
    Message f291u;

    /* renamed from: v  reason: collision with root package name */
    private Drawable f292v;

    /* renamed from: w  reason: collision with root package name */
    Button f293w;

    /* renamed from: x  reason: collision with root package name */
    private CharSequence f294x;

    /* renamed from: y  reason: collision with root package name */
    Message f295y;

    /* renamed from: z  reason: collision with root package name */
    private Drawable f296z;

    /* renamed from: n  reason: collision with root package name */
    private boolean f284n = false;
    private int B = 0;
    int I = -1;
    private int Q = 0;
    private final View.OnClickListener S = new a();

    /* loaded from: classes.dex */
    public static class RecycleListView extends ListView {

        /* renamed from: a  reason: collision with root package name */
        private final int f297a;

        /* renamed from: c  reason: collision with root package name */
        private final int f298c;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f5476c2);
            this.f298c = obtainStyledAttributes.getDimensionPixelOffset(j.f5481d2, -1);
            this.f297a = obtainStyledAttributes.getDimensionPixelOffset(j.f5486e2, -1);
        }

        public void a(boolean z7, boolean z8) {
            if (!z8 || !z7) {
                setPadding(getPaddingLeft(), z7 ? getPaddingTop() : this.f297a, getPaddingRight(), z8 ? getPaddingBottom() : this.f298c);
            }
        }
    }

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            AlertController alertController = AlertController.this;
            Message obtain = ((view != alertController.f285o || (message2 = alertController.f287q) == null) && (view != alertController.f289s || (message2 = alertController.f291u) == null)) ? (view != alertController.f293w || (message = alertController.f295y) == null) ? null : Message.obtain(message) : Message.obtain(message2);
            if (obtain != null) {
                obtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.R.obtainMessage(1, alertController2.f272b).sendToTarget();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements NestedScrollView.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f300a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f301b;

        b(View view, View view2) {
            this.f300a = view;
            this.f301b = view2;
        }

        @Override // androidx.core.widget.NestedScrollView.b
        public void a(NestedScrollView nestedScrollView, int i8, int i9, int i10, int i11) {
            AlertController.g(nestedScrollView, this.f300a, this.f301b);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f303a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f304c;

        c(View view, View view2) {
            this.f303a = view;
            this.f304c = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.g(AlertController.this.A, this.f303a, this.f304c);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements AbsListView.OnScrollListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f306a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f307b;

        d(View view, View view2) {
            this.f306a = view;
            this.f307b = view2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i8, int i9, int i10) {
            AlertController.g(absListView, this.f306a, this.f307b);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i8) {
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f309a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f310c;

        e(View view, View view2) {
            this.f309a = view;
            this.f310c = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.g(AlertController.this.f277g, this.f309a, this.f310c);
        }
    }

    /* loaded from: classes.dex */
    public static class f {
        public int A;
        public int B;
        public int C;
        public int D;
        public boolean[] F;
        public boolean G;
        public boolean H;
        public DialogInterface.OnMultiChoiceClickListener J;
        public Cursor K;
        public String L;
        public String M;
        public AdapterView.OnItemSelectedListener N;
        public e O;

        /* renamed from: a  reason: collision with root package name */
        public final Context f312a;

        /* renamed from: b  reason: collision with root package name */
        public final LayoutInflater f313b;

        /* renamed from: d  reason: collision with root package name */
        public Drawable f315d;

        /* renamed from: f  reason: collision with root package name */
        public CharSequence f317f;

        /* renamed from: g  reason: collision with root package name */
        public View f318g;

        /* renamed from: h  reason: collision with root package name */
        public CharSequence f319h;

        /* renamed from: i  reason: collision with root package name */
        public CharSequence f320i;

        /* renamed from: j  reason: collision with root package name */
        public Drawable f321j;

        /* renamed from: k  reason: collision with root package name */
        public DialogInterface.OnClickListener f322k;

        /* renamed from: l  reason: collision with root package name */
        public CharSequence f323l;

        /* renamed from: m  reason: collision with root package name */
        public Drawable f324m;

        /* renamed from: n  reason: collision with root package name */
        public DialogInterface.OnClickListener f325n;

        /* renamed from: o  reason: collision with root package name */
        public CharSequence f326o;

        /* renamed from: p  reason: collision with root package name */
        public Drawable f327p;

        /* renamed from: q  reason: collision with root package name */
        public DialogInterface.OnClickListener f328q;

        /* renamed from: s  reason: collision with root package name */
        public DialogInterface.OnCancelListener f330s;

        /* renamed from: t  reason: collision with root package name */
        public DialogInterface.OnDismissListener f331t;

        /* renamed from: u  reason: collision with root package name */
        public DialogInterface.OnKeyListener f332u;

        /* renamed from: v  reason: collision with root package name */
        public CharSequence[] f333v;

        /* renamed from: w  reason: collision with root package name */
        public ListAdapter f334w;

        /* renamed from: x  reason: collision with root package name */
        public DialogInterface.OnClickListener f335x;

        /* renamed from: y  reason: collision with root package name */
        public int f336y;

        /* renamed from: z  reason: collision with root package name */
        public View f337z;

        /* renamed from: c  reason: collision with root package name */
        public int f314c = 0;

        /* renamed from: e  reason: collision with root package name */
        public int f316e = 0;
        public boolean E = false;
        public int I = -1;
        public boolean P = true;

        /* renamed from: r  reason: collision with root package name */
        public boolean f329r = true;

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a extends ArrayAdapter<CharSequence> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ RecycleListView f338a;

            /* WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i8, int i9, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i8, i9, charSequenceArr);
                this.f338a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i8, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i8, view, viewGroup);
                boolean[] zArr = f.this.F;
                if (zArr != null && zArr[i8]) {
                    this.f338a.setItemChecked(i8, true);
                }
                return view2;
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b extends CursorAdapter {

            /* renamed from: a  reason: collision with root package name */
            private final int f340a;

            /* renamed from: c  reason: collision with root package name */
            private final int f341c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ RecycleListView f342d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ AlertController f343e;

            /* WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Context context, Cursor cursor, boolean z7, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z7);
                this.f342d = recycleListView;
                this.f343e = alertController;
                Cursor cursor2 = getCursor();
                this.f340a = cursor2.getColumnIndexOrThrow(f.this.L);
                this.f341c = cursor2.getColumnIndexOrThrow(f.this.M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(16908308)).setText(cursor.getString(this.f340a));
                RecycleListView recycleListView = this.f342d;
                int position = cursor.getPosition();
                boolean z7 = true;
                if (cursor.getInt(this.f341c) != 1) {
                    z7 = false;
                }
                recycleListView.setItemChecked(position, z7);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return f.this.f313b.inflate(this.f343e.M, viewGroup, false);
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class c implements AdapterView.OnItemClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ AlertController f345a;

            c(AlertController alertController) {
                this.f345a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i8, long j8) {
                f.this.f335x.onClick(this.f345a.f272b, i8);
                if (!f.this.H) {
                    this.f345a.f272b.dismiss();
                }
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class d implements AdapterView.OnItemClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ RecycleListView f347a;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ AlertController f348c;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f347a = recycleListView;
                this.f348c = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i8, long j8) {
                boolean[] zArr = f.this.F;
                if (zArr != null) {
                    zArr[i8] = this.f347a.isItemChecked(i8);
                }
                f.this.J.onClick(this.f348c.f272b, i8, this.f347a.isItemChecked(i8));
            }
        }

        /* loaded from: classes.dex */
        public interface e {
            void a(ListView listView);
        }

        public f(Context context) {
            this.f312a = context;
            this.f313b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* WARN: Removed duplicated region for block: B:30:0x0093  */
        /* WARN: Removed duplicated region for block: B:33:0x009a  */
        /* WARN: Removed duplicated region for block: B:34:0x009e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void b(androidx.appcompat.app.AlertController r11) {
            /*
                r10 = this;
                android.view.LayoutInflater r0 = r10.f313b
                int r1 = r11.L
                r2 = 0
                android.view.View r0 = r0.inflate(r1, r2)
                androidx.appcompat.app.AlertController$RecycleListView r0 = (androidx.appcompat.app.AlertController.RecycleListView) r0
                boolean r1 = r10.G
                r8 = 1
                if (r1 == 0) goto L_0x0035
                android.database.Cursor r1 = r10.K
                if (r1 != 0) goto L_0x0026
                androidx.appcompat.app.AlertController$f$a r9 = new androidx.appcompat.app.AlertController$f$a
                android.content.Context r3 = r10.f312a
                int r4 = r11.M
                r5 = 16908308(0x1020014, float:2.3877285E-38)
                java.lang.CharSequence[] r6 = r10.f333v
                r1 = r9
                r2 = r10
                r7 = r0
                r1.<init>(r3, r4, r5, r6, r7)
                goto L_0x006b
            L_0x0026:
                androidx.appcompat.app.AlertController$f$b r9 = new androidx.appcompat.app.AlertController$f$b
                android.content.Context r3 = r10.f312a
                android.database.Cursor r4 = r10.K
                r5 = 0
                r1 = r9
                r2 = r10
                r6 = r0
                r7 = r11
                r1.<init>(r3, r4, r5, r6, r7)
                goto L_0x006b
            L_0x0035:
                boolean r1 = r10.H
                if (r1 == 0) goto L_0x003c
                int r1 = r11.N
                goto L_0x003e
            L_0x003c:
                int r1 = r11.O
            L_0x003e:
                r4 = r1
                android.database.Cursor r1 = r10.K
                r2 = 16908308(0x1020014, float:2.3877285E-38)
                if (r1 == 0) goto L_0x005d
                android.widget.SimpleCursorAdapter r9 = new android.widget.SimpleCursorAdapter
                android.content.Context r3 = r10.f312a
                android.database.Cursor r5 = r10.K
                java.lang.String[] r6 = new java.lang.String[r8]
                java.lang.String r1 = r10.L
                r7 = 0
                r6[r7] = r1
                int[] r1 = new int[r8]
                r1[r7] = r2
                r2 = r9
                r7 = r1
                r2.<init>(r3, r4, r5, r6, r7)
                goto L_0x006b
            L_0x005d:
                android.widget.ListAdapter r9 = r10.f334w
                if (r9 == 0) goto L_0x0062
                goto L_0x006b
            L_0x0062:
                androidx.appcompat.app.AlertController$h r9 = new androidx.appcompat.app.AlertController$h
                android.content.Context r1 = r10.f312a
                java.lang.CharSequence[] r3 = r10.f333v
                r9.<init>(r1, r4, r2, r3)
            L_0x006b:
                androidx.appcompat.app.AlertController$f$e r1 = r10.O
                if (r1 == 0) goto L_0x0072
                r1.a(r0)
            L_0x0072:
                r11.H = r9
                int r1 = r10.I
                r11.I = r1
                android.content.DialogInterface$OnClickListener r1 = r10.f335x
                if (r1 == 0) goto L_0x0085
                androidx.appcompat.app.AlertController$f$c r1 = new androidx.appcompat.app.AlertController$f$c
                r1.<init>(r11)
            L_0x0081:
                r0.setOnItemClickListener(r1)
                goto L_0x008f
            L_0x0085:
                android.content.DialogInterface$OnMultiChoiceClickListener r1 = r10.J
                if (r1 == 0) goto L_0x008f
                androidx.appcompat.app.AlertController$f$d r1 = new androidx.appcompat.app.AlertController$f$d
                r1.<init>(r0, r11)
                goto L_0x0081
            L_0x008f:
                android.widget.AdapterView$OnItemSelectedListener r1 = r10.N
                if (r1 == 0) goto L_0x0096
                r0.setOnItemSelectedListener(r1)
            L_0x0096:
                boolean r1 = r10.H
                if (r1 == 0) goto L_0x009e
                r0.setChoiceMode(r8)
                goto L_0x00a6
            L_0x009e:
                boolean r1 = r10.G
                if (r1 == 0) goto L_0x00a6
                r1 = 2
                r0.setChoiceMode(r1)
            L_0x00a6:
                r11.f277g = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AlertController.f.b(androidx.appcompat.app.AlertController):void");
        }

        public void a(AlertController alertController) {
            View view = this.f318g;
            if (view != null) {
                alertController.m(view);
            } else {
                CharSequence charSequence = this.f317f;
                if (charSequence != null) {
                    alertController.r(charSequence);
                }
                Drawable drawable = this.f315d;
                if (drawable != null) {
                    alertController.o(drawable);
                }
                int i8 = this.f314c;
                if (i8 != 0) {
                    alertController.n(i8);
                }
                int i9 = this.f316e;
                if (i9 != 0) {
                    alertController.n(alertController.d(i9));
                }
            }
            CharSequence charSequence2 = this.f319h;
            if (charSequence2 != null) {
                alertController.p(charSequence2);
            }
            CharSequence charSequence3 = this.f320i;
            if (!(charSequence3 == null && this.f321j == null)) {
                alertController.l(-1, charSequence3, this.f322k, null, this.f321j);
            }
            CharSequence charSequence4 = this.f323l;
            if (!(charSequence4 == null && this.f324m == null)) {
                alertController.l(-2, charSequence4, this.f325n, null, this.f324m);
            }
            CharSequence charSequence5 = this.f326o;
            if (!(charSequence5 == null && this.f327p == null)) {
                alertController.l(-3, charSequence5, this.f328q, null, this.f327p);
            }
            if (!(this.f333v == null && this.K == null && this.f334w == null)) {
                b(alertController);
            }
            View view2 = this.f337z;
            if (view2 == null) {
                int i10 = this.f336y;
                if (i10 != 0) {
                    alertController.s(i10);
                }
            } else if (this.E) {
                alertController.u(view2, this.A, this.B, this.C, this.D);
            } else {
                alertController.t(view2);
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class g extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<DialogInterface> f350a;

        public g(DialogInterface dialogInterface) {
            this.f350a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i8 = message.what;
            if (i8 == -3 || i8 == -2 || i8 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f350a.get(), message.what);
            } else if (i8 == 1) {
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class h extends ArrayAdapter<CharSequence> {
        public h(Context context, int i8, int i9, CharSequence[] charSequenceArr) {
            super(context, i8, i9, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i8) {
            return i8;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, e.b bVar, Window window) {
        this.f271a = context;
        this.f272b = bVar;
        this.f273c = window;
        this.R = new g(bVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, j.F, d.a.f5436n, 0);
        this.J = obtainStyledAttributes.getResourceId(j.G, 0);
        this.K = obtainStyledAttributes.getResourceId(j.I, 0);
        this.L = obtainStyledAttributes.getResourceId(j.K, 0);
        this.M = obtainStyledAttributes.getResourceId(j.L, 0);
        this.N = obtainStyledAttributes.getResourceId(j.N, 0);
        this.O = obtainStyledAttributes.getResourceId(j.J, 0);
        this.P = obtainStyledAttributes.getBoolean(j.M, true);
        this.f274d = obtainStyledAttributes.getDimensionPixelSize(j.H, 0);
        obtainStyledAttributes.recycle();
        bVar.d(1);
    }

    private static boolean A(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(d.a.m_res_0x7f040028, typedValue, true);
        return typedValue.data != 0;
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    static void g(View view, View view2, View view3) {
        int i8 = 0;
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            if (!view.canScrollVertically(1)) {
                i8 = 4;
            }
            view3.setVisibility(i8);
        }
    }

    private ViewGroup j(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int k() {
        int i8 = this.K;
        return (i8 != 0 && this.Q == 1) ? i8 : this.J;
    }

    private void q(ViewGroup viewGroup, View view, int i8, int i9) {
        View findViewById = this.f273c.findViewById(d.f.v_res_0x7f0a0250);
        View findViewById2 = this.f273c.findViewById(d.f.u_res_0x7f0a024f);
        if (Build.VERSION.SDK_INT >= 23) {
            a0.J0(view, i8, i9);
            if (findViewById != null) {
                viewGroup.removeView(findViewById);
            }
            if (findViewById2 == null) {
                return;
            }
        } else {
            if (findViewById != null && (i8 & 1) == 0) {
                viewGroup.removeView(findViewById);
                findViewById = null;
            }
            if (findViewById2 != null && (i8 & 2) == 0) {
                viewGroup.removeView(findViewById2);
                findViewById2 = null;
            }
            if (findViewById != null || findViewById2 != null) {
                if (this.f276f != null) {
                    this.A.setOnScrollChangeListener(new b(findViewById, findViewById2));
                    this.A.post(new c(findViewById, findViewById2));
                    return;
                }
                ListView listView = this.f277g;
                if (listView != null) {
                    listView.setOnScrollListener(new d(findViewById, findViewById2));
                    this.f277g.post(new e(findViewById, findViewById2));
                    return;
                }
                if (findViewById != null) {
                    viewGroup.removeView(findViewById);
                }
                if (findViewById2 == null) {
                    return;
                }
            } else {
                return;
            }
        }
        viewGroup.removeView(findViewById2);
    }

    private void v(ViewGroup viewGroup) {
        boolean z7;
        Button button;
        Button button2 = (Button) viewGroup.findViewById(16908313);
        this.f285o = button2;
        button2.setOnClickListener(this.S);
        boolean z8 = true;
        if (!TextUtils.isEmpty(this.f286p) || this.f288r != null) {
            this.f285o.setText(this.f286p);
            Drawable drawable = this.f288r;
            if (drawable != null) {
                int i8 = this.f274d;
                drawable.setBounds(0, 0, i8, i8);
                this.f285o.setCompoundDrawables(this.f288r, null, null, null);
            }
            this.f285o.setVisibility(0);
            z7 = true;
        } else {
            this.f285o.setVisibility(8);
            z7 = false;
        }
        Button button3 = (Button) viewGroup.findViewById(16908314);
        this.f289s = button3;
        button3.setOnClickListener(this.S);
        if (!TextUtils.isEmpty(this.f290t) || this.f292v != null) {
            this.f289s.setText(this.f290t);
            Drawable drawable2 = this.f292v;
            if (drawable2 != null) {
                int i9 = this.f274d;
                drawable2.setBounds(0, 0, i9, i9);
                this.f289s.setCompoundDrawables(this.f292v, null, null, null);
            }
            this.f289s.setVisibility(0);
            z7 |= true;
        } else {
            this.f289s.setVisibility(8);
        }
        Button button4 = (Button) viewGroup.findViewById(16908315);
        this.f293w = button4;
        button4.setOnClickListener(this.S);
        if (!TextUtils.isEmpty(this.f294x) || this.f296z != null) {
            this.f293w.setText(this.f294x);
            Drawable drawable3 = this.f296z;
            if (drawable3 != null) {
                int i10 = this.f274d;
                drawable3.setBounds(0, 0, i10, i10);
                this.f293w.setCompoundDrawables(this.f296z, null, null, null);
            }
            this.f293w.setVisibility(0);
            z7 |= true;
        } else {
            this.f293w.setVisibility(8);
        }
        if (A(this.f271a)) {
            if (z7) {
                button = this.f285o;
            } else if (z7) {
                button = this.f289s;
            } else if (z7) {
                button = this.f293w;
            }
            b(button);
        }
        if (!z7) {
            z8 = false;
        }
        if (!z8) {
            viewGroup.setVisibility(8);
        }
    }

    private void w(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f273c.findViewById(d.f.w_res_0x7f0a0251);
        this.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(16908299);
        this.F = textView;
        if (textView != null) {
            CharSequence charSequence = this.f276f;
            if (charSequence != null) {
                textView.setText(charSequence);
                return;
            }
            textView.setVisibility(8);
            this.A.removeView(this.F);
            if (this.f277g != null) {
                ViewGroup viewGroup2 = (ViewGroup) this.A.getParent();
                int indexOfChild = viewGroup2.indexOfChild(this.A);
                viewGroup2.removeViewAt(indexOfChild);
                viewGroup2.addView(this.f277g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                return;
            }
            viewGroup.setVisibility(8);
        }
    }

    private void x(ViewGroup viewGroup) {
        View view = this.f278h;
        boolean z7 = false;
        if (view == null) {
            view = this.f279i != 0 ? LayoutInflater.from(this.f271a).inflate(this.f279i, viewGroup, false) : null;
        }
        if (view != null) {
            z7 = true;
        }
        if (!z7 || !a(view)) {
            this.f273c.setFlags(131072, 131072);
        }
        if (z7) {
            FrameLayout frameLayout = (FrameLayout) this.f273c.findViewById(d.f.n_res_0x7f0a00da);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (this.f284n) {
                frameLayout.setPadding(this.f280j, this.f281k, this.f282l, this.f283m);
            }
            if (this.f277g != null) {
                ((LinearLayout.LayoutParams) ((k0.a) viewGroup.getLayoutParams())).weight = 0.0f;
                return;
            }
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void y(ViewGroup viewGroup) {
        if (this.G != null) {
            viewGroup.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f273c.findViewById(d.f.O_res_0x7f0a02ef).setVisibility(8);
            return;
        }
        this.D = (ImageView) this.f273c.findViewById(16908294);
        if (!(!TextUtils.isEmpty(this.f275e)) || !this.P) {
            this.f273c.findViewById(d.f.O_res_0x7f0a02ef).setVisibility(8);
            this.D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f273c.findViewById(d.f.j_res_0x7f0a0059);
        this.E = textView;
        textView.setText(this.f275e);
        int i8 = this.B;
        if (i8 != 0) {
            this.D.setImageResource(i8);
            return;
        }
        Drawable drawable = this.C;
        if (drawable != null) {
            this.D.setImageDrawable(drawable);
            return;
        }
        this.E.setPadding(this.D.getPaddingLeft(), this.D.getPaddingTop(), this.D.getPaddingRight(), this.D.getPaddingBottom());
        this.D.setVisibility(8);
    }

    private void z() {
        ListAdapter listAdapter;
        View findViewById;
        View findViewById2;
        View findViewById3 = this.f273c.findViewById(d.f.t_res_0x7f0a0219);
        int i8 = d.f.P_res_0x7f0a02f6;
        View findViewById4 = findViewById3.findViewById(i8);
        int i9 = d.f.m_res_0x7f0a00ca;
        View findViewById5 = findViewById3.findViewById(i9);
        int i10 = d.f.k_res_0x7f0a0092;
        View findViewById6 = findViewById3.findViewById(i10);
        ViewGroup viewGroup = (ViewGroup) findViewById3.findViewById(d.f.o_res_0x7f0a00db);
        x(viewGroup);
        View findViewById7 = viewGroup.findViewById(i8);
        View findViewById8 = viewGroup.findViewById(i9);
        View findViewById9 = viewGroup.findViewById(i10);
        ViewGroup j8 = j(findViewById7, findViewById4);
        ViewGroup j9 = j(findViewById8, findViewById5);
        ViewGroup j10 = j(findViewById9, findViewById6);
        w(j9);
        v(j10);
        y(j8);
        int i11 = 0;
        boolean z7 = viewGroup.getVisibility() != 8;
        boolean z8 = (j8 == null || j8.getVisibility() == 8) ? false : true;
        boolean z9 = (j10 == null || j10.getVisibility() == 8) ? false : true;
        if (!(z9 || j9 == null || (findViewById2 = j9.findViewById(d.f.K_res_0x7f0a02b8)) == null)) {
            findViewById2.setVisibility(0);
        }
        if (z8) {
            NestedScrollView nestedScrollView = this.A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View view = null;
            if (!(this.f276f == null && this.f277g == null)) {
                view = j8.findViewById(d.f.N_res_0x7f0a02e9);
            }
            if (view != null) {
                view.setVisibility(0);
            }
        } else if (!(j9 == null || (findViewById = j9.findViewById(d.f.L_res_0x7f0a02b9)) == null)) {
            findViewById.setVisibility(0);
        }
        ListView listView = this.f277g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z8, z9);
        }
        if (!z7) {
            View view2 = this.f277g;
            if (view2 == null) {
                view2 = this.A;
            }
            if (view2 != null) {
                if (z9) {
                    i11 = 2;
                }
                int i12 = z8 ? 1 : 0;
                char c8 = z8 ? 1 : 0;
                char c9 = z8 ? 1 : 0;
                q(j9, view2, i12 | i11, 3);
            }
        }
        ListView listView2 = this.f277g;
        if (listView2 != null && (listAdapter = this.H) != null) {
            listView2.setAdapter(listAdapter);
            int i13 = this.I;
            if (i13 > -1) {
                listView2.setItemChecked(i13, true);
                listView2.setSelection(i13);
            }
        }
    }

    public Button c(int i8) {
        if (i8 == -3) {
            return this.f293w;
        }
        if (i8 == -2) {
            return this.f289s;
        }
        if (i8 != -1) {
            return null;
        }
        return this.f285o;
    }

    public int d(int i8) {
        TypedValue typedValue = new TypedValue();
        this.f271a.getTheme().resolveAttribute(i8, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView e() {
        return this.f277g;
    }

    public void f() {
        this.f272b.setContentView(k());
        z();
    }

    public boolean h(int i8, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.q(keyEvent);
    }

    public boolean i(int i8, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.q(keyEvent);
    }

    public void l(int i8, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.R.obtainMessage(i8, onClickListener);
        }
        if (i8 == -3) {
            this.f294x = charSequence;
            this.f295y = message;
            this.f296z = drawable;
        } else if (i8 == -2) {
            this.f290t = charSequence;
            this.f291u = message;
            this.f292v = drawable;
        } else if (i8 == -1) {
            this.f286p = charSequence;
            this.f287q = message;
            this.f288r = drawable;
        } else {
            throw new IllegalArgumentException("Button does not exist");
        }
    }

    public void m(View view) {
        this.G = view;
    }

    public void n(int i8) {
        this.C = null;
        this.B = i8;
        ImageView imageView = this.D;
        if (imageView == null) {
            return;
        }
        if (i8 != 0) {
            imageView.setVisibility(0);
            this.D.setImageResource(this.B);
            return;
        }
        imageView.setVisibility(8);
    }

    public void o(Drawable drawable) {
        this.C = drawable;
        this.B = 0;
        ImageView imageView = this.D;
        if (imageView == null) {
            return;
        }
        if (drawable != null) {
            imageView.setVisibility(0);
            this.D.setImageDrawable(drawable);
            return;
        }
        imageView.setVisibility(8);
    }

    public void p(CharSequence charSequence) {
        this.f276f = charSequence;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void r(CharSequence charSequence) {
        this.f275e = charSequence;
        TextView textView = this.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void s(int i8) {
        this.f278h = null;
        this.f279i = i8;
        this.f284n = false;
    }

    public void t(View view) {
        this.f278h = view;
        this.f279i = 0;
        this.f284n = false;
    }

    public void u(View view, int i8, int i9, int i10, int i11) {
        this.f278h = view;
        this.f279i = 0;
        this.f284n = true;
        this.f280j = i8;
        this.f281k = i9;
        this.f282l = i10;
        this.f283m = i11;
    }
}
