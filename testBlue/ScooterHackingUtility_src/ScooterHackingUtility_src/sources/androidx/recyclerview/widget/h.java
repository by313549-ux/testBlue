package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final Comparator<d> f3117a = new a();

    /* loaded from: classes.dex */
    class a implements Comparator<d> {
        a() {
        }

        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            return dVar.f3120a - dVar2.f3120a;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {
        public abstract boolean a(int i8, int i9);

        public abstract boolean b(int i8, int i9);

        public abstract Object c(int i8, int i9);

        public abstract int d();

        public abstract int e();
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f3118a;

        /* renamed from: b  reason: collision with root package name */
        private final int f3119b;

        c(int i8) {
            int[] iArr = new int[i8];
            this.f3118a = iArr;
            this.f3119b = iArr.length / 2;
        }

        int[] a() {
            return this.f3118a;
        }

        int b(int i8) {
            return this.f3118a[i8 + this.f3119b];
        }

        void c(int i8, int i9) {
            this.f3118a[i8 + this.f3119b] = i9;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f3120a;

        /* renamed from: b  reason: collision with root package name */
        public final int f3121b;

        /* renamed from: c  reason: collision with root package name */
        public final int f3122c;

        d(int i8, int i9, int i10) {
            this.f3120a = i8;
            this.f3121b = i9;
            this.f3122c = i10;
        }

        int a() {
            return this.f3120a + this.f3122c;
        }

        int b() {
            return this.f3121b + this.f3122c;
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final List<d> f3123a;

        /* renamed from: b  reason: collision with root package name */
        private final int[] f3124b;

        /* renamed from: c  reason: collision with root package name */
        private final int[] f3125c;

        /* renamed from: d  reason: collision with root package name */
        private final b f3126d;

        /* renamed from: e  reason: collision with root package name */
        private final int f3127e;

        /* renamed from: f  reason: collision with root package name */
        private final int f3128f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f3129g;

        e(b bVar, List<d> list, int[] iArr, int[] iArr2, boolean z7) {
            this.f3123a = list;
            this.f3124b = iArr;
            this.f3125c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f3126d = bVar;
            this.f3127e = bVar.e();
            this.f3128f = bVar.d();
            this.f3129g = z7;
            a();
            d();
        }

        private void a() {
            d dVar = this.f3123a.isEmpty() ? null : this.f3123a.get(0);
            if (!(dVar != null && dVar.f3120a == 0 && dVar.f3121b == 0)) {
                this.f3123a.add(0, new d(0, 0, 0));
            }
            this.f3123a.add(new d(this.f3127e, this.f3128f, 0));
        }

        private void c(int i8) {
            int size = this.f3123a.size();
            int i9 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                d dVar = this.f3123a.get(i10);
                while (i9 < dVar.f3121b) {
                    if (this.f3125c[i9] != 0 || !this.f3126d.b(i8, i9)) {
                        i9++;
                    } else {
                        int i11 = this.f3126d.a(i8, i9) ? 8 : 4;
                        this.f3124b[i8] = (i9 << 4) | i11;
                        this.f3125c[i9] = (i8 << 4) | i11;
                        return;
                    }
                }
                i9 = dVar.b();
            }
        }

        private void d() {
            for (d dVar : this.f3123a) {
                for (int i8 = 0; i8 < dVar.f3122c; i8++) {
                    int i9 = dVar.f3120a + i8;
                    int i10 = dVar.f3121b + i8;
                    int i11 = this.f3126d.a(i9, i10) ? 1 : 2;
                    this.f3124b[i9] = (i10 << 4) | i11;
                    this.f3125c[i10] = (i9 << 4) | i11;
                }
            }
            if (this.f3129g) {
                e();
            }
        }

        private void e() {
            int i8 = 0;
            for (d dVar : this.f3123a) {
                while (i8 < dVar.f3120a) {
                    if (this.f3124b[i8] == 0) {
                        c(i8);
                    }
                    i8++;
                }
                i8 = dVar.a();
            }
        }

        private static g f(Collection<g> collection, int i8, boolean z7) {
            g gVar;
            Iterator<g> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    gVar = null;
                    break;
                }
                gVar = it.next();
                if (gVar.f3130a == i8 && gVar.f3132c == z7) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g next = it.next();
                int i9 = next.f3131b;
                next.f3131b = z7 ? i9 - 1 : i9 + 1;
            }
            return gVar;
        }

        public void b(n nVar) {
            int i8;
            e eVar = nVar instanceof e ? (e) nVar : new e(nVar);
            int i9 = this.f3127e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i10 = this.f3127e;
            int i11 = this.f3128f;
            for (int size = this.f3123a.size() - 1; size >= 0; size--) {
                d dVar = this.f3123a.get(size);
                int a8 = dVar.a();
                int b8 = dVar.b();
                while (true) {
                    if (i10 > a8) {
                        i10--;
                        int i12 = this.f3124b[i10];
                        if ((i12 & 12) != 0) {
                            int i13 = i12 >> 4;
                            g f8 = f(arrayDeque, i13, false);
                            if (f8 != null) {
                                int i14 = (i9 - f8.f3131b) - 1;
                                eVar.c(i10, i14);
                                if ((i12 & 4) != 0) {
                                    eVar.d(i14, 1, this.f3126d.c(i10, i13));
                                }
                            } else {
                                arrayDeque.add(new g(i10, (i9 - i10) - 1, true));
                            }
                        } else {
                            eVar.a(i10, 1);
                            i9--;
                        }
                    }
                }
                while (i11 > b8) {
                    i11--;
                    int i15 = this.f3125c[i11];
                    if ((i15 & 12) != 0) {
                        int i16 = i15 >> 4;
                        g f9 = f(arrayDeque, i16, true);
                        if (f9 == null) {
                            arrayDeque.add(new g(i11, i9 - i10, false));
                        } else {
                            eVar.c((i9 - f9.f3131b) - 1, i10);
                            if ((i15 & 4) != 0) {
                                eVar.d(i10, 1, this.f3126d.c(i16, i11));
                            }
                        }
                    } else {
                        eVar.b(i10, 1);
                        i9++;
                    }
                }
                int i17 = dVar.f3120a;
                int i18 = dVar.f3121b;
                for (i8 = 0; i8 < dVar.f3122c; i8++) {
                    if ((this.f3124b[i17] & 15) == 2) {
                        eVar.d(i17, 1, this.f3126d.c(i17, i18));
                    }
                    i17++;
                    i18++;
                }
                i10 = dVar.f3120a;
                i11 = dVar.f3121b;
            }
            eVar.e();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class f<T> {
        public abstract boolean a(T t8, T t9);

        public abstract boolean b(T t8, T t9);

        public Object c(T t8, T t9) {
            return null;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        int f3130a;

        /* renamed from: b  reason: collision with root package name */
        int f3131b;

        /* renamed from: c  reason: collision with root package name */
        boolean f3132c;

        g(int i8, int i9, boolean z7) {
            this.f3130a = i8;
            this.f3131b = i9;
            this.f3132c = z7;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0045h {

        /* renamed from: a  reason: collision with root package name */
        int f3133a;

        /* renamed from: b  reason: collision with root package name */
        int f3134b;

        /* renamed from: c  reason: collision with root package name */
        int f3135c;

        /* renamed from: d  reason: collision with root package name */
        int f3136d;

        public C0045h() {
        }

        public C0045h(int i8, int i9, int i10, int i11) {
            this.f3133a = i8;
            this.f3134b = i9;
            this.f3135c = i10;
            this.f3136d = i11;
        }

        int a() {
            return this.f3136d - this.f3135c;
        }

        int b() {
            return this.f3134b - this.f3133a;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        public int f3137a;

        /* renamed from: b  reason: collision with root package name */
        public int f3138b;

        /* renamed from: c  reason: collision with root package name */
        public int f3139c;

        /* renamed from: d  reason: collision with root package name */
        public int f3140d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f3141e;

        i() {
        }

        int a() {
            return Math.min(this.f3139c - this.f3137a, this.f3140d - this.f3138b);
        }

        boolean b() {
            return this.f3140d - this.f3138b != this.f3139c - this.f3137a;
        }

        boolean c() {
            return this.f3140d - this.f3138b > this.f3139c - this.f3137a;
        }

        d d() {
            if (b()) {
                return this.f3141e ? new d(this.f3137a, this.f3138b, a()) : c() ? new d(this.f3137a, this.f3138b + 1, a()) : new d(this.f3137a + 1, this.f3138b, a());
            }
            int i8 = this.f3137a;
            return new d(i8, this.f3138b, this.f3139c - i8);
        }
    }

    private static i a(C0045h hVar, b bVar, c cVar, c cVar2, int i8) {
        int i9;
        int i10;
        int i11;
        boolean z7 = (hVar.b() - hVar.a()) % 2 == 0;
        int b8 = hVar.b() - hVar.a();
        int i12 = -i8;
        for (int i13 = i12; i13 <= i8; i13 += 2) {
            if (i13 == i12 || (i13 != i8 && cVar2.b(i13 + 1) < cVar2.b(i13 - 1))) {
                i10 = cVar2.b(i13 + 1);
                i9 = i10;
            } else {
                i10 = cVar2.b(i13 - 1);
                i9 = i10 - 1;
            }
            int i14 = hVar.f3136d - ((hVar.f3134b - i9) - i13);
            int i15 = (i8 == 0 || i9 != i10) ? i14 : i14 + 1;
            while (i9 > hVar.f3133a && i14 > hVar.f3135c && bVar.b(i9 - 1, i14 - 1)) {
                i9--;
                i14--;
            }
            cVar2.c(i13, i9);
            if (z7 && (i11 = b8 - i13) >= i12 && i11 <= i8 && cVar.b(i11) >= i9) {
                i iVar = new i();
                iVar.f3137a = i9;
                iVar.f3138b = i14;
                iVar.f3139c = i10;
                iVar.f3140d = i15;
                iVar.f3141e = true;
                return iVar;
            }
        }
        return null;
    }

    public static e b(b bVar) {
        return c(bVar, true);
    }

    public static e c(b bVar, boolean z7) {
        int e8 = bVar.e();
        int d8 = bVar.d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C0045h(0, e8, 0, d8));
        int i8 = ((((e8 + d8) + 1) / 2) * 2) + 1;
        c cVar = new c(i8);
        c cVar2 = new c(i8);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C0045h hVar = (C0045h) arrayList2.remove(arrayList2.size() - 1);
            i e9 = e(hVar, bVar, cVar, cVar2);
            if (e9 != null) {
                if (e9.a() > 0) {
                    arrayList.add(e9.d());
                }
                C0045h hVar2 = arrayList3.isEmpty() ? new C0045h() : (C0045h) arrayList3.remove(arrayList3.size() - 1);
                hVar2.f3133a = hVar.f3133a;
                hVar2.f3135c = hVar.f3135c;
                hVar2.f3134b = e9.f3137a;
                hVar2.f3136d = e9.f3138b;
                arrayList2.add(hVar2);
                hVar.f3134b = hVar.f3134b;
                hVar.f3136d = hVar.f3136d;
                hVar.f3133a = e9.f3139c;
                hVar.f3135c = e9.f3140d;
                arrayList2.add(hVar);
            } else {
                arrayList3.add(hVar);
            }
        }
        Collections.sort(arrayList, f3117a);
        return new e(bVar, arrayList, cVar.a(), cVar2.a(), z7);
    }

    private static i d(C0045h hVar, b bVar, c cVar, c cVar2, int i8) {
        int i9;
        int i10;
        int i11;
        boolean z7 = true;
        if (Math.abs(hVar.b() - hVar.a()) % 2 != 1) {
            z7 = false;
        }
        int b8 = hVar.b() - hVar.a();
        int i12 = -i8;
        for (int i13 = i12; i13 <= i8; i13 += 2) {
            if (i13 == i12 || (i13 != i8 && cVar.b(i13 + 1) > cVar.b(i13 - 1))) {
                i10 = cVar.b(i13 + 1);
                i9 = i10;
            } else {
                i10 = cVar.b(i13 - 1);
                i9 = i10 + 1;
            }
            int i14 = (hVar.f3135c + (i9 - hVar.f3133a)) - i13;
            int i15 = (i8 == 0 || i9 != i10) ? i14 : i14 - 1;
            while (i9 < hVar.f3134b && i14 < hVar.f3136d && bVar.b(i9, i14)) {
                i9++;
                i14++;
            }
            cVar.c(i13, i9);
            if (z7 && (i11 = b8 - i13) >= i12 + 1 && i11 <= i8 - 1 && cVar2.b(i11) <= i9) {
                i iVar = new i();
                iVar.f3137a = i10;
                iVar.f3138b = i15;
                iVar.f3139c = i9;
                iVar.f3140d = i14;
                iVar.f3141e = false;
                return iVar;
            }
        }
        return null;
    }

    private static i e(C0045h hVar, b bVar, c cVar, c cVar2) {
        if (hVar.b() >= 1 && hVar.a() >= 1) {
            int b8 = ((hVar.b() + hVar.a()) + 1) / 2;
            cVar.c(1, hVar.f3133a);
            cVar2.c(1, hVar.f3134b);
            for (int i8 = 0; i8 < b8; i8++) {
                i d8 = d(hVar, bVar, cVar, cVar2, i8);
                if (d8 != null) {
                    return d8;
                }
                i a8 = a(hVar, bVar, cVar, cVar2, i8);
                if (a8 != null) {
                    return a8;
                }
            }
        }
        return null;
    }
}
