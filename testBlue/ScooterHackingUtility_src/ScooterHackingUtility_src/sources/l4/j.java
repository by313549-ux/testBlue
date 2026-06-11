package l4;

import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import x6.a;

/* loaded from: classes.dex */
public class j extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    private final int f7619a;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f7620c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[][] f7621d;

    public j(InputStream inputStream) {
        this(inputStream, w1.c(inputStream));
    }

    public j(InputStream inputStream, int i8) {
        this(inputStream, i8, false);
    }

    public j(InputStream inputStream, int i8, boolean z7) {
        super(inputStream);
        this.f7619a = i8;
        this.f7620c = z7;
        this.f7621d = new byte[11];
    }

    public j(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    public j(byte[] bArr, boolean z7) {
        this(new ByteArrayInputStream(bArr), bArr.length, z7);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static int F(InputStream inputStream, int i8) {
        int i9 = i8 & 31;
        if (i9 != 31) {
            return i9;
        }
        int i10 = 0;
        int read = inputStream.read();
        if ((read & 127) != 0) {
            while (read >= 0 && (read & 128) != 0) {
                i10 = (i10 | (read & 127)) << 7;
                read = inputStream.read();
            }
            if (read >= 0) {
                return i10 | (read & 127);
            }
            throw new EOFException("EOF found inside tag value.");
        }
        throw new IOException("corrupted stream - invalid high tag number found");
    }

    /* INFO: Access modifiers changed from: package-private */
    public static s h(int i8, p1 p1Var, byte[][] bArr) {
        if (i8 == 10) {
            return g.m(k(p1Var, bArr));
        }
        if (i8 == 12) {
            return new g1(p1Var.g());
        }
        if (i8 == 30) {
            return new m0(j(p1Var));
        }
        switch (i8) {
            case 1:
                return c.m(k(p1Var, bArr));
            case 2:
                return new k(p1Var.g(), false);
            case 3:
                return b.n(p1Var.a(), p1Var);
            case 4:
                return new w0(p1Var.g());
            case 5:
                return u0.f7666a;
            case 6:
                return n.o(k(p1Var, bArr));
            default:
                switch (i8) {
                    case 18:
                        return new v0(p1Var.g());
                    case 19:
                        return new z0(p1Var.g());
                    case 20:
                        return new e1(p1Var.g());
                    case 21:
                        return new i1(p1Var.g());
                    case 22:
                        return new t0(p1Var.g());
                    case 23:
                        return new y(p1Var.g());
                    case 24:
                        return new i(p1Var.g());
                    case 25:
                        return new s0(p1Var.g());
                    case 26:
                        return new j1(p1Var.g());
                    case 27:
                        return new r0(p1Var.g());
                    case 28:
                        return new h1(p1Var.g());
                    default:
                        throw new IOException("unknown tag " + i8 + " encountered");
                }
        }
    }

    private static char[] j(p1 p1Var) {
        int read;
        int a8 = p1Var.a() / 2;
        char[] cArr = new char[a8];
        int i8 = 0;
        while (i8 < a8) {
            int read2 = p1Var.read();
            if (read2 < 0 || (read = p1Var.read()) < 0) {
                break;
            }
            i8++;
            cArr[i8] = (char) ((read2 << 8) | (read & 255));
        }
        return cArr;
    }

    private static byte[] k(p1 p1Var, byte[][] bArr) {
        int a8 = p1Var.a();
        if (p1Var.a() >= bArr.length) {
            return p1Var.g();
        }
        byte[] bArr2 = bArr[a8];
        if (bArr2 == null) {
            bArr2 = new byte[a8];
            bArr[a8] = bArr2;
        }
        a.c(p1Var, bArr2);
        return bArr2;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static int w(InputStream inputStream, int i8) {
        int read = inputStream.read();
        if (read < 0) {
            throw new EOFException("EOF found when length expected");
        } else if (read == 128) {
            return -1;
        } else {
            if (read <= 127) {
                return read;
            }
            int i9 = read & 127;
            if (i9 <= 4) {
                int i10 = 0;
                for (int i11 = 0; i11 < i9; i11++) {
                    int read2 = inputStream.read();
                    if (read2 >= 0) {
                        i10 = (i10 << 8) + read2;
                    } else {
                        throw new EOFException("EOF found reading length");
                    }
                }
                if (i10 < 0) {
                    throw new IOException("corrupted stream - negative length found");
                } else if (i10 < i8) {
                    return i10;
                } else {
                    throw new IOException("corrupted stream - out of bounds length found");
                }
            } else {
                throw new IOException("DER length more than 4 bytes: " + i9);
            }
        }
    }

    public s C() {
        int read = read();
        if (read > 0) {
            int F = F(this, read);
            boolean z7 = (read & 32) != 0;
            int t8 = t();
            if (t8 >= 0) {
                try {
                    return g(read, F, t8);
                } catch (IllegalArgumentException e8) {
                    throw new h("corrupted stream detected", e8);
                }
            } else if (z7) {
                w wVar = new w(new r1(this, this.f7619a), this.f7619a);
                if ((read & 64) != 0) {
                    return new a0(F, wVar).a();
                }
                if ((read & 128) != 0) {
                    return new j0(true, F, wVar).a();
                }
                if (F == 4) {
                    return new d0(wVar).a();
                }
                if (F == 8) {
                    return new p0(wVar).a();
                }
                if (F == 16) {
                    return new f0(wVar).a();
                }
                if (F == 17) {
                    return new h0(wVar).a();
                }
                throw new IOException("unknown BER object encountered");
            } else {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
        } else if (read != 0) {
            return null;
        } else {
            throw new IOException("unexpected end-of-contents marker");
        }
    }

    f a(p1 p1Var) {
        return new j(p1Var).e();
    }

    f e() {
        f fVar = new f();
        while (true) {
            s C = C();
            if (C == null) {
                return fVar;
            }
            fVar.a(C);
        }
    }

    protected s g(int i8, int i9, int i10) {
        boolean z7 = (i8 & 32) != 0;
        p1 p1Var = new p1(this, i10);
        if ((i8 & 64) != 0) {
            return new l0(z7, i9, p1Var.g());
        }
        if ((i8 & 128) != 0) {
            return new w(p1Var).c(z7, i9);
        }
        if (!z7) {
            return h(i9, p1Var, this.f7621d);
        }
        if (i9 == 4) {
            f a8 = a(p1Var);
            int c8 = a8.c();
            o[] oVarArr = new o[c8];
            for (int i11 = 0; i11 != c8; i11++) {
                oVarArr[i11] = (o) a8.b(i11);
            }
            return new c0(oVarArr);
        } else if (i9 == 8) {
            return new o0(a(p1Var));
        } else {
            if (i9 == 16) {
                return this.f7620c ? new t1(p1Var.g()) : q0.a(a(p1Var));
            }
            if (i9 == 17) {
                return q0.b(a(p1Var));
            }
            throw new IOException("unknown tag " + i9 + " encountered");
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public int m() {
        return this.f7619a;
    }

    protected int t() {
        return w(this, this.f7619a);
    }
}
