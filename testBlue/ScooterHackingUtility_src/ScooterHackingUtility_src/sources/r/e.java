package r;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import r.d;
import s.c;
import s.f;
import s.l;
import s.n;
import s.p;

/* loaded from: classes.dex */
public class e {
    public static float J0 = 0.5f;
    boolean A0;
    boolean B0;
    private boolean K;
    public d V;
    public d[] W;
    public b[] Z;

    /* renamed from: c  reason: collision with root package name */
    public c f9573c;

    /* renamed from: d  reason: collision with root package name */
    public c f9575d;

    /* renamed from: m0  reason: collision with root package name */
    protected int f9594m0;

    /* renamed from: n0  reason: collision with root package name */
    protected int f9596n0;

    /* renamed from: o  reason: collision with root package name */
    public String f9597o;

    /* renamed from: o0  reason: collision with root package name */
    float f9598o0;

    /* renamed from: p0  reason: collision with root package name */
    float f9600p0;

    /* renamed from: q0  reason: collision with root package name */
    private Object f9602q0;

    /* renamed from: v0  reason: collision with root package name */
    boolean f9612v0;

    /* renamed from: w0  reason: collision with root package name */
    boolean f9614w0;

    /* renamed from: a  reason: collision with root package name */
    public boolean f9569a = false;

    /* renamed from: b  reason: collision with root package name */
    public p[] f9571b = new p[2];

    /* renamed from: e  reason: collision with root package name */
    public l f9577e = null;

    /* renamed from: f  reason: collision with root package name */
    public n f9579f = null;

    /* renamed from: g  reason: collision with root package name */
    public boolean[] f9581g = {true, true};

    /* renamed from: h  reason: collision with root package name */
    boolean f9583h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f9585i = true;

    /* renamed from: j  reason: collision with root package name */
    private boolean f9587j = false;

    /* renamed from: k  reason: collision with root package name */
    private boolean f9589k = true;

    /* renamed from: l  reason: collision with root package name */
    private int f9591l = -1;

    /* renamed from: m  reason: collision with root package name */
    private int f9593m = -1;

    /* renamed from: n  reason: collision with root package name */
    public q.a f9595n = new q.a(this);

    /* renamed from: p  reason: collision with root package name */
    private boolean f9599p = false;

    /* renamed from: q  reason: collision with root package name */
    private boolean f9601q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f9603r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f9605s = false;

    /* renamed from: t  reason: collision with root package name */
    public int f9607t = -1;

    /* renamed from: u  reason: collision with root package name */
    public int f9609u = -1;

    /* renamed from: v  reason: collision with root package name */
    private int f9611v = 0;

    /* renamed from: w  reason: collision with root package name */
    public int f9613w = 0;

    /* renamed from: x  reason: collision with root package name */
    public int f9615x = 0;

    /* renamed from: y  reason: collision with root package name */
    public int[] f9617y = new int[2];

    /* renamed from: z  reason: collision with root package name */
    public int f9619z = 0;
    public int A = 0;
    public float B = 1.0f;
    public int C = 0;
    public int D = 0;
    public float E = 1.0f;
    int F = -1;
    float G = 1.0f;
    private int[] H = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    private float I = 0.0f;
    private boolean J = false;
    private boolean L = false;
    private int M = 0;
    private int N = 0;
    public d O = new d(this, d.b.LEFT);
    public d P = new d(this, d.b.TOP);
    public d Q = new d(this, d.b.RIGHT);
    public d R = new d(this, d.b.BOTTOM);
    public d S = new d(this, d.b.BASELINE);
    d T = new d(this, d.b.CENTER_X);
    d U = new d(this, d.b.CENTER_Y);
    protected ArrayList<d> X = new ArrayList<>();
    private boolean[] Y = new boolean[2];

    /* renamed from: a0  reason: collision with root package name */
    public e f9570a0 = null;

    /* renamed from: b0  reason: collision with root package name */
    int f9572b0 = 0;

    /* renamed from: c0  reason: collision with root package name */
    int f9574c0 = 0;

    /* renamed from: d0  reason: collision with root package name */
    public float f9576d0 = 0.0f;

    /* renamed from: e0  reason: collision with root package name */
    protected int f9578e0 = -1;

    /* renamed from: f0  reason: collision with root package name */
    protected int f9580f0 = 0;

    /* renamed from: g0  reason: collision with root package name */
    protected int f9582g0 = 0;

    /* renamed from: h0  reason: collision with root package name */
    int f9584h0 = 0;

    /* renamed from: i0  reason: collision with root package name */
    int f9586i0 = 0;

    /* renamed from: j0  reason: collision with root package name */
    protected int f9588j0 = 0;

    /* renamed from: k0  reason: collision with root package name */
    protected int f9590k0 = 0;

    /* renamed from: l0  reason: collision with root package name */
    int f9592l0 = 0;

    /* renamed from: r0  reason: collision with root package name */
    private int f9604r0 = 0;

    /* renamed from: s0  reason: collision with root package name */
    private int f9606s0 = 0;

