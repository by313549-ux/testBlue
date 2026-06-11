package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.o;
import e0.e;
import e0.f;
import java.util.ArrayList;
import java.util.List;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a implements o.a {

    /* renamed from: a  reason: collision with root package name */
    private e<b> f3018a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<b> f3019b;

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<b> f3020c;

    /* renamed from: d  reason: collision with root package name */
    final AbstractC0042a f3021d;

    /* renamed from: e  reason: collision with root package name */
    Runnable f3022e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f3023f;

    /* renamed from: g  reason: collision with root package name */
    final o f3024g;

    /* renamed from: h  reason: collision with root package name */
    private int f3025h;

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0042a {
        void a(int i8, int i9);

        void b(b bVar);

        RecyclerView.e0 c(int i8);

        void d(int i8, int i9);

        void e(int i8, int i9);

        void f(b bVar);

        void g(int i8, int i9);

        void h(int i8, int i9, Object obj);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        int f3026a;

        /* renamed from: b  reason: collision with root package name */
        int f3027b;

        /* renamed from: c  reason: collision with root package name */
        Object f3028c;

        /* renamed from: d  reason: collision with root package name */
        int f3029d;

        b(int i8, int i9, int i10, Object obj) {
            this.f3026a = i8;
            this.f3027b = i9;
            this.f3029d = i10;
            this.f3028c = obj;
        }

        String a() {
            int i8 = this.f3026a;
            return i8 != 1 ? i8 != 2 ? i8 != 4 ? i8 != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i8 = this.f3026a;
            if (i8 != bVar.f3026a) {
                return false;
            }
            if (i8 == 8 && Math.abs(this.f3029d - this.f3027b) == 1 && this.f3029d == bVar.f3027b && this.f3027b == bVar.f3029d) {
                return true;
            }
            if (this.f3029d != bVar.f3029d || this.f3027b != bVar.f3027b) {
                return false;
            }
            Object obj2 = this.f3028c;
            Object obj3 = bVar.f3028c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f3026a * 31) + this.f3027b) * 31) + this.f3029d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f3027b + "c:" + this.f3029d + ",p:" + this.f3028c + "]";
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(AbstractC0042a aVar) {
        this(aVar, false);
    }

    a(AbstractC0042a aVar, boolean z7) {
        this.f3018a = new f(30);
        this.f3019b = new ArrayList<>();
        this.f3020c = new ArrayList<>();
        this.f3025h = 0;
        this.f3021d = aVar;
        this.f3023f = z7;
        this.f3024g = new o(this);
    }

    private void c(b bVar) {
        v(bVar);
    }

    private void d(b bVar) {
        v(bVar);
    }

    private void f(b bVar) {
        boolean z7;
        int i8 = bVar.f3027b;
        int i9 = bVar.f3029d + i8;
        char c8 = 65535;
        int i10 = i8;
        int i11 = 0;
        while (i10 < i9) {
            if (this.f3021d.c(i10) != null || h(i10)) {
                if (c8 == 0) {
                    k(b(2, i8, i11, null));
                    z7 = true;
                } else {
                    z7 = false;
                }
                c8 = 1;
            } else {
                if (c8 == 1) {
                    v(b(2, i8, i11, null));
                    z7 = true;
                } else {
                    z7 = false;
                }
                c8 = 0;
            }
            if (z7) {
                i10 -= i11;
                i9 -= i11;
                i11 = 1;
            } else {
                i11++;
            }
            i10++;
        }
        if (i11 != bVar.f3029d) {
            a(bVar);
            bVar = b(2, i8, i11, null);
        }
        if (c8 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private void g(b bVar) {
        int i8 = bVar.f3027b;
        int i9 = bVar.f3029d + i8;
        int i10 = i8;
        char c8 = 65535;
        int i11 = 0;
        while (i8 < i9) {
            if (this.f3021d.c(i8) != null || h(i8)) {
                if (c8 == 0) {
                    k(b(4, i10, i11, bVar.f3028c));
                    i10 = i8;
                    i11 = 0;
                }
                c8 = 1;
            } else {
                if (c8 == 1) {
                    v(b(4, i10, i11, bVar.f3028c));
                    i10 = i8;
                    i11 = 0;
                }
                c8 = 0;
            }
            i11++;
            i8++;
        }
        if (i11 != bVar.f3029d) {
            Object obj = bVar.f3028c;
            a(bVar);
            bVar = b(4, i10, i11, obj);
        }
        if (c8 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private boolean h(int i8) {
        int size = this.f3020c.size();
        for (int i9 = 0; i9 < size; i9++) {
            b bVar = this.f3020c.get(i9);
            int i10 = bVar.f3026a;
            if (i10 == 8) {
                if (n(bVar.f3029d, i9 + 1) == i8) {
                    return true;
                }
            } else if (i10 == 1) {
                int i11 = bVar.f3027b;
                int i12 = bVar.f3029d + i11;
                while (i11 < i12) {
                    if (n(i11, i9 + 1) == i8) {
                        return true;
                    }
                    i11++;
                }
                continue;
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i8;
        int i9 = bVar.f3026a;
        if (i9 == 1 || i9 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int z7 = z(bVar.f3027b, i9);
        int i10 = bVar.f3027b;
        int i11 = bVar.f3026a;
        if (i11 == 2) {
            i8 = 0;
        } else if (i11 == 4) {
            i8 = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + bVar);
        }
        int i12 = 1;
        for (int i13 = 1; i13 < bVar.f3029d; i13++) {
            int z8 = z(bVar.f3027b + (i8 * i13), bVar.f3026a);
            int i14 = bVar.f3026a;
            if (i14 == 2 ? z8 == z7 : i14 == 4 && z8 == z7 + 1) {
                i12++;
            } else {
                b b8 = b(i14, z7, i12, bVar.f3028c);
                l(b8, i10);
                a(b8);
                if (bVar.f3026a == 4) {
                    i10 += i12;
                }
                z7 = z8;
                i12 = 1;
            }
        }
        Object obj = bVar.f3028c;
        a(bVar);
        if (i12 > 0) {
            b b9 = b(bVar.f3026a, z7, i12, obj);
            l(b9, i10);
            a(b9);
        }
    }

    private void v(b bVar) {
        this.f3020c.add(bVar);
        int i8 = bVar.f3026a;
        if (i8 == 1) {
            this.f3021d.g(bVar.f3027b, bVar.f3029d);
        } else if (i8 == 2) {
            this.f3021d.e(bVar.f3027b, bVar.f3029d);
        } else if (i8 == 4) {
            this.f3021d.h(bVar.f3027b, bVar.f3029d, bVar.f3028c);
        } else if (i8 == 8) {
            this.f3021d.a(bVar.f3027b, bVar.f3029d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int z(int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        for (int size = this.f3020c.size() - 1; size >= 0; size--) {
            b bVar = this.f3020c.get(size);
            int i16 = bVar.f3026a;
            if (i16 == 8) {
                int i17 = bVar.f3027b;
                int i18 = bVar.f3029d;
                if (i17 < i18) {
                    i12 = i17;
                    i11 = i18;
                } else {
                    i11 = i17;
                    i12 = i18;
                }
                if (i8 < i12 || i8 > i11) {
                    if (i8 < i17) {
                        if (i9 == 1) {
                            bVar.f3027b = i17 + 1;
                            i13 = i18 + 1;
                        } else if (i9 == 2) {
                            bVar.f3027b = i17 - 1;
                            i13 = i18 - 1;
                        }
                        bVar.f3029d = i13;
                    }
                } else if (i12 == i17) {
                    if (i9 == 1) {
                        i15 = i18 + 1;
                    } else {
                        if (i9 == 2) {
                            i15 = i18 - 1;
                        }
                        i8++;
                    }
                    bVar.f3029d = i15;
                    i8++;
                } else {
                    if (i9 == 1) {
                        i14 = i17 + 1;
                    } else {
                        if (i9 == 2) {
                            i14 = i17 - 1;
                        }
                        i8--;
                    }
                    bVar.f3027b = i14;
                    i8--;
                }
            } else {
                int i19 = bVar.f3027b;
                if (i19 > i8) {
                    if (i9 == 1) {
                        i10 = i19 + 1;
                    } else if (i9 == 2) {
                        i10 = i19 - 1;
                    }
                    bVar.f3027b = i10;
                } else if (i16 == 1) {
                    i8 -= bVar.f3029d;
                } else if (i16 == 2) {
                    i8 += bVar.f3029d;
                }
            }
        }
        for (int size2 = this.f3020c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f3020c.get(size2);
            if (bVar2.f3026a == 8) {
                int i20 = bVar2.f3029d;
                if (i20 != bVar2.f3027b && i20 >= 0) {
                }
                this.f3020c.remove(size2);
                a(bVar2);
            } else {
                if (bVar2.f3029d > 0) {
                }
                this.f3020c.remove(size2);
                a(bVar2);
            }
        }
        return i8;
    }

    @Override // androidx.recyclerview.widget.o.a
    public void a(b bVar) {
        if (!this.f3023f) {
            bVar.f3028c = null;
            this.f3018a.a(bVar);
        }
    }

    @Override // androidx.recyclerview.widget.o.a
    public b b(int i8, int i9, int i10, Object obj) {
        b b8 = this.f3018a.b();
        if (b8 == null) {
            return new b(i8, i9, i10, obj);
        }
        b8.f3026a = i8;
        b8.f3027b = i9;
        b8.f3029d = i10;
        b8.f3028c = obj;
        return b8;
    }

    public int e(int i8) {
        int size = this.f3019b.size();
        for (int i9 = 0; i9 < size; i9++) {
            b bVar = this.f3019b.get(i9);
            int i10 = bVar.f3026a;
            if (i10 != 1) {
                if (i10 == 2) {
                    int i11 = bVar.f3027b;
                    if (i11 <= i8) {
                        int i12 = bVar.f3029d;
                        if (i11 + i12 > i8) {
                            return -1;
                        }
                        i8 -= i12;
                    } else {
                        continue;
                    }
                } else if (i10 == 8) {
                    int i13 = bVar.f3027b;
                    if (i13 == i8) {
                        i8 = bVar.f3029d;
                    } else {
                        if (i13 < i8) {
                            i8--;
                        }
                        if (bVar.f3029d <= i8) {
                            i8++;
                        }
                    }
                }
            } else if (bVar.f3027b <= i8) {
                i8 += bVar.f3029d;
            }
        }
        return i8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i() {
        int size = this.f3020c.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f3021d.b(this.f3020c.get(i8));
        }
        x(this.f3020c);
        this.f3025h = 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void j() {
        i();
        int size = this.f3019b.size();
        for (int i8 = 0; i8 < size; i8++) {
            b bVar = this.f3019b.get(i8);
            int i9 = bVar.f3026a;
            if (i9 == 1) {
                this.f3021d.b(bVar);
                this.f3021d.g(bVar.f3027b, bVar.f3029d);
            } else if (i9 == 2) {
                this.f3021d.b(bVar);
                this.f3021d.d(bVar.f3027b, bVar.f3029d);
            } else if (i9 == 4) {
                this.f3021d.b(bVar);
                this.f3021d.h(bVar.f3027b, bVar.f3029d, bVar.f3028c);
            } else if (i9 == 8) {
                this.f3021d.b(bVar);
                this.f3021d.a(bVar.f3027b, bVar.f3029d);
            }
            Runnable runnable = this.f3022e;
            if (runnable != null) {
                runnable.run();
            }
        }
        x(this.f3019b);
        this.f3025h = 0;
    }

    void l(b bVar, int i8) {
        this.f3021d.f(bVar);
        int i9 = bVar.f3026a;
        if (i9 == 2) {
            this.f3021d.d(i8, bVar.f3029d);
        } else if (i9 == 4) {
            this.f3021d.h(i8, bVar.f3029d, bVar.f3028c);
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public int m(int i8) {
        return n(i8, 0);
    }

    int n(int i8, int i9) {
        int size = this.f3020c.size();
        while (i9 < size) {
            b bVar = this.f3020c.get(i9);
            int i10 = bVar.f3026a;
            if (i10 == 8) {
                int i11 = bVar.f3027b;
                if (i11 == i8) {
                    i8 = bVar.f3029d;
                } else {
                    if (i11 < i8) {
                        i8--;
                    }
                    if (bVar.f3029d <= i8) {
                        i8++;
                    }
                }
            } else {
                int i12 = bVar.f3027b;
                if (i12 > i8) {
                    continue;
                } else if (i10 == 2) {
                    int i13 = bVar.f3029d;
                    if (i8 < i12 + i13) {
                        return -1;
                    }
                    i8 -= i13;
                } else if (i10 == 1) {
                    i8 += bVar.f3029d;
                }
            }
            i9++;
        }
        return i8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean o(int i8) {
        return (i8 & this.f3025h) != 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean p() {
        return this.f3019b.size() > 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean q() {
        return !this.f3020c.isEmpty() && !this.f3019b.isEmpty();
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean r(int i8, int i9, Object obj) {
        if (i9 < 1) {
            return false;
        }
        this.f3019b.add(b(4, i8, i9, obj));
        this.f3025h |= 4;
        return this.f3019b.size() == 1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean s(int i8, int i9) {
        if (i9 < 1) {
            return false;
        }
        this.f3019b.add(b(1, i8, i9, null));
        this.f3025h |= 1;
        return this.f3019b.size() == 1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean t(int i8, int i9, int i10) {
        if (i8 == i9) {
            return false;
        }
        if (i10 == 1) {
            this.f3019b.add(b(8, i8, i9, null));
            this.f3025h |= 8;
            return this.f3019b.size() == 1;
        }
        throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean u(int i8, int i9) {
        if (i9 < 1) {
            return false;
        }
        this.f3019b.add(b(2, i8, i9, null));
        this.f3025h |= 2;
        return this.f3019b.size() == 1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void w() {
        this.f3024g.b(this.f3019b);
        int size = this.f3019b.size();
        for (int i8 = 0; i8 < size; i8++) {
            b bVar = this.f3019b.get(i8);
            int i9 = bVar.f3026a;
            if (i9 == 1) {
                c(bVar);
            } else if (i9 == 2) {
                f(bVar);
            } else if (i9 == 4) {
                g(bVar);
            } else if (i9 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f3022e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f3019b.clear();
    }

    void x(List<b> list) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            a(list.get(i8));
        }
        list.clear();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void y() {
        x(this.f3019b);
        x(this.f3020c);
        this.f3025h = 0;
    }
}
