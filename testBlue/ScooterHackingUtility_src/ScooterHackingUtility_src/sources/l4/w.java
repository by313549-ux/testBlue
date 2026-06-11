package l4;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f7675a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7676b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[][] f7677c;

    public w(InputStream inputStream) {
        this(inputStream, w1.c(inputStream));
    }

    public w(InputStream inputStream, int i8) {
        this.f7675a = inputStream;
        this.f7676b = i8;
        this.f7677c = new byte[11];
    }

    private void e(boolean z7) {
        InputStream inputStream = this.f7675a;
        if (inputStream instanceof r1) {
            ((r1) inputStream).h(z7);
        }
    }

    e a(int i8) {
        if (i8 == 4) {
            return new d0(this);
        }
        if (i8 == 8) {
            return new p0(this);
        }
        if (i8 == 16) {
            return new f0(this);
        }
        if (i8 == 17) {
            return new h0(this);
        }
        throw new h("unknown BER object encountered: 0x" + Integer.toHexString(i8));
    }

    public e b() {
        int read = this.f7675a.read();
        if (read == -1) {
            return null;
        }
        boolean z7 = false;
        e(false);
        int F = j.F(this.f7675a, read);
        if ((read & 32) != 0) {
            z7 = true;
        }
        int w7 = j.w(this.f7675a, this.f7676b);
        if (w7 >= 0) {
            p1 p1Var = new p1(this.f7675a, w7);
            if ((read & 64) != 0) {
                return new l0(z7, F, p1Var.g());
            }
            if ((read & 128) != 0) {
                return new j0(z7, F, new w(p1Var));
            }
            if (z7) {
                if (F == 4) {
                    return new d0(new w(p1Var));
                }
                if (F == 8) {
                    return new p0(new w(p1Var));
                }
                if (F == 16) {
                    return new b1(new w(p1Var));
                }
                if (F == 17) {
                    return new d1(new w(p1Var));
                }
                throw new IOException("unknown tag " + F + " encountered");
            } else if (F == 4) {
                return new x0(p1Var);
            } else {
                try {
                    return j.h(F, p1Var, this.f7677c);
                } catch (IllegalArgumentException e8) {
                    throw new h("corrupted stream detected", e8);
                }
            }
        } else if (z7) {
            w wVar = new w(new r1(this.f7675a, this.f7676b), this.f7676b);
            return (read & 64) != 0 ? new a0(F, wVar) : (read & 128) != 0 ? new j0(true, F, wVar) : wVar.a(F);
        } else {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public s c(boolean z7, int i8) {
        if (!z7) {
            return new f1(false, i8, new w0(((p1) this.f7675a).g()));
        }
        f d8 = d();
        return this.f7675a instanceof r1 ? d8.c() == 1 ? new i0(true, i8, d8.b(0)) : new i0(false, i8, b0.a(d8)) : d8.c() == 1 ? new f1(true, i8, d8.b(0)) : new f1(false, i8, q0.a(d8));
    }

    /* INFO: Access modifiers changed from: package-private */
    public f d() {
        f fVar = new f();
        while (true) {
            e b8 = b();
            if (b8 == null) {
                return fVar;
            }
            fVar.a(b8 instanceof q1 ? ((q1) b8).a() : b8.c());
        }
    }
}
