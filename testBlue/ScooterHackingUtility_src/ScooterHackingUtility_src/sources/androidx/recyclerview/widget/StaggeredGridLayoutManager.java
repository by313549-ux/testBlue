package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.p implements RecyclerView.a0.b {
    private BitSet B;
    private boolean G;
    private boolean H;
    private e I;
    private int J;
    private int[] O;

    /* renamed from: t  reason: collision with root package name */
    f[] f2979t;

    /* renamed from: u  reason: collision with root package name */
    p f2980u;

    /* renamed from: v  reason: collision with root package name */
    p f2981v;

    /* renamed from: w  reason: collision with root package name */
    private int f2982w;

    /* renamed from: x  reason: collision with root package name */
    private int f2983x;

    /* renamed from: s  reason: collision with root package name */
    private int f2978s = -1;

    /* renamed from: z  reason: collision with root package name */
    boolean f2985z = false;
    boolean A = false;
    int C = -1;
    int D = Integer.MIN_VALUE;
    d E = new d();
    private int F = 2;
    private final Rect K = new Rect();
    private final b L = new b();
    private boolean M = false;
    private boolean N = true;
    private final Runnable P = new a();

    /* renamed from: y  reason: collision with root package name */
    private final k f2984y = new k();

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.S1();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        int f2987a;

        /* renamed from: b  reason: collision with root package name */
        int f2988b;

        /* renamed from: c  reason: collision with root package name */
        boolean f2989c;

        /* renamed from: d  reason: collision with root package name */
        boolean f2990d;

        /* renamed from: e  reason: collision with root package name */
        boolean f2991e;

        /* renamed from: f  reason: collision with root package name */
        int[] f2992f;

        b() {
            c();
        }

        void a() {
            this.f2988b = this.f2989c ? StaggeredGridLayoutManager.this.f2980u.i() : StaggeredGridLayoutManager.this.f2980u.m();
        }

        void b(int i8) {
            this.f2988b = this.f2989c ? StaggeredGridLayoutManager.this.f2980u.i() - i8 : StaggeredGridLayoutManager.this.f2980u.m() + i8;
        }

        void c() {
            this.f2987a = -1;
            this.f2988b = Integer.MIN_VALUE;
            this.f2989c = false;
            this.f2990d = false;
            this.f2991e = false;
            int[] iArr = this.f2992f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f2992f;
            if (iArr == null || iArr.length < length) {
                this.f2992f = new int[StaggeredGridLayoutManager.this.f2979t.length];
            }
            for (int i8 = 0; i8 < length; i8++) {
                this.f2992f[i8] = fVarArr[i8].p(Integer.MIN_VALUE);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c extends RecyclerView.q {

        /* renamed from: e  reason: collision with root package name */
        f f2994e;

        /* renamed from: f  reason: collision with root package name */
        boolean f2995f;

        public c(int i8, int i9) {
            super(i8, i9);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public boolean e() {
            return this.f2995f;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        int[] f2996a;

        /* renamed from: b  reason: collision with root package name */
        List<a> f2997b;

        /* INFO: Access modifiers changed from: package-private */
        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes.dex */
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0041a();

            /* renamed from: a  reason: collision with root package name */
            int f2998a;

            /* renamed from: c  reason: collision with root package name */
            int f2999c;

            /* renamed from: d  reason: collision with root package name */
            int[] f3000d;

            /* renamed from: e  reason: collision with root package name */
            boolean f3001e;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0041a implements Parcelable.Creator<a> {
                C0041a() {
                }

                /* renamed from: a */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                /* renamed from: b */
                public a[] newArray(int i8) {
                    return new a[i8];
                }
            }

            a() {
            }

            a(Parcel parcel) {
                this.f2998a = parcel.readInt();
                this.f2999c = parcel.readInt();
                this.f3001e = parcel.readInt() != 1 ? false : true;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f3000d = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            int r(int i8) {
                int[] iArr = this.f3000d;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i8];
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f2998a + ", mGapDir=" + this.f2999c + ", mHasUnwantedGapAfter=" + this.f3001e + ", mGapPerSpan=" + Arrays.toString(this.f3000d) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i8) {
                parcel.writeInt(this.f2998a);
                parcel.writeInt(this.f2999c);
                parcel.writeInt(this.f3001e ? 1 : 0);
                int[] iArr = this.f3000d;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.f3000d);
            }
        }

        d() {
        }

        private int i(int i8) {
            if (this.f2997b == null) {
                return -1;
            }
            a f8 = f(i8);
            if (f8 != null) {
                this.f2997b.remove(f8);
            }
            int size = this.f2997b.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    i9 = -1;
                    break;
                } else if (this.f2997b.get(i9).f2998a >= i8) {
                    break;
                } else {
                    i9++;
                }
            }
            if (i9 == -1) {
                return -1;
            }
            this.f2997b.remove(i9);
            return this.f2997b.get(i9).f2998a;
        }

        private void l(int i8, int i9) {
            List<a> list = this.f2997b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    a aVar = this.f2997b.get(size);
                    int i10 = aVar.f2998a;
                    if (i10 >= i8) {
                        aVar.f2998a = i10 + i9;
                    }
                }
            }
        }

        private void m(int i8, int i9) {
            List<a> list = this.f2997b;
            if (list != null) {
                int i10 = i8 + i9;
                for (int size = list.size() - 1; size >= 0; size--) {
                    a aVar = this.f2997b.get(size);
                    int i11 = aVar.f2998a;
                    if (i11 >= i8) {
                        if (i11 < i10) {
                            this.f2997b.remove(size);
                        } else {
                            aVar.f2998a = i11 - i9;
                        }
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f2997b == null) {
                this.f2997b = new ArrayList();
            }
            int size = this.f2997b.size();
            for (int i8 = 0; i8 < size; i8++) {
                a aVar2 = this.f2997b.get(i8);
                if (aVar2.f2998a == aVar.f2998a) {
                    this.f2997b.remove(i8);
                }
                if (aVar2.f2998a >= aVar.f2998a) {
                    this.f2997b.add(i8, aVar);
                    return;
                }
            }
            this.f2997b.add(aVar);
        }

        void b() {
            int[] iArr = this.f2996a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f2997b = null;
        }

        void c(int i8) {
            int[] iArr = this.f2996a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i8, 10) + 1];
                this.f2996a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i8 >= iArr.length) {
                int[] iArr3 = new int[o(i8)];
                this.f2996a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f2996a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i8) {
            List<a> list = this.f2997b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f2997b.get(size).f2998a >= i8) {
                        this.f2997b.remove(size);
                    }
                }
            }
            return h(i8);
        }

        public a e(int i8, int i9, int i10, boolean z7) {
            List<a> list = this.f2997b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                a aVar = this.f2997b.get(i11);
                int i12 = aVar.f2998a;
                if (i12 >= i9) {
                    return null;
                }
                if (i12 >= i8 && (i10 == 0 || aVar.f2999c == i10 || (z7 && aVar.f3001e))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i8) {
            List<a> list = this.f2997b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f2997b.get(size);
                if (aVar.f2998a == i8) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i8) {
            int[] iArr = this.f2996a;
            if (iArr == null || i8 >= iArr.length) {
                return -1;
            }
            return iArr[i8];
        }

        int h(int i8) {
            int[] iArr = this.f2996a;
            if (iArr == null || i8 >= iArr.length) {
                return -1;
            }
            int i9 = i(i8);
            if (i9 == -1) {
                int[] iArr2 = this.f2996a;
                Arrays.fill(iArr2, i8, iArr2.length, -1);
                return this.f2996a.length;
            }
            int min = Math.min(i9 + 1, this.f2996a.length);
            Arrays.fill(this.f2996a, i8, min, -1);
            return min;
        }

        void j(int i8, int i9) {
            int[] iArr = this.f2996a;
            if (iArr != null && i8 < iArr.length) {
                int i10 = i8 + i9;
                c(i10);
                int[] iArr2 = this.f2996a;
                System.arraycopy(iArr2, i8, iArr2, i10, (iArr2.length - i8) - i9);
                Arrays.fill(this.f2996a, i8, i10, -1);
                l(i8, i9);
            }
        }

        void k(int i8, int i9) {
            int[] iArr = this.f2996a;
            if (iArr != null && i8 < iArr.length) {
                int i10 = i8 + i9;
                c(i10);
                int[] iArr2 = this.f2996a;
                System.arraycopy(iArr2, i10, iArr2, i8, (iArr2.length - i8) - i9);
                int[] iArr3 = this.f2996a;
                Arrays.fill(iArr3, iArr3.length - i9, iArr3.length, -1);
                m(i8, i9);
            }
        }

        void n(int i8, f fVar) {
            c(i8);
            this.f2996a[i8] = fVar.f3016e;
        }

        int o(int i8) {
            int length = this.f2996a.length;
            while (length <= i8) {
                length *= 2;
            }
            return length;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f3002a;

        /* renamed from: c  reason: collision with root package name */
        int f3003c;

        /* renamed from: d  reason: collision with root package name */
        int f3004d;

        /* renamed from: e  reason: collision with root package name */
        int[] f3005e;

        /* renamed from: g  reason: collision with root package name */
        int f3006g;

        /* renamed from: h  reason: collision with root package name */
        int[] f3007h;

        /* renamed from: j  reason: collision with root package name */
        List<d.a> f3008j;

        /* renamed from: l  reason: collision with root package name */
        boolean f3009l;

        /* renamed from: m  reason: collision with root package name */
        boolean f3010m;

        /* renamed from: n  reason: collision with root package name */
        boolean f3011n;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<e> {
            a() {
            }

            /* renamed from: a */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            /* renamed from: b */
            public e[] newArray(int i8) {
                return new e[i8];
            }
        }

        public e() {
        }

        e(Parcel parcel) {
            this.f3002a = parcel.readInt();
            this.f3003c = parcel.readInt();
            int readInt = parcel.readInt();
            this.f3004d = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f3005e = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f3006g = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f3007h = iArr2;
                parcel.readIntArray(iArr2);
            }
            boolean z7 = false;
            this.f3009l = parcel.readInt() == 1;
            this.f3010m = parcel.readInt() == 1;
            this.f3011n = parcel.readInt() == 1 ? true : z7;
            this.f3008j = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f3004d = eVar.f3004d;
            this.f3002a = eVar.f3002a;
            this.f3003c = eVar.f3003c;
            this.f3005e = eVar.f3005e;
            this.f3006g = eVar.f3006g;
            this.f3007h = eVar.f3007h;
            this.f3009l = eVar.f3009l;
            this.f3010m = eVar.f3010m;
            this.f3011n = eVar.f3011n;
            this.f3008j = eVar.f3008j;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        void r() {
            this.f3005e = null;
            this.f3004d = 0;
            this.f3002a = -1;
            this.f3003c = -1;
        }

        void s() {
            this.f3005e = null;
            this.f3004d = 0;
            this.f3006g = 0;
            this.f3007h = null;
            this.f3008j = null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeInt(this.f3002a);
            parcel.writeInt(this.f3003c);
            parcel.writeInt(this.f3004d);
            if (this.f3004d > 0) {
                parcel.writeIntArray(this.f3005e);
            }
            parcel.writeInt(this.f3006g);
            if (this.f3006g > 0) {
                parcel.writeIntArray(this.f3007h);
            }
            parcel.writeInt(this.f3009l ? 1 : 0);
            parcel.writeInt(this.f3010m ? 1 : 0);
            parcel.writeInt(this.f3011n ? 1 : 0);
            parcel.writeList(this.f3008j);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f {

        /* renamed from: a  reason: collision with root package name */
        ArrayList<View> f3012a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        int f3013b = Integer.MIN_VALUE;

        /* renamed from: c  reason: collision with root package name */
        int f3014c = Integer.MIN_VALUE;

        /* renamed from: d  reason: collision with root package name */
        int f3015d = 0;

        /* renamed from: e  reason: collision with root package name */
        final int f3016e;

        f(int i8) {
            this.f3016e = i8;
        }

        void a(View view) {
            c n8 = n(view);
            n8.f2994e = this;
            this.f3012a.add(view);
            this.f3014c = Integer.MIN_VALUE;
            if (this.f3012a.size() == 1) {
                this.f3013b = Integer.MIN_VALUE;
            }
            if (n8.c() || n8.b()) {
                this.f3015d += StaggeredGridLayoutManager.this.f2980u.e(view);
            }
        }

        void b(boolean z7, int i8) {
            int l8 = z7 ? l(Integer.MIN_VALUE) : p(Integer.MIN_VALUE);
            e();
            if (l8 != Integer.MIN_VALUE) {
                if (z7 && l8 < StaggeredGridLayoutManager.this.f2980u.i()) {
                    return;
                }
                if (z7 || l8 <= StaggeredGridLayoutManager.this.f2980u.m()) {
                    if (i8 != Integer.MIN_VALUE) {
                        l8 += i8;
                    }
                    this.f3014c = l8;
                    this.f3013b = l8;
                }
            }
        }

        void c() {
            d.a f8;
            ArrayList<View> arrayList = this.f3012a;
            View view = arrayList.get(arrayList.size() - 1);
            c n8 = n(view);
            this.f3014c = StaggeredGridLayoutManager.this.f2980u.d(view);
            if (n8.f2995f && (f8 = StaggeredGridLayoutManager.this.E.f(n8.a())) != null && f8.f2999c == 1) {
                this.f3014c += f8.r(this.f3016e);
            }
        }

        void d() {
            d.a f8;
            View view = this.f3012a.get(0);
            c n8 = n(view);
            this.f3013b = StaggeredGridLayoutManager.this.f2980u.g(view);
            if (n8.f2995f && (f8 = StaggeredGridLayoutManager.this.E.f(n8.a())) != null && f8.f2999c == -1) {
                this.f3013b -= f8.r(this.f3016e);
            }
        }

        void e() {
            this.f3012a.clear();
            q();
            this.f3015d = 0;
        }

        public int f() {
            int i8;
            int i9;
            if (StaggeredGridLayoutManager.this.f2985z) {
                i9 = this.f3012a.size() - 1;
                i8 = -1;
            } else {
                i9 = 0;
                i8 = this.f3012a.size();
            }
            return i(i9, i8, true);
        }

        public int g() {
            int i8;
            int i9;
            if (StaggeredGridLayoutManager.this.f2985z) {
                i9 = 0;
                i8 = this.f3012a.size();
            } else {
                i9 = this.f3012a.size() - 1;
                i8 = -1;
            }
            return i(i9, i8, true);
        }

        int h(int i8, int i9, boolean z7, boolean z8, boolean z9) {
            int m8 = StaggeredGridLayoutManager.this.f2980u.m();
            int i10 = StaggeredGridLayoutManager.this.f2980u.i();
            int i11 = i9 > i8 ? 1 : -1;
            while (i8 != i9) {
                View view = this.f3012a.get(i8);
                int g8 = StaggeredGridLayoutManager.this.f2980u.g(view);
                int d8 = StaggeredGridLayoutManager.this.f2980u.d(view);
                boolean z10 = false;
                boolean z11 = !z9 ? g8 < i10 : g8 <= i10;
                if (!z9 ? d8 > m8 : d8 >= m8) {
                    z10 = true;
                }
                if (z11 && z10) {
                    if (!z7 || !z8) {
                        if (!z8 && g8 >= m8 && d8 <= i10) {
                        }
                        return StaggeredGridLayoutManager.this.h0(view);
                    } else if (g8 >= m8 && d8 <= i10) {
                        return StaggeredGridLayoutManager.this.h0(view);
                    }
                }
                i8 += i11;
            }
            return -1;
        }

        int i(int i8, int i9, boolean z7) {
            return h(i8, i9, false, false, z7);
        }

        public int j() {
            return this.f3015d;
        }

        int k() {
            int i8 = this.f3014c;
            if (i8 != Integer.MIN_VALUE) {
                return i8;
            }
            c();
            return this.f3014c;
        }

        int l(int i8) {
            int i9 = this.f3014c;
            if (i9 != Integer.MIN_VALUE) {
                return i9;
            }
            if (this.f3012a.size() == 0) {
                return i8;
            }
            c();
            return this.f3014c;
        }

        public View m(int i8, int i9) {
            View view = null;
            if (i9 != -1) {
                int size = this.f3012a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f3012a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f2985z && staggeredGridLayoutManager.h0(view2) >= i8) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f2985z && staggeredGridLayoutManager2.h0(view2) <= i8) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f3012a.size();
                int i10 = 0;
                while (i10 < size2) {
                    View view3 = this.f3012a.get(i10);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f2985z && staggeredGridLayoutManager3.h0(view3) <= i8) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f2985z && staggeredGridLayoutManager4.h0(view3) >= i8) || !view3.hasFocusable()) {
                        break;
                    }
                    i10++;
                    view = view3;
                }
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i8 = this.f3013b;
            if (i8 != Integer.MIN_VALUE) {
                return i8;
            }
            d();
            return this.f3013b;
        }

        int p(int i8) {
            int i9 = this.f3013b;
            if (i9 != Integer.MIN_VALUE) {
                return i9;
            }
            if (this.f3012a.size() == 0) {
                return i8;
            }
            d();
            return this.f3013b;
        }

        void q() {
            this.f3013b = Integer.MIN_VALUE;
            this.f3014c = Integer.MIN_VALUE;
        }

        void r(int i8) {
            int i9 = this.f3013b;
            if (i9 != Integer.MIN_VALUE) {
                this.f3013b = i9 + i8;
            }
            int i10 = this.f3014c;
            if (i10 != Integer.MIN_VALUE) {
                this.f3014c = i10 + i8;
            }
        }

        void s() {
            int size = this.f3012a.size();
            View remove = this.f3012a.remove(size - 1);
            c n8 = n(remove);
            n8.f2994e = null;
            if (n8.c() || n8.b()) {
                this.f3015d -= StaggeredGridLayoutManager.this.f2980u.e(remove);
            }
            if (size == 1) {
                this.f3013b = Integer.MIN_VALUE;
            }
            this.f3014c = Integer.MIN_VALUE;
        }

        void t() {
            View remove = this.f3012a.remove(0);
            c n8 = n(remove);
            n8.f2994e = null;
            if (this.f3012a.size() == 0) {
                this.f3014c = Integer.MIN_VALUE;
            }
            if (n8.c() || n8.b()) {
                this.f3015d -= StaggeredGridLayoutManager.this.f2980u.e(remove);
            }
            this.f3013b = Integer.MIN_VALUE;
        }

        void u(View view) {
            c n8 = n(view);
            n8.f2994e = this;
            this.f3012a.add(0, view);
            this.f3013b = Integer.MIN_VALUE;
            if (this.f3012a.size() == 1) {
                this.f3014c = Integer.MIN_VALUE;
            }
            if (n8.c() || n8.b()) {
                this.f3015d += StaggeredGridLayoutManager.this.f2980u.e(view);
            }
        }

        void v(int i8) {
            this.f3013b = i8;
            this.f3014c = i8;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i8, int i9) {
        RecyclerView.p.d i02 = RecyclerView.p.i0(context, attributeSet, i8, i9);
        H2(i02.f2954a);
        J2(i02.f2955b);
        I2(i02.f2956c);
        a2();
    }

    /* WARN: Code restructure failed: missing block: B:9:0x0010, code lost:
        if (r4.f3192e == (-1)) goto L_0x0012;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void A2(androidx.recyclerview.widget.RecyclerView.w r3, androidx.recyclerview.widget.k r4) {
        /*
            r2 = this;
            boolean r0 = r4.f3188a
            if (r0 == 0) goto L_0x004d
            boolean r0 = r4.f3196i
            if (r0 == 0) goto L_0x0009
            goto L_0x004d
        L_0x0009:
            int r0 = r4.f3189b
            r1 = -1
            if (r0 != 0) goto L_0x001e
            int r0 = r4.f3192e
            if (r0 != r1) goto L_0x0018
        L_0x0012:
            int r4 = r4.f3194g
        L_0x0014:
            r2.B2(r3, r4)
            goto L_0x004d
        L_0x0018:
            int r4 = r4.f3193f
        L_0x001a:
            r2.C2(r3, r4)
            goto L_0x004d
        L_0x001e:
            int r0 = r4.f3192e
            if (r0 != r1) goto L_0x0037
            int r0 = r4.f3193f
            int r1 = r2.m2(r0)
            int r0 = r0 - r1
            if (r0 >= 0) goto L_0x002c
            goto L_0x0012
        L_0x002c:
            int r1 = r4.f3194g
            int r4 = r4.f3189b
            int r4 = java.lang.Math.min(r0, r4)
            int r4 = r1 - r4
            goto L_0x0014
        L_0x0037:
            int r0 = r4.f3194g
            int r0 = r2.n2(r0)
            int r1 = r4.f3194g
            int r0 = r0 - r1
            if (r0 >= 0) goto L_0x0043
            goto L_0x0018
        L_0x0043:
            int r1 = r4.f3193f
            int r4 = r4.f3189b
            int r4 = java.lang.Math.min(r0, r4)
            int r4 = r4 + r1
            goto L_0x001a
        L_0x004d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.A2(androidx.recyclerview.widget.RecyclerView$w, androidx.recyclerview.widget.k):void");
    }

    private void B2(RecyclerView.w wVar, int i8) {
        for (int J = J() - 1; J >= 0; J--) {
            View I = I(J);
            if (this.f2980u.g(I) >= i8 && this.f2980u.q(I) >= i8) {
                c cVar = (c) I.getLayoutParams();
                if (cVar.f2995f) {
                    for (int i9 = 0; i9 < this.f2978s; i9++) {
                        if (this.f2979t[i9].f3012a.size() == 1) {
                            return;
                        }
                    }
                    for (int i10 = 0; i10 < this.f2978s; i10++) {
                        this.f2979t[i10].s();
                    }
                } else if (cVar.f2994e.f3012a.size() != 1) {
                    cVar.f2994e.s();
                } else {
                    return;
                }
                m1(I, wVar);
            } else {
                return;
            }
        }
    }

    private void C2(RecyclerView.w wVar, int i8) {
        while (J() > 0) {
            View I = I(0);
            if (this.f2980u.d(I) <= i8 && this.f2980u.p(I) <= i8) {
                c cVar = (c) I.getLayoutParams();
                if (cVar.f2995f) {
                    for (int i9 = 0; i9 < this.f2978s; i9++) {
                        if (this.f2979t[i9].f3012a.size() == 1) {
                            return;
                        }
                    }
                    for (int i10 = 0; i10 < this.f2978s; i10++) {
                        this.f2979t[i10].t();
                    }
                } else if (cVar.f2994e.f3012a.size() != 1) {
                    cVar.f2994e.t();
                } else {
                    return;
                }
                m1(I, wVar);
            } else {
                return;
            }
        }
    }

    private void D2() {
        if (this.f2981v.k() != 1073741824) {
            float f8 = 0.0f;
            int J = J();
            for (int i8 = 0; i8 < J; i8++) {
                View I = I(i8);
                float e8 = this.f2981v.e(I);
                if (e8 >= f8) {
                    if (((c) I.getLayoutParams()).e()) {
                        e8 = (e8 * 1.0f) / this.f2978s;
                    }
                    f8 = Math.max(f8, e8);
                }
            }
            int i9 = this.f2983x;
            int round = Math.round(f8 * this.f2978s);
            if (this.f2981v.k() == Integer.MIN_VALUE) {
                round = Math.min(round, this.f2981v.n());
            }
            P2(round);
            if (this.f2983x != i9) {
                for (int i10 = 0; i10 < J; i10++) {
                    View I2 = I(i10);
                    c cVar = (c) I2.getLayoutParams();
                    if (!cVar.f2995f) {
                        if (!t2() || this.f2982w != 1) {
                            int i11 = cVar.f2994e.f3016e;
                            int i12 = this.f2982w;
                            int i13 = (this.f2983x * i11) - (i11 * i9);
                            if (i12 == 1) {
                                I2.offsetLeftAndRight(i13);
                            } else {
                                I2.offsetTopAndBottom(i13);
                            }
                        } else {
                            int i14 = this.f2978s;
                            int i15 = cVar.f2994e.f3016e;
                            I2.offsetLeftAndRight(((-((i14 - 1) - i15)) * this.f2983x) - ((-((i14 - 1) - i15)) * i9));
                        }
                    }
                }
            }
        }
    }

    private void E2() {
        this.A = (this.f2982w == 1 || !t2()) ? this.f2985z : !this.f2985z;
    }

    private void G2(int i8) {
        k kVar = this.f2984y;
        kVar.f3192e = i8;
        int i9 = 1;
        if (this.A != (i8 == -1)) {
            i9 = -1;
        }
        kVar.f3191d = i9;
    }

    private void K2(int i8, int i9) {
        for (int i10 = 0; i10 < this.f2978s; i10++) {
            if (!this.f2979t[i10].f3012a.isEmpty()) {
                Q2(this.f2979t[i10], i8, i9);
            }
        }
    }

    private boolean L2(RecyclerView.b0 b0Var, b bVar) {
        boolean z7 = this.G;
        int b8 = b0Var.b();
        bVar.f2987a = z7 ? g2(b8) : c2(b8);
        bVar.f2988b = Integer.MIN_VALUE;
        return true;
    }

    private void M1(View view) {
        for (int i8 = this.f2978s - 1; i8 >= 0; i8--) {
            this.f2979t[i8].a(view);
        }
    }

    private void N1(b bVar) {
        boolean z7;
        e eVar = this.I;
        int i8 = eVar.f3004d;
        if (i8 > 0) {
            if (i8 == this.f2978s) {
                for (int i9 = 0; i9 < this.f2978s; i9++) {
                    this.f2979t[i9].e();
                    e eVar2 = this.I;
                    int i10 = eVar2.f3005e[i9];
                    if (i10 != Integer.MIN_VALUE) {
                        i10 += eVar2.f3010m ? this.f2980u.i() : this.f2980u.m();
                    }
                    this.f2979t[i9].v(i10);
                }
            } else {
                eVar.s();
                e eVar3 = this.I;
                eVar3.f3002a = eVar3.f3003c;
            }
        }
        e eVar4 = this.I;
        this.H = eVar4.f3011n;
        I2(eVar4.f3009l);
        E2();
        e eVar5 = this.I;
        int i11 = eVar5.f3002a;
        if (i11 != -1) {
            this.C = i11;
            z7 = eVar5.f3010m;
        } else {
            z7 = this.A;
        }
        bVar.f2989c = z7;
        if (eVar5.f3006g > 1) {
            d dVar = this.E;
            dVar.f2996a = eVar5.f3007h;
            dVar.f2997b = eVar5.f3008j;
        }
    }

    /* WARN: Removed duplicated region for block: B:17:0x0036  */
    /* WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void O2(int r5, androidx.recyclerview.widget.RecyclerView.b0 r6) {
        /*
            r4 = this;
            androidx.recyclerview.widget.k r0 = r4.f2984y
            r1 = 0
            r0.f3189b = r1
            r0.f3190c = r5
            boolean r0 = r4.x0()
            r2 = 1
            if (r0 == 0) goto L_0x002e
            int r6 = r6.c()
            r0 = -1
            if (r6 == r0) goto L_0x002e
            boolean r0 = r4.A
            if (r6 >= r5) goto L_0x001b
            r5 = 1
            goto L_0x001c
        L_0x001b:
            r5 = 0
        L_0x001c:
            if (r0 != r5) goto L_0x0025
            androidx.recyclerview.widget.p r5 = r4.f2980u
            int r5 = r5.n()
            goto L_0x002f
        L_0x0025:
            androidx.recyclerview.widget.p r5 = r4.f2980u
            int r5 = r5.n()
            r6 = r5
            r5 = 0
            goto L_0x0030
        L_0x002e:
            r5 = 0
        L_0x002f:
            r6 = 0
        L_0x0030:
            boolean r0 = r4.M()
            if (r0 == 0) goto L_0x004d
            androidx.recyclerview.widget.k r0 = r4.f2984y
            androidx.recyclerview.widget.p r3 = r4.f2980u
            int r3 = r3.m()
            int r3 = r3 - r6
            r0.f3193f = r3
            androidx.recyclerview.widget.k r6 = r4.f2984y
            androidx.recyclerview.widget.p r0 = r4.f2980u
            int r0 = r0.i()
            int r0 = r0 + r5
            r6.f3194g = r0
            goto L_0x005d
        L_0x004d:
            androidx.recyclerview.widget.k r0 = r4.f2984y
            androidx.recyclerview.widget.p r3 = r4.f2980u
            int r3 = r3.h()
            int r3 = r3 + r5
            r0.f3194g = r3
            androidx.recyclerview.widget.k r5 = r4.f2984y
            int r6 = -r6
            r5.f3193f = r6
        L_0x005d:
            androidx.recyclerview.widget.k r5 = r4.f2984y
            r5.f3195h = r1
            r5.f3188a = r2
            androidx.recyclerview.widget.p r6 = r4.f2980u
            int r6 = r6.k()
            if (r6 != 0) goto L_0x0074
            androidx.recyclerview.widget.p r6 = r4.f2980u
            int r6 = r6.h()
            if (r6 != 0) goto L_0x0074
            r1 = 1
        L_0x0074:
            r5.f3196i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.O2(int, androidx.recyclerview.widget.RecyclerView$b0):void");
    }

    private void Q1(View view, c cVar, k kVar) {
        if (kVar.f3192e == 1) {
            if (cVar.f2995f) {
                M1(view);
            } else {
                cVar.f2994e.a(view);
            }
        } else if (cVar.f2995f) {
            z2(view);
        } else {
            cVar.f2994e.u(view);
        }
    }

    private void Q2(f fVar, int i8, int i9) {
        int j8 = fVar.j();
        if (i8 == -1) {
            if (fVar.o() + j8 > i9) {
                return;
            }
        } else if (fVar.k() - j8 < i9) {
            return;
        }
        this.B.set(fVar.f3016e, false);
    }

    private int R1(int i8) {
        if (J() == 0) {
            return this.A ? 1 : -1;
        }
        return (i8 < j2()) != this.A ? -1 : 1;
    }

    private int R2(int i8, int i9, int i10) {
        if (i9 == 0 && i10 == 0) {
            return i8;
        }
        int mode = View.MeasureSpec.getMode(i8);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i8) - i9) - i10), mode) : i8;
    }

    private boolean T1(f fVar) {
        if (this.A) {
            if (fVar.k() < this.f2980u.i()) {
                ArrayList<View> arrayList = fVar.f3012a;
                return !fVar.n(arrayList.get(arrayList.size() - 1)).f2995f;
            }
        } else if (fVar.o() > this.f2980u.m()) {
            return !fVar.n(fVar.f3012a.get(0)).f2995f;
        }
        return false;
    }

    private int U1(RecyclerView.b0 b0Var) {
        if (J() == 0) {
            return 0;
        }
        return s.a(b0Var, this.f2980u, e2(!this.N), d2(!this.N), this, this.N);
    }

    private int V1(RecyclerView.b0 b0Var) {
        if (J() == 0) {
            return 0;
        }
        return s.b(b0Var, this.f2980u, e2(!this.N), d2(!this.N), this, this.N, this.A);
    }

    private int W1(RecyclerView.b0 b0Var) {
        if (J() == 0) {
            return 0;
        }
        return s.c(b0Var, this.f2980u, e2(!this.N), d2(!this.N), this, this.N);
    }

    private int X1(int i8) {
        return i8 != 1 ? i8 != 2 ? i8 != 17 ? i8 != 33 ? i8 != 66 ? (i8 == 130 && this.f2982w == 1) ? 1 : Integer.MIN_VALUE : this.f2982w == 0 ? 1 : Integer.MIN_VALUE : this.f2982w == 1 ? -1 : Integer.MIN_VALUE : this.f2982w == 0 ? -1 : Integer.MIN_VALUE : (this.f2982w != 1 && t2()) ? -1 : 1 : (this.f2982w != 1 && t2()) ? 1 : -1;
    }

    private d.a Y1(int i8) {
        d.a aVar = new d.a();
        aVar.f3000d = new int[this.f2978s];
        for (int i9 = 0; i9 < this.f2978s; i9++) {
            aVar.f3000d[i9] = i8 - this.f2979t[i9].l(i8);
        }
        return aVar;
    }

    private d.a Z1(int i8) {
        d.a aVar = new d.a();
        aVar.f3000d = new int[this.f2978s];
        for (int i9 = 0; i9 < this.f2978s; i9++) {
            aVar.f3000d[i9] = this.f2979t[i9].p(i8) - i8;
        }
        return aVar;
    }

    private void a2() {
        this.f2980u = p.b(this, this.f2982w);
        this.f2981v = p.b(this, 1 - this.f2982w);
    }

    private int b2(RecyclerView.w wVar, k kVar, RecyclerView.b0 b0Var) {
        f fVar;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        View view;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        boolean z7 = false;
        this.B.set(0, this.f2978s, true);
        int i14 = this.f2984y.f3196i ? kVar.f3192e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : kVar.f3192e == 1 ? kVar.f3194g + kVar.f3189b : kVar.f3193f - kVar.f3189b;
        K2(kVar.f3192e, i14);
        int i15 = this.A ? this.f2980u.i() : this.f2980u.m();
        boolean z8 = false;
        while (kVar.a(b0Var) && (this.f2984y.f3196i || !this.B.isEmpty())) {
            View b8 = kVar.b(wVar);
            c cVar = (c) b8.getLayoutParams();
            int a8 = cVar.a();
            int g8 = this.E.g(a8);
            boolean z9 = g8 == -1;
            if (z9) {
                if (cVar.f2995f) {
                    f[] fVarArr = this.f2979t;
                    char c8 = z7 ? 1 : 0;
                    char c9 = z7 ? 1 : 0;
                    char c10 = z7 ? 1 : 0;
                    fVar = fVarArr[c8];
                } else {
                    fVar = p2(kVar);
                }
                this.E.n(a8, fVar);
            } else {
                fVar = this.f2979t[g8];
            }
            cVar.f2994e = fVar;
            if (kVar.f3192e == 1) {
                d(b8);
            } else {
                int i16 = z7 ? 1 : 0;
                int i17 = z7 ? 1 : 0;
                int i18 = z7 ? 1 : 0;
                e(b8, i16);
            }
            v2(b8, cVar, z7);
            if (kVar.f3192e == 1) {
                int l22 = cVar.f2995f ? l2(i15) : fVar.l(i15);
                i8 = this.f2980u.e(b8) + l22;
                if (z9 && cVar.f2995f) {
                    d.a Y1 = Y1(l22);
                    Y1.f2999c = -1;
                    Y1.f2998a = a8;
                    this.E.a(Y1);
                }
                i9 = l22;
            } else {
                int o22 = cVar.f2995f ? o2(i15) : fVar.p(i15);
                i9 = o22 - this.f2980u.e(b8);
                if (z9 && cVar.f2995f) {
                    d.a Z1 = Z1(o22);
                    Z1.f2999c = 1;
                    Z1.f2998a = a8;
                    this.E.a(Z1);
                }
                i8 = o22;
            }
            if (cVar.f2995f && kVar.f3191d == -1) {
                if (!z9) {
                    if (!(kVar.f3192e == 1 ? O1() : P1())) {
                        d.a f8 = this.E.f(a8);
                        if (f8 != null) {
                            f8.f3001e = true;
                        }
                    }
                }
                this.M = true;
            }
            Q1(b8, cVar, kVar);
            if (!t2() || this.f2982w != 1) {
                int m8 = cVar.f2995f ? this.f2981v.m() : (fVar.f3016e * this.f2983x) + this.f2981v.m();
                i10 = this.f2981v.e(b8) + m8;
                i11 = m8;
            } else {
                int i19 = cVar.f2995f ? this.f2981v.i() : this.f2981v.i() - (((this.f2978s - 1) - fVar.f3016e) * this.f2983x);
                i11 = i19 - this.f2981v.e(b8);
                i10 = i19;
            }
            if (this.f2982w == 1) {
                staggeredGridLayoutManager = this;
                view = b8;
                i13 = i11;
                i11 = i9;
                i12 = i10;
            } else {
                staggeredGridLayoutManager = this;
                view = b8;
                i13 = i9;
                i12 = i8;
                i8 = i10;
            }
            staggeredGridLayoutManager.z0(view, i13, i11, i12, i8);
            if (cVar.f2995f) {
                K2(this.f2984y.f3192e, i14);
            } else {
                Q2(fVar, this.f2984y.f3192e, i14);
            }
            A2(wVar, this.f2984y);
            if (this.f2984y.f3195h && b8.hasFocusable()) {
                if (cVar.f2995f) {
                    this.B.clear();
                } else {
                    this.B.set(fVar.f3016e, false);
                    z8 = true;
                    z7 = false;
                }
            }
            z8 = true;
            z7 = false;
        }
        if (!z8) {
            A2(wVar, this.f2984y);
        }
        int m9 = this.f2984y.f3192e == -1 ? this.f2980u.m() - o2(this.f2980u.m()) : l2(this.f2980u.i()) - this.f2980u.i();
        if (m9 > 0) {
            return Math.min(kVar.f3189b, m9);
        }
        return 0;
    }

    private int c2(int i8) {
        int J = J();
        for (int i9 = 0; i9 < J; i9++) {
            int h02 = h0(I(i9));
            if (h02 >= 0 && h02 < i8) {
                return h02;
            }
        }
        return 0;
    }

    private int g2(int i8) {
        for (int J = J() - 1; J >= 0; J--) {
            int h02 = h0(I(J));
            if (h02 >= 0 && h02 < i8) {
                return h02;
            }
        }
        return 0;
    }

    private void h2(RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z7) {
        int i8;
        int l22 = l2(Integer.MIN_VALUE);
        if (l22 != Integer.MIN_VALUE && (i8 = this.f2980u.i() - l22) > 0) {
            int i9 = i8 - (-F2(-i8, wVar, b0Var));
            if (z7 && i9 > 0) {
                this.f2980u.r(i9);
            }
        }
    }

    private void i2(RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z7) {
        int m8;
        int o22 = o2(Integer.MAX_VALUE);
        if (o22 != Integer.MAX_VALUE && (m8 = o22 - this.f2980u.m()) > 0) {
            int F2 = m8 - F2(m8, wVar, b0Var);
            if (z7 && F2 > 0) {
                this.f2980u.r(-F2);
            }
        }
    }

    private int l2(int i8) {
        int l8 = this.f2979t[0].l(i8);
        for (int i9 = 1; i9 < this.f2978s; i9++) {
            int l9 = this.f2979t[i9].l(i8);
            if (l9 > l8) {
                l8 = l9;
            }
        }
        return l8;
    }

    private int m2(int i8) {
        int p8 = this.f2979t[0].p(i8);
        for (int i9 = 1; i9 < this.f2978s; i9++) {
            int p9 = this.f2979t[i9].p(i8);
            if (p9 > p8) {
                p8 = p9;
            }
        }
        return p8;
    }

    private int n2(int i8) {
        int l8 = this.f2979t[0].l(i8);
        for (int i9 = 1; i9 < this.f2978s; i9++) {
            int l9 = this.f2979t[i9].l(i8);
            if (l9 < l8) {
                l8 = l9;
            }
        }
        return l8;
    }

    private int o2(int i8) {
        int p8 = this.f2979t[0].p(i8);
        for (int i9 = 1; i9 < this.f2978s; i9++) {
            int p9 = this.f2979t[i9].p(i8);
            if (p9 < p8) {
                p8 = p9;
            }
        }
        return p8;
    }

    private f p2(k kVar) {
        int i8;
        int i9;
        int i10 = -1;
        if (x2(kVar.f3192e)) {
            i9 = this.f2978s - 1;
            i8 = -1;
        } else {
            i9 = 0;
            i10 = this.f2978s;
            i8 = 1;
        }
        f fVar = null;
        if (kVar.f3192e == 1) {
            int i11 = Integer.MAX_VALUE;
            int m8 = this.f2980u.m();
            while (i9 != i10) {
                f fVar2 = this.f2979t[i9];
                int l8 = fVar2.l(m8);
                if (l8 < i11) {
                    fVar = fVar2;
                    i11 = l8;
                }
                i9 += i8;
            }
            return fVar;
        }
        int i12 = Integer.MIN_VALUE;
        int i13 = this.f2980u.i();
        while (i9 != i10) {
            f fVar3 = this.f2979t[i9];
            int p8 = fVar3.p(i13);
            if (p8 > i12) {
                fVar = fVar3;
                i12 = p8;
            }
            i9 += i8;
        }
        return fVar;
    }

    /* WARN: Removed duplicated region for block: B:15:0x0025  */
    /* WARN: Removed duplicated region for block: B:20:0x003c  */
    /* WARN: Removed duplicated region for block: B:22:0x0043 A[RETURN] */
    /* WARN: Removed duplicated region for block: B:23:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void q2(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.A
            if (r0 == 0) goto L_0x0009
            int r0 = r6.k2()
            goto L_0x000d
        L_0x0009:
            int r0 = r6.j2()
        L_0x000d:
            r1 = 8
            if (r9 != r1) goto L_0x001a
            if (r7 >= r8) goto L_0x0016
            int r2 = r8 + 1
            goto L_0x001c
        L_0x0016:
            int r2 = r7 + 1
            r3 = r8
            goto L_0x001d
        L_0x001a:
            int r2 = r7 + r8
        L_0x001c:
            r3 = r7
        L_0x001d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r4 = r6.E
            r4.h(r3)
            r4 = 1
            if (r9 == r4) goto L_0x003c
            r5 = 2
            if (r9 == r5) goto L_0x0036
            if (r9 == r1) goto L_0x002b
            goto L_0x0041
        L_0x002b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.E
            r9.k(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r7 = r6.E
            r7.j(r8, r4)
            goto L_0x0041
        L_0x0036:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.E
            r9.k(r7, r8)
            goto L_0x0041
        L_0x003c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.E
            r9.j(r7, r8)
        L_0x0041:
            if (r2 > r0) goto L_0x0044
            return
        L_0x0044:
            boolean r7 = r6.A
            if (r7 == 0) goto L_0x004d
            int r7 = r6.j2()
            goto L_0x0051
        L_0x004d:
            int r7 = r6.k2()
        L_0x0051:
            if (r3 > r7) goto L_0x0056
            r6.t1()
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.q2(int, int, int):void");
    }

    private void u2(View view, int i8, int i9, boolean z7) {
        j(view, this.K);
        c cVar = (c) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.K;
        int R2 = R2(i8, i10 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i11 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.K;
        int R22 = R2(i9, i11 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z7 ? H1(view, R2, R22, cVar) : F1(view, R2, R22, cVar)) {
            view.measure(R2, R22);
        }
    }

    private void v2(View view, c cVar, boolean z7) {
        int i8;
        int i9;
        if (cVar.f2995f) {
            if (this.f2982w == 1) {
                i9 = this.J;
            } else {
                u2(view, RecyclerView.p.K(o0(), p0(), e0() + f0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.J, z7);
                return;
            }
        } else if (this.f2982w == 1) {
            i9 = RecyclerView.p.K(this.f2983x, p0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false);
        } else {
            i9 = RecyclerView.p.K(o0(), p0(), e0() + f0(), ((ViewGroup.MarginLayoutParams) cVar).width, true);
            i8 = RecyclerView.p.K(this.f2983x, X(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false);
            u2(view, i9, i8, z7);
        }
        i8 = RecyclerView.p.K(W(), X(), g0() + d0(), ((ViewGroup.MarginLayoutParams) cVar).height, true);
        u2(view, i9, i8, z7);
    }

    /* WARN: Code restructure failed: missing block: B:85:0x014b, code lost:
        if (S1() != false) goto L_0x014f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void w2(androidx.recyclerview.widget.RecyclerView.w r9, androidx.recyclerview.widget.RecyclerView.b0 r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.w2(androidx.recyclerview.widget.RecyclerView$w, androidx.recyclerview.widget.RecyclerView$b0, boolean):void");
    }

    private boolean x2(int i8) {
        if (this.f2982w == 0) {
            return (i8 == -1) != this.A;
        }
        return ((i8 == -1) == this.A) == t2();
    }

    private void z2(View view) {
        for (int i8 = this.f2978s - 1; i8 >= 0; i8--) {
            this.f2979t[i8].u(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void C0(int i8) {
        super.C0(i8);
        for (int i9 = 0; i9 < this.f2978s; i9++) {
            this.f2979t[i9].r(i8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void C1(Rect rect, int i8, int i9) {
        int i10;
        int i11;
        int e02 = e0() + f0();
        int g02 = g0() + d0();
        if (this.f2982w == 1) {
            i11 = RecyclerView.p.n(i9, rect.height() + g02, b0());
            i10 = RecyclerView.p.n(i8, (this.f2983x * this.f2978s) + e02, c0());
        } else {
            i10 = RecyclerView.p.n(i8, rect.width() + e02, c0());
            i11 = RecyclerView.p.n(i9, (this.f2983x * this.f2978s) + g02, b0());
        }
        B1(i10, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q D() {
        return this.f2982w == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void D0(int i8) {
        super.D0(i8);
        for (int i9 = 0; i9 < this.f2978s; i9++) {
            this.f2979t[i9].r(i8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q E(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void E0(RecyclerView.h hVar, RecyclerView.h hVar2) {
        this.E.b();
        for (int i8 = 0; i8 < this.f2978s; i8++) {
            this.f2979t[i8].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q F(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    int F2(int i8, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (J() == 0 || i8 == 0) {
            return 0;
        }
        y2(i8, b0Var);
        int b22 = b2(wVar, this.f2984y, b0Var);
        if (this.f2984y.f3189b >= b22) {
            i8 = i8 < 0 ? -b22 : b22;
        }
        this.f2980u.r(-i8);
        this.G = this.A;
        k kVar = this.f2984y;
        kVar.f3189b = 0;
        A2(wVar, kVar);
        return i8;
    }

    public void H2(int i8) {
        if (i8 == 0 || i8 == 1) {
            g(null);
            if (i8 != this.f2982w) {
                this.f2982w = i8;
                p pVar = this.f2980u;
                this.f2980u = this.f2981v;
                this.f2981v = pVar;
                t1();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void I0(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.I0(recyclerView, wVar);
        o1(this.P);
        for (int i8 = 0; i8 < this.f2978s; i8++) {
            this.f2979t[i8].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void I1(RecyclerView recyclerView, RecyclerView.b0 b0Var, int i8) {
        l lVar = new l(recyclerView.getContext());
        lVar.p(i8);
        J1(lVar);
    }

    public void I2(boolean z7) {
        g(null);
        e eVar = this.I;
        if (!(eVar == null || eVar.f3009l == z7)) {
            eVar.f3009l = z7;
        }
        this.f2985z = z7;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View J0(View view, int i8, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        View B;
        View m8;
        if (J() == 0 || (B = B(view)) == null) {
            return null;
        }
        E2();
        int X1 = X1(i8);
        if (X1 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) B.getLayoutParams();
        boolean z7 = cVar.f2995f;
        f fVar = cVar.f2994e;
        int k22 = X1 == 1 ? k2() : j2();
        O2(k22, b0Var);
        G2(X1);
        k kVar = this.f2984y;
        kVar.f3190c = kVar.f3191d + k22;
        kVar.f3189b = (int) (this.f2980u.n() * 0.33333334f);
        k kVar2 = this.f2984y;
        kVar2.f3195h = true;
        kVar2.f3188a = false;
        b2(wVar, kVar2, b0Var);
        this.G = this.A;
        if (!(z7 || (m8 = fVar.m(k22, X1)) == null || m8 == B)) {
            return m8;
        }
        if (x2(X1)) {
            for (int i9 = this.f2978s - 1; i9 >= 0; i9--) {
                View m9 = this.f2979t[i9].m(k22, X1);
                if (!(m9 == null || m9 == B)) {
                    return m9;
                }
            }
        } else {
            for (int i10 = 0; i10 < this.f2978s; i10++) {
                View m10 = this.f2979t[i10].m(k22, X1);
                if (!(m10 == null || m10 == B)) {
                    return m10;
                }
            }
        }
        boolean z8 = (this.f2985z ^ true) == (X1 == -1);
        if (!z7) {
            View C = C(z8 ? fVar.f() : fVar.g());
            if (!(C == null || C == B)) {
                return C;
            }
        }
        if (x2(X1)) {
            for (int i11 = this.f2978s - 1; i11 >= 0; i11--) {
                if (i11 != fVar.f3016e) {
                    f[] fVarArr = this.f2979t;
                    View C2 = C(z8 ? fVarArr[i11].f() : fVarArr[i11].g());
                    if (!(C2 == null || C2 == B)) {
                        return C2;
                    }
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f2978s; i12++) {
                f[] fVarArr2 = this.f2979t;
                View C3 = C(z8 ? fVarArr2[i12].f() : fVarArr2[i12].g());
                if (!(C3 == null || C3 == B)) {
                    return C3;
                }
            }
        }
        return null;
    }

    public void J2(int i8) {
        g(null);
        if (i8 != this.f2978s) {
            s2();
            this.f2978s = i8;
            this.B = new BitSet(this.f2978s);
            this.f2979t = new f[this.f2978s];
            for (int i9 = 0; i9 < this.f2978s; i9++) {
                this.f2979t[i9] = new f(i9);
            }
            t1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void K0(AccessibilityEvent accessibilityEvent) {
        super.K0(accessibilityEvent);
        if (J() > 0) {
            View e22 = e2(false);
            View d22 = d2(false);
            if (e22 != null && d22 != null) {
                int h02 = h0(e22);
                int h03 = h0(d22);
                if (h02 < h03) {
                    accessibilityEvent.setFromIndex(h02);
                    accessibilityEvent.setToIndex(h03);
                    return;
                }
                accessibilityEvent.setFromIndex(h03);
                accessibilityEvent.setToIndex(h02);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean L1() {
        return this.I == null;
    }

    boolean M2(RecyclerView.b0 b0Var, b bVar) {
        int i8;
        int i9;
        int i10;
        boolean z7 = false;
        if (!b0Var.e() && (i8 = this.C) != -1) {
            if (i8 < 0 || i8 >= b0Var.b()) {
                this.C = -1;
                this.D = Integer.MIN_VALUE;
            } else {
                e eVar = this.I;
                if (eVar == null || eVar.f3002a == -1 || eVar.f3004d < 1) {
                    View C = C(this.C);
                    if (C != null) {
                        bVar.f2987a = this.A ? k2() : j2();
                        if (this.D != Integer.MIN_VALUE) {
                            if (bVar.f2989c) {
                                i10 = this.f2980u.i() - this.D;
                                i9 = this.f2980u.d(C);
                            } else {
                                i10 = this.f2980u.m() + this.D;
                                i9 = this.f2980u.g(C);
                            }
                            bVar.f2988b = i10 - i9;
                            return true;
                        } else if (this.f2980u.e(C) > this.f2980u.n()) {
                            bVar.f2988b = bVar.f2989c ? this.f2980u.i() : this.f2980u.m();
                            return true;
                        } else {
                            int g8 = this.f2980u.g(C) - this.f2980u.m();
                            if (g8 < 0) {
                                bVar.f2988b = -g8;
                                return true;
                            }
                            int i11 = this.f2980u.i() - this.f2980u.d(C);
                            if (i11 < 0) {
                                bVar.f2988b = i11;
                                return true;
                            }
                            bVar.f2988b = Integer.MIN_VALUE;
                        }
                    } else {
                        int i12 = this.C;
                        bVar.f2987a = i12;
                        int i13 = this.D;
                        if (i13 == Integer.MIN_VALUE) {
                            if (R1(i12) == 1) {
                                z7 = true;
                            }
                            bVar.f2989c = z7;
                            bVar.a();
                        } else {
                            bVar.b(i13);
                        }
                        bVar.f2990d = true;
                    }
                } else {
                    bVar.f2988b = Integer.MIN_VALUE;
                    bVar.f2987a = this.C;
                }
                return true;
            }
        }
        return false;
    }

    void N2(RecyclerView.b0 b0Var, b bVar) {
        if (!M2(b0Var, bVar) && !L2(b0Var, bVar)) {
            bVar.a();
            bVar.f2987a = 0;
        }
    }

    boolean O1() {
        int l8 = this.f2979t[0].l(Integer.MIN_VALUE);
        for (int i8 = 1; i8 < this.f2978s; i8++) {
            if (this.f2979t[i8].l(Integer.MIN_VALUE) != l8) {
                return false;
            }
        }
        return true;
    }

    boolean P1() {
        int p8 = this.f2979t[0].p(Integer.MIN_VALUE);
        for (int i8 = 1; i8 < this.f2978s; i8++) {
            if (this.f2979t[i8].p(Integer.MIN_VALUE) != p8) {
                return false;
            }
        }
        return true;
    }

    void P2(int i8) {
        this.f2983x = i8 / this.f2978s;
        this.J = View.MeasureSpec.makeMeasureSpec(i8, this.f2981v.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void R0(RecyclerView recyclerView, int i8, int i9) {
        q2(i8, i9, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void S0(RecyclerView recyclerView) {
        this.E.b();
        t1();
    }

    boolean S1() {
        int i8;
        int i9;
        if (J() == 0 || this.F == 0 || !r0()) {
            return false;
        }
        if (this.A) {
            i9 = k2();
            i8 = j2();
        } else {
            i9 = j2();
            i8 = k2();
        }
        if (i9 == 0 && r2() != null) {
            this.E.b();
        } else if (!this.M) {
            return false;
        } else {
            int i10 = this.A ? -1 : 1;
            int i11 = i8 + 1;
            d.a e8 = this.E.e(i9, i11, i10, true);
            if (e8 == null) {
                this.M = false;
                this.E.d(i11);
                return false;
            }
            d.a e9 = this.E.e(i9, e8.f2998a, i10 * (-1), true);
            if (e9 == null) {
                this.E.d(e8.f2998a);
            } else {
                this.E.d(e9.f2998a + 1);
            }
        }
        u1();
        t1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void T0(RecyclerView recyclerView, int i8, int i9, int i10) {
        q2(i8, i9, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void U0(RecyclerView recyclerView, int i8, int i9) {
        q2(i8, i9, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void W0(RecyclerView recyclerView, int i8, int i9, Object obj) {
        q2(i8, i9, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void X0(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        w2(wVar, b0Var, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Y0(RecyclerView.b0 b0Var) {
        super.Y0(b0Var);
        this.C = -1;
        this.D = Integer.MIN_VALUE;
        this.I = null;
        this.L.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a0.b
    public PointF a(int i8) {
        int R1 = R1(i8);
        PointF pointF = new PointF();
        if (R1 == 0) {
            return null;
        }
        if (this.f2982w == 0) {
            pointF.x = R1;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = R1;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            e eVar = (e) parcelable;
            this.I = eVar;
            if (this.C != -1) {
                eVar.r();
                this.I.s();
            }
            t1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public Parcelable d1() {
        int i8;
        int i9;
        int[] iArr;
        if (this.I != null) {
            return new e(this.I);
        }
        e eVar = new e();
        eVar.f3009l = this.f2985z;
        eVar.f3010m = this.G;
        eVar.f3011n = this.H;
        d dVar = this.E;
        if (dVar == null || (iArr = dVar.f2996a) == null) {
            eVar.f3006g = 0;
        } else {
            eVar.f3007h = iArr;
            eVar.f3006g = iArr.length;
            eVar.f3008j = dVar.f2997b;
        }
        if (J() > 0) {
            eVar.f3002a = this.G ? k2() : j2();
            eVar.f3003c = f2();
            int i10 = this.f2978s;
            eVar.f3004d = i10;
            eVar.f3005e = new int[i10];
            for (int i11 = 0; i11 < this.f2978s; i11++) {
                if (this.G) {
                    i8 = this.f2979t[i11].l(Integer.MIN_VALUE);
                    if (i8 != Integer.MIN_VALUE) {
                        i9 = this.f2980u.i();
                        i8 -= i9;
                        eVar.f3005e[i11] = i8;
                    } else {
                        eVar.f3005e[i11] = i8;
                    }
                } else {
                    i8 = this.f2979t[i11].p(Integer.MIN_VALUE);
                    if (i8 != Integer.MIN_VALUE) {
                        i9 = this.f2980u.m();
                        i8 -= i9;
                        eVar.f3005e[i11] = i8;
                    } else {
                        eVar.f3005e[i11] = i8;
                    }
                }
            }
        } else {
            eVar.f3002a = -1;
            eVar.f3003c = -1;
            eVar.f3004d = 0;
        }
        return eVar;
    }

    View d2(boolean z7) {
        int m8 = this.f2980u.m();
        int i8 = this.f2980u.i();
        View view = null;
        for (int J = J() - 1; J >= 0; J--) {
            View I = I(J);
            int g8 = this.f2980u.g(I);
            int d8 = this.f2980u.d(I);
            if (d8 > m8 && g8 < i8) {
                if (d8 <= i8 || !z7) {
                    return I;
                }
                if (view == null) {
                    view = I;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void e1(int i8) {
        if (i8 == 0) {
            S1();
        }
    }

    View e2(boolean z7) {
        int m8 = this.f2980u.m();
        int i8 = this.f2980u.i();
        int J = J();
        View view = null;
        for (int i9 = 0; i9 < J; i9++) {
            View I = I(i9);
            int g8 = this.f2980u.g(I);
            if (this.f2980u.d(I) > m8 && g8 < i8) {
                if (g8 >= m8 || !z7) {
                    return I;
                }
                if (view == null) {
                    view = I;
                }
            }
        }
        return view;
    }

    int f2() {
        View d22 = this.A ? d2(true) : e2(true);
        if (d22 == null) {
            return -1;
        }
        return h0(d22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void g(String str) {
        if (this.I == null) {
            super.g(str);
        }
    }

    int j2() {
        if (J() == 0) {
            return 0;
        }
        return h0(I(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean k() {
        return this.f2982w == 0;
    }

    int k2() {
        int J = J();
        if (J == 0) {
            return 0;
        }
        return h0(I(J - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean l() {
        return this.f2982w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean m(RecyclerView.q qVar) {
        return qVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void o(int i8, int i9, RecyclerView.b0 b0Var, RecyclerView.p.c cVar) {
        int i10;
        int i11;
        if (this.f2982w != 0) {
            i8 = i9;
        }
        if (!(J() == 0 || i8 == 0)) {
            y2(i8, b0Var);
            int[] iArr = this.O;
            if (iArr == null || iArr.length < this.f2978s) {
                this.O = new int[this.f2978s];
            }
            int i12 = 0;
            for (int i13 = 0; i13 < this.f2978s; i13++) {
                k kVar = this.f2984y;
                if (kVar.f3191d == -1) {
                    i11 = kVar.f3193f;
                    i10 = this.f2979t[i13].p(i11);
                } else {
                    i11 = this.f2979t[i13].l(kVar.f3194g);
                    i10 = this.f2984y.f3194g;
                }
                int i14 = i11 - i10;
                if (i14 >= 0) {
                    this.O[i12] = i14;
                    i12++;
                }
            }
            Arrays.sort(this.O, 0, i12);
            for (int i15 = 0; i15 < i12 && this.f2984y.a(b0Var); i15++) {
                cVar.a(this.f2984y.f3190c, this.O[i15]);
                k kVar2 = this.f2984y;
                kVar2.f3190c += kVar2.f3191d;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int q(RecyclerView.b0 b0Var) {
        return U1(b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int r(RecyclerView.b0 b0Var) {
        return V1(b0Var);
    }

    /* WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
        if (r10 == r11) goto L_0x0088;
     */
    /* WARN: Code restructure failed: missing block: B:34:0x0086, code lost:
        if (r10 == r11) goto L_0x0088;
     */
    /* WARN: Code restructure failed: missing block: B:35:0x0088, code lost:
        r10 = true;
     */
    /* WARN: Code restructure failed: missing block: B:36:0x008a, code lost:
        r10 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    android.view.View r2() {
        /*
            r12 = this;
            int r0 = r12.J()
            r1 = 1
            int r0 = r0 - r1
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f2978s
            r2.<init>(r3)
            int r3 = r12.f2978s
            r4 = 0
            r2.set(r4, r3, r1)
            int r3 = r12.f2982w
            r5 = -1
            if (r3 != r1) goto L_0x0020
            boolean r3 = r12.t2()
            if (r3 == 0) goto L_0x0020
            r3 = 1
            goto L_0x0021
        L_0x0020:
            r3 = -1
        L_0x0021:
            boolean r6 = r12.A
            if (r6 == 0) goto L_0x0027
            r6 = -1
            goto L_0x002b
        L_0x0027:
            int r0 = r0 + 1
            r6 = r0
            r0 = 0
        L_0x002b:
            if (r0 >= r6) goto L_0x002e
            r5 = 1
        L_0x002e:
            if (r0 == r6) goto L_0x00ab
            android.view.View r7 = r12.I(r0)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.f2994e
            int r9 = r9.f3016e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L_0x0054
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.f2994e
            boolean r9 = r12.T1(r9)
            if (r9 == 0) goto L_0x004d
            return r7
        L_0x004d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.f2994e
            int r9 = r9.f3016e
            r2.clear(r9)
        L_0x0054:
            boolean r9 = r8.f2995f
            if (r9 == 0) goto L_0x0059
            goto L_0x00a9
        L_0x0059:
            int r9 = r0 + r5
            if (r9 == r6) goto L_0x00a9
            android.view.View r9 = r12.I(r9)
            boolean r10 = r12.A
            if (r10 == 0) goto L_0x0077
            androidx.recyclerview.widget.p r10 = r12.f2980u
            int r10 = r10.d(r7)
            androidx.recyclerview.widget.p r11 = r12.f2980u
            int r11 = r11.d(r9)
            if (r10 >= r11) goto L_0x0074
            return r7
        L_0x0074:
            if (r10 != r11) goto L_0x008a
            goto L_0x0088
        L_0x0077:
            androidx.recyclerview.widget.p r10 = r12.f2980u
            int r10 = r10.g(r7)
            androidx.recyclerview.widget.p r11 = r12.f2980u
            int r11 = r11.g(r9)
            if (r10 <= r11) goto L_0x0086
            return r7
        L_0x0086:
            if (r10 != r11) goto L_0x008a
        L_0x0088:
            r10 = 1
            goto L_0x008b
        L_0x008a:
            r10 = 0
        L_0x008b:
            if (r10 == 0) goto L_0x00a9
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r8 = r8.f2994e
            int r8 = r8.f3016e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r9.f2994e
            int r9 = r9.f3016e
            int r8 = r8 - r9
            if (r8 >= 0) goto L_0x00a0
            r8 = 1
            goto L_0x00a1
        L_0x00a0:
            r8 = 0
        L_0x00a1:
            if (r3 >= 0) goto L_0x00a5
            r9 = 1
            goto L_0x00a6
        L_0x00a5:
            r9 = 0
        L_0x00a6:
            if (r8 == r9) goto L_0x00a9
            return r7
        L_0x00a9:
            int r0 = r0 + r5
            goto L_0x002e
        L_0x00ab:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.r2():android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int s(RecyclerView.b0 b0Var) {
        return W1(b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean s0() {
        return this.F != 0;
    }

    public void s2() {
        this.E.b();
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int t(RecyclerView.b0 b0Var) {
        return U1(b0Var);
    }

    boolean t2() {
        return Z() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int u(RecyclerView.b0 b0Var) {
        return V1(b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int v(RecyclerView.b0 b0Var) {
        return W1(b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int w1(int i8, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        return F2(i8, wVar, b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void x1(int i8) {
        e eVar = this.I;
        if (!(eVar == null || eVar.f3002a == i8)) {
            eVar.r();
        }
        this.C = i8;
        this.D = Integer.MIN_VALUE;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int y1(int i8, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        return F2(i8, wVar, b0Var);
    }

    void y2(int i8, RecyclerView.b0 b0Var) {
        int i9;
        int i10;
        if (i8 > 0) {
            i10 = k2();
            i9 = 1;
        } else {
            i10 = j2();
            i9 = -1;
        }
        this.f2984y.f3188a = true;
        O2(i10, b0Var);
        G2(i9);
        k kVar = this.f2984y;
        kVar.f3190c = i10 + kVar.f3191d;
        kVar.f3189b = Math.abs(i8);
    }
}
