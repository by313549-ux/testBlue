package i3;

import a3.c;
import f3.h;
import v2.a0;

/* loaded from: classes.dex */
public class d implements Iterable<Integer>, g3.a {

    /* renamed from: e  reason: collision with root package name */
    public static final a f6998e = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final int f6999a;

    /* renamed from: c  reason: collision with root package name */
    private final int f7000c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7001d;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final d a(int i8, int i9, int i10) {
            return new d(i8, i9, i10);
        }
    }

    public d(int i8, int i9, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i10 != Integer.MIN_VALUE) {
            this.f6999a = i8;
            this.f7000c = c.b(i8, i9, i10);
            this.f7001d = i10;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public final int a() {
        return this.f6999a;
    }

    public final int b() {
        return this.f7000c;
    }

    public final int c() {
        return this.f7001d;
    }

    /* renamed from: d */
    public a0 iterator() {
        return new e(this.f6999a, this.f7000c, this.f7001d);
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            if (!isEmpty() || !((d) obj).isEmpty()) {
                d dVar = (d) obj;
                if (!(this.f6999a == dVar.f6999a && this.f7000c == dVar.f7000c && this.f7001d == dVar.f7001d)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f6999a * 31) + this.f7000c) * 31) + this.f7001d;
    }

    public boolean isEmpty() {
        if (this.f7001d > 0) {
            if (this.f6999a > this.f7000c) {
                return true;
            }
        } else if (this.f6999a < this.f7000c) {
            return true;
        }
        return false;
    }

    public String toString() {
        int i8;
        StringBuilder sb;
        if (this.f7001d > 0) {
            sb = new StringBuilder();
            sb.append(this.f6999a);
            sb.append("..");
            sb.append(this.f7000c);
            sb.append(" step ");
            i8 = this.f7001d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f6999a);
            sb.append(" downTo ");
            sb.append(this.f7000c);
            sb.append(" step ");
            i8 = -this.f7001d;
        }
        sb.append(i8);
        return sb.toString();
    }
}
