package e2;

import b2.j;
import b2.l;
import b2.m;
import b2.o;
import j2.c;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class g extends c {
    private static final Writer H = new a();
    private static final o Q = new o("closed");

    /* renamed from: y  reason: collision with root package name */
    private String f6306y;

    /* renamed from: x  reason: collision with root package name */
    private final List<j> f6305x = new ArrayList();

    /* renamed from: z  reason: collision with root package name */
    private j f6307z = l.f3629a;

    /* loaded from: classes.dex */
    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i8, int i9) {
            throw new AssertionError();
        }
    }

    public g() {
        super(H);
    }

    private j e0() {
        List<j> list = this.f6305x;
        return list.get(list.size() - 1);
    }

    private void f0(j jVar) {
        if (this.f6306y != null) {
            if (!jVar.e() || t()) {
                ((m) e0()).h(this.f6306y, jVar);
            }
            this.f6306y = null;
        } else if (this.f6305x.isEmpty()) {
            this.f6307z = jVar;
        } else {
            j e02 = e0();
            if (e02 instanceof b2.g) {
                ((b2.g) e02).h(jVar);
                return;
            }
            throw new IllegalStateException();
        }
    }

    @Override // j2.c
    public c H(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f6305x.isEmpty() || this.f6306y != null) {
            throw new IllegalStateException();
        } else if (e0() instanceof m) {
            this.f6306y = str;
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // j2.c
    public c N() {
        f0(l.f3629a);
        return this;
    }

    @Override // j2.c
    public c X(long j8) {
        f0(new o(Long.valueOf(j8)));
        return this;
    }

    @Override // j2.c
    public c Y(Boolean bool) {
        if (bool == null) {
            return N();
        }
        f0(new o(bool));
        return this;
    }

    @Override // j2.c
    public c Z(Number number) {
        if (number == null) {
            return N();
        }
        if (!C()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        f0(new o(number));
        return this;
    }

    @Override // j2.c
    public c a0(String str) {
        if (str == null) {
            return N();
        }
        f0(new o(str));
        return this;
    }

    @Override // j2.c
    public c b0(boolean z7) {
        f0(new o(Boolean.valueOf(z7)));
        return this;
    }

    @Override // j2.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f6305x.isEmpty()) {
            this.f6305x.add(Q);
            return;
        }
        throw new IOException("Incomplete document");
    }

    public j d0() {
        if (this.f6305x.isEmpty()) {
            return this.f6307z;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f6305x);
    }

    @Override // j2.c, java.io.Flushable
    public void flush() {
    }

    @Override // j2.c
    public c g() {
        b2.g gVar = new b2.g();
        f0(gVar);
        this.f6305x.add(gVar);
        return this;
    }

    @Override // j2.c
    public c h() {
        m mVar = new m();
        f0(mVar);
        this.f6305x.add(mVar);
        return this;
    }

    @Override // j2.c
    public c k() {
        if (this.f6305x.isEmpty() || this.f6306y != null) {
            throw new IllegalStateException();
        } else if (e0() instanceof b2.g) {
            List<j> list = this.f6305x;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // j2.c
    public c m() {
        if (this.f6305x.isEmpty() || this.f6306y != null) {
            throw new IllegalStateException();
        } else if (e0() instanceof m) {
            List<j> list = this.f6305x;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }
}
