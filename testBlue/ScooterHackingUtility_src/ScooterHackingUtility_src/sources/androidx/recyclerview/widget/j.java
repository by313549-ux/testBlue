package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: g  reason: collision with root package name */
    static final ThreadLocal<j> f3173g = new ThreadLocal<>();

    /* renamed from: h  reason: collision with root package name */
    static Comparator<c> f3174h = new a();

    /* renamed from: c  reason: collision with root package name */
    long f3176c;

    /* renamed from: d  reason: collision with root package name */
    long f3177d;

    /* renamed from: a  reason: collision with root package name */
    ArrayList<RecyclerView> f3175a = new ArrayList<>();

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<c> f3178e = new ArrayList<>();

    /* loaded from: classes.dex */
    class a implements Comparator<c> {
        a() {
        }

        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f3186d;
            if ((recyclerView == null) != (cVar2.f3186d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z7 = cVar.f3183a;
            if (z7 != cVar2.f3183a) {
                return z7 ? -1 : 1;
            }
            int i8 = cVar2.f3184b - cVar.f3184b;
            if (i8 != 0) {
                return i8;
            }
            int i9 = cVar.f3185c - cVar2.f3185c;
            if (i9 != 0) {
                return i9;
            }
            return 0;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @SuppressLint({"VisibleForTests"})
    /* loaded from: classes.dex */
    public static class b implements RecyclerView.p.c {

        /* renamed from: a  reason: collision with root package name */
        int f3179a;

        /* renamed from: b  reason: collision with root package name */
        int f3180b;

        /* renamed from: c  reason: collision with root package name */
        int[] f3181c;

        /* renamed from: d  reason: collision with root package name */
        int f3182d;

        @Override // androidx.recyclerview.widget.RecyclerView.p.c
        public void a(int i8, int i9) {
            if (i8 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            } else if (i9 >= 0) {
                int i10 = this.f3182d * 2;
                int[] iArr = this.f3181c;
                if (iArr == null) {
                    int[] iArr2 = new int[4];
                    this.f3181c = iArr2;
                    Arrays.fill(iArr2, -1);
                } else if (i10 >= iArr.length) {
                    int[] iArr3 = new int[i10 * 2];
                    this.f3181c = iArr3;
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                }
                int[] iArr4 = this.f3181c;
                iArr4[i10] = i8;
                iArr4[i10 + 1] = i9;
                this.f3182d++;
            } else {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        public void b() {
            int[] iArr = this.f3181c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3182d = 0;
        }

        void c(RecyclerView recyclerView, boolean z7) {
            this.f3182d = 0;
            int[] iArr = this.f3181c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.p pVar = recyclerView.f2845x;
            if (recyclerView.f2837q != null && pVar != null && pVar.u0()) {
                if (z7) {
                    if (!recyclerView.f2817e.p()) {
                        pVar.p(recyclerView.f2837q.g(), this);
                    }
                } else if (!recyclerView.m0()) {
                    pVar.o(this.f3179a, this.f3180b, recyclerView.f2848y1, this);
                }
                int i8 = this.f3182d;
                if (i8 > pVar.f2946m) {
                    pVar.f2946m = i8;
                    pVar.f2947n = z7;
                    recyclerView.f2813c.K();
                }
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        public boolean d(int i8) {
            if (this.f3181c != null) {
                int i9 = this.f3182d * 2;
                for (int i10 = 0; i10 < i9; i10 += 2) {
                    if (this.f3181c[i10] == i8) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i8, int i9) {
            this.f3179a = i8;
            this.f3180b = i9;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public boolean f3183a;

        /* renamed from: b  reason: collision with root package name */
        public int f3184b;

        /* renamed from: c  reason: collision with root package name */
        public int f3185c;

        /* renamed from: d  reason: collision with root package name */
        public RecyclerView f3186d;

        /* renamed from: e  reason: collision with root package name */
        public int f3187e;

        c() {
        }

        public void a() {
            this.f3183a = false;
            this.f3184b = 0;
            this.f3185c = 0;
            this.f3186d = null;
            this.f3187e = 0;
        }
    }

    private void b() {
        c cVar;
        int size = this.f3175a.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            RecyclerView recyclerView = this.f3175a.get(i9);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f2846x1.c(recyclerView, false);
                i8 += recyclerView.f2846x1.f3182d;
            }
        }
        this.f3178e.ensureCapacity(i8);
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView2 = this.f3175a.get(i11);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f2846x1;
                int abs = Math.abs(bVar.f3179a) + Math.abs(bVar.f3180b);
                for (int i12 = 0; i12 < bVar.f3182d * 2; i12 += 2) {
                    if (i10 >= this.f3178e.size()) {
                        cVar = new c();
                        this.f3178e.add(cVar);
                    } else {
                        cVar = this.f3178e.get(i10);
                    }
                    int[] iArr = bVar.f3181c;
                    int i13 = iArr[i12 + 1];
                    cVar.f3183a = i13 <= abs;
                    cVar.f3184b = abs;
                    cVar.f3185c = i13;
                    cVar.f3186d = recyclerView2;
                    cVar.f3187e = iArr[i12];
                    i10++;
                }
            }
        }
        Collections.sort(this.f3178e, f3174h);
    }

    private void c(c cVar, long j8) {
        RecyclerView.e0 i8 = i(cVar.f3186d, cVar.f3187e, cVar.f3183a ? Long.MAX_VALUE : j8);
        if (i8 != null && i8.f2896b != null && i8.u() && !i8.v()) {
            h(i8.f2896b.get(), j8);
        }
    }

    private void d(long j8) {
        for (int i8 = 0; i8 < this.f3178e.size(); i8++) {
            c cVar = this.f3178e.get(i8);
            if (cVar.f3186d != null) {
                c(cVar, j8);
                cVar.a();
            } else {
                return;
            }
        }
    }

    static boolean e(RecyclerView recyclerView, int i8) {
        int j8 = recyclerView.f2820g.j();
        for (int i9 = 0; i9 < j8; i9++) {
            RecyclerView.e0 g02 = RecyclerView.g0(recyclerView.f2820g.i(i9));
            if (g02.f2897c == i8 && !g02.v()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j8) {
        if (recyclerView != null) {
            if (recyclerView.X0 && recyclerView.f2820g.j() != 0) {
                recyclerView.V0();
            }
            b bVar = recyclerView.f2846x1;
            bVar.c(recyclerView, true);
            if (bVar.f3182d != 0) {
                try {
                    b0.c.a("RV Nested Prefetch");
                    recyclerView.f2848y1.f(recyclerView.f2837q);
                    for (int i8 = 0; i8 < bVar.f3182d * 2; i8 += 2) {
                        i(recyclerView, bVar.f3181c[i8], j8);
                    }
                } finally {
                    b0.c.b();
                }
            }
        }
    }

    private RecyclerView.e0 i(RecyclerView recyclerView, int i8, long j8) {
        if (e(recyclerView, i8)) {
            return null;
        }
        RecyclerView.w wVar = recyclerView.f2813c;
        try {
            recyclerView.H0();
            RecyclerView.e0 I = wVar.I(i8, false, j8);
            if (I != null) {
                if (!I.u() || I.v()) {
                    wVar.a(I, false);
                } else {
                    wVar.B(I.f2895a);
                }
            }
            return I;
        } finally {
            recyclerView.J0(false);
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f3175a.add(recyclerView);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void f(RecyclerView recyclerView, int i8, int i9) {
        if (recyclerView.isAttachedToWindow() && this.f3176c == 0) {
            this.f3176c = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f2846x1.e(i8, i9);
    }

    void g(long j8) {
        b();
        d(j8);
    }

    public void j(RecyclerView recyclerView) {
        this.f3175a.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            b0.c.a("RV Prefetch");
            if (!this.f3175a.isEmpty()) {
                int size = this.f3175a.size();
                long j8 = 0;
                for (int i8 = 0; i8 < size; i8++) {
                    RecyclerView recyclerView = this.f3175a.get(i8);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j8 = Math.max(recyclerView.getDrawingTime(), j8);
                    }
                }
                if (j8 != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(j8) + this.f3177d);
                }
            }
        } finally {
            this.f3176c = 0L;
            b0.c.b();
        }
    }
}
