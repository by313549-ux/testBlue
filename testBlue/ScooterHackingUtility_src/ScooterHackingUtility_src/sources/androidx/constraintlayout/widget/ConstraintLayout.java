package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import r.d;
import r.e;
import r.f;
import r.g;
import s.b;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static j Q0;

    /* renamed from: a  reason: collision with root package name */
    SparseArray<View> f1352a = new SparseArray<>();

    /* renamed from: c  reason: collision with root package name */
    private ArrayList<b> f1353c = new ArrayList<>(4);

    /* renamed from: d  reason: collision with root package name */
    protected f f1354d = new f();

    /* renamed from: e  reason: collision with root package name */
    private int f1355e = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f1356g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f1357h = Integer.MAX_VALUE;

    /* renamed from: j  reason: collision with root package name */
    private int f1358j = Integer.MAX_VALUE;

    /* renamed from: l  reason: collision with root package name */
    protected boolean f1359l = true;

    /* renamed from: m  reason: collision with root package name */
    private int f1360m = 257;

    /* renamed from: n  reason: collision with root package name */
    private d f1361n = null;

    /* renamed from: p  reason: collision with root package name */
    protected c f1362p = null;

    /* renamed from: q  reason: collision with root package name */
    private int f1363q = -1;

    /* renamed from: x  reason: collision with root package name */
    private HashMap<String, Integer> f1364x = new HashMap<>();

    /* renamed from: y  reason: collision with root package name */
    private int f1365y = -1;

    /* renamed from: z  reason: collision with root package name */
    private int f1366z = -1;
    int H = -1;
    int Q = -1;
    int K0 = 0;
    int L0 = 0;
    private SparseArray<e> M0 = new SparseArray<>();
    c N0 = new c(this);
    private int O0 = 0;
    private int P0 = 0;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1367a;

        static {
            int[] iArr = new int[e.b.values().length];
            f1367a = iArr;
            try {
                iArr[e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1367a[e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1367a[e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1367a[e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b extends ViewGroup.MarginLayoutParams {
        public int A;
        public int B;
        public int C;
        public int D;
        boolean E;
        boolean F;
        public float G;
        public float H;
        public String I;
        float J;
        int K;
        public float L;
        public float M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public int R;
        public int S;
        public int T;
        public int U;
        public float V;
        public float W;
        public int X;
        public int Y;
        public int Z;

        /* renamed from: a  reason: collision with root package name */
        public int f1368a;

        /* renamed from: a0  reason: collision with root package name */
        public boolean f1369a0;

        /* renamed from: b  reason: collision with root package name */
        public int f1370b;

        /* renamed from: b0  reason: collision with root package name */
        public boolean f1371b0;

        /* renamed from: c  reason: collision with root package name */
        public float f1372c;

        /* renamed from: c0  reason: collision with root package name */
        public String f1373c0;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1374d;

        /* renamed from: d0  reason: collision with root package name */
        public int f1375d0;

        /* renamed from: e  reason: collision with root package name */
        public int f1376e;

        /* renamed from: e0  reason: collision with root package name */
        boolean f1377e0;

        /* renamed from: f  reason: collision with root package name */
        public int f1378f;

        /* renamed from: f0  reason: collision with root package name */
        boolean f1379f0;

        /* renamed from: g  reason: collision with root package name */
        public int f1380g;

        /* renamed from: g0  reason: collision with root package name */
        boolean f1381g0;

        /* renamed from: h  reason: collision with root package name */
        public int f1382h;

        /* renamed from: h0  reason: collision with root package name */
        boolean f1383h0;

        /* renamed from: i  reason: collision with root package name */
        public int f1384i;

        /* renamed from: i0  reason: collision with root package name */
        boolean f1385i0;

        /* renamed from: j  reason: collision with root package name */
        public int f1386j;

        /* renamed from: j0  reason: collision with root package name */
        boolean f1387j0;

        /* renamed from: k  reason: collision with root package name */
        public int f1388k;

        /* renamed from: k0  reason: collision with root package name */
        boolean f1389k0;

        /* renamed from: l  reason: collision with root package name */
        public int f1390l;

        /* renamed from: l0  reason: collision with root package name */
        int f1391l0;

        /* renamed from: m  reason: collision with root package name */
        public int f1392m;

        /* renamed from: m0  reason: collision with root package name */
        int f1393m0;

        /* renamed from: n  reason: collision with root package name */
        public int f1394n;

        /* renamed from: n0  reason: collision with root package name */
        int f1395n0;

        /* renamed from: o  reason: collision with root package name */
        public int f1396o;

        /* renamed from: o0  reason: collision with root package name */
        int f1397o0;

        /* renamed from: p  reason: collision with root package name */
        public int f1398p;

        /* renamed from: p0  reason: collision with root package name */
        int f1399p0;

        /* renamed from: q  reason: collision with root package name */
        public int f1400q;

        /* renamed from: q0  reason: collision with root package name */
        int f1401q0;

        /* renamed from: r  reason: collision with root package name */
        public float f1402r;

        /* renamed from: r0  reason: collision with root package name */
        float f1403r0;

        /* renamed from: s  reason: collision with root package name */
        public int f1404s;

        /* renamed from: s0  reason: collision with root package name */
        int f1405s0;

        /* renamed from: t  reason: collision with root package name */
        public int f1406t;

        /* renamed from: t0  reason: collision with root package name */
        int f1407t0;

        /* renamed from: u  reason: collision with root package name */
        public int f1408u;

        /* renamed from: u0  reason: collision with root package name */
        float f1409u0;

        /* renamed from: v  reason: collision with root package name */
        public int f1410v;

        /* renamed from: v0  reason: collision with root package name */
        e f1411v0;

        /* renamed from: w  reason: collision with root package name */
        public int f1412w;

        /* renamed from: w0  reason: collision with root package name */
        public boolean f1413w0;

        /* renamed from: x  reason: collision with root package name */
        public int f1414x;

        /* renamed from: y  reason: collision with root package name */
        public int f1415y;

        /* renamed from: z  reason: collision with root package name */
        public int f1416z;

        /* loaded from: classes.dex */
        private static class a {

            /* renamed from: a  reason: collision with root package name */
            public static final SparseIntArray f1417a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f1417a = sparseIntArray;
                sparseIntArray.append(i.f1748s2, 64);
                sparseIntArray.append(i.V1, 65);
                sparseIntArray.append(i.f1622e2, 8);
                sparseIntArray.append(i.f1631f2, 9);
                sparseIntArray.append(i.f1649h2, 10);
                sparseIntArray.append(i.f1658i2, 11);
                sparseIntArray.append(i.f1712o2, 12);
                sparseIntArray.append(i.f1703n2, 13);
                sparseIntArray.append(i.L1, 14);
                sparseIntArray.append(i.K1, 15);
                sparseIntArray.append(i.G1, 16);
                sparseIntArray.append(i.I1, 52);
                sparseIntArray.append(i.H1, 53);
                sparseIntArray.append(i.M1, 2);
                sparseIntArray.append(i.O1, 3);
                sparseIntArray.append(i.N1, 4);
                sparseIntArray.append(i.f1791x2, 49);
                sparseIntArray.append(i.f1799y2, 50);
                sparseIntArray.append(i.S1, 5);
                sparseIntArray.append(i.T1, 6);
                sparseIntArray.append(i.U1, 7);
                sparseIntArray.append(i.B1, 67);
                sparseIntArray.append(i.f1711o1, 1);
                sparseIntArray.append(i.f1667j2, 17);
                sparseIntArray.append(i.f1676k2, 18);
                sparseIntArray.append(i.R1, 19);
                sparseIntArray.append(i.Q1, 20);
                sparseIntArray.append(i.C2, 21);
                sparseIntArray.append(i.F2, 22);
                sparseIntArray.append(i.D2, 23);
                sparseIntArray.append(i.A2, 24);
                sparseIntArray.append(i.E2, 25);
                sparseIntArray.append(i.B2, 26);
                sparseIntArray.append(i.f1807z2, 55);
                sparseIntArray.append(i.G2, 54);
                sparseIntArray.append(i.f1586a2, 29);
                sparseIntArray.append(i.f1721p2, 30);
                sparseIntArray.append(i.P1, 44);
                sparseIntArray.append(i.f1604c2, 45);
                sparseIntArray.append(i.f1739r2, 46);
                sparseIntArray.append(i.f1595b2, 47);
                sparseIntArray.append(i.f1730q2, 48);
                sparseIntArray.append(i.E1, 27);
                sparseIntArray.append(i.D1, 28);
                sparseIntArray.append(i.f1757t2, 31);
                sparseIntArray.append(i.W1, 32);
                sparseIntArray.append(i.f1775v2, 33);
                sparseIntArray.append(i.f1766u2, 34);
                sparseIntArray.append(i.f1783w2, 35);
                sparseIntArray.append(i.Y1, 36);
                sparseIntArray.append(i.X1, 37);
                sparseIntArray.append(i.Z1, 38);
                sparseIntArray.append(i.f1613d2, 39);
                sparseIntArray.append(i.f1694m2, 40);
                sparseIntArray.append(i.f1640g2, 41);
                sparseIntArray.append(i.J1, 42);
                sparseIntArray.append(i.F1, 43);
                sparseIntArray.append(i.f1685l2, 51);
                sparseIntArray.append(i.I2, 66);
            }
        }

        public b(int i8, int i9) {
            super(i8, i9);
            this.f1368a = -1;
            this.f1370b = -1;
            this.f1372c = -1.0f;
            this.f1374d = true;
            this.f1376e = -1;
            this.f1378f = -1;
            this.f1380g = -1;
            this.f1382h = -1;
            this.f1384i = -1;
            this.f1386j = -1;
            this.f1388k = -1;
            this.f1390l = -1;
            this.f1392m = -1;
            this.f1394n = -1;
            this.f1396o = -1;
            this.f1398p = -1;
            this.f1400q = 0;
            this.f1402r = 0.0f;
            this.f1404s = -1;
            this.f1406t = -1;
            this.f1408u = -1;
            this.f1410v = -1;
            this.f1412w = Integer.MIN_VALUE;
            this.f1414x = Integer.MIN_VALUE;
            this.f1415y = Integer.MIN_VALUE;
            this.f1416z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f1369a0 = false;
            this.f1371b0 = false;
            this.f1373c0 = null;
            this.f1375d0 = 0;
            this.f1377e0 = true;
            this.f1379f0 = true;
            this.f1381g0 = false;
            this.f1383h0 = false;
            this.f1385i0 = false;
            this.f1387j0 = false;
            this.f1389k0 = false;
            this.f1391l0 = -1;
            this.f1393m0 = -1;
            this.f1395n0 = -1;
            this.f1397o0 = -1;
            this.f1399p0 = Integer.MIN_VALUE;
            this.f1401q0 = Integer.MIN_VALUE;
            this.f1403r0 = 0.5f;
            this.f1411v0 = new e();
            this.f1413w0 = false;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            String str;
            this.f1368a = -1;
            this.f1370b = -1;
            this.f1372c = -1.0f;
            this.f1374d = true;
            this.f1376e = -1;
            this.f1378f = -1;
            this.f1380g = -1;
            this.f1382h = -1;
            this.f1384i = -1;
            this.f1386j = -1;
            this.f1388k = -1;
            this.f1390l = -1;
            this.f1392m = -1;
            this.f1394n = -1;
            this.f1396o = -1;
            this.f1398p = -1;
            this.f1400q = 0;
            this.f1402r = 0.0f;
            this.f1404s = -1;
            this.f1406t = -1;
            this.f1408u = -1;
            this.f1410v = -1;
            this.f1412w = Integer.MIN_VALUE;
            this.f1414x = Integer.MIN_VALUE;
            this.f1415y = Integer.MIN_VALUE;
            this.f1416z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f1369a0 = false;
            this.f1371b0 = false;
            this.f1373c0 = null;
            this.f1375d0 = 0;
            this.f1377e0 = true;
            this.f1379f0 = true;
            this.f1381g0 = false;
            this.f1383h0 = false;
            this.f1385i0 = false;
            this.f1387j0 = false;
            this.f1389k0 = false;
            this.f1391l0 = -1;
            this.f1393m0 = -1;
            this.f1395n0 = -1;
            this.f1397o0 = -1;
            this.f1399p0 = Integer.MIN_VALUE;
            this.f1401q0 = Integer.MIN_VALUE;
            this.f1403r0 = 0.5f;
            this.f1411v0 = new e();
            this.f1413w0 = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f1702n1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                int i9 = a.f1417a.get(index);
                switch (i9) {
                    case 1:
                        this.Z = obtainStyledAttributes.getInt(index, this.Z);
                        continue;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f1398p);
                        this.f1398p = resourceId;
                        if (resourceId == -1) {
                            this.f1398p = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 3:
                        this.f1400q = obtainStyledAttributes.getDimensionPixelSize(index, this.f1400q);
                        continue;
                    case 4:
                        float f8 = obtainStyledAttributes.getFloat(index, this.f1402r) % 360.0f;
                        this.f1402r = f8;
                        if (f8 < 0.0f) {
                            this.f1402r = (360.0f - f8) % 360.0f;
                        } else {
                            continue;
                        }
                    case 5:
                        this.f1368a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1368a);
                        continue;
                    case 6:
                        this.f1370b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1370b);
                        continue;
                    case 7:
                        this.f1372c = obtainStyledAttributes.getFloat(index, this.f1372c);
                        continue;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f1376e);
                        this.f1376e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f1376e = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f1378f);
                        this.f1378f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f1378f = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f1380g);
                        this.f1380g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f1380g = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f1382h);
                        this.f1382h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f1382h = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f1384i);
                        this.f1384i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f1384i = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f1386j);
                        this.f1386j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f1386j = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f1388k);
                        this.f1388k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f1388k = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f1390l);
                        this.f1390l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f1390l = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f1392m);
                        this.f1392m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f1392m = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f1404s);
                        this.f1404s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f1404s = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f1406t);
                        this.f1406t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f1406t = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f1408u);
                        this.f1408u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f1408u = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f1410v);
                        this.f1410v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f1410v = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 21:
                        this.f1412w = obtainStyledAttributes.getDimensionPixelSize(index, this.f1412w);
                        continue;
                    case 22:
                        this.f1414x = obtainStyledAttributes.getDimensionPixelSize(index, this.f1414x);
                        continue;
                    case 23:
                        this.f1415y = obtainStyledAttributes.getDimensionPixelSize(index, this.f1415y);
                        continue;
                    case 24:
                        this.f1416z = obtainStyledAttributes.getDimensionPixelSize(index, this.f1416z);
                        continue;
                    case 25:
                        this.A = obtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        continue;
                    case 26:
                        this.B = obtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        continue;
                    case 27:
                        this.f1369a0 = obtainStyledAttributes.getBoolean(index, this.f1369a0);
                        continue;
                    case 28:
                        this.f1371b0 = obtainStyledAttributes.getBoolean(index, this.f1371b0);
                        continue;
                    case 29:
                        this.G = obtainStyledAttributes.getFloat(index, this.G);
                        continue;
                    case 30:
                        this.H = obtainStyledAttributes.getFloat(index, this.H);
                        continue;
                    case 31:
                        int i10 = obtainStyledAttributes.getInt(index, 0);
                        this.P = i10;
                        if (i10 == 1) {
                            str = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                            break;
                        } else {
                            continue;
                        }
                    case 32:
                        int i11 = obtainStyledAttributes.getInt(index, 0);
                        this.Q = i11;
                        if (i11 == 1) {
                            str = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                            break;
                        } else {
                            continue;
                        }
                    case 33:
                        try {
                            this.R = obtainStyledAttributes.getDimensionPixelSize(index, this.R);
                            continue;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.R) == -2) {
                                this.R = -2;
                            }
                        }
                    case 34:
                        try {
                            this.T = obtainStyledAttributes.getDimensionPixelSize(index, this.T);
                            continue;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.T) == -2) {
                                this.T = -2;
                            }
                        }
                    case 35:
                        this.V = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.V));
                        this.P = 2;
                        continue;
                    case 36:
                        try {
                            this.S = obtainStyledAttributes.getDimensionPixelSize(index, this.S);
                            continue;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.S) == -2) {
                                this.S = -2;
                            }
                        }
                    case 37:
                        try {
                            this.U = obtainStyledAttributes.getDimensionPixelSize(index, this.U);
                            continue;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.U) == -2) {
                                this.U = -2;
                            }
                        }
                    case 38:
                        this.W = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.W));
                        this.Q = 2;
                        continue;
                    default:
                        switch (i9) {
                            case 44:
                                d.r(this, obtainStyledAttributes.getString(index));
                                continue;
                            case 45:
                                this.L = obtainStyledAttributes.getFloat(index, this.L);
                                continue;
                            case 46:
                                this.M = obtainStyledAttributes.getFloat(index, this.M);
                                continue;
                            case 47:
                                this.N = obtainStyledAttributes.getInt(index, 0);
                                continue;
                            case 48:
                                this.O = obtainStyledAttributes.getInt(index, 0);
                                continue;
                            case 49:
                                this.X = obtainStyledAttributes.getDimensionPixelOffset(index, this.X);
                                continue;
                            case 50:
                                this.Y = obtainStyledAttributes.getDimensionPixelOffset(index, this.Y);
                                continue;
                            case 51:
                                this.f1373c0 = obtainStyledAttributes.getString(index);
                                continue;
                            case 52:
                                int resourceId15 = obtainStyledAttributes.getResourceId(index, this.f1394n);
                                this.f1394n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f1394n = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    continue;
                                }
                            case 53:
                                int resourceId16 = obtainStyledAttributes.getResourceId(index, this.f1396o);
                                this.f1396o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f1396o = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    continue;
                                }
                            case 54:
                                this.D = obtainStyledAttributes.getDimensionPixelSize(index, this.D);
                                continue;
                            case 55:
                                this.C = obtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                continue;
                            default:
                                switch (i9) {
                                    case 64:
                                        d.p(this, obtainStyledAttributes, index, 0);
                                        this.E = true;
                                        continue;
                                    case 65:
                                        d.p(this, obtainStyledAttributes, index, 1);
                                        this.F = true;
                                        continue;
                                    case 66:
                                        this.f1375d0 = obtainStyledAttributes.getInt(index, this.f1375d0);
                                        continue;
                                    case 67:
                                        this.f1374d = obtainStyledAttributes.getBoolean(index, this.f1374d);
                                        continue;
                                        continue;
                                        continue;
                                }
                        }
                        break;
                }
                Log.e("ConstraintLayout", str);
            }
            obtainStyledAttributes.recycle();
            a();
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1368a = -1;
            this.f1370b = -1;
            this.f1372c = -1.0f;
            this.f1374d = true;
            this.f1376e = -1;
            this.f1378f = -1;
            this.f1380g = -1;
            this.f1382h = -1;
            this.f1384i = -1;
            this.f1386j = -1;
            this.f1388k = -1;
            this.f1390l = -1;
            this.f1392m = -1;
            this.f1394n = -1;
            this.f1396o = -1;
            this.f1398p = -1;
            this.f1400q = 0;
            this.f1402r = 0.0f;
            this.f1404s = -1;
            this.f1406t = -1;
            this.f1408u = -1;
            this.f1410v = -1;
            this.f1412w = Integer.MIN_VALUE;
            this.f1414x = Integer.MIN_VALUE;
            this.f1415y = Integer.MIN_VALUE;
            this.f1416z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f1369a0 = false;
            this.f1371b0 = false;
            this.f1373c0 = null;
            this.f1375d0 = 0;
            this.f1377e0 = true;
            this.f1379f0 = true;
            this.f1381g0 = false;
            this.f1383h0 = false;
            this.f1385i0 = false;
            this.f1387j0 = false;
            this.f1389k0 = false;
            this.f1391l0 = -1;
            this.f1393m0 = -1;
            this.f1395n0 = -1;
            this.f1397o0 = -1;
            this.f1399p0 = Integer.MIN_VALUE;
            this.f1401q0 = Integer.MIN_VALUE;
            this.f1403r0 = 0.5f;
            this.f1411v0 = new e();
            this.f1413w0 = false;
        }

        public void a() {
            this.f1383h0 = false;
            this.f1377e0 = true;
            this.f1379f0 = true;
            int i8 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i8 == -2 && this.f1369a0) {
                this.f1377e0 = false;
                if (this.P == 0) {
                    this.P = 1;
                }
            }
            int i9 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i9 == -2 && this.f1371b0) {
                this.f1379f0 = false;
                if (this.Q == 0) {
                    this.Q = 1;
                }
            }
            if (i8 == 0 || i8 == -1) {
                this.f1377e0 = false;
                if (i8 == 0 && this.P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f1369a0 = true;
                }
            }
            if (i9 == 0 || i9 == -1) {
                this.f1379f0 = false;
                if (i9 == 0 && this.Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f1371b0 = true;
                }
            }
            if (this.f1372c != -1.0f || this.f1368a != -1 || this.f1370b != -1) {
                this.f1383h0 = true;
                this.f1377e0 = true;
                this.f1379f0 = true;
                if (!(this.f1411v0 instanceof g)) {
                    this.f1411v0 = new g();
                }
                ((g) this.f1411v0).x1(this.Z);
            }
        }

        /* WARN: Code restructure failed: missing block: B:76:0x00da, code lost:
            if (r1 > 0) goto L_0x00dc;
         */
        /* WARN: Code restructure failed: missing block: B:77:0x00dc, code lost:
            ((android.view.ViewGroup.MarginLayoutParams) r10).rightMargin = r1;
         */
        /* WARN: Code restructure failed: missing block: B:82:0x00e9, code lost:
            if (r1 > 0) goto L_0x00dc;
         */
        /* WARN: Removed duplicated region for block: B:10:0x0041  */
        /* WARN: Removed duplicated region for block: B:19:0x0054  */
        /* WARN: Removed duplicated region for block: B:22:0x005b  */
        /* WARN: Removed duplicated region for block: B:25:0x0062  */
        /* WARN: Removed duplicated region for block: B:28:0x0068  */
        /* WARN: Removed duplicated region for block: B:31:0x006e  */
        /* WARN: Removed duplicated region for block: B:40:0x0084  */
        /* WARN: Removed duplicated region for block: B:41:0x008c  */
        /* WARN: Removed duplicated region for block: B:46:0x009c  */
        /* WARN: Removed duplicated region for block: B:85:0x00f0  */
        /* WARN: Removed duplicated region for block: B:89:0x00fb  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @android.annotation.TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void resolveLayoutDirection(int r11) {
            /*
                Method dump skipped, instructions count: 265
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.b.resolveLayoutDirection(int):void");
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements b.AbstractC0137b {

        /* renamed from: a  reason: collision with root package name */
        ConstraintLayout f1418a;

        /* renamed from: b  reason: collision with root package name */
        int f1419b;

        /* renamed from: c  reason: collision with root package name */
        int f1420c;

        /* renamed from: d  reason: collision with root package name */
        int f1421d;

        /* renamed from: e  reason: collision with root package name */
        int f1422e;

        /* renamed from: f  reason: collision with root package name */
        int f1423f;

        /* renamed from: g  reason: collision with root package name */
        int f1424g;

        public c(ConstraintLayout constraintLayout) {
            this.f1418a = constraintLayout;
        }

        private boolean d(int i8, int i9, int i10) {
            if (i8 == i9) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i8);
            View.MeasureSpec.getSize(i8);
            int mode2 = View.MeasureSpec.getMode(i9);
            int size = View.MeasureSpec.getSize(i9);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i10 == size;
            }
            return false;
        }

        /* WARN: Removed duplicated region for block: B:109:0x018c  */
        /* WARN: Removed duplicated region for block: B:113:0x01a3  */
        /* WARN: Removed duplicated region for block: B:114:0x01a5  */
        /* WARN: Removed duplicated region for block: B:116:0x01a8  */
        /* WARN: Removed duplicated region for block: B:117:0x01aa  */
        /* WARN: Removed duplicated region for block: B:120:0x01af  */
        /* WARN: Removed duplicated region for block: B:125:0x01b9  */
        /* WARN: Removed duplicated region for block: B:131:0x01c4  */
        /* WARN: Removed duplicated region for block: B:136:0x01cf  */
        /* WARN: Removed duplicated region for block: B:141:0x01da A[RETURN] */
        /* WARN: Removed duplicated region for block: B:142:0x01db  */
        /* WARN: Removed duplicated region for block: B:51:0x00b6  */
        /* WARN: Removed duplicated region for block: B:88:0x0125  */
        @Override // s.b.AbstractC0137b
        @android.annotation.SuppressLint({"WrongCall"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a(r.e r18, s.b.a r19) {
            /*
                Method dump skipped, instructions count: 713
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.c.a(r.e, s.b$a):void");
        }

        @Override // s.b.AbstractC0137b
        public final void b() {
            int childCount = this.f1418a.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = this.f1418a.getChildAt(i8);
                if (childAt instanceof g) {
                    ((g) childAt).a(this.f1418a);
                }
            }
            int size = this.f1418a.f1353c.size();
            if (size > 0) {
                for (int i9 = 0; i9 < size; i9++) {
                    ((b) this.f1418a.f1353c.get(i9)).p(this.f1418a);
                }
            }
        }

        public void c(int i8, int i9, int i10, int i11, int i12, int i13) {
            this.f1419b = i10;
            this.f1420c = i11;
            this.f1421d = i12;
            this.f1422e = i13;
            this.f1423f = i8;
            this.f1424g = i9;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        q(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        q(attributeSet, i8, 0);
    }

    private boolean A() {
        int childCount = getChildCount();
        boolean z7 = false;
        int i8 = 0;
        while (true) {
            if (i8 >= childCount) {
                break;
            } else if (getChildAt(i8).isLayoutRequested()) {
                z7 = true;
                break;
            } else {
                i8++;
            }
        }
        if (z7) {
            w();
        }
        return z7;
    }

    private int getPaddingWidth() {
        int i8 = 0;
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        if (Build.VERSION.SDK_INT >= 17) {
            i8 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        }
        return i8 > 0 ? i8 : max;
    }

    public static j getSharedValues() {
        if (Q0 == null) {
            Q0 = new j();
        }
        return Q0;
    }

    private final e k(int i8) {
        if (i8 == 0) {
            return this.f1354d;
        }
        View view = this.f1352a.get(i8);
        if (view == null && (view = findViewById(i8)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.f1354d;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f1411v0;
    }

    private void q(AttributeSet attributeSet, int i8, int i9) {
        this.f1354d.y0(this);
        this.f1354d.R1(this.N0);
        this.f1352a.put(getId(), this);
        this.f1361n = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f1702n1, i8, i9);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == i.f1747s1) {
                    this.f1355e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1355e);
                } else if (index == i.f1756t1) {
                    this.f1356g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1356g);
                } else if (index == i.f1729q1) {
                    this.f1357h = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1357h);
                } else if (index == i.f1738r1) {
                    this.f1358j = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1358j);
                } else if (index == i.H2) {
                    this.f1360m = obtainStyledAttributes.getInt(index, this.f1360m);
                } else if (index == i.C1) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            t(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f1362p = null;
                        }
                    }
                } else if (index == i.f1798y1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        d dVar = new d();
                        this.f1361n = dVar;
                        dVar.m(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f1361n = null;
                    }
                    this.f1363q = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f1354d.S1(this.f1360m);
    }

    private void s() {
        this.f1359l = true;
        this.f1365y = -1;
        this.f1366z = -1;
        this.H = -1;
        this.Q = -1;
        this.K0 = 0;
        this.L0 = 0;
    }

    private void w() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            e p8 = p(getChildAt(i8));
            if (p8 != null) {
                p8.r0();
            }
        }
        if (isInEditMode) {
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    x(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    k(childAt.getId()).z0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f1363q != -1) {
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt2 = getChildAt(i10);
                if (childAt2.getId() == this.f1363q && (childAt2 instanceof e)) {
                    this.f1361n = ((e) childAt2).getConstraintSet();
                }
            }
        }
        d dVar = this.f1361n;
        if (dVar != null) {
            dVar.d(this, true);
        }
        this.f1354d.r1();
        int size = this.f1353c.size();
        if (size > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                this.f1353c.get(i11).r(this);
            }
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt3 = getChildAt(i12);
            if (childAt3 instanceof g) {
                ((g) childAt3).b(this);
            }
        }
        this.M0.clear();
        this.M0.put(0, this.f1354d);
        this.M0.put(getId(), this.f1354d);
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt4 = getChildAt(i13);
            this.M0.put(childAt4.getId(), p(childAt4));
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt5 = getChildAt(i14);
            e p9 = p(childAt5);
            if (p9 != null) {
                b bVar = (b) childAt5.getLayoutParams();
                this.f1354d.c(p9);
                e(isInEditMode, childAt5, p9, bVar, this.M0);
            }
        }
    }

    private void z(e eVar, b bVar, SparseArray<e> sparseArray, int i8, d.b bVar2) {
        View view = this.f1352a.get(i8);
        e eVar2 = sparseArray.get(i8);
        if (eVar2 != null && view != null && (view.getLayoutParams() instanceof b)) {
            bVar.f1381g0 = true;
            d.b bVar3 = d.b.BASELINE;
            if (bVar2 == bVar3) {
                b bVar4 = (b) view.getLayoutParams();
                bVar4.f1381g0 = true;
                bVar4.f1411v0.H0(true);
            }
            eVar.m(bVar3).a(eVar2.m(bVar2), bVar.D, bVar.C, true);
            eVar.H0(true);
            eVar.m(d.b.TOP).p();
            eVar.m(d.b.BOTTOM).p();
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<b> arrayList = this.f1353c;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i8 = 0; i8 < size; i8++) {
                this.f1353c.get(i8).q(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                if (!(childAt.getVisibility() == 8 || (tag = childAt.getTag()) == null || !(tag instanceof String))) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i10 = (int) ((parseInt / 1080.0f) * width);
                        int i11 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f8 = i10;
                        float f9 = i11;
                        float f10 = i10 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f8, f9, f10, f9, paint);
                        float parseInt4 = i11 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f10, f9, f10, parseInt4, paint);
                        canvas.drawLine(f10, parseInt4, f8, parseInt4, paint);
                        canvas.drawLine(f8, parseInt4, f8, f9, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f8, f9, f10, parseInt4, paint);
                        canvas.drawLine(f8, parseInt4, f10, f9, paint);
                    }
                }
            }
        }
    }

    /* WARN: Removed duplicated region for block: B:102:0x01b2  */
    /* WARN: Removed duplicated region for block: B:57:0x00fa  */
    /* WARN: Removed duplicated region for block: B:60:0x010c  */
    /* WARN: Removed duplicated region for block: B:67:0x0126  */
    /* WARN: Removed duplicated region for block: B:70:0x0139  */
    /* WARN: Removed duplicated region for block: B:78:0x0157  */
    /* WARN: Removed duplicated region for block: B:81:0x016b  */
    /* WARN: Removed duplicated region for block: B:89:0x0188  */
    /* WARN: Removed duplicated region for block: B:91:0x0196  */
    /* WARN: Removed duplicated region for block: B:99:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void e(boolean r17, android.view.View r18, r.e r19, androidx.constraintlayout.widget.ConstraintLayout.b r20, android.util.SparseArray<r.e> r21) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.e(boolean, android.view.View, r.e, androidx.constraintlayout.widget.ConstraintLayout$b, android.util.SparseArray):void");
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.View
    public void forceLayout() {
        s();
        super.forceLayout();
    }

    /* renamed from: g */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public int getMaxHeight() {
        return this.f1358j;
    }

    public int getMaxWidth() {
        return this.f1357h;
    }

    public int getMinHeight() {
        return this.f1356g;
    }

    public int getMinWidth() {
        return this.f1355e;
    }

    public int getOptimizationLevel() {
        return this.f1354d.G1();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.f1354d.f9597o == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.f1354d.f9597o = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.f1354d.f9597o = "parent";
            }
        }
        if (this.f1354d.r() == null) {
            f fVar = this.f1354d;
            fVar.z0(fVar.f9597o);
            Log.v("ConstraintLayout", " setDebugName " + this.f1354d.r());
        }
        Iterator<e> it = this.f1354d.o1().iterator();
        while (it.hasNext()) {
            e next = it.next();
            View view = (View) next.q();
            if (view != null) {
                if (next.f9597o == null && (id = view.getId()) != -1) {
                    next.f9597o = getContext().getResources().getResourceEntryName(id);
                }
                if (next.r() == null) {
                    next.z0(next.f9597o);
                    Log.v("ConstraintLayout", " setDebugName " + next.r());
                }
            }
        }
        this.f1354d.M(sb);
        return sb.toString();
    }

    public Object h(int i8, Object obj) {
        if (i8 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.f1364x;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.f1364x.get(str);
    }

    public View l(int i8) {
        return this.f1352a.get(i8);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            b bVar = (b) childAt.getLayoutParams();
            e eVar = bVar.f1411v0;
            if ((childAt.getVisibility() != 8 || bVar.f1383h0 || bVar.f1385i0 || bVar.f1389k0 || isInEditMode) && !bVar.f1387j0) {
                int V = eVar.V();
                int W = eVar.W();
                int U = eVar.U() + V;
                int v7 = eVar.v() + W;
                childAt.layout(V, W, U, v7);
                if ((childAt instanceof g) && (content = ((g) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(V, W, U, v7);
                }
            }
        }
        int size = this.f1353c.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                this.f1353c.get(i13).o(this);
            }
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i8, int i9) {
        if (this.O0 == i8) {
            int i10 = this.P0;
        }
        if (!this.f1359l) {
            int childCount = getChildCount();
            int i11 = 0;
            while (true) {
                if (i11 >= childCount) {
                    break;
                } else if (getChildAt(i11).isLayoutRequested()) {
                    this.f1359l = true;
                    break;
                } else {
                    i11++;
                }
            }
        }
        boolean z7 = this.f1359l;
        this.O0 = i8;
        this.P0 = i9;
        this.f1354d.U1(r());
        if (this.f1359l) {
            this.f1359l = false;
            if (A()) {
                this.f1354d.W1();
            }
        }
        v(this.f1354d, this.f1360m, i8, i9);
        u(i8, i9, this.f1354d.U(), this.f1354d.v(), this.f1354d.M1(), this.f1354d.K1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        e p8 = p(view);
        if ((view instanceof Guideline) && !(p8 instanceof g)) {
            b bVar = (b) view.getLayoutParams();
            g gVar = new g();
            bVar.f1411v0 = gVar;
            bVar.f1383h0 = true;
            gVar.x1(bVar.Z);
        }
        if (view instanceof b) {
            b bVar2 = (b) view;
            bVar2.s();
            ((b) view.getLayoutParams()).f1385i0 = true;
            if (!this.f1353c.contains(bVar2)) {
                this.f1353c.add(bVar2);
            }
        }
        this.f1352a.put(view.getId(), view);
        this.f1359l = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f1352a.remove(view.getId());
        this.f1354d.q1(p(view));
        this.f1353c.remove(view);
        this.f1359l = true;
    }

    public final e p(View view) {
        if (view == this) {
            return this.f1354d;
        }
        if (view == null) {
            return null;
        }
        if (!(view.getLayoutParams() instanceof b)) {
            view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            if (!(view.getLayoutParams() instanceof b)) {
                return null;
            }
        }
        return ((b) view.getLayoutParams()).f1411v0;
    }

    /* INFO: Access modifiers changed from: protected */
    public boolean r() {
        if (Build.VERSION.SDK_INT < 17) {
            return false;
        }
        return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        s();
        super.requestLayout();
    }

    public void setConstraintSet(d dVar) {
        this.f1361n = dVar;
    }

    @Override // android.view.View
    public void setId(int i8) {
        this.f1352a.remove(getId());
        super.setId(i8);
        this.f1352a.put(getId(), this);
    }

    public void setMaxHeight(int i8) {
        if (i8 != this.f1358j) {
            this.f1358j = i8;
            requestLayout();
        }
    }

    public void setMaxWidth(int i8) {
        if (i8 != this.f1357h) {
            this.f1357h = i8;
            requestLayout();
        }
    }

    public void setMinHeight(int i8) {
        if (i8 != this.f1356g) {
            this.f1356g = i8;
            requestLayout();
        }
    }

    public void setMinWidth(int i8) {
        if (i8 != this.f1355e) {
            this.f1355e = i8;
            requestLayout();
        }
    }

    public void setOnConstraintsChanged(f fVar) {
        c cVar = this.f1362p;
        if (cVar != null) {
            cVar.c(fVar);
        }
    }

    public void setOptimizationLevel(int i8) {
        this.f1360m = i8;
        this.f1354d.S1(i8);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    protected void t(int i8) {
        this.f1362p = new c(getContext(), this, i8);
    }

    protected void u(int i8, int i9, int i10, int i11, boolean z7, boolean z8) {
        c cVar = this.N0;
        int i12 = cVar.f1422e;
        int resolveSizeAndState = ViewGroup.resolveSizeAndState(i10 + cVar.f1421d, i8, 0);
        int min = Math.min(this.f1357h, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f1358j, ViewGroup.resolveSizeAndState(i11 + i12, i9, 0) & 16777215);
        if (z7) {
            min |= 16777216;
        }
        if (z8) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.f1365y = min;
        this.f1366z = min2;
    }

    protected void v(f fVar, int i8, int i9, int i10) {
        int i11;
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i12 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.N0.c(i9, i10, max, max2, paddingWidth, i12);
        if (Build.VERSION.SDK_INT >= 17) {
            i11 = Math.max(0, getPaddingStart());
            int max3 = Math.max(0, getPaddingEnd());
            if (i11 <= 0 && max3 <= 0) {
                i11 = Math.max(0, getPaddingLeft());
            } else if (r()) {
                i11 = max3;
            }
        } else {
            i11 = Math.max(0, getPaddingLeft());
        }
        int i13 = size - paddingWidth;
        int i14 = size2 - i12;
        y(fVar, mode, i13, mode2, i14);
        fVar.N1(i8, mode, i13, mode2, i14, this.f1365y, this.f1366z, i11, max);
    }

    public void x(int i8, Object obj, Object obj2) {
        if (i8 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f1364x == null) {
                this.f1364x = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.f1364x.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    /* WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
        if (r3 == 0) goto L_0x002c;
     */
    /* WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
        if (r3 == 0) goto L_0x002c;
     */
    /* WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
        r10 = java.lang.Math.max(0, r7.f1355e);
     */
    /* WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
        if (r3 == 0) goto L_0x004b;
     */
    /* WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
        if (r3 == 0) goto L_0x004b;
     */
    /* WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
        r12 = java.lang.Math.max(0, r7.f1356g);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void y(r.f r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            androidx.constraintlayout.widget.ConstraintLayout$c r0 = r7.N0
            int r1 = r0.f1422e
            int r0 = r0.f1421d
            r.e$b r2 = r.e.b.FIXED
            int r3 = r7.getChildCount()
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 0
            if (r9 == r5) goto L_0x0028
            if (r9 == 0) goto L_0x0023
            if (r9 == r4) goto L_0x001a
            r9 = r2
        L_0x0018:
            r10 = 0
            goto L_0x0032
        L_0x001a:
            int r9 = r7.f1357h
            int r9 = r9 - r0
            int r10 = java.lang.Math.min(r9, r10)
            r9 = r2
            goto L_0x0032
        L_0x0023:
            r.e$b r9 = r.e.b.WRAP_CONTENT
            if (r3 != 0) goto L_0x0018
            goto L_0x002c
        L_0x0028:
            r.e$b r9 = r.e.b.WRAP_CONTENT
            if (r3 != 0) goto L_0x0032
        L_0x002c:
            int r10 = r7.f1355e
            int r10 = java.lang.Math.max(r6, r10)
        L_0x0032:
            if (r11 == r5) goto L_0x0047
            if (r11 == 0) goto L_0x0042
            if (r11 == r4) goto L_0x003a
        L_0x0038:
            r12 = 0
            goto L_0x0051
        L_0x003a:
            int r11 = r7.f1358j
            int r11 = r11 - r1
            int r12 = java.lang.Math.min(r11, r12)
            goto L_0x0051
        L_0x0042:
            r.e$b r2 = r.e.b.WRAP_CONTENT
            if (r3 != 0) goto L_0x0038
            goto L_0x004b
        L_0x0047:
            r.e$b r2 = r.e.b.WRAP_CONTENT
            if (r3 != 0) goto L_0x0051
        L_0x004b:
            int r11 = r7.f1356g
            int r12 = java.lang.Math.max(r6, r11)
        L_0x0051:
            int r11 = r8.U()
            if (r10 != r11) goto L_0x005d
            int r11 = r8.v()
            if (r12 == r11) goto L_0x0060
        L_0x005d:
            r8.J1()
        L_0x0060:
            r8.j1(r6)
            r8.k1(r6)
            int r11 = r7.f1357h
            int r11 = r11 - r0
            r8.U0(r11)
            int r11 = r7.f1358j
            int r11 = r11 - r1
            r8.T0(r11)
            r8.X0(r6)
            r8.W0(r6)
            r8.M0(r9)
            r8.h1(r10)
            r8.d1(r2)
            r8.I0(r12)
            int r9 = r7.f1355e
            int r9 = r9 - r0
            r8.X0(r9)
            int r9 = r7.f1356g
            int r9 = r9 - r1
            r8.W0(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.y(r.f, int, int, int, int):void");
    }
}
