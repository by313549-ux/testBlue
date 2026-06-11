package g4;

import f3.j;
import h4.a;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Objects;
import l3.d;
import v2.g;

/* loaded from: classes.dex */
public final class e implements g, f, Cloneable, ByteChannel {

    /* renamed from: a  reason: collision with root package name */
    public v f6667a;

    /* renamed from: c  reason: collision with root package name */
    private long f6668c;

    public long C(h hVar, long j8) {
        int i8;
        j.d(hVar, "targetBytes");
        long j9 = 0;
        if (j8 >= 0) {
            v vVar = this.f6667a;
            if (vVar == null) {
                return -1L;
            }
            if (T() - j8 < j8) {
                j9 = T();
                while (j9 > j8) {
                    vVar = vVar.f6707g;
                    j.b(vVar);
                    j9 -= vVar.f6703c - vVar.f6702b;
                }
                if (hVar.y() == 2) {
                    byte e8 = hVar.e(0);
                    byte e9 = hVar.e(1);
                    while (j9 < T()) {
                        byte[] bArr = vVar.f6701a;
                        i8 = (int) ((vVar.f6702b + j8) - j9);
                        int i9 = vVar.f6703c;
                        while (i8 < i9) {
                            byte b8 = bArr[i8];
                            if (!(b8 == e8 || b8 == e9)) {
                                i8++;
                            }
                        }
                        j9 += vVar.f6703c - vVar.f6702b;
                        vVar = vVar.f6706f;
                        j.b(vVar);
                        j8 = j9;
                    }
                    return -1L;
                }
                byte[] m8 = hVar.m();
                while (j9 < T()) {
                    byte[] bArr2 = vVar.f6701a;
                    i8 = (int) ((vVar.f6702b + j8) - j9);
                    int i10 = vVar.f6703c;
                    while (i8 < i10) {
                        byte b9 = bArr2[i8];
                        for (byte b10 : m8) {
                            if (b9 != b10) {
                            }
                        }
                        i8++;
                    }
                    j9 += vVar.f6703c - vVar.f6702b;
                    vVar = vVar.f6706f;
                    j.b(vVar);
                    j8 = j9;
                }
                return -1L;
            }
            while (true) {
                long j10 = (vVar.f6703c - vVar.f6702b) + j9;
                if (j10 > j8) {
                    break;
                }
                vVar = vVar.f6706f;
                j.b(vVar);
                j9 = j10;
            }
            if (hVar.y() == 2) {
                byte e10 = hVar.e(0);
                byte e11 = hVar.e(1);
                while (j9 < T()) {
                    byte[] bArr3 = vVar.f6701a;
                    i8 = (int) ((vVar.f6702b + j8) - j9);
                    int i11 = vVar.f6703c;
                    while (i8 < i11) {
                        byte b11 = bArr3[i8];
                        if (!(b11 == e10 || b11 == e11)) {
                            i8++;
                        }
                    }
                    j9 += vVar.f6703c - vVar.f6702b;
                    vVar = vVar.f6706f;
                    j.b(vVar);
                    j8 = j9;
                }
                return -1L;
            }
            byte[] m9 = hVar.m();
            while (j9 < T()) {
                byte[] bArr4 = vVar.f6701a;
                i8 = (int) ((vVar.f6702b + j8) - j9);
                int i12 = vVar.f6703c;
                while (i8 < i12) {
                    byte b12 = bArr4[i8];
                    for (byte b13 : m9) {
                        if (b12 != b13) {
                        }
                    }
                    i8++;
                }
                j9 += vVar.f6703c - vVar.f6702b;
                vVar = vVar.f6706f;
                j.b(vVar);
                j8 = j9;
            }
            return -1L;
            return (i8 - vVar.f6702b) + j9;
        }
        throw new IllegalArgumentException(("fromIndex < 0: " + j8).toString());
    }

