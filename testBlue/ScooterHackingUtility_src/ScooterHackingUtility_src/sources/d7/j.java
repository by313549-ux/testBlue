package d7;

import java.security.KeyPair;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class j extends k {

    /* renamed from: b  reason: collision with root package name */
    private final g f5869b;

    /* renamed from: c  reason: collision with root package name */
    private final KeyPair f5870c = e.f5843a.h();

    /* renamed from: d  reason: collision with root package name */
    private byte[] f5871d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f5872e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f5873f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f5874g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f5875h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f5876i;

    /* renamed from: j  reason: collision with root package name */
    private byte[] f5877j;

    /* renamed from: k  reason: collision with root package name */
    private byte[] f5878k;

    /* renamed from: l  reason: collision with root package name */
    private byte[] f5879l;

    /* renamed from: m  reason: collision with root package name */
    private int f5880m;

    /* renamed from: n  reason: collision with root package name */
    private List<i> f5881n;

    /* renamed from: o  reason: collision with root package name */
    private int f5882o;

    /* loaded from: classes.dex */
    static final class a extends f3.k implements e3.l<Byte, String> {

        /* renamed from: c  reason: collision with root package name */
        public static final a f5883c = new a();

        a() {
            super(1);
        }

        public final String a(byte b8) {
            return h.a(b8);
        }

        @Override // e3.l
        public /* bridge */ /* synthetic */ String t(Byte b8) {
            return a(b8.byteValue());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.MijiaStdAuth", f = "MijiaStdAuth.kt", l = {292, 298, 301, 305, 334, 342, 350}, m = "logConfirmationExchange")
    /* loaded from: classes.dex */
    public static final class b extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        Object f5884e;

        /* renamed from: g  reason: collision with root package name */
        Object f5885g;

        /* renamed from: h  reason: collision with root package name */
        Object f5886h;

        /* renamed from: j  reason: collision with root package name */
        /* synthetic */ Object f5887j;

        /* renamed from: m  reason: collision with root package name */
        int f5889m;

        b(x2.d<? super b> dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f5887j = obj;
            this.f5889m |= Integer.MIN_VALUE;
            return j.this.B(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.MijiaStdAuth", f = "MijiaStdAuth.kt", l = {232, 236, 239, 249, 251, 255, 269}, m = "logRandomExchange")
    /* loaded from: classes.dex */
    public static final class c extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        Object f5890e;

        /* renamed from: g  reason: collision with root package name */
        Object f5891g;

        /* renamed from: h  reason: collision with root package name */
        Object f5892h;

        /* renamed from: j  reason: collision with root package name */
        Object f5893j;

        /* renamed from: l  reason: collision with root package name */
        /* synthetic */ Object f5894l;

        /* renamed from: n  reason: collision with root package name */
        int f5896n;

        c(x2.d<? super c> dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f5894l = obj;
            this.f5896n |= Integer.MIN_VALUE;
            return j.this.C(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.MijiaStdAuth", f = "MijiaStdAuth.kt", l = {373, 375, 376, 377}, m = "logStartWRandom")
    /* loaded from: classes.dex */
    public static final class d extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        Object f5897e;

        /* renamed from: g  reason: collision with root package name */
        Object f5898g;

        /* renamed from: h  reason: collision with root package name */
        /* synthetic */ Object f5899h;

        /* renamed from: l  reason: collision with root package name */
        int f5901l;

        d(x2.d<? super d> dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f5899h = obj;
            this.f5901l |= Integer.MIN_VALUE;
            return j.this.D(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.MijiaStdAuth", f = "MijiaStdAuth.kt", l = {51, 52}, m = "login")
    /* loaded from: classes.dex */
    public static final class e extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        Object f5902e;

        /* renamed from: g  reason: collision with root package name */
        int f5903g;

        /* renamed from: h  reason: collision with root package name */
        /* synthetic */ Object f5904h;

        /* renamed from: l  reason: collision with root package name */
        int f5906l;

        e(x2.d<? super e> dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f5904h = obj;
            this.f5906l |= Integer.MIN_VALUE;
            return j.this.E(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.MijiaStdAuth", f = "MijiaStdAuth.kt", l = {73, 74, 75, 76, 77, 78}, m = "processOpCode")
    /* loaded from: classes.dex */
    public static final class f extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        Object f5907e;

        /* renamed from: g  reason: collision with root package name */
        /* synthetic */ Object f5908g;

        /* renamed from: j  reason: collision with root package name */
        int f5910j;

        f(x2.d<? super f> dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f5908g = obj;
            this.f5910j |= Integer.MIN_VALUE;
            return j.this.F((byte) 0, this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.MijiaStdAuth", f = "MijiaStdAuth.kt", l = {102, 107, androidx.constraintlayout.widget.i.E2, 118, 120, d.j.K0}, m = "regPublicExchange")
    /* loaded from: classes.dex */
    public static final class g extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        Object f5911e;

        /* renamed from: g  reason: collision with root package name */
        Object f5912g;

        /* renamed from: h  reason: collision with root package name */
        Object f5913h;

        /* renamed from: j  reason: collision with root package name */
        Object f5914j;

        /* renamed from: l  reason: collision with root package name */
        /* synthetic */ Object f5915l;

        /* renamed from: n  reason: collision with root package name */
        int f5917n;

        g(x2.d<? super g> dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f5915l = obj;
            this.f5917n |= Integer.MIN_VALUE;
            return j.this.G(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.MijiaStdAuth", f = "MijiaStdAuth.kt", l = {146, 148, 151, 155, 158}, m = "regStartWoPki")
    /* loaded from: classes.dex */
    public static final class h extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        Object f5918e;

        /* renamed from: g  reason: collision with root package name */
        Object f5919g;

        /* renamed from: h  reason: collision with root package name */
        Object f5920h;

        /* renamed from: j  reason: collision with root package name */
        /* synthetic */ Object f5921j;

        /* renamed from: m  reason: collision with root package name */
        int f5923m;

        h(x2.d<? super h> dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f5921j = obj;
            this.f5923m |= Integer.MIN_VALUE;
            return j.this.H(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.MijiaStdAuth", f = "MijiaStdAuth.kt", l = {215, 217}, m = "regVerifyFail")
    /* loaded from: classes.dex */
    public static final class i extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        Object f5924e;

        /* renamed from: g  reason: collision with root package name */
        /* synthetic */ Object f5925g;

        /* renamed from: j  reason: collision with root package name */
        int f5927j;

        i(x2.d<? super i> dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f5925g = obj;
            this.f5927j |= Integer.MIN_VALUE;
            return j.this.I(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.MijiaStdAuth", f = "MijiaStdAuth.kt", l = {175, 186}, m = "regVerifySucc")
    /* renamed from: d7.j$j  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0090j extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        Object f5928e;

        /* renamed from: g  reason: collision with root package name */
        Object f5929g;

        /* renamed from: h  reason: collision with root package name */
        Object f5930h;

        /* renamed from: j  reason: collision with root package name */
        Object f5931j;

        /* renamed from: l  reason: collision with root package name */
        /* synthetic */ Object f5932l;

        /* renamed from: n  reason: collision with root package name */
        int f5934n;

        C0090j(x2.d<? super C0090j> dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f5932l = obj;
            this.f5934n |= Integer.MIN_VALUE;
            return j.this.J(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.MijiaStdAuth", f = "MijiaStdAuth.kt", l = {33, 34, 35, 42}, m = "register")
    /* loaded from: classes.dex */
    public static final class k extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        Object f5935e;

        /* renamed from: g  reason: collision with root package name */
        int f5936g;

        /* renamed from: h  reason: collision with root package name */
        /* synthetic */ Object f5937h;

        /* renamed from: l  reason: collision with root package name */
        int f5939l;

        k(x2.d<? super k> dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f5937h = obj;
            this.f5939l |= Integer.MIN_VALUE;
            return j.this.K(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.MijiaStdAuth", f = "MijiaStdAuth.kt", l = {399, 401, 408, 409, 415, 422, 426}, m = "sysDevInfoGet")
    /* loaded from: classes.dex */
    public static final class l extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        Object f5940e;

        /* renamed from: g  reason: collision with root package name */
        Object f5941g;

        /* renamed from: h  reason: collision with root package name */
        Object f5942h;

        /* renamed from: j  reason: collision with root package name */
        /* synthetic */ Object f5943j;

        /* renamed from: m  reason: collision with root package name */
        int f5945m;

        l(x2.d<? super l> dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f5943j = obj;
            this.f5945m |= Integer.MIN_VALUE;
            return j.this.N(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @z2.f(c = "sh.cfw.utility.crypto.elliptic.MijiaStdAuth", f = "MijiaStdAuth.kt", l = {450, 452, 461, 466, 473}, m = "sysDevMngGet")
    /* loaded from: classes.dex */
    public static final class m extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        Object f5946e;

        /* renamed from: g  reason: collision with root package name */
        int f5947g;

        /* renamed from: h  reason: collision with root package name */
        /* synthetic */ Object f5948h;

        /* renamed from: l  reason: collision with root package name */
        int f5950l;

        m(x2.d<? super m> dVar) {
            super(dVar);
        }

        @Override // z2.a
        public final Object h(Object obj) {
            this.f5948h = obj;
            this.f5950l |= Integer.MIN_VALUE;
            return j.this.O(this);
        }
    }

    /* WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(g gVar, a aVar) {
        super(aVar);
        f3.j.d(gVar, "ellipticPreferences");
        f3.j.d(aVar, "bleImpl");
        this.f5869b = gVar;
        this.f5871d = gVar.d().b();
        this.f5872e = gVar.d().c();
        this.f5873f = gVar.d().a();
        ArrayList arrayList = new ArrayList(11);
        for (int i8 = 0; i8 < 11; i8++) {
            arrayList.add(new i(false, null, 3, null));
        }
        this.f5881n = arrayList;
    }

    /* WARN: Code restructure failed: missing block: B:5:0x0057, code lost:
        r1 = v2.g.k(r1, new byte[]{0, 0, 0, 0});
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final byte[] A(byte[] r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = 5
            byte[] r2 = new byte[r2]
            int r3 = r1.length
            r4 = 3
            int r3 = r3 - r4
            byte[] r5 = new byte[r3]
            int r6 = r3 + 3
            r7 = 0
            v2.d.c(r1, r5, r7, r4, r6)
            byte r6 = r1[r7]
            r8 = 1
            byte r9 = r1[r8]
            r10 = 2
            byte r1 = r1[r10]
            r11 = 85
            r2[r7] = r11
            r11 = -85
            r2[r8] = r11
            int r3 = r3 + r10
            byte r3 = (byte) r3
            r2[r10] = r3
            int r3 = r0.f5880m
            byte[] r3 = r0.P(r3)
            int r11 = r0.f5880m
            int r11 = r11 + r8
            r0.f5880m = r11
            byte r11 = r3[r7]
            r2[r4] = r11
            byte r11 = r3[r8]
            r12 = 4
            r2[r12] = r11
            d7.e r11 = d7.e.f5843a
            byte[] r13 = r11.j(r12)
            byte[] r14 = new byte[r4]
            r14[r7] = r6
            r14[r8] = r9
            r14[r10] = r1
            byte[] r1 = v2.d.k(r14, r5)
            byte[] r16 = v2.d.k(r1, r13)
            byte[] r1 = r0.f5879l
            r5 = 0
            if (r1 != 0) goto L_0x0057
        L_0x0055:
            r15 = r5
            goto L_0x007a
        L_0x0057:
            byte[] r6 = new byte[r12]
            r6 = {x00a2: FILL_ARRAY_DATA  , data: [0, 0, 0, 0} // fill-array
            byte[] r1 = v2.d.k(r1, r6)
            if (r1 != 0) goto L_0x0063
            goto L_0x0055
        L_0x0063:
            byte[] r6 = new byte[r12]
            byte r9 = r3[r7]
            r6[r7] = r9
            byte r7 = r3[r8]
            r6[r8] = r7
            byte r7 = r3[r10]
            r6[r10] = r7
            byte r3 = r3[r4]
            r6[r4] = r3
            byte[] r1 = v2.d.k(r1, r6)
            r15 = r1
        L_0x007a:
            byte[] r14 = r0.f5877j
            r17 = 0
            r18 = 0
            r19 = 24
            r20 = 0
            r13 = r11
            byte[] r1 = d7.e.d(r13, r14, r15, r16, r17, r18, r19, r20)
            if (r1 != 0) goto L_0x008c
            goto L_0x00a1
        L_0x008c:
            byte[] r1 = v2.d.k(r2, r1)
            int r2 = r1.length
            i3.f r2 = i3.g.i(r10, r2)
            byte[] r2 = v2.d.y(r1, r2)
            byte[] r2 = r11.f(r2)
            byte[] r5 = v2.d.k(r1, r2)
        L_0x00a1:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.A(byte[]):byte[]");
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Removed duplicated region for block: B:10:0x0030  */
    /* WARN: Removed duplicated region for block: B:12:0x0038  */
    /* WARN: Removed duplicated region for block: B:13:0x0046  */
    /* WARN: Removed duplicated region for block: B:14:0x0050  */
    /* WARN: Removed duplicated region for block: B:15:0x0065  */
    /* WARN: Removed duplicated region for block: B:16:0x007c  */
    /* WARN: Removed duplicated region for block: B:17:0x008f  */
    /* WARN: Removed duplicated region for block: B:18:0x00a4  */
    /* WARN: Removed duplicated region for block: B:19:0x00b2  */
    /* WARN: Removed duplicated region for block: B:25:0x00d1  */
    /* WARN: Removed duplicated region for block: B:37:0x011e A[RETURN] */
    /* WARN: Removed duplicated region for block: B:38:0x011f  */
    /* WARN: Removed duplicated region for block: B:41:0x0127  */
    /* WARN: Removed duplicated region for block: B:49:0x015b  */
    /* WARN: Removed duplicated region for block: B:50:0x015e  */
    /* WARN: Removed duplicated region for block: B:57:0x0183  */
    /* WARN: Removed duplicated region for block: B:81:0x0221  */
    /* WARN: Removed duplicated region for block: B:82:0x0224  */
    /* WARN: Removed duplicated region for block: B:87:0x0234  */
    /* WARN: Removed duplicated region for block: B:98:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object B(x2.d<? super java.lang.Boolean> r29) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.B(x2.d):java.lang.Object");
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Removed duplicated region for block: B:10:0x0030  */
    /* WARN: Removed duplicated region for block: B:12:0x0038  */
    /* WARN: Removed duplicated region for block: B:13:0x004e  */
    /* WARN: Removed duplicated region for block: B:14:0x0063  */
    /* WARN: Removed duplicated region for block: B:15:0x0076  */
    /* WARN: Removed duplicated region for block: B:16:0x008c  */
    /* WARN: Removed duplicated region for block: B:17:0x00a2  */
    /* WARN: Removed duplicated region for block: B:18:0x00b4  */
    /* WARN: Removed duplicated region for block: B:19:0x00c3  */
    /* WARN: Removed duplicated region for block: B:30:0x010d  */
    /* WARN: Removed duplicated region for block: B:40:0x0138  */
    /* WARN: Removed duplicated region for block: B:53:0x0162  */
    /* WARN: Removed duplicated region for block: B:61:0x019f A[RETURN] */
    /* WARN: Removed duplicated region for block: B:62:0x01a0  */
    /* WARN: Removed duplicated region for block: B:69:0x01c3 A[RETURN] */
    /* WARN: Removed duplicated region for block: B:70:0x01c4  */
    /* WARN: Removed duplicated region for block: B:72:0x01d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object C(x2.d<? super java.lang.Boolean> r24) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.C(x2.d):java.lang.Object");
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Removed duplicated region for block: B:10:0x0026  */
    /* WARN: Removed duplicated region for block: B:20:0x0063  */
    /* WARN: Removed duplicated region for block: B:26:0x008e A[RETURN] */
    /* WARN: Removed duplicated region for block: B:29:0x0097  */
    /* WARN: Removed duplicated region for block: B:34:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object D(x2.d<? super java.lang.Boolean> r14) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.D(x2.d):java.lang.Object");
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Removed duplicated region for block: B:10:0x0024  */
    /* WARN: Removed duplicated region for block: B:12:0x002c  */
    /* WARN: Removed duplicated region for block: B:13:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object F(byte r5, x2.d<? super java.lang.Boolean> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof d7.j.f
            if (r0 == 0) goto L_0x0013
            r0 = r6
            d7.j$f r0 = (d7.j.f) r0
            int r1 = r0.f5910j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f5910j = r1
            goto L_0x0018
        L_0x0013:
            d7.j$f r0 = new d7.j$f
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.f5908g
            java.lang.Object r1 = y2.b.c()
            int r2 = r0.f5910j
            r3 = 0
            switch(r2) {
                case 0: goto L_0x0034;
                case 1: goto L_0x002c;
                case 2: goto L_0x002c;
                case 3: goto L_0x002c;
                case 4: goto L_0x002c;
                case 5: goto L_0x002c;
                case 6: goto L_0x002c;
                default: goto L_0x0024;
            }
        L_0x0024:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x002c:
            java.lang.Object r5 = r0.f5907e
            d7.j r5 = (d7.j) r5
            u2.l.b(r6)
            goto L_0x004e
        L_0x0034:
            u2.l.b(r6)
            int r6 = r4.f5882o
            if (r6 != 0) goto L_0x00aa
            r6 = 1
            r4.f5882o = r6
            r2 = 21
            if (r5 != r2) goto L_0x0055
            r0.f5907e = r4
            r0.f5910j = r6
            java.lang.Object r6 = r4.H(r0)
            if (r6 != r1) goto L_0x004d
            return r1
        L_0x004d:
            r5 = r4
        L_0x004e:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            goto L_0x00a7
        L_0x0055:
            r6 = 19
            if (r5 != r6) goto L_0x0065
            r0.f5907e = r4
            r5 = 2
            r0.f5910j = r5
            java.lang.Object r6 = r4.J(r0)
            if (r6 != r1) goto L_0x004d
            return r1
        L_0x0065:
            r6 = 20
            if (r5 != r6) goto L_0x0075
            r0.f5907e = r4
            r5 = 3
            r0.f5910j = r5
            java.lang.Object r6 = r4.I(r0)
            if (r6 != r1) goto L_0x004d
            return r1
        L_0x0075:
            r6 = 36
            if (r5 != r6) goto L_0x0085
            r0.f5907e = r4
            r5 = 4
            r0.f5910j = r5
            java.lang.Object r6 = r4.D(r0)
            if (r6 != r1) goto L_0x004d
            return r1
        L_0x0085:
            r6 = -94
            if (r5 != r6) goto L_0x0095
            r0.f5907e = r4
            r5 = 5
            r0.f5910j = r5
            java.lang.Object r6 = r4.N(r0)
            if (r6 != r1) goto L_0x004d
            return r1
        L_0x0095:
            r6 = -92
            if (r5 != r6) goto L_0x00a5
            r0.f5907e = r4
            r5 = 6
            r0.f5910j = r5
            java.lang.Object r6 = r4.O(r0)
            if (r6 != r1) goto L_0x004d
            return r1
        L_0x00a5:
            r5 = r4
            r6 = 0
        L_0x00a7:
            r5.f5882o = r3
            r3 = r6
        L_0x00aa:
            java.lang.Boolean r5 = z2.b.a(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.F(byte, x2.d):java.lang.Object");
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Multi-variable type inference failed */
    /* WARN: Removed duplicated region for block: B:10:0x002d  */
    /* WARN: Removed duplicated region for block: B:12:0x0035  */
    /* WARN: Removed duplicated region for block: B:13:0x0042  */
    /* WARN: Removed duplicated region for block: B:14:0x004f  */
    /* WARN: Removed duplicated region for block: B:15:0x0061  */
    /* WARN: Removed duplicated region for block: B:16:0x006f  */
    /* WARN: Removed duplicated region for block: B:17:0x0086  */
    /* WARN: Removed duplicated region for block: B:18:0x009c  */
    /* WARN: Removed duplicated region for block: B:29:0x00f4  */
    /* WARN: Removed duplicated region for block: B:33:0x0112 A[RETURN] */
    /* WARN: Removed duplicated region for block: B:34:0x0113  */
    /* WARN: Removed duplicated region for block: B:42:0x012b  */
    /* WARN: Removed duplicated region for block: B:57:0x015b  */
    /* WARN: Removed duplicated region for block: B:63:0x0187 A[RETURN] */
    /* WARN: Removed duplicated region for block: B:64:0x0188  */
    /* WARN: Removed duplicated region for block: B:71:0x01a6 A[RETURN] */
    /* WARN: Removed duplicated region for block: B:72:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object G(x2.d<? super byte[]> r24) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.G(x2.d):java.lang.Object");
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Removed duplicated region for block: B:10:0x002d  */
    /* WARN: Removed duplicated region for block: B:22:0x0084  */
    /* WARN: Removed duplicated region for block: B:28:0x00b6 A[RETURN] */
    /* WARN: Removed duplicated region for block: B:31:0x00bd  */
    /* WARN: Removed duplicated region for block: B:36:0x00d0  */
    /* WARN: Removed duplicated region for block: B:42:0x00f8  */
    /* WARN: Removed duplicated region for block: B:44:0x00fb  */
    /* WARN: Removed duplicated region for block: B:48:0x0109  */
    /* WARN: Removed duplicated region for block: B:58:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object H(x2.d<? super java.lang.Boolean> r19) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.H(x2.d):java.lang.Object");
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Removed duplicated region for block: B:10:0x0024  */
    /* WARN: Removed duplicated region for block: B:16:0x003c  */
    /* WARN: Removed duplicated region for block: B:22:0x0065 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object I(x2.d<? super java.lang.Boolean> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof d7.j.i
            if (r0 == 0) goto L_0x0013
            r0 = r12
            d7.j$i r0 = (d7.j.i) r0
            int r1 = r0.f5927j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f5927j = r1
            goto L_0x0018
        L_0x0013:
            d7.j$i r0 = new d7.j$i
            r0.<init>(r12)
        L_0x0018:
            java.lang.Object r12 = r0.f5925g
            java.lang.Object r8 = y2.b.c()
            int r1 = r0.f5927j
            r9 = 2
            r10 = 1
            if (r1 == 0) goto L_0x003c
            if (r1 == r10) goto L_0x0034
            if (r1 != r9) goto L_0x002c
            u2.l.b(r12)
            goto L_0x0066
        L_0x002c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0034:
            java.lang.Object r1 = r0.f5924e
            d7.j r1 = (d7.j) r1
            u2.l.b(r12)
            goto L_0x0053
        L_0x003c:
            u2.l.b(r12)
            r2 = 20
            r3 = 0
            r6 = 2
            r7 = 0
            r0.f5924e = r11
            r0.f5927j = r10
            r1 = r11
            r5 = r0
            java.lang.Object r12 = d7.k.m(r1, r2, r3, r5, r6, r7)
            if (r12 != r8) goto L_0x0052
            return r8
        L_0x0052:
            r1 = r11
        L_0x0053:
            d7.c$b r12 = new d7.c$b
            java.lang.String r2 = "REG_VERIFY_FAIL"
            r12.<init>(r2)
            r2 = 0
            r0.f5924e = r2
            r0.f5927j = r9
            java.lang.Object r12 = r1.a(r12, r0)
            if (r12 != r8) goto L_0x0066
            return r8
        L_0x0066:
            java.lang.Boolean r12 = z2.b.a(r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.I(x2.d):java.lang.Object");
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Multi-variable type inference failed */
    /* WARN: Removed duplicated region for block: B:10:0x0029  */
    /* WARN: Removed duplicated region for block: B:16:0x0061  */
    /* WARN: Removed duplicated region for block: B:22:0x008e  */
    /* WARN: Removed duplicated region for block: B:42:0x00ce  */
    /* WARN: Removed duplicated region for block: B:53:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object J(x2.d<? super java.lang.Boolean> r14) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.J(x2.d):java.lang.Object");
    }

    private final void L() {
        this.f5869b.g(this.f5871d, this.f5872e, this.f5873f);
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Removed duplicated region for block: B:10:0x002d  */
    /* WARN: Removed duplicated region for block: B:12:0x0035  */
    /* WARN: Removed duplicated region for block: B:13:0x003e  */
    /* WARN: Removed duplicated region for block: B:15:0x0048  */
    /* WARN: Removed duplicated region for block: B:16:0x0050  */
    /* WARN: Removed duplicated region for block: B:17:0x0064  */
    /* WARN: Removed duplicated region for block: B:18:0x0079  */
    /* WARN: Removed duplicated region for block: B:20:0x0087  */
    /* WARN: Removed duplicated region for block: B:21:0x0093  */
    /* WARN: Removed duplicated region for block: B:27:0x00c1 A[RETURN] */
    /* WARN: Removed duplicated region for block: B:30:0x00c9  */
    /* WARN: Removed duplicated region for block: B:38:0x00f5 A[RETURN] */
    /* WARN: Removed duplicated region for block: B:41:0x0108 A[RETURN] */
    /* WARN: Removed duplicated region for block: B:42:0x0109  */
    /* WARN: Removed duplicated region for block: B:45:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object N(x2.d<? super java.lang.Boolean> r18) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.N(x2.d):java.lang.Object");
    }

    /* INFO: Access modifiers changed from: private */
    /* WARN: Removed duplicated region for block: B:10:0x002d  */
    /* WARN: Removed duplicated region for block: B:20:0x005c  */
    /* WARN: Removed duplicated region for block: B:26:0x0085 A[RETURN] */
    /* WARN: Removed duplicated region for block: B:29:0x008a  */
    /* WARN: Removed duplicated region for block: B:45:0x00c4  */
    /* WARN: Removed duplicated region for block: B:48:0x00d3  */
    /* WARN: Removed duplicated region for block: B:49:0x00d5  */
    /* WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d0 -> B:27:0x0086). Please submit an issue!!! */
    /* WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00d3 -> B:28:0x0088). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object O(x2.d<? super java.lang.Boolean> r17) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.O(x2.d):java.lang.Object");
    }

    private final byte[] P(int i8) {
        int i9 = 0;
        byte[] bArr = new byte[0];
        do {
            i9++;
            bArr = v2.g.j(bArr, (byte) i8);
            i8 >>= 8;
        } while (i9 <= 3);
        return bArr;
    }

    private final Object x(byte[] bArr, x2.d<? super byte[]> dVar) {
        byte[] n8;
        byte[] y7;
        byte[] y8;
        byte[] y9;
        if (this.f5871d == null) {
            this.f5871d = e.f5843a.g();
        }
        e eVar = e.f5843a;
        byte[] e8 = eVar.e(this.f5870c, eVar.i(bArr));
        if (e8 == null || (n8 = e.n(eVar, e8, w6.d.a("00000000000000000000000000000000"), "mible-setup-info", 0, 8, null)) == null) {
            return null;
        }
        y7 = v2.h.y(n8, new i3.f(0, 11));
        this.f5872e = y7;
        y8 = v2.h.y(n8, new i3.f(12, 27));
        this.f5873f = y8;
        byte[] a8 = w6.d.a("101112131415161718191a1b");
        y9 = v2.h.y(n8, new i3.f(28, 43));
        return e.d(eVar, y9, a8, this.f5871d, "devID", 0, 16, null);
    }

    /* WARN: Removed duplicated region for block: B:10:0x0025  */
    /* WARN: Removed duplicated region for block: B:16:0x0041  */
    /* WARN: Removed duplicated region for block: B:22:0x005d  */
    /* WARN: Removed duplicated region for block: B:28:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object E(x2.d<? super java.lang.Boolean> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof d7.j.e
            if (r0 == 0) goto L_0x0013
            r0 = r9
            d7.j$e r0 = (d7.j.e) r0
            int r1 = r0.f5906l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f5906l = r1
            goto L_0x0018
        L_0x0013:
            d7.j$e r0 = new d7.j$e
            r0.<init>(r9)
        L_0x0018:
            java.lang.Object r9 = r0.f5904h
            java.lang.Object r1 = y2.b.c()
            int r2 = r0.f5906l
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 == r5) goto L_0x0037
            if (r2 != r4) goto L_0x002f
            int r0 = r0.f5903g
            u2.l.b(r9)
            goto L_0x0073
        L_0x002f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0037:
            int r2 = r0.f5903g
            java.lang.Object r6 = r0.f5902e
            d7.j r6 = (d7.j) r6
            u2.l.b(r9)
            goto L_0x0055
        L_0x0041:
            u2.l.b(r9)
            r9 = 36
            r0.f5902e = r8
            r0.f5903g = r3
            r0.f5906l = r5
            java.lang.Object r9 = r8.F(r9, r0)
            if (r9 != r1) goto L_0x0053
            return r1
        L_0x0053:
            r6 = r8
            r2 = 0
        L_0x0055:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x0074
            d7.c$a r9 = new d7.c$a
            u2.r r7 = u2.r.f10475a
            r9.<init>(r7)
            r7 = 0
            r0.f5902e = r7
            r0.f5903g = r2
            r0.f5906l = r4
            java.lang.Object r9 = r6.a(r9, r0)
            if (r9 != r1) goto L_0x0072
            return r1
        L_0x0072:
            r0 = r2
        L_0x0073:
            r2 = r0
        L_0x0074:
            if (r2 == 0) goto L_0x0077
            r3 = 1
        L_0x0077:
            java.lang.Boolean r9 = z2.b.a(r3)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.E(x2.d):java.lang.Object");
    }

    /* WARN: Removed duplicated region for block: B:10:0x0027  */
    /* WARN: Removed duplicated region for block: B:20:0x005c  */
    /* WARN: Removed duplicated region for block: B:26:0x0078  */
    /* WARN: Removed duplicated region for block: B:32:0x0090  */
    /* WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* WARN: Removed duplicated region for block: B:39:0x00ab  */
    /* WARN: Removed duplicated region for block: B:40:0x00b2  */
    /* WARN: Removed duplicated region for block: B:46:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object K(x2.d<? super java.lang.Boolean> r10) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.K(x2.d):java.lang.Object");
    }

    public final boolean M() {
        return (this.f5870c == null || this.f5871d == null || this.f5872e == null || this.f5873f == null) ? false : true;
    }

    public final byte[] y(byte[] bArr) {
        f3.j.d(bArr, "command");
        return A(bArr);
    }

    /* WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
        r3 = v2.g.k(r3, new byte[]{0, 0, 0, 0});
     */
    /* WARN: Removed duplicated region for block: B:22:0x0080  */
    /* WARN: Removed duplicated region for block: B:23:0x0082 A[Catch: ArrayIndexOutOfBoundsException -> 0x00dc, TRY_LEAVE, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x00dc, blocks: (B:3:0x000a, B:7:0x0012, B:9:0x0015, B:11:0x001b, B:13:0x0021, B:16:0x002a, B:19:0x003b, B:20:0x004e, B:23:0x0082), top: B:42:0x000a }] */
    /* WARN: Removed duplicated region for block: B:26:0x00d2  */
    /* WARN: Removed duplicated region for block: B:27:0x00d3 A[Catch: ArrayIndexOutOfBoundsException -> 0x00d8, TRY_LEAVE, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x00d8, blocks: (B:24:0x00c6, B:27:0x00d3), top: B:40:0x00c6 }] */
    /* WARN: Removed duplicated region for block: B:36:0x00f7  */
    /* WARN: Removed duplicated region for block: B:37:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] z(byte[] r23) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.j.z(byte[]):byte[]");
    }
}
