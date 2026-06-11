package m3;

import e3.p;
import f3.h;
import f3.j;
import java.util.Objects;
import l3.q;
import m3.b2;
import u2.r;
import x2.g;

/* loaded from: classes.dex */
public final class e0 extends x2.a implements b2<String> {

    /* renamed from: c  reason: collision with root package name */
    public static final a f8242c = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final long f8243a;

    /* loaded from: classes.dex */
    public static final class a implements g.c<e0> {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    public e0(long j8) {
        super(f8242c);
        this.f8243a = j8;
    }

    public final long P() {
        return this.f8243a;
    }

    /* renamed from: Q */
    public void w(g gVar, String str) {
        Thread.currentThread().setName(str);
    }

    /* renamed from: R */
    public String F(g gVar) {
        String str;
        int S;
        f0 f0Var = (f0) gVar.get(f0.f8247c);
        if (f0Var == null || (str = f0Var.P()) == null) {
            str = "coroutine";
        }
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        S = q.S(name, " @", 0, false, 6, null);
        if (S < 0) {
            S = name.length();
        }
        StringBuilder sb = new StringBuilder(str.length() + S + 10);
        Objects.requireNonNull(name, "null cannot be cast to non-null type java.lang.String");
        String substring = name.substring(0, S);
        j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        sb.append(substring);
        sb.append(" @");
        sb.append(str);
        sb.append('#');
        sb.append(this.f8243a);
        r rVar = r.f10475a;
        String sb2 = sb.toString();
        j.c(sb2, "StringBuilder(capacity).…builderAction).toString()");
        currentThread.setName(sb2);
        return name;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof e0) && this.f8243a == ((e0) obj).f8243a;
        }
        return true;
    }

    @Override // x2.a, x2.g
    public <R> R fold(R r8, p<? super R, ? super g.b, ? extends R> pVar) {
        return (R) b2.a.a(this, r8, pVar);
    }

    @Override // x2.a, x2.g.b, x2.g
    public <E extends g.b> E get(g.c<E> cVar) {
        return (E) b2.a.b(this, cVar);
    }

    public int hashCode() {
        long j8 = this.f8243a;
        return (int) (j8 ^ (j8 >>> 32));
    }

    @Override // x2.a, x2.g
    public g minusKey(g.c<?> cVar) {
        return b2.a.c(this, cVar);
    }

    @Override // x2.a, x2.g
    public g plus(g gVar) {
        return b2.a.d(this, gVar);
    }

    public String toString() {
        return "CoroutineId(" + this.f8243a + ')';
    }
}