    @Override // g4.y
    public void D(e eVar, long j8) {
        v vVar;
        v vVar2;
        j.d(eVar, "source");
        if (eVar != this) {
            c.b(eVar.T(), 0L, j8);
            while (j8 > 0) {
                v vVar3 = eVar.f6667a;
                j.b(vVar3);
                int i8 = vVar3.f6703c;
                j.b(eVar.f6667a);
                if (j8 < i8 - vVar.f6702b) {
                    v vVar4 = this.f6667a;
                    if (vVar4 != null) {
                        j.b(vVar4);
                        vVar2 = vVar4.f6707g;
                    } else {
                        vVar2 = null;
                    }
                    if (vVar2 != null && vVar2.f6705e) {
                        if ((vVar2.f6703c + j8) - (vVar2.f6704d ? 0 : vVar2.f6702b) <= 8192) {
                            v vVar5 = eVar.f6667a;
                            j.b(vVar5);
                            vVar5.f(vVar2, (int) j8);
                            eVar.S(eVar.T() - j8);
                            S(T() + j8);
                            return;
                        }
                    }
                    v vVar6 = eVar.f6667a;
                    j.b(vVar6);
                    eVar.f6667a = vVar6.e((int) j8);
                }
                v vVar7 = eVar.f6667a;
                j.b(vVar7);
                long j9 = vVar7.f6703c - vVar7.f6702b;
                eVar.f6667a = vVar7.b();
                v vVar8 = this.f6667a;
                if (vVar8 == null) {
                    this.f6667a = vVar7;
                    vVar7.f6707g = vVar7;
                    vVar7.f6706f = vVar7;
                } else {
                    j.b(vVar8);
                    v vVar9 = vVar8.f6707g;
                    j.b(vVar9);
                    vVar9.c(vVar7).a();
                }
                eVar.S(eVar.T() - j9);
                S(T() + j9);
                j8 -= j9;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    @Override // g4.g
    public boolean E() {
        return this.f6668c == 0;
    }

    public int F(byte[] bArr, int i8, int i9) {
        j.d(bArr, "sink");
        c.b(bArr.length, i8, i9);
        v vVar = this.f6667a;
        if (vVar == null) {
            return -1;
        }
        int min = Math.min(i9, vVar.f6703c - vVar.f6702b);
        byte[] bArr2 = vVar.f6701a;
        int i10 = vVar.f6702b;
        g.c(bArr2, bArr, i8, i10, i10 + min);
        vVar.f6702b += min;
        S(T() - min);
        if (vVar.f6702b != vVar.f6703c) {
            return min;
        }
        this.f6667a = vVar.b();
        w.b(vVar);
        return min;
    }

    public h H() {
        return l(T());
    }

    @Override // g4.g
    public byte[] I(long j8) {
        if (!(j8 >= 0 && j8 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j8).toString());
        } else if (T() >= j8) {
            byte[] bArr = new byte[(int) j8];
            J(bArr);
            return bArr;
        } else {
            throw new EOFException();
        }
    }

    public void J(byte[] bArr) {
        j.d(bArr, "sink");
        int i8 = 0;
        while (i8 < bArr.length) {
            int F = F(bArr, i8, bArr.length - i8);
            if (F != -1) {
                i8 += F;
            } else {
                throw new EOFException();
            }
        }
    }

    /* WARN: Removed duplicated region for block: B:31:0x009c  */
    /* WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* WARN: Removed duplicated region for block: B:41:0x00ae A[EDGE_INSN: B:41:0x00ae->B:36:0x00ae ?: BREAK  , SYNTHETIC] */
    @Override // g4.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long K() {
        /*
            r15 = this;
            long r0 = r15.T()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x00b8
            r0 = 0
            r4 = r2
            r1 = 0
        L_0x000d:
            g4.v r6 = r15.f6667a
            f3.j.b(r6)
            byte[] r7 = r6.f6701a
            int r8 = r6.f6702b
            int r9 = r6.f6703c
        L_0x0018:
            if (r8 >= r9) goto L_0x009a
            byte r10 = r7[r8]
            r11 = 48
            byte r11 = (byte) r11
            if (r10 < r11) goto L_0x0029
            r12 = 57
            byte r12 = (byte) r12
            if (r10 > r12) goto L_0x0029
            int r11 = r10 - r11
            goto L_0x0043
        L_0x0029:
            r11 = 97
            byte r11 = (byte) r11
            if (r10 < r11) goto L_0x0038
            r12 = 102(0x66, float:1.43E-43)
            byte r12 = (byte) r12
            if (r10 > r12) goto L_0x0038
        L_0x0033:
            int r11 = r10 - r11
            int r11 = r11 + 10
            goto L_0x0043
        L_0x0038:
            r11 = 65
            byte r11 = (byte) r11
            if (r10 < r11) goto L_0x007b
            r12 = 70
            byte r12 = (byte) r12
            if (r10 > r12) goto L_0x007b
            goto L_0x0033
        L_0x0043:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L_0x0053
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L_0x0018
        L_0x0053:
            g4.e r0 = new g4.e
            r0.<init>()
            g4.e r0 = r0.i(r4)
            g4.e r0 = r0.G(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.Q()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x007b:
            if (r0 == 0) goto L_0x007f
            r1 = 1
            goto L_0x009a
        L_0x007f:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = g4.c.e(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x009a:
            if (r8 != r9) goto L_0x00a6
            g4.v r7 = r6.b()
            r15.f6667a = r7
            g4.w.b(r6)
            goto L_0x00a8
        L_0x00a6:
            r6.f6702b = r8
        L_0x00a8:
            if (r1 != 0) goto L_0x00ae
            g4.v r6 = r15.f6667a
            if (r6 != 0) goto L_0x000d
        L_0x00ae:
            long r1 = r15.T()
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.S(r1)
            return r4
        L_0x00b8:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.e.K():long");
    }

    @Override // g4.g
    public String L(Charset charset) {
        j.d(charset, "charset");
        return P(this.f6668c, charset);
    }

    @Override // g4.g
    public byte M() {
        if (T() != 0) {
            v vVar = this.f6667a;
            j.b(vVar);
            int i8 = vVar.f6702b;
            int i9 = vVar.f6703c;
            int i10 = i8 + 1;
            byte b8 = vVar.f6701a[i8];
            S(T() - 1);
            if (i10 == i9) {
                this.f6667a = vVar.b();
                w.b(vVar);
            } else {
                vVar.f6702b = i10;
            }
            return b8;
        }
        throw new EOFException();
    }

    public int N() {
        return c.c(r());
    }

    public short O() {
        return c.d(o());
    }

    public String P(long j8, Charset charset) {
        j.d(charset, "charset");
        int i8 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (!(i8 >= 0 && j8 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j8).toString());
        } else if (this.f6668c < j8) {
            throw new EOFException();
        } else if (i8 == 0) {
            return "";
        } else {
            v vVar = this.f6667a;
            j.b(vVar);
            int i9 = vVar.f6702b;
            if (i9 + j8 > vVar.f6703c) {
                return new String(I(j8), charset);
            }
            int i10 = (int) j8;
            String str = new String(vVar.f6701a, i9, i10, charset);
            int i11 = vVar.f6702b + i10;
            vVar.f6702b = i11;
            this.f6668c -= j8;
            if (i11 == vVar.f6703c) {
                this.f6667a = vVar.b();
                w.b(vVar);
            }
            return str;
        }
    }

    public String Q() {
        return P(this.f6668c, d.f7555a);
    }

    public String R(long j8) {
        return P(j8, d.f7555a);
    }

    public final void S(long j8) {
        this.f6668c = j8;
    }

    public final long T() {
        return this.f6668c;
    }

    public final h U() {
        if (T() <= ((long) Integer.MAX_VALUE)) {
            return V((int) T());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + T()).toString());
    }

    public final h V(int i8) {
        if (i8 == 0) {
            return h.f6669e;
        }
        c.b(T(), 0L, i8);
        v vVar = this.f6667a;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i8) {
            j.b(vVar);
            int i12 = vVar.f6703c;
            int i13 = vVar.f6702b;
            if (i12 != i13) {
                i10 += i12 - i13;
                i11++;
                vVar = vVar.f6706f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i11];
        int[] iArr = new int[i11 * 2];
        v vVar2 = this.f6667a;
        int i14 = 0;
        while (i9 < i8) {
            j.b(vVar2);
            bArr[i14] = vVar2.f6701a;
            i9 += vVar2.f6703c - vVar2.f6702b;
            iArr[i14] = Math.min(i9, i8);
            iArr[i14 + i11] = vVar2.f6702b;
            vVar2.f6704d = true;
            i14++;
            vVar2 = vVar2.f6706f;
        }
        return new x(bArr, iArr);
    }

    public final v W(int i8) {
        boolean z7 = true;
        if (i8 < 1 || i8 > 8192) {
            z7 = false;
        }
        if (z7) {
            v vVar = this.f6667a;
            if (vVar == null) {
                v c8 = w.c();
                this.f6667a = c8;
                c8.f6707g = c8;
                c8.f6706f = c8;
                return c8;
            }
            j.b(vVar);
            v vVar2 = vVar.f6707g;
            j.b(vVar2);
            return (vVar2.f6703c + i8 > 8192 || !vVar2.f6705e) ? vVar2.c(w.c()) : vVar2;
        }
        throw new IllegalArgumentException("unexpected capacity".toString());
    }

    /* renamed from: X */
    public e v(h hVar) {
        j.d(hVar, "byteString");
        hVar.C(this, 0, hVar.y());
        return this;
    }

    /* renamed from: Y */
    public e d(byte[] bArr) {
        j.d(bArr, "source");
        return f(bArr, 0, bArr.length);
    }

    /* renamed from: Z */
    public e f(byte[] bArr, int i8, int i9) {
        j.d(bArr, "source");
        long j8 = i9;
        c.b(bArr.length, i8, j8);
        int i10 = i9 + i8;
        while (i8 < i10) {
            v W = W(1);
            int min = Math.min(i10 - i8, 8192 - W.f6703c);
            int i11 = i8 + min;
            g.c(bArr, W.f6701a, W.f6703c, i8, i11);
            W.f6703c += min;
            i8 = i11;
        }
        S(T() + j8);
        return this;
    }

    public final void a() {
        skip(T());
    }

    public long a0(a0 a0Var) {
        j.d(a0Var, "source");
        long j8 = 0;
        while (true) {
            long q8 = a0Var.q(this, 8192);
            if (q8 == -1) {
                return j8;
            }
            j8 += q8;
        }
    }

    @Override // g4.g, g4.f
    public e b() {
        return this;
    }

    /* renamed from: b0 */
    public e G(int i8) {
        v W = W(1);
        byte[] bArr = W.f6701a;
        int i9 = W.f6703c;
        W.f6703c = i9 + 1;
        bArr[i9] = (byte) i8;
        S(T() + 1);
        return this;
    }

    @Override // g4.a0
    public b0 c() {
        return b0.f6651d;
    }

    /* renamed from: c0 */
    public e B(long j8) {
        int i8 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i8 == 0) {
            return G(48);
        }
        boolean z7 = false;
        int i9 = 1;
        if (i8 < 0) {
            j8 = -j8;
            if (j8 < 0) {
                return A("-9223372036854775808");
            }
            z7 = true;
        }
        if (j8 >= 100000000) {
            i9 = j8 < 1000000000000L ? j8 < 10000000000L ? j8 < 1000000000 ? 9 : 10 : j8 < 100000000000L ? 11 : 12 : j8 < 1000000000000000L ? j8 < 10000000000000L ? 13 : j8 < 100000000000000L ? 14 : 15 : j8 < 100000000000000000L ? j8 < 10000000000000000L ? 16 : 17 : j8 < 1000000000000000000L ? 18 : 19;
        } else if (j8 >= 10000) {
            i9 = j8 < 1000000 ? j8 < 100000 ? 5 : 6 : j8 < 10000000 ? 7 : 8;
        } else if (j8 >= 100) {
            i9 = j8 < 1000 ? 3 : 4;
        } else if (j8 >= 10) {
            i9 = 2;
        }
        if (z7) {
            i9++;
        }
        v W = W(i9);
        byte[] bArr = W.f6701a;
        int i10 = W.f6703c + i9;
        while (j8 != 0) {
            long j9 = 10;
            i10--;
            bArr[i10] = a.a()[(int) (j8 % j9)];
            j8 /= j9;
        }
        if (z7) {
            bArr[i10 - 1] = (byte) 45;
        }
        W.f6703c += i9;
        S(T() + i9);
        return this;
    }

    @Override // g4.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* renamed from: d0 */
    public e i(long j8) {
        if (j8 == 0) {
            return G(48);
        }
        long j9 = (j8 >>> 1) | j8;
        long j10 = j9 | (j9 >>> 2);
        long j11 = j10 | (j10 >>> 4);
        long j12 = j11 | (j11 >>> 8);
        long j13 = j12 | (j12 >>> 16);
        long j14 = j13 | (j13 >>> 32);
        long j15 = j14 - ((j14 >>> 1) & 6148914691236517205L);
        long j16 = ((j15 >>> 2) & 3689348814741910323L) + (j15 & 3689348814741910323L);
        long j17 = ((j16 >>> 4) + j16) & 1085102592571150095L;
        long j18 = j17 + (j17 >>> 8);
        long j19 = j18 + (j18 >>> 16);
        int i8 = (int) ((((j19 & 63) + ((j19 >>> 32) & 63)) + 3) / 4);
        v W = W(i8);
        byte[] bArr = W.f6701a;
        int i9 = W.f6703c;
        for (int i10 = (i9 + i8) - 1; i10 >= i9; i10--) {
            bArr[i10] = a.a()[(int) (15 & j8)];
            j8 >>>= 4;
        }
        W.f6703c += i8;
        S(T() + i8);
        return this;
    }

    /* renamed from: e */
    public e clone() {
        return j();
    }

    /* renamed from: e0 */
    public e s(int i8) {
        v W = W(4);
        byte[] bArr = W.f6701a;
        int i9 = W.f6703c;
        int i10 = i9 + 1;
        bArr[i9] = (byte) ((i8 >>> 24) & 255);
        int i11 = i10 + 1;
        bArr[i10] = (byte) ((i8 >>> 16) & 255);
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((i8 >>> 8) & 255);
        bArr[i12] = (byte) (i8 & 255);
        W.f6703c = i12 + 1;
        S(T() + 4);
        return this;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (T() != eVar.T()) {
                return false;
            }
            if (T() != 0) {
                v vVar = this.f6667a;
                j.b(vVar);
                v vVar2 = eVar.f6667a;
                j.b(vVar2);
                int i8 = vVar.f6702b;
                int i9 = vVar2.f6702b;
                long j8 = 0;
                while (j8 < T()) {
                    long min = Math.min(vVar.f6703c - i8, vVar2.f6703c - i9);
                    for (long j9 = 0; j9 < min; j9++) {
                        i8++;
                        i9++;
                        if (vVar.f6701a[i8] != vVar2.f6701a[i9]) {
                            return false;
                        }
                    }
                    if (i8 == vVar.f6703c) {
                        vVar = vVar.f6706f;
                        j.b(vVar);
                        i8 = vVar.f6702b;
                    }
                    if (i9 == vVar2.f6703c) {
                        vVar2 = vVar2.f6706f;
                        j.b(vVar2);
                        i9 = vVar2.f6702b;
                    }
                    j8 += min;
                }
            }
        }
        return true;
    }

