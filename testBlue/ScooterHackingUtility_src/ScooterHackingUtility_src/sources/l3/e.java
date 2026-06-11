package l3;

import e3.p;
import i3.f;
import i3.i;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import u2.j;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e implements k3.e<f> {

    /* renamed from: a  reason: collision with root package name */
    private final CharSequence f7564a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7565b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7566c;

    /* renamed from: d  reason: collision with root package name */
    private final p<CharSequence, Integer, j<Integer, Integer>> f7567d;

    /* loaded from: classes.dex */
    public static final class a implements Iterator<f>, g3.a {

        /* renamed from: a  reason: collision with root package name */
        private int f7568a = -1;

        /* renamed from: c  reason: collision with root package name */
        private int f7569c;

        /* renamed from: d  reason: collision with root package name */
        private int f7570d;

        /* renamed from: e  reason: collision with root package name */
        private f f7571e;

        /* renamed from: g  reason: collision with root package name */
        private int f7572g;

        a() {
            int f8;
            f8 = i.f(e.this.f7565b, 0, e.this.f7564a.length());
            this.f7569c = f8;
            this.f7570d = f8;
        }

        /* WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
            if (r0 < r6.f7573h.f7566c) goto L_0x0023;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final void a() {
            /*
                r6 = this;
                int r0 = r6.f7570d
                r1 = 0
                if (r0 >= 0) goto L_0x000c
                r6.f7568a = r1
                r0 = 0
                r6.f7571e = r0
                goto L_0x0099
            L_0x000c:
                l3.e r0 = l3.e.this
                int r0 = l3.e.d(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L_0x0023
                int r0 = r6.f7572g
                int r0 = r0 + r3
                r6.f7572g = r0
                l3.e r4 = l3.e.this
                int r4 = l3.e.d(r4)
                if (r0 >= r4) goto L_0x0031
            L_0x0023:
                int r0 = r6.f7570d
                l3.e r4 = l3.e.this
                java.lang.CharSequence r4 = l3.e.c(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L_0x0047
            L_0x0031:
                int r0 = r6.f7569c
                i3.f r1 = new i3.f
                l3.e r4 = l3.e.this
                java.lang.CharSequence r4 = l3.e.c(r4)
                int r4 = l3.q.H(r4)
                r1.<init>(r0, r4)
            L_0x0042:
                r6.f7571e = r1
            L_0x0044:
                r6.f7570d = r2
                goto L_0x0097
            L_0x0047:
                l3.e r0 = l3.e.this
                e3.p r0 = l3.e.b(r0)
                l3.e r4 = l3.e.this
                java.lang.CharSequence r4 = l3.e.c(r4)
                int r5 = r6.f7570d
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.k(r4, r5)
                u2.j r0 = (u2.j) r0
                if (r0 != 0) goto L_0x0073
                int r0 = r6.f7569c
                i3.f r1 = new i3.f
                l3.e r4 = l3.e.this
                java.lang.CharSequence r4 = l3.e.c(r4)
                int r4 = l3.q.H(r4)
                r1.<init>(r0, r4)
                goto L_0x0042
            L_0x0073:
                java.lang.Object r2 = r0.a()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.c()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f7569c
                i3.f r4 = i3.g.i(r4, r2)
                r6.f7571e = r4
                int r2 = r2 + r0
                r6.f7569c = r2
                if (r0 != 0) goto L_0x0095
                r1 = 1
            L_0x0095:
                int r2 = r2 + r1
                goto L_0x0044
            L_0x0097:
                r6.f7568a = r3
            L_0x0099:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: l3.e.a.a():void");
        }

        /* renamed from: b */
        public f next() {
            if (this.f7568a == -1) {
                a();
            }
            if (this.f7568a != 0) {
                f fVar = this.f7571e;
                Objects.requireNonNull(fVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
                this.f7571e = null;
                this.f7568a = -1;
                return fVar;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f7568a == -1) {
                a();
            }
            return this.f7568a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* WARN: Multi-variable type inference failed */
    public e(CharSequence charSequence, int i8, int i9, p<? super CharSequence, ? super Integer, j<Integer, Integer>> pVar) {
        f3.j.d(charSequence, "input");
        f3.j.d(pVar, "getNextMatch");
        this.f7564a = charSequence;
        this.f7565b = i8;
        this.f7566c = i9;
        this.f7567d = pVar;
    }

    @Override // k3.e
    public Iterator<f> iterator() {
        return new a();
    }
}
