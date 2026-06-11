package i3;

import a3.c;
import f3.h;
import v2.k;

/* loaded from: classes.dex */
public class a implements Iterable<Character>, g3.a {

    /* renamed from: e  reason: collision with root package name */
    public static final C0106a f6988e = new C0106a(null);

    /* renamed from: a  reason: collision with root package name */
    private final char f6989a;

    /* renamed from: c  reason: collision with root package name */
    private final char f6990c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6991d;

    /* renamed from: i3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0106a {
        private C0106a() {
        }

        public /* synthetic */ C0106a(h hVar) {
            this();
        }
    }

    public a(char c8, char c9, int i8) {
        if (i8 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i8 != Integer.MIN_VALUE) {
            this.f6989a = c8;
            this.f6990c = (char) c.b(c8, c9, i8);
            this.f6991d = i8;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public final char a() {
        return this.f6989a;
    }

    public final char b() {
        return this.f6990c;
    }

    /* renamed from: c */
    public k iterator() {
        return new b(this.f6989a, this.f6990c, this.f6991d);
    }
}