    /* renamed from: f0 */
    public e p(int i8) {
        v W = W(2);
        byte[] bArr = W.f6701a;
        int i9 = W.f6703c;
        int i10 = i9 + 1;
        bArr[i9] = (byte) ((i8 >>> 8) & 255);
        bArr[i10] = (byte) (i8 & 255);
        W.f6703c = i10 + 1;
        S(T() + 2);
        return this;
    }

    @Override // g4.f, g4.y, java.io.Flushable
    public void flush() {
    }

    public e g0(String str, int i8, int i9, Charset charset) {
        j.d(str, "string");
        j.d(charset, "charset");
        boolean z7 = true;
        if (i8 >= 0) {
            if (i9 >= i8) {
                if (i9 > str.length()) {
                    z7 = false;
                }
                if (!z7) {
                    throw new IllegalArgumentException(("endIndex > string.length: " + i9 + " > " + str.length()).toString());
                } else if (j.a(charset, d.f7555a)) {
                    return i0(str, i8, i9);
                } else {
                    String substring = str.substring(i8, i9);
                    j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Objects.requireNonNull(substring, "null cannot be cast to non-null type java.lang.String");
                    byte[] bytes = substring.getBytes(charset);
                    j.c(bytes, "(this as java.lang.String).getBytes(charset)");
                    return f(bytes, 0, bytes.length);
                }
            } else {
                throw new IllegalArgumentException(("endIndex < beginIndex: " + i9 + " < " + i8).toString());
            }
        } else {
            throw new IllegalArgumentException(("beginIndex < 0: " + i8).toString());
        }
    }