    /* renamed from: t0  reason: collision with root package name */
    private String f9608t0 = null;

    /* renamed from: u0  reason: collision with root package name */
    private String f9610u0 = null;

    /* renamed from: x0  reason: collision with root package name */
    boolean f9616x0 = false;

    /* renamed from: y0  reason: collision with root package name */
    int f9618y0 = 0;

    /* renamed from: z0  reason: collision with root package name */
    int f9620z0 = 0;
    public float[] C0 = {-1.0f, -1.0f};
    protected e[] D0 = {null, null};
    protected e[] E0 = {null, null};
    e F0 = null;
    e G0 = null;
    public int H0 = -1;
    public int I0 = -1;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9621a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f9622b;

        static {
            int[] iArr = new int[b.values().length];
            f9622b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9622b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9622b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9622b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[d.b.values().length];
            f9621a = iArr2;
            try {
                iArr2[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9621a[d.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9621a[d.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9621a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9621a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9621a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9621a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9621a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9621a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public e() {
        d dVar = new d(this, d.b.CENTER);
        this.V = dVar;
        this.W = new d[]{this.O, this.Q, this.P, this.R, this.S, dVar};
        b bVar = b.FIXED;
        this.Z = new b[]{bVar, bVar};
        float f8 = J0;
        this.f9598o0 = f8;
        this.f9600p0 = f8;
        d();
    }

    private void N(StringBuilder sb, String str, int i8, int i9, int i10, int i11, int i12, int i13, float f8, float f9) {
        sb.append(str);
        sb.append(" :  {\n");
        v0(sb, "      size", i8, 0);
        v0(sb, "      min", i9, 0);
        v0(sb, "      max", i10, Integer.MAX_VALUE);
        v0(sb, "      matchMin", i12, 0);
        v0(sb, "      matchDef", i13, 0);
        u0(sb, "      matchPercent", f8, 1.0f);
        sb.append("    },\n");
    }

    private void O(StringBuilder sb, String str, d dVar) {
        if (dVar.f9554f != null) {
            sb.append("    ");
            sb.append(str);
            sb.append(" : [ '");
            sb.append(dVar.f9554f);
            sb.append("'");
            if (!(dVar.f9556h == Integer.MIN_VALUE && dVar.f9555g == 0)) {
                sb.append(",");
                sb.append(dVar.f9555g);
                if (dVar.f9556h != Integer.MIN_VALUE) {
                    sb.append(",");
                    sb.append(dVar.f9556h);
                    sb.append(",");
                }
            }
            sb.append(" ] ,\n");
        }
    }

    private void d() {
        this.X.add(this.O);
        this.X.add(this.P);
        this.X.add(this.Q);
        this.X.add(this.R);
        this.X.add(this.T);
        this.X.add(this.U);
        this.X.add(this.V);
        this.X.add(this.S);
    }

    private boolean d0(int i8) {
        int i9 = i8 * 2;
        d[] dVarArr = this.W;
        if (!(dVarArr[i9].f9554f == null || dVarArr[i9].f9554f.f9554f == dVarArr[i9])) {
            int i10 = i9 + 1;
            if (dVarArr[i10].f9554f != null && dVarArr[i10].f9554f.f9554f == dVarArr[i10]) {
                return true;
            }
        }
        return false;
    }

    /* WARN: Code restructure failed: missing block: B:263:0x0455, code lost:
        if ((r4 instanceof r.a) != false) goto L_0x045a;
     */
    /* WARN: Removed duplicated region for block: B:111:0x01d3 A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:198:0x0316  */
    /* WARN: Removed duplicated region for block: B:199:0x031a  */
    /* WARN: Removed duplicated region for block: B:241:0x03de  */
    /* WARN: Removed duplicated region for block: B:249:0x0422  */
    /* WARN: Removed duplicated region for block: B:257:0x0445  */
    /* WARN: Removed duplicated region for block: B:269:0x0476  */
    /* WARN: Removed duplicated region for block: B:282:0x0498  */
    /* WARN: Removed duplicated region for block: B:312:0x04e1  */
    /* WARN: Removed duplicated region for block: B:319:0x04f3 A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:331:0x050f A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:352:0x0546 A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:35:0x0092  */
    /* WARN: Removed duplicated region for block: B:36:0x0096  */
    /* WARN: Removed duplicated region for block: B:378:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* WARN: Removed duplicated region for block: B:381:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* WARN: Removed duplicated region for block: B:38:0x009a  */
    /* WARN: Removed duplicated region for block: B:47:0x00bc  */
    /* WARN: Removed duplicated region for block: B:57:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void i(o.d r37, boolean r38, boolean r39, boolean r40, boolean r41, o.i r42, o.i r43, r.e.b r44, boolean r45, r.d r46, r.d r47, int r48, int r49, int r50, int r51, float r52, boolean r53, boolean r54, boolean r55, boolean r56, boolean r57, int r58, int r59, int r60, int r61, float r62, boolean r63) {
        /*
            Method dump skipped, instructions count: 1407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r.e.i(o.d, boolean, boolean, boolean, boolean, o.i, o.i, r.e$b, boolean, r.d, r.d, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    private void u0(StringBuilder sb, String str, float f8, float f9) {
        if (f8 != f9) {
            sb.append(str);
            sb.append(" :   ");
            sb.append(f8);
            sb.append(",\n");
        }
    }

    private void v0(StringBuilder sb, String str, int i8, int i9) {
        if (i8 != i9) {
            sb.append(str);
            sb.append(" :   ");
            sb.append(i8);
            sb.append(",\n");
        }
    }

    private void w0(StringBuilder sb, String str, float f8, int i8) {
        if (f8 != 0.0f) {
            sb.append(str);
            sb.append(" :  [");
            sb.append(f8);
            sb.append(",");
            sb.append(i8);
            sb.append("");
            sb.append("],\n");
        }
    }

    public int A() {
        return this.M;
    }

    /* WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0084 -> B:36:0x0085). Please submit an issue!!! */
    public void A0(String str) {
        float f8;
        int i8 = 0;
        if (str == null || str.length() == 0) {
            this.f9576d0 = 0.0f;
            return;
        }
        int i9 = -1;
        int length = str.length();
        int indexOf = str.indexOf(44);
        int i10 = 0;
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            if (substring.equalsIgnoreCase("W")) {
                i9 = 0;
            } else if (substring.equalsIgnoreCase("H")) {
                i9 = 1;
            }
            i10 = indexOf + 1;
        }
        int indexOf2 = str.indexOf(58);
        if (indexOf2 < 0 || indexOf2 >= length - 1) {
            String substring2 = str.substring(i10);
            if (substring2.length() > 0) {
                f8 = Float.parseFloat(substring2);
            }
            f8 = 0.0f;
        } else {
            String substring3 = str.substring(i10, indexOf2);
            String substring4 = str.substring(indexOf2 + 1);
            if (substring3.length() > 0 && substring4.length() > 0) {
                float parseFloat = Float.parseFloat(substring3);
                float parseFloat2 = Float.parseFloat(substring4);
                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                    f8 = i9 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                }
            }
            f8 = 0.0f;
        }
        i8 = (f8 > i8 ? 1 : (f8 == i8 ? 0 : -1));
        if (i8 > 0) {
            this.f9576d0 = f8;
            this.f9578e0 = i9;
        }
    }

    public int B() {
        return this.N;
    }

    public void B0(int i8) {
        if (this.J) {
            int i9 = i8 - this.f9592l0;
            int i10 = this.f9574c0 + i9;
            this.f9582g0 = i9;
            this.P.s(i9);
            this.R.s(i10);
            this.S.s(i8);
            this.f9601q = true;
        }
    }

    public int C(int i8) {
        if (i8 == 0) {
            return U();
        }
        if (i8 == 1) {
            return v();
        }
        return 0;
    }

    public void C0(int i8, int i9) {
        if (!this.f9599p) {
            this.O.s(i8);
            this.Q.s(i9);
            this.f9580f0 = i8;
            this.f9572b0 = i9 - i8;
            this.f9599p = true;
        }
    }

    public int D() {
        return this.H[1];
    }

    public void D0(int i8) {
        this.O.s(i8);
        this.f9580f0 = i8;
    }

    public int E() {
        return this.H[0];
    }

    public void E0(int i8) {
        this.P.s(i8);
        this.f9582g0 = i8;
    }

    public int F() {
        return this.f9596n0;
    }

    public void F0(int i8, int i9) {
        if (!this.f9601q) {
            this.P.s(i8);
            this.R.s(i9);
            this.f9582g0 = i8;
            this.f9574c0 = i9 - i8;
            if (this.J) {
                this.S.s(i8 + this.f9592l0);
            }
            this.f9601q = true;
        }
    }

    public int G() {
        return this.f9594m0;
    }

    public void G0(int i8, int i9, int i10, int i11) {
        int i12;
        int i13;
        int i14 = i10 - i8;
        int i15 = i11 - i9;
        this.f9580f0 = i8;
        this.f9582g0 = i9;
        if (this.f9606s0 == 8) {
            this.f9572b0 = 0;
            this.f9574c0 = 0;
            return;
        }
        b[] bVarArr = this.Z;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i14 < (i13 = this.f9572b0)) {
            i14 = i13;
        }
        if (bVarArr[1] == bVar2 && i15 < (i12 = this.f9574c0)) {
            i15 = i12;
        }
        this.f9572b0 = i14;
        this.f9574c0 = i15;
        int i16 = this.f9596n0;
        if (i15 < i16) {
            this.f9574c0 = i16;
        }
        int i17 = this.f9594m0;
        if (i14 < i17) {
            this.f9572b0 = i17;
        }
        int i18 = this.A;
        if (i18 > 0 && bVarArr[0] == b.MATCH_CONSTRAINT) {
            this.f9572b0 = Math.min(this.f9572b0, i18);
        }
        int i19 = this.D;
        if (i19 > 0 && this.Z[1] == b.MATCH_CONSTRAINT) {
            this.f9574c0 = Math.min(this.f9574c0, i19);
        }
        int i20 = this.f9572b0;
        if (i14 != i20) {
            this.f9591l = i20;
        }
        int i21 = this.f9574c0;
        if (i15 != i21) {
            this.f9593m = i21;
        }
    }

    public e H(int i8) {
        d dVar;
        d dVar2;
        if (i8 == 0) {
            d dVar3 = this.Q;
            d dVar4 = dVar3.f9554f;
            if (dVar4 == null || dVar4.f9554f != dVar3) {
                return null;
            }
            return dVar4.f9552d;
        } else if (i8 == 1 && (dVar2 = (dVar = this.R).f9554f) != null && dVar2.f9554f == dVar) {
            return dVar2.f9552d;
        } else {
            return null;
        }
    }

    public void H0(boolean z7) {
        this.J = z7;
    }

    public e I() {
        return this.f9570a0;
    }

    public void I0(int i8) {
        this.f9574c0 = i8;
        int i9 = this.f9596n0;
        if (i8 < i9) {
            this.f9574c0 = i9;
        }
    }

    public e J(int i8) {
        d dVar;
        d dVar2;
        if (i8 == 0) {
            d dVar3 = this.O;
            d dVar4 = dVar3.f9554f;
            if (dVar4 == null || dVar4.f9554f != dVar3) {
                return null;
            }
            return dVar4.f9552d;
        } else if (i8 == 1 && (dVar2 = (dVar = this.P).f9554f) != null && dVar2.f9554f == dVar) {
            return dVar2.f9552d;
        } else {
            return null;
        }
    }

    public void J0(float f8) {
        this.f9598o0 = f8;
    }

    public int K() {
        return V() + this.f9572b0;
    }

    public void K0(int i8) {
        this.f9618y0 = i8;
    }

    public p L(int i8) {
        if (i8 == 0) {
            return this.f9577e;
        }
        if (i8 == 1) {
            return this.f9579f;
        }
        return null;
    }

    public void L0(int i8, int i9) {
        this.f9580f0 = i8;
        int i10 = i9 - i8;
        this.f9572b0 = i10;
        int i11 = this.f9594m0;
        if (i10 < i11) {
            this.f9572b0 = i11;
        }
    }

    public void M(StringBuilder sb) {
        sb.append("  " + this.f9597o + ":{\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("    actualWidth:");
        sb2.append(this.f9572b0);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.f9574c0);
        sb.append("\n");
        sb.append("    actualLeft:" + this.f9580f0);
        sb.append("\n");
        sb.append("    actualTop:" + this.f9582g0);
        sb.append("\n");
        O(sb, "left", this.O);
        O(sb, "top", this.P);
        O(sb, "right", this.Q);
        O(sb, "bottom", this.R);
        O(sb, "baseline", this.S);
        O(sb, "centerX", this.T);
        O(sb, "centerY", this.U);
        N(sb, "    width", this.f9572b0, this.f9594m0, this.H[0], this.f9591l, this.f9619z, this.f9613w, this.B, this.C0[0]);
        N(sb, "    height", this.f9574c0, this.f9596n0, this.H[1], this.f9593m, this.C, this.f9615x, this.E, this.C0[1]);
        w0(sb, "    dimensionRatio", this.f9576d0, this.f9578e0);
        u0(sb, "    horizontalBias", this.f9598o0, J0);
        u0(sb, "    verticalBias", this.f9600p0, J0);
        v0(sb, "    horizontalChainStyle", this.f9618y0, 0);
        v0(sb, "    verticalChainStyle", this.f9620z0, 0);
        sb.append("  }");
    }

    public void M0(b bVar) {
        this.Z[0] = bVar;
    }

    public void N0(int i8, int i9, int i10, float f8) {
        this.f9613w = i8;
        this.f9619z = i9;
        if (i10 == Integer.MAX_VALUE) {
            i10 = 0;
        }
        this.A = i10;
        this.B = f8;
        if (f8 > 0.0f && f8 < 1.0f && i8 == 0) {
            this.f9613w = 2;
        }
    }

    public void O0(float f8) {
        this.C0[0] = f8;
    }

    public float P() {
        return this.f9600p0;
    }

    /* INFO: Access modifiers changed from: protected */
    public void P0(int i8, boolean z7) {
        this.Y[i8] = z7;
    }

    public int Q() {
        return this.f9620z0;
    }

    public void Q0(boolean z7) {
        this.K = z7;
    }

    public b R() {
        return this.Z[1];
    }

    public void R0(boolean z7) {
        this.L = z7;
    }

    public int S() {
        int i8 = 0;
        if (this.O != null) {
            i8 = 0 + this.P.f9555g;
        }
        return this.Q != null ? i8 + this.R.f9555g : i8;
    }

    public void S0(int i8, int i9) {
        this.M = i8;
        this.N = i9;
        V0(false);
    }

    public int T() {
        return this.f9606s0;
    }

    public void T0(int i8) {
        this.H[1] = i8;
    }

    public int U() {
        if (this.f9606s0 == 8) {
            return 0;
        }
        return this.f9572b0;
    }

    public void U0(int i8) {
        this.H[0] = i8;
    }

    public int V() {
        e eVar = this.f9570a0;
        return (eVar == null || !(eVar instanceof f)) ? this.f9580f0 : ((f) eVar).R0 + this.f9580f0;
    }

    public void V0(boolean z7) {
        this.f9585i = z7;
    }

    public int W() {
        e eVar = this.f9570a0;
        return (eVar == null || !(eVar instanceof f)) ? this.f9582g0 : ((f) eVar).S0 + this.f9582g0;
    }

    public void W0(int i8) {
        if (i8 < 0) {
            i8 = 0;
        }
        this.f9596n0 = i8;
    }

    public boolean X() {
        return this.J;
    }

    public void X0(int i8) {
        if (i8 < 0) {
            i8 = 0;
        }
        this.f9594m0 = i8;
    }

    public boolean Y(int i8) {
        if (i8 == 0) {
            return (this.O.f9554f != null ? 1 : 0) + (this.Q.f9554f != null ? 1 : 0) < 2;
        }
        return ((this.P.f9554f != null ? 1 : 0) + (this.R.f9554f != null ? 1 : 0)) + (this.S.f9554f != null ? 1 : 0) < 2;
    }

    public void Y0(int i8, int i9) {
        this.f9580f0 = i8;
        this.f9582g0 = i9;
    }

    public boolean Z() {
        int size = this.X.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (this.X.get(i8).l()) {
                return true;
            }
        }
        return false;
    }

    public void Z0(e eVar) {
        this.f9570a0 = eVar;
    }

    public boolean a0() {
        return (this.f9591l == -1 && this.f9593m == -1) ? false : true;
    }

    public void a1(float f8) {
        this.f9600p0 = f8;
    }

    public boolean b0(int i8, int i9) {
        d dVar;
        d dVar2;
        if (i8 == 0) {
            d dVar3 = this.O.f9554f;
            return dVar3 != null && dVar3.m() && (dVar2 = this.Q.f9554f) != null && dVar2.m() && (this.Q.f9554f.d() - this.Q.e()) - (this.O.f9554f.d() + this.O.e()) >= i9;
        }
        d dVar4 = this.P.f9554f;
        return dVar4 != null && dVar4.m() && (dVar = this.R.f9554f) != null && dVar.m() && (this.R.f9554f.d() - this.R.e()) - (this.P.f9554f.d() + this.P.e()) >= i9;
        return false;
    }

    public void b1(int i8) {
        this.f9620z0 = i8;
    }

    public void c0(d.b bVar, e eVar, d.b bVar2, int i8, int i9) {
        m(bVar).a(eVar.m(bVar2), i8, i9, true);
    }

    public void c1(int i8, int i9) {
        this.f9582g0 = i8;
        int i10 = i9 - i8;
        this.f9574c0 = i10;
        int i11 = this.f9596n0;
        if (i10 < i11) {
            this.f9574c0 = i11;
        }
    }

    public void d1(b bVar) {
        this.Z[1] = bVar;
    }

    public void e(f fVar, o.d dVar, HashSet<e> hashSet, int i8, boolean z7) {
        if (z7) {
            if (hashSet.contains(this)) {
                j.a(fVar, dVar, this);
                hashSet.remove(this);
                g(dVar, fVar.P1(64));
            } else {
                return;
            }
        }
        if (i8 == 0) {
            HashSet<d> c8 = this.O.c();
            if (c8 != null) {
                Iterator<d> it = c8.iterator();
                while (it.hasNext()) {
                    it.next().f9552d.e(fVar, dVar, hashSet, i8, true);
                }
            }
            HashSet<d> c9 = this.Q.c();
            if (c9 != null) {
                Iterator<d> it2 = c9.iterator();
                while (it2.hasNext()) {
                    it2.next().f9552d.e(fVar, dVar, hashSet, i8, true);
                }
                return;
            }
            return;
        }
        HashSet<d> c10 = this.P.c();
        if (c10 != null) {
            Iterator<d> it3 = c10.iterator();
            while (it3.hasNext()) {
                it3.next().f9552d.e(fVar, dVar, hashSet, i8, true);
            }
        }
        HashSet<d> c11 = this.R.c();
        if (c11 != null) {
            Iterator<d> it4 = c11.iterator();
            while (it4.hasNext()) {
                it4.next().f9552d.e(fVar, dVar, hashSet, i8, true);
            }
        }
        HashSet<d> c12 = this.S.c();
        if (c12 != null) {
            Iterator<d> it5 = c12.iterator();
            while (it5.hasNext()) {
                it5.next().f9552d.e(fVar, dVar, hashSet, i8, true);
            }
        }
    }

    public boolean e0() {
        return this.f9603r;
    }

    public void e1(int i8, int i9, int i10, float f8) {
        this.f9615x = i8;
        this.C = i9;
        if (i10 == Integer.MAX_VALUE) {
            i10 = 0;
        }
        this.D = i10;
        this.E = f8;
        if (f8 > 0.0f && f8 < 1.0f && i8 == 0) {
            this.f9615x = 2;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return (this instanceof k) || (this instanceof g);
    }

    public boolean f0(int i8) {
        return this.Y[i8];
    }

    public void f1(float f8) {
        this.C0[1] = f8;
    }

    /* WARN: Removed duplicated region for block: B:124:0x01ec  */
    /* WARN: Removed duplicated region for block: B:127:0x01f7  */
    /* WARN: Removed duplicated region for block: B:130:0x01ff  */
    /* WARN: Removed duplicated region for block: B:133:0x020a  */
    /* WARN: Removed duplicated region for block: B:134:0x020c  */
    /* WARN: Removed duplicated region for block: B:137:0x0215  */
    /* WARN: Removed duplicated region for block: B:138:0x0217  */
    /* WARN: Removed duplicated region for block: B:141:0x0234  */
    /* WARN: Removed duplicated region for block: B:180:0x02be  */
    /* WARN: Removed duplicated region for block: B:184:0x02d6  */
    /* WARN: Removed duplicated region for block: B:188:0x02e0  */
    /* WARN: Removed duplicated region for block: B:191:0x02e5  */
    /* WARN: Removed duplicated region for block: B:198:0x02fa  */
    /* WARN: Removed duplicated region for block: B:203:0x0303  */
    /* WARN: Removed duplicated region for block: B:204:0x0306  */
    /* WARN: Removed duplicated region for block: B:207:0x031f  */
    /* WARN: Removed duplicated region for block: B:217:0x0338  */
    /* WARN: Removed duplicated region for block: B:226:0x0382  */
    /* WARN: Removed duplicated region for block: B:229:0x0392  */
    /* WARN: Removed duplicated region for block: B:230:0x039a  */
    /* WARN: Removed duplicated region for block: B:233:0x03a0  */
    /* WARN: Removed duplicated region for block: B:234:0x03a9  */
    /* WARN: Removed duplicated region for block: B:237:0x03cd  */
    /* WARN: Removed duplicated region for block: B:238:0x03d0  */
    /* WARN: Removed duplicated region for block: B:242:0x0445  */
    /* WARN: Removed duplicated region for block: B:259:0x04a9  */
    /* WARN: Removed duplicated region for block: B:25:0x005c  */
    /* WARN: Removed duplicated region for block: B:263:0x04bd  */
    /* WARN: Removed duplicated region for block: B:264:0x04bf  */
    /* WARN: Removed duplicated region for block: B:266:0x04c2  */
    /* WARN: Removed duplicated region for block: B:302:0x055a  */
    /* WARN: Removed duplicated region for block: B:303:0x055d  */
    /* WARN: Removed duplicated region for block: B:307:0x05a3  */
    /* WARN: Removed duplicated region for block: B:312:0x05c9  */
    /* WARN: Removed duplicated region for block: B:315:0x05d3  */
    /* WARN: Removed duplicated region for block: B:34:0x0072  */
    /* WARN: Removed duplicated region for block: B:37:0x0078  */
    /* WARN: Removed duplicated region for block: B:47:0x00a9  */
    /* WARN: Removed duplicated region for block: B:59:0x00ea  */
    /* WARN: Removed duplicated region for block: B:65:0x00f7  */
    /* WARN: Removed duplicated region for block: B:79:0x0144  */
    /* WARN: Removed duplicated region for block: B:95:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(o.d r54, boolean r55) {
        /*
            Method dump skipped, instructions count: 1529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r.e.g(o.d, boolean):void");
    }

    public boolean g0() {
        d dVar = this.O;
        d dVar2 = dVar.f9554f;
        if (dVar2 != null && dVar2.f9554f == dVar) {
            return true;
        }
        d dVar3 = this.Q;
        d dVar4 = dVar3.f9554f;
        return dVar4 != null && dVar4.f9554f == dVar3;
    }

    public void g1(int i8) {
        this.f9606s0 = i8;
    }

    public boolean h() {
        return this.f9606s0 != 8;
    }

    public boolean h0() {
        return this.K;
    }

    public void h1(int i8) {
        this.f9572b0 = i8;
        int i9 = this.f9594m0;
        if (i8 < i9) {
            this.f9572b0 = i9;
        }
    }

    public boolean i0() {
        d dVar = this.P;
        d dVar2 = dVar.f9554f;
        if (dVar2 != null && dVar2.f9554f == dVar) {
            return true;
        }
        d dVar3 = this.R;
        d dVar4 = dVar3.f9554f;
        return dVar4 != null && dVar4.f9554f == dVar3;
    }

    public void i1(int i8) {
        if (i8 >= 0 && i8 <= 3) {
            this.f9611v = i8;
        }
    }

    public void j(e eVar, float f8, int i8) {
        d.b bVar = d.b.CENTER;
        c0(bVar, eVar, bVar, i8, 0);
        this.I = f8;
    }

    public boolean j0() {
        return this.L;
    }

    public void j1(int i8) {
        this.f9580f0 = i8;
    }

    public void k(o.d dVar) {
        dVar.q(this.O);
        dVar.q(this.P);
        dVar.q(this.Q);
        dVar.q(this.R);
        if (this.f9592l0 > 0) {
            dVar.q(this.S);
        }
    }

    public boolean k0() {
        return this.f9585i && this.f9606s0 != 8;
    }

    public void k1(int i8) {
        this.f9582g0 = i8;
    }

    public void l() {
        if (this.f9577e == null) {
            this.f9577e = new l(this);
        }
        if (this.f9579f == null) {
            this.f9579f = new n(this);
        }
    }

    public boolean l0() {
        return this.f9599p || (this.O.m() && this.Q.m());
    }

    public void l1(boolean z7, boolean z8, boolean z9, boolean z10) {
        if (this.F == -1) {
            if (z9 && !z10) {
                this.F = 0;
            } else if (!z9 && z10) {
                this.F = 1;
                if (this.f9578e0 == -1) {
                    this.G = 1.0f / this.G;
                }
            }
        }
        if (this.F == 0 && (!this.P.n() || !this.R.n())) {
            this.F = 1;
        } else if (this.F == 1 && (!this.O.n() || !this.Q.n())) {
            this.F = 0;
        }
        if (this.F == -1 && (!this.P.n() || !this.R.n() || !this.O.n() || !this.Q.n())) {
            if (this.P.n() && this.R.n()) {
                this.F = 0;
            } else if (this.O.n() && this.Q.n()) {
                this.G = 1.0f / this.G;
                this.F = 1;
            }
        }
        if (this.F == -1) {
            int i8 = this.f9619z;
            if (i8 > 0 && this.C == 0) {
                this.F = 0;
            } else if (i8 == 0 && this.C > 0) {
                this.G = 1.0f / this.G;
                this.F = 1;
            }
        }
    }

    public d m(d.b bVar) {
        switch (a.f9621a[bVar.ordinal()]) {
            case 1:
                return this.O;
            case 2:
                return this.P;
            case 3:
                return this.Q;
            case 4:
                return this.R;
            case 5:
                return this.S;
            case 6:
                return this.V;
            case 7:
                return this.T;
            case 8:
                return this.U;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public boolean m0() {
        return this.f9601q || (this.P.m() && this.R.m());
    }

    public void m1(boolean z7, boolean z8) {
        int i8;
        int i9;
        boolean k8 = z7 & this.f9577e.k();
        boolean k9 = z8 & this.f9579f.k();
        l lVar = this.f9577e;
        int i10 = lVar.f9861h.f9807g;
        n nVar = this.f9579f;
        int i11 = nVar.f9861h.f9807g;
        int i12 = lVar.f9862i.f9807g;
        int i13 = nVar.f9862i.f9807g;
        int i14 = i13 - i11;
        if (i12 - i10 < 0 || i14 < 0 || i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE || i11 == Integer.MIN_VALUE || i11 == Integer.MAX_VALUE || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE) {
            i12 = 0;
            i10 = 0;
            i13 = 0;
            i11 = 0;
        }
        int i15 = i12 - i10;
        int i16 = i13 - i11;
        if (k8) {
            this.f9580f0 = i10;
        }
        if (k9) {
            this.f9582g0 = i11;
        }
        if (this.f9606s0 == 8) {
            this.f9572b0 = 0;
            this.f9574c0 = 0;
            return;
        }
        if (k8) {
            if (this.Z[0] == b.FIXED && i15 < (i9 = this.f9572b0)) {
                i15 = i9;
            }
            this.f9572b0 = i15;
            int i17 = this.f9594m0;
            if (i15 < i17) {
                this.f9572b0 = i17;
            }
        }
        if (k9) {
            if (this.Z[1] == b.FIXED && i16 < (i8 = this.f9574c0)) {
                i16 = i8;
            }
            this.f9574c0 = i16;
            int i18 = this.f9596n0;
            if (i16 < i18) {
                this.f9574c0 = i18;
            }
        }
    }

    public int n() {
        return this.f9592l0;
    }

    public boolean n0() {
        return this.f9605s;
    }

    public void n1(o.d dVar, boolean z7) {
        n nVar;
        l lVar;
        int x7 = dVar.x(this.O);
        int x8 = dVar.x(this.P);
        int x9 = dVar.x(this.Q);
        int x10 = dVar.x(this.R);
        if (z7 && (lVar = this.f9577e) != null) {
            f fVar = lVar.f9861h;
            if (fVar.f9810j) {
                f fVar2 = lVar.f9862i;
                if (fVar2.f9810j) {
                    x7 = fVar.f9807g;
                    x9 = fVar2.f9807g;
                }
            }
        }
        if (z7 && (nVar = this.f9579f) != null) {
            f fVar3 = nVar.f9861h;
            if (fVar3.f9810j) {
                f fVar4 = nVar.f9862i;
                if (fVar4.f9810j) {
                    x8 = fVar3.f9807g;
                    x10 = fVar4.f9807g;
                }
            }
        }
        int i8 = x10 - x8;
        if (x9 - x7 < 0 || i8 < 0 || x7 == Integer.MIN_VALUE || x7 == Integer.MAX_VALUE || x8 == Integer.MIN_VALUE || x8 == Integer.MAX_VALUE || x9 == Integer.MIN_VALUE || x9 == Integer.MAX_VALUE || x10 == Integer.MIN_VALUE || x10 == Integer.MAX_VALUE) {
            x10 = 0;
            x7 = 0;
            x8 = 0;
            x9 = 0;
        }
        G0(x7, x8, x9, x10);
    }

    public float o(int i8) {
        if (i8 == 0) {
            return this.f9598o0;
        }
        if (i8 == 1) {
            return this.f9600p0;
        }
        return -1.0f;
    }

    public void o0() {
        this.f9603r = true;
    }

    public int p() {
        return W() + this.f9574c0;
    }

    public void p0() {
        this.f9605s = true;
    }

    public Object q() {
        return this.f9602q0;
    }

    public boolean q0() {
        b[] bVarArr = this.Z;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        return bVar == bVar2 && bVarArr[1] == bVar2;
    }

    public String r() {
        return this.f9608t0;
    }

    public void r0() {
        this.O.p();
        this.P.p();
        this.Q.p();
        this.R.p();
        this.S.p();
        this.T.p();
        this.U.p();
        this.V.p();
        this.f9570a0 = null;
        this.I = 0.0f;
        this.f9572b0 = 0;
        this.f9574c0 = 0;
        this.f9576d0 = 0.0f;
        this.f9578e0 = -1;
        this.f9580f0 = 0;
        this.f9582g0 = 0;
        this.f9588j0 = 0;
        this.f9590k0 = 0;
        this.f9592l0 = 0;
        this.f9594m0 = 0;
        this.f9596n0 = 0;
        float f8 = J0;
        this.f9598o0 = f8;
        this.f9600p0 = f8;
        b[] bVarArr = this.Z;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f9602q0 = null;
        this.f9604r0 = 0;
        this.f9606s0 = 0;
        this.f9610u0 = null;
        this.f9612v0 = false;
        this.f9614w0 = false;
        this.f9618y0 = 0;
        this.f9620z0 = 0;
        this.A0 = false;
        this.B0 = false;
        float[] fArr = this.C0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f9607t = -1;
        this.f9609u = -1;
        int[] iArr = this.H;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f9613w = 0;
        this.f9615x = 0;
        this.B = 1.0f;
        this.E = 1.0f;
        this.A = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.f9619z = 0;
        this.C = 0;
        this.f9583h = false;
        this.F = -1;
        this.G = 1.0f;
        this.f9616x0 = false;
        boolean[] zArr = this.f9581g;
        zArr[0] = true;
        zArr[1] = true;
        this.L = false;
        boolean[] zArr2 = this.Y;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f9585i = true;
        int[] iArr2 = this.f9617y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f9591l = -1;
        this.f9593m = -1;
    }

    public b s(int i8) {
        if (i8 == 0) {
            return y();
        }
        if (i8 == 1) {
            return R();
        }
        return null;
    }

    public void s0() {
        this.f9599p = false;
        this.f9601q = false;
        this.f9603r = false;
        this.f9605s = false;
        int size = this.X.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.X.get(i8).q();
        }
    }

    public float t() {
        return this.f9576d0;
    }

    public void t0(o.c cVar) {
        this.O.r(cVar);
        this.P.r(cVar);
        this.Q.r(cVar);
        this.R.r(cVar);
        this.S.r(cVar);
        this.V.r(cVar);
        this.T.r(cVar);
        this.U.r(cVar);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.f9610u0 != null) {
            str = "type: " + this.f9610u0 + " ";
        } else {
            str = str2;
        }
        sb.append(str);
        if (this.f9608t0 != null) {
            str2 = "id: " + this.f9608t0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f9580f0);
        sb.append(", ");
        sb.append(this.f9582g0);
        sb.append(") - (");
        sb.append(this.f9572b0);
        sb.append(" x ");
        sb.append(this.f9574c0);
        sb.append(")");
        return sb.toString();
    }

    public int u() {
        return this.f9578e0;
    }

    public int v() {
        if (this.f9606s0 == 8) {
            return 0;
        }
        return this.f9574c0;
    }

    public float w() {
        return this.f9598o0;
    }

    public int x() {
        return this.f9618y0;
    }

    public void x0(int i8) {
        this.f9592l0 = i8;
        this.J = i8 > 0;
    }

    public b y() {
        return this.Z[0];
    }

    public void y0(Object obj) {
        this.f9602q0 = obj;
    }

    public int z() {
        d dVar = this.O;
        int i8 = 0;
        if (dVar != null) {
            i8 = 0 + dVar.f9555g;
        }
        d dVar2 = this.Q;
        return dVar2 != null ? i8 + dVar2.f9555g : i8;
    }

    public void z0(String str) {
        this.f9608t0 = str;
    }
}
