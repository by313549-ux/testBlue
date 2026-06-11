package r;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import o.c;
import o.i;
import s.o;

/* loaded from: classes.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    private int f9550b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f9551c;

    /* renamed from: d  reason: collision with root package name */
    public final e f9552d;

    /* renamed from: e  reason: collision with root package name */
    public final b f9553e;

    /* renamed from: f  reason: collision with root package name */
    public d f9554f;

    /* renamed from: i  reason: collision with root package name */
    i f9557i;

    /* renamed from: a  reason: collision with root package name */
    private HashSet<d> f9549a = null;

    /* renamed from: g  reason: collision with root package name */
    public int f9555g = 0;

    /* renamed from: h  reason: collision with root package name */
    int f9556h = Integer.MIN_VALUE;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9558a;

        static {
            int[] iArr = new int[b.values().length];
            f9558a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9558a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9558a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9558a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9558a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9558a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9558a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9558a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9558a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, b bVar) {
        this.f9552d = eVar;
        this.f9553e = bVar;
    }

    public boolean a(d dVar, int i8, int i9, boolean z7) {
        if (dVar == null) {
            p();
            return true;
        } else if (!z7 && !o(dVar)) {
            return false;
        } else {
            this.f9554f = dVar;
            if (dVar.f9549a == null) {
                dVar.f9549a = new HashSet<>();
            }
            HashSet<d> hashSet = this.f9554f.f9549a;
            if (hashSet != null) {
                hashSet.add(this);
            }
            this.f9555g = i8;
            this.f9556h = i9;
            return true;
        }
    }

    public void b(int i8, ArrayList<o> arrayList, o oVar) {
        HashSet<d> hashSet = this.f9549a;
        if (hashSet != null) {
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                s.i.a(it.next().f9552d, i8, arrayList, oVar);
            }
        }
    }

    public HashSet<d> c() {
        return this.f9549a;
    }

    public int d() {
        if (!this.f9551c) {
            return 0;
        }
        return this.f9550b;
    }

    public int e() {
        d dVar;
        if (this.f9552d.T() == 8) {
            return 0;
        }
        return (this.f9556h == Integer.MIN_VALUE || (dVar = this.f9554f) == null || dVar.f9552d.T() != 8) ? this.f9555g : this.f9556h;
    }

    public final d f() {
        switch (a.f9558a[this.f9553e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f9552d.Q;
            case 3:
                return this.f9552d.O;
            case 4:
                return this.f9552d.R;
            case 5:
                return this.f9552d.P;
            default:
                throw new AssertionError(this.f9553e.name());
        }
    }

    public e g() {
        return this.f9552d;
    }

    public i h() {
        return this.f9557i;
    }

    public d i() {
        return this.f9554f;
    }

    public b j() {
        return this.f9553e;
    }

    public boolean k() {
        HashSet<d> hashSet = this.f9549a;
        if (hashSet == null) {
            return false;
        }
        Iterator<d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().f().n()) {
                return true;
            }
        }
        return false;
    }

    public boolean l() {
        HashSet<d> hashSet = this.f9549a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean m() {
        return this.f9551c;
    }

    public boolean n() {
        return this.f9554f != null;
    }

    public boolean o(d dVar) {
        boolean z7 = false;
        if (dVar == null) {
            return false;
        }
        b j8 = dVar.j();
        b bVar = this.f9553e;
        if (j8 == bVar) {
            return bVar != b.BASELINE || (dVar.g().X() && g().X());
        }
        switch (a.f9558a[bVar.ordinal()]) {
            case 1:
                return (j8 == b.BASELINE || j8 == b.CENTER_X || j8 == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z8 = j8 == b.LEFT || j8 == b.RIGHT;
                if (!(dVar.g() instanceof g)) {
                    return z8;
                }
                if (z8 || j8 == b.CENTER_X) {
                    z7 = true;
                }
                return z7;
            case 4:
            case 5:
                boolean z9 = j8 == b.TOP || j8 == b.BOTTOM;
                if (!(dVar.g() instanceof g)) {
                    return z9;
                }
                if (z9 || j8 == b.CENTER_Y) {
                    z7 = true;
                }
                return z7;
            case 6:
                return (j8 == b.LEFT || j8 == b.RIGHT) ? false : true;
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f9553e.name());
        }
    }

    public void p() {
        HashSet<d> hashSet;
        d dVar = this.f9554f;
        if (!(dVar == null || (hashSet = dVar.f9549a) == null)) {
            hashSet.remove(this);
            if (this.f9554f.f9549a.size() == 0) {
                this.f9554f.f9549a = null;
            }
        }
        this.f9549a = null;
        this.f9554f = null;
        this.f9555g = 0;
        this.f9556h = Integer.MIN_VALUE;
        this.f9551c = false;
        this.f9550b = 0;
    }

    public void q() {
        this.f9551c = false;
        this.f9550b = 0;
    }

    public void r(c cVar) {
        i iVar = this.f9557i;
        if (iVar == null) {
            this.f9557i = new i(i.a.UNRESTRICTED, null);
        } else {
            iVar.e();
        }
    }

    public void s(int i8) {
        this.f9550b = i8;
        this.f9551c = true;
    }

    public String toString() {
        return this.f9552d.r() + ":" + this.f9553e.toString();
    }
}