    public final long h() {
        long T = T();
        if (T == 0) {
            return 0L;
        }
        v vVar = this.f6667a;
        j.b(vVar);
        v vVar2 = vVar.f6707g;
        j.b(vVar2);
        int i8 = vVar2.f6703c;
        if (i8 < 8192 && vVar2.f6705e) {
            T -= i8 - vVar2.f6702b;
        }
        return T;
    }

    /* renamed from: h0 */
    public e A(String str) {
        j.d(str, "string");
        return i0(str, 0, str.length());
    }

    public int hashCode() {
        v vVar = this.f6667a;
        if (vVar == null) {
            return 0;
        }
        int i8 = 1;
        do {
            int i9 = vVar.f6703c;
            for (int i10 = vVar.f6702b; i10 < i9; i10++) {
                i8 = (i8 * 31) + vVar.f6701a[i10];
            }
            vVar = vVar.f6706f;
            j.b(vVar);
        } while (vVar != this.f6667a);
        return i8;
    }

    public e i0(String str, int i8, int i9) {
        long T;
        long j8;
        j.d(str, "string");
        if (i8 >= 0) {
            if (i9 >= i8) {
                if (i9 <= str.length()) {
                    while (i8 < i9) {
                        char charAt = str.charAt(i8);
                        if (charAt < 128) {
                            v W = W(1);
                            byte[] bArr = W.f6701a;
                            int i10 = W.f6703c - i8;
                            int min = Math.min(i9, 8192 - i10);
                            int i11 = i8 + 1;
                            bArr[i8 + i10] = (byte) charAt;
                            while (i11 < min) {
                                char charAt2 = str.charAt(i11);
                                if (charAt2 >= 128) {
                                    break;
                                }
                                i11++;
                                bArr[i11 + i10] = (byte) charAt2;
                            }
                            int i12 = W.f6703c;
                            int i13 = (i10 + i11) - i12;
                            W.f6703c = i12 + i13;
                            S(T() + i13);
                            i8 = i11;
                        } else {
                            if (charAt < 2048) {
                                v W2 = W(2);
                                byte[] bArr2 = W2.f6701a;
                                int i14 = W2.f6703c;
                                bArr2[i14] = (byte) ((charAt >> 6) | 192);
                                bArr2[i14 + 1] = (byte) ((charAt & '?') | 128);
                                W2.f6703c = i14 + 2;
                                T = T();
                                j8 = 2;
                            } else if (charAt < 55296 || charAt > 57343) {
                                v W3 = W(3);
                                byte[] bArr3 = W3.f6701a;
                                int i15 = W3.f6703c;
                                bArr3[i15] = (byte) ((charAt >> '\f') | 224);
                                bArr3[i15 + 1] = (byte) ((63 & (charAt >> 6)) | 128);
                                bArr3[i15 + 2] = (byte) ((charAt & '?') | 128);
                                W3.f6703c = i15 + 3;
                                T = T();
                                j8 = 3;
                            } else {
                                int i16 = i8 + 1;
                                char charAt3 = i16 < i9 ? str.charAt(i16) : (char) 0;
                                if (charAt > 56319 || 56320 > charAt3 || 57343 < charAt3) {
                                    G(63);
                                    i8 = i16;
                                } else {
                                    int i17 = (((charAt & 1023) << 10) | (charAt3 & 1023)) + 65536;
                                    v W4 = W(4);
                                    byte[] bArr4 = W4.f6701a;
                                    int i18 = W4.f6703c;
                                    bArr4[i18] = (byte) ((i17 >> 18) | 240);
                                    bArr4[i18 + 1] = (byte) (((i17 >> 12) & 63) | 128);
                                    bArr4[i18 + 2] = (byte) (((i17 >> 6) & 63) | 128);
                                    bArr4[i18 + 3] = (byte) ((i17 & 63) | 128);
                                    W4.f6703c = i18 + 4;
                                    S(T() + 4);
                                    i8 += 2;
                                }
                            }
                            S(T + j8);
                            i8++;
                        }
                    }
                    return this;
                }
                throw new IllegalArgumentException(("endIndex > string.length: " + i9 + " > " + str.length()).toString());
            }
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i9 + " < " + i8).toString());
        }
        throw new IllegalArgumentException(("beginIndex < 0: " + i8).toString());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final e j() {
        e eVar = new e();
        if (T() != 0) {
            v vVar = this.f6667a;
            j.b(vVar);
            v d8 = vVar.d();
            eVar.f6667a = d8;
            d8.f6707g = d8;
            d8.f6706f = d8;
            for (v vVar2 = vVar.f6706f; vVar2 != vVar; vVar2 = vVar2.f6706f) {
                v vVar3 = d8.f6707g;
                j.b(vVar3);
                j.b(vVar2);
                vVar3.c(vVar2.d());
            }
            eVar.S(T());
        }
        return eVar;
    }

    public e j0(int i8) {
        long T;
        long j8;
        if (i8 < 128) {
            G(i8);
        } else {
            if (i8 < 2048) {
                v W = W(2);
                byte[] bArr = W.f6701a;
                int i9 = W.f6703c;
                bArr[i9] = (byte) ((i8 >> 6) | 192);
                bArr[i9 + 1] = (byte) ((i8 & 63) | 128);
                W.f6703c = i9 + 2;
                T = T();
                j8 = 2;
            } else if (55296 <= i8 && 57343 >= i8) {
                G(63);
            } else if (i8 < 65536) {
                v W2 = W(3);
                byte[] bArr2 = W2.f6701a;
                int i10 = W2.f6703c;
                bArr2[i10] = (byte) ((i8 >> 12) | 224);
                bArr2[i10 + 1] = (byte) (((i8 >> 6) & 63) | 128);
                bArr2[i10 + 2] = (byte) ((i8 & 63) | 128);
                W2.f6703c = i10 + 3;
                T = T();
                j8 = 3;
            } else if (i8 <= 1114111) {
                v W3 = W(4);
                byte[] bArr3 = W3.f6701a;
                int i11 = W3.f6703c;
                bArr3[i11] = (byte) ((i8 >> 18) | 240);
                bArr3[i11 + 1] = (byte) (((i8 >> 12) & 63) | 128);
                bArr3[i11 + 2] = (byte) (((i8 >> 6) & 63) | 128);
                bArr3[i11 + 3] = (byte) ((i8 & 63) | 128);
                W3.f6703c = i11 + 4;
                T = T();
                j8 = 4;
            } else {
                throw new IllegalArgumentException("Unexpected code point: 0x" + c.f(i8));
            }
            S(T + j8);
        }
        return this;
    }

    public final e k(e eVar, long j8, long j9) {
        j.d(eVar, "out");
        c.b(T(), j8, j9);
        if (j9 != 0) {
            eVar.S(eVar.T() + j9);
            v vVar = this.f6667a;
            while (true) {
                j.b(vVar);
                int i8 = vVar.f6703c;
                int i9 = vVar.f6702b;
                if (j8 >= i8 - i9) {
                    j8 -= i8 - i9;
                    vVar = vVar.f6706f;
                }
            }
            while (j9 > 0) {
                j.b(vVar);
                v d8 = vVar.d();
                int i10 = d8.f6702b + ((int) j8);
                d8.f6702b = i10;
                d8.f6703c = Math.min(i10 + ((int) j9), d8.f6703c);
                v vVar2 = eVar.f6667a;
                if (vVar2 == null) {
                    d8.f6707g = d8;
                    d8.f6706f = d8;
                    eVar.f6667a = d8;
                } else {
                    j.b(vVar2);
                    v vVar3 = vVar2.f6707g;
                    j.b(vVar3);
                    vVar3.c(d8);
                }
                j9 -= d8.f6703c - d8.f6702b;
                vVar = vVar.f6706f;
                j8 = 0;
            }
        }
        return this;
    }

    @Override // g4.g
    public h l(long j8) {
        if (!(j8 >= 0 && j8 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j8).toString());
        } else if (T() < j8) {
            throw new EOFException();
        } else if (j8 < 4096) {
            return new h(I(j8));
        } else {
            h V = V((int) j8);
            skip(j8);
            return V;
        }
    }

    public final byte m(long j8) {
        c.b(T(), j8, 1L);
        v vVar = this.f6667a;
        if (vVar == null) {
            j.b(null);
            throw null;
        } else if (T() - j8 < j8) {
            long T = T();
            while (T > j8) {
                vVar = vVar.f6707g;
                j.b(vVar);
                T -= vVar.f6703c - vVar.f6702b;
            }
            j.b(vVar);
            return vVar.f6701a[(int) ((vVar.f6702b + j8) - T)];
        } else {
            long j9 = 0;
            while (true) {
                long j10 = (vVar.f6703c - vVar.f6702b) + j9;
                if (j10 > j8) {
                    j.b(vVar);
                    return vVar.f6701a[(int) ((vVar.f6702b + j8) - j9)];
                }
                vVar = vVar.f6706f;
                j.b(vVar);
                j9 = j10;
            }
        }
    }

    @Override // g4.g
    public String n(long j8) {
        if (j8 >= 0) {
            long j9 = Long.MAX_VALUE;
            if (j8 != Long.MAX_VALUE) {
                j9 = j8 + 1;
            }
            byte b8 = (byte) 10;
            long t8 = t(b8, 0L, j9);
            if (t8 != -1) {
                return a.b(this, t8);
            }
            if (j9 < T() && m(j9 - 1) == ((byte) 13) && m(j9) == b8) {
                return a.b(this, j9);
            }
            e eVar = new e();
            k(eVar, 0L, Math.min(32, T()));
            throw new EOFException("\\n not found: limit=" + Math.min(T(), j8) + " content=" + eVar.H().l() + (char) 8230);
        }
        throw new IllegalArgumentException(("limit < 0: " + j8).toString());
    }

    @Override // g4.g
    public short o() {
        if (T() >= 2) {
            v vVar = this.f6667a;
            j.b(vVar);
            int i8 = vVar.f6702b;
            int i9 = vVar.f6703c;
            if (i9 - i8 < 2) {
                return (short) (((M() & 255) << 8) | (M() & 255));
            }
            byte[] bArr = vVar.f6701a;
            int i10 = i8 + 1;
            int i11 = i10 + 1;
            int i12 = ((bArr[i8] & 255) << 8) | (bArr[i10] & 255);
            S(T() - 2);
            if (i11 == i9) {
                this.f6667a = vVar.b();
                w.b(vVar);
            } else {
                vVar.f6702b = i11;
            }
            return (short) i12;
        }
        throw new EOFException();
    }

    @Override // g4.a0
    public long q(e eVar, long j8) {
        j.d(eVar, "sink");
        if (!(j8 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
        } else if (T() == 0) {
            return -1L;
        } else {
            if (j8 > T()) {
                j8 = T();
            }
            eVar.D(this, j8);
            return j8;
        }
    }

    @Override // g4.g
    public int r() {
        if (T() >= 4) {
            v vVar = this.f6667a;
            j.b(vVar);
            int i8 = vVar.f6702b;
            int i9 = vVar.f6703c;
            if (i9 - i8 < 4) {
                return ((M() & 255) << 24) | ((M() & 255) << 16) | ((M() & 255) << 8) | (M() & 255);
            }
            byte[] bArr = vVar.f6701a;
            int i10 = i8 + 1;
            int i11 = i10 + 1;
            int i12 = ((bArr[i8] & 255) << 24) | ((bArr[i10] & 255) << 16);
            int i13 = i11 + 1;
            int i14 = i12 | ((bArr[i11] & 255) << 8);
            int i15 = i13 + 1;
            int i16 = i14 | (bArr[i13] & 255);
            S(T() - 4);
            if (i15 == i9) {
                this.f6667a = vVar.b();
                w.b(vVar);
            } else {
                vVar.f6702b = i15;
            }
            return i16;
        }
        throw new EOFException();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        j.d(byteBuffer, "sink");
        v vVar = this.f6667a;
        if (vVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), vVar.f6703c - vVar.f6702b);
        byteBuffer.put(vVar.f6701a, vVar.f6702b, min);
        int i8 = vVar.f6702b + min;
        vVar.f6702b = i8;
        this.f6668c -= min;
        if (i8 == vVar.f6703c) {
            this.f6667a = vVar.b();
            w.b(vVar);
        }
        return min;
    }

    @Override // g4.g
    public void skip(long j8) {
        while (j8 > 0) {
            v vVar = this.f6667a;
            if (vVar != null) {
                int min = (int) Math.min(j8, vVar.f6703c - vVar.f6702b);
                long j9 = min;
                S(T() - j9);
                j8 -= j9;
                int i8 = vVar.f6702b + min;
                vVar.f6702b = i8;
                if (i8 == vVar.f6703c) {
                    this.f6667a = vVar.b();
                    w.b(vVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public long t(byte b8, long j8, long j9) {
        v vVar;
        int i8;
        long j10 = 0;
        if (0 <= j8 && j9 >= j8) {
            if (j9 > T()) {
                j9 = T();
            }
            if (j8 == j9 || (vVar = this.f6667a) == null) {
                return -1L;
            }
            if (T() - j8 < j8) {
                j10 = T();
                while (j10 > j8) {
                    vVar = vVar.f6707g;
                    j.b(vVar);
                    j10 -= vVar.f6703c - vVar.f6702b;
                }
                while (j10 < j9) {
                    byte[] bArr = vVar.f6701a;
                    int min = (int) Math.min(vVar.f6703c, (vVar.f6702b + j9) - j10);
                    i8 = (int) ((vVar.f6702b + j8) - j10);
                    while (i8 < min) {
                        if (bArr[i8] != b8) {
                            i8++;
                        }
                    }
                    j10 += vVar.f6703c - vVar.f6702b;
                    vVar = vVar.f6706f;
                    j.b(vVar);
                    j8 = j10;
                }
                return -1L;
            }
            while (true) {
                long j11 = (vVar.f6703c - vVar.f6702b) + j10;
                if (j11 > j8) {
                    break;
                }
                vVar = vVar.f6706f;
                j.b(vVar);
                j10 = j11;
            }
            while (j10 < j9) {
                byte[] bArr2 = vVar.f6701a;
                int min2 = (int) Math.min(vVar.f6703c, (vVar.f6702b + j9) - j10);
                i8 = (int) ((vVar.f6702b + j8) - j10);
                while (i8 < min2) {
                    if (bArr2[i8] != b8) {
                        i8++;
                    }
                }
                j10 += vVar.f6703c - vVar.f6702b;
                vVar = vVar.f6706f;
                j.b(vVar);
                j8 = j10;
            }
            return -1L;
            return (i8 - vVar.f6702b) + j10;
        }
        throw new IllegalArgumentException(("size=" + T() + " fromIndex=" + j8 + " toIndex=" + j9).toString());
    }

    public String toString() {
        return U().toString();
    }

    @Override // g4.g
    public int u(r rVar) {
        j.d(rVar, "options");
        int d8 = a.d(this, rVar, false, 2, null);
        if (d8 == -1) {
            return -1;
        }
        skip(rVar.d()[d8].y());
        return d8;
    }

    public long w(h hVar) {
        j.d(hVar, "targetBytes");
        return C(hVar, 0L);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        j.d(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i8 = remaining;
        while (i8 > 0) {
            v W = W(1);
            int min = Math.min(i8, 8192 - W.f6703c);
            byteBuffer.get(W.f6701a, W.f6703c, min);
            i8 -= min;
            W.f6703c += min;
        }
        this.f6668c += remaining;
        return remaining;
    }

    @Override // g4.g
    public String x() {
        return n(Long.MAX_VALUE);
    }

    @Override // g4.g
    public byte[] y() {
        return I(T());
    }

    @Override // g4.g
    public void z(long j8) {
        if (this.f6668c < j8) {
            throw new EOFException();
        }
    }
}
