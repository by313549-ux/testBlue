package i;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.y0;
import androidx.core.view.k;
import d.j;
import j.c;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class g extends MenuInflater {

    /* renamed from: e  reason: collision with root package name */
    static final Class<?>[] f6922e;

    /* renamed from: f  reason: collision with root package name */
    static final Class<?>[] f6923f;

    /* renamed from: a  reason: collision with root package name */
    final Object[] f6924a;

    /* renamed from: b  reason: collision with root package name */
    final Object[] f6925b;

    /* renamed from: c  reason: collision with root package name */
    Context f6926c;

    /* renamed from: d  reason: collision with root package name */
    private Object f6927d;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c  reason: collision with root package name */
        private static final Class<?>[] f6928c = {MenuItem.class};

        /* renamed from: a  reason: collision with root package name */
        private Object f6929a;

        /* renamed from: b  reason: collision with root package name */
        private Method f6930b;

        public a(Object obj, String str) {
            this.f6929a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f6930b = cls.getMethod(str, f6928c);
            } catch (Exception e8) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e8);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f6930b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f6930b.invoke(this.f6929a, menuItem)).booleanValue();
                }
                this.f6930b.invoke(this.f6929a, menuItem);
                return true;
            } catch (Exception e8) {
                throw new RuntimeException(e8);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b {
        androidx.core.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* renamed from: a  reason: collision with root package name */
        private Menu f6931a;

        /* renamed from: b  reason: collision with root package name */
        private int f6932b;

        /* renamed from: c  reason: collision with root package name */
        private int f6933c;

        /* renamed from: d  reason: collision with root package name */
        private int f6934d;

        /* renamed from: e  reason: collision with root package name */
        private int f6935e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f6936f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f6937g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f6938h;

        /* renamed from: i  reason: collision with root package name */
        private int f6939i;

        /* renamed from: j  reason: collision with root package name */
        private int f6940j;

        /* renamed from: k  reason: collision with root package name */
        private CharSequence f6941k;

        /* renamed from: l  reason: collision with root package name */
        private CharSequence f6942l;

        /* renamed from: m  reason: collision with root package name */
        private int f6943m;

        /* renamed from: n  reason: collision with root package name */
        private char f6944n;

        /* renamed from: o  reason: collision with root package name */
        private int f6945o;

        /* renamed from: p  reason: collision with root package name */
        private char f6946p;

        /* renamed from: q  reason: collision with root package name */
        private int f6947q;

        /* renamed from: r  reason: collision with root package name */
        private int f6948r;

        /* renamed from: s  reason: collision with root package name */
        private boolean f6949s;

        /* renamed from: t  reason: collision with root package name */
        private boolean f6950t;

        /* renamed from: u  reason: collision with root package name */
        private boolean f6951u;

        /* renamed from: v  reason: collision with root package name */
        private int f6952v;

        /* renamed from: w  reason: collision with root package name */
        private int f6953w;

        /* renamed from: x  reason: collision with root package name */
        private String f6954x;

        /* renamed from: y  reason: collision with root package name */
        private String f6955y;

        /* renamed from: z  reason: collision with root package name */
        private String f6956z;

        public b(Menu menu) {
            this.f6931a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private <T> T e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f6926c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e8) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e8);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z7 = false;
            menuItem.setChecked(this.f6949s).setVisible(this.f6950t).setEnabled(this.f6951u).setCheckable(this.f6948r >= 1).setTitleCondensed(this.f6942l).setIcon(this.f6943m);
            int i8 = this.f6952v;
            if (i8 >= 0) {
                menuItem.setShowAsAction(i8);
            }
            if (this.f6956z != null) {
                if (!g.this.f6926c.isRestricted()) {
                    menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f6956z));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            if (this.f6948r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof c) {
                    ((c) menuItem).h(true);
                }
            }
            String str = this.f6954x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f6922e, g.this.f6924a));
                z7 = true;
            }
            int i9 = this.f6953w;
            if (i9 > 0) {
                if (!z7) {
                    menuItem.setActionView(i9);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                k.a(menuItem, bVar);
            }
            k.c(menuItem, this.B);
            k.g(menuItem, this.C);
            k.b(menuItem, this.f6944n, this.f6945o);
            k.f(menuItem, this.f6946p, this.f6947q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                k.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                k.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f6938h = true;
            i(this.f6931a.add(this.f6932b, this.f6939i, this.f6940j, this.f6941k));
        }

        public SubMenu b() {
            this.f6938h = true;
            SubMenu addSubMenu = this.f6931a.addSubMenu(this.f6932b, this.f6939i, this.f6940j, this.f6941k);
            i(addSubMenu.getItem());
            return addSubMenu;
        }

        public boolean d() {
            return this.f6938h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = g.this.f6926c.obtainStyledAttributes(attributeSet, j.f5535o1);
            this.f6932b = obtainStyledAttributes.getResourceId(j.f5545q1, 0);
            this.f6933c = obtainStyledAttributes.getInt(j.f5555s1, 0);
            this.f6934d = obtainStyledAttributes.getInt(j.f5560t1, 0);
            this.f6935e = obtainStyledAttributes.getInt(j.f5565u1, 0);
            this.f6936f = obtainStyledAttributes.getBoolean(j.f5550r1, true);
            this.f6937g = obtainStyledAttributes.getBoolean(j.f5540p1, true);
            obtainStyledAttributes.recycle();
        }

        /* WARN: Multi-variable type inference failed */
        public void g(AttributeSet attributeSet) {
            y0 u8 = y0.u(g.this.f6926c, attributeSet, j.f5570v1);
            this.f6939i = u8.n(j.f5585y1, 0);
            this.f6940j = (u8.k(j.B1, this.f6933c) & (-65536)) | (u8.k(j.C1, this.f6934d) & 65535);
            this.f6941k = u8.p(j.D1);
            this.f6942l = u8.p(j.E1);
            this.f6943m = u8.n(j.f5575w1, 0);
            this.f6944n = c(u8.o(j.F1));
            this.f6945o = u8.k(j.M1, 4096);
            this.f6946p = c(u8.o(j.G1));
            this.f6947q = u8.k(j.Q1, 4096);
            int i8 = j.H1;
            this.f6948r = u8.s(i8) ? u8.a(i8, false) : this.f6935e ? 1 : 0;
            this.f6949s = u8.a(j.f5590z1, false);
            this.f6950t = u8.a(j.A1, this.f6936f);
            this.f6951u = u8.a(j.f5580x1, this.f6937g);
            this.f6952v = u8.k(j.R1, -1);
            this.f6956z = u8.o(j.I1);
            this.f6953w = u8.n(j.J1, 0);
            this.f6954x = u8.o(j.L1);
            String o8 = u8.o(j.K1);
            this.f6955y = o8;
            boolean z7 = o8 != null;
            if (z7 && this.f6953w == 0 && this.f6954x == null) {
                this.A = (androidx.core.view.b) e(o8, g.f6923f, g.this.f6925b);
            } else {
                if (z7) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = u8.p(j.N1);
            this.C = u8.p(j.S1);
            int i9 = j.P1;
            if (u8.s(i9)) {
                this.E = g0.d(u8.k(i9, -1), this.E);
            } else {
                this.E = null;
            }
            int i10 = j.O1;
            if (u8.s(i10)) {
                this.D = u8.c(i10);
            } else {
                this.D = null;
            }
            u8.w();
            this.f6938h = false;
        }

        public void h() {
            this.f6932b = 0;
            this.f6933c = 0;
            this.f6934d = 0;
            this.f6935e = 0;
            this.f6936f = true;
            this.f6937g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f6922e = clsArr;
        f6923f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f6926c = context;
        Object[] objArr = {context};
        this.f6924a = objArr;
        this.f6925b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType != 2) {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
            }
        }
        String str = null;
        boolean z7 = false;
        boolean z8 = false;
        while (!z7) {
            if (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3) {
                        String name2 = xmlPullParser.getName();
                        if (z8 && name2.equals(str)) {
                            str = null;
                            z8 = false;
                        } else if (name2.equals("group")) {
                            bVar.h();
                        } else if (name2.equals("item")) {
                            if (!bVar.d()) {
                                androidx.core.view.b bVar2 = bVar.A;
                                if (bVar2 == null || !bVar2.a()) {
                                    bVar.a();
                                } else {
                                    bVar.b();
                                }
                            }
                        } else if (name2.equals("menu")) {
                            z7 = true;
                        }
                    }
                } else if (!z8) {
                    String name3 = xmlPullParser.getName();
                    if (name3.equals("group")) {
                        bVar.f(attributeSet);
                    } else if (name3.equals("item")) {
                        bVar.g(attributeSet);
                    } else if (name3.equals("menu")) {
                        c(xmlPullParser, attributeSet, bVar.b());
                    } else {
                        str = name3;
                        z8 = true;
                    }
                }
                eventType = xmlPullParser.next();
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    Object b() {
        if (this.f6927d == null) {
            this.f6927d = a(this.f6926c);
        }
        return this.f6927d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i8, Menu menu) {
        if (!(menu instanceof z.a)) {
            super.inflate(i8, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f6926c.getResources().getLayout(i8);
                    c(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                } catch (XmlPullParserException e8) {
                    throw new InflateException("Error inflating menu XML", e8);
                }
            } catch (IOException e9) {
                throw new InflateException("Error inflating menu XML", e9);
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }
}
