package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.j;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class d {

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f1469f = {0, 4, 8};

    /* renamed from: g  reason: collision with root package name */
    private static SparseIntArray f1470g = new SparseIntArray();

    /* renamed from: h  reason: collision with root package name */
    private static SparseIntArray f1471h = new SparseIntArray();

    /* renamed from: a  reason: collision with root package name */
    public String f1472a = "";

    /* renamed from: b  reason: collision with root package name */
    public int f1473b = 0;

    /* renamed from: c  reason: collision with root package name */
    private HashMap<String, a> f1474c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private boolean f1475d = true;

    /* renamed from: e  reason: collision with root package name */
    private HashMap<Integer, a> f1476e = new HashMap<>();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f1477a;

        /* renamed from: b  reason: collision with root package name */
        String f1478b;

        /* renamed from: c  reason: collision with root package name */
        public final C0022d f1479c = new C0022d();

        /* renamed from: d  reason: collision with root package name */
        public final c f1480d = new c();

        /* renamed from: e  reason: collision with root package name */
        public final b f1481e = new b();

        /* renamed from: f  reason: collision with root package name */
        public final e f1482f = new e();

        /* renamed from: g  reason: collision with root package name */
        public HashMap<String, a> f1483g = new HashMap<>();

        /* renamed from: h  reason: collision with root package name */
        C0021a f1484h;

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.constraintlayout.widget.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0021a {

            /* renamed from: a  reason: collision with root package name */
            int[] f1485a = new int[10];

            /* renamed from: b  reason: collision with root package name */
            int[] f1486b = new int[10];

            /* renamed from: c  reason: collision with root package name */
            int f1487c = 0;

            /* renamed from: d  reason: collision with root package name */
            int[] f1488d = new int[10];

            /* renamed from: e  reason: collision with root package name */
            float[] f1489e = new float[10];

            /* renamed from: f  reason: collision with root package name */
            int f1490f = 0;

            /* renamed from: g  reason: collision with root package name */
            int[] f1491g = new int[5];

            /* renamed from: h  reason: collision with root package name */
            String[] f1492h = new String[5];

            /* renamed from: i  reason: collision with root package name */
            int f1493i = 0;

            /* renamed from: j  reason: collision with root package name */
            int[] f1494j = new int[4];

            /* renamed from: k  reason: collision with root package name */
            boolean[] f1495k = new boolean[4];

            /* renamed from: l  reason: collision with root package name */
            int f1496l = 0;

            C0021a() {
            }

            void a(int i8, float f8) {
                int i9 = this.f1490f;
                int[] iArr = this.f1488d;
                if (i9 >= iArr.length) {
                    this.f1488d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f1489e;
                    this.f1489e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f1488d;
                int i10 = this.f1490f;
                iArr2[i10] = i8;
                float[] fArr2 = this.f1489e;
                this.f1490f = i10 + 1;
                fArr2[i10] = f8;
            }

            void b(int i8, int i9) {
                int i10 = this.f1487c;
                int[] iArr = this.f1485a;
                if (i10 >= iArr.length) {
                    this.f1485a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f1486b;
                    this.f1486b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f1485a;
                int i11 = this.f1487c;
                iArr3[i11] = i8;
                int[] iArr4 = this.f1486b;
                this.f1487c = i11 + 1;
                iArr4[i11] = i9;
            }

            void c(int i8, String str) {
                int i9 = this.f1493i;
                int[] iArr = this.f1491g;
                if (i9 >= iArr.length) {
                    this.f1491g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f1492h;
                    this.f1492h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f1491g;
                int i10 = this.f1493i;
                iArr2[i10] = i8;
                String[] strArr2 = this.f1492h;
                this.f1493i = i10 + 1;
                strArr2[i10] = str;
            }

            void d(int i8, boolean z7) {
                int i9 = this.f1496l;
                int[] iArr = this.f1494j;
                if (i9 >= iArr.length) {
                    this.f1494j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f1495k;
                    this.f1495k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f1494j;
                int i10 = this.f1496l;
                iArr2[i10] = i8;
                boolean[] zArr2 = this.f1495k;
                this.f1496l = i10 + 1;
                zArr2[i10] = z7;
            }
        }

        /* INFO: Access modifiers changed from: private */
        public void f(int i8, ConstraintLayout.b bVar) {
            this.f1477a = i8;
            b bVar2 = this.f1481e;
            bVar2.f1516j = bVar.f1376e;
            bVar2.f1518k = bVar.f1378f;
            bVar2.f1520l = bVar.f1380g;
            bVar2.f1522m = bVar.f1382h;
            bVar2.f1524n = bVar.f1384i;
            bVar2.f1526o = bVar.f1386j;
            bVar2.f1528p = bVar.f1388k;
            bVar2.f1530q = bVar.f1390l;
            bVar2.f1532r = bVar.f1392m;
            bVar2.f1533s = bVar.f1394n;
            bVar2.f1534t = bVar.f1396o;
            bVar2.f1535u = bVar.f1404s;
            bVar2.f1536v = bVar.f1406t;
            bVar2.f1537w = bVar.f1408u;
            bVar2.f1538x = bVar.f1410v;
            bVar2.f1539y = bVar.G;
            bVar2.f1540z = bVar.H;
            bVar2.A = bVar.I;
            bVar2.B = bVar.f1398p;
            bVar2.C = bVar.f1400q;
            bVar2.D = bVar.f1402r;
            bVar2.E = bVar.X;
            bVar2.F = bVar.Y;
            bVar2.G = bVar.Z;
            bVar2.f1512h = bVar.f1372c;
            bVar2.f1508f = bVar.f1368a;
            bVar2.f1510g = bVar.f1370b;
            bVar2.f1504d = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f1506e = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.H = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.I = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.J = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.K = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.N = bVar.D;
            bVar2.V = bVar.M;
            bVar2.W = bVar.L;
            bVar2.Y = bVar.O;
            bVar2.X = bVar.N;
            bVar2.f1525n0 = bVar.f1369a0;
            bVar2.f1527o0 = bVar.f1371b0;
            bVar2.Z = bVar.P;
            bVar2.f1499a0 = bVar.Q;
            bVar2.f1501b0 = bVar.T;
            bVar2.f1503c0 = bVar.U;
            bVar2.f1505d0 = bVar.R;
            bVar2.f1507e0 = bVar.S;
            bVar2.f1509f0 = bVar.V;
            bVar2.f1511g0 = bVar.W;
            bVar2.f1523m0 = bVar.f1373c0;
            bVar2.P = bVar.f1414x;
            bVar2.R = bVar.f1416z;
            bVar2.O = bVar.f1412w;
            bVar2.Q = bVar.f1415y;
            bVar2.T = bVar.A;
            bVar2.S = bVar.B;
            bVar2.U = bVar.C;
            bVar2.f1531q0 = bVar.f1375d0;
            if (Build.VERSION.SDK_INT >= 17) {
                bVar2.L = bVar.getMarginEnd();
                this.f1481e.M = bVar.getMarginStart();
            }
        }

        /* INFO: Access modifiers changed from: private */
        public void g(int i8, e.a aVar) {
            f(i8, aVar);
            this.f1479c.f1559d = aVar.f1577x0;
            e eVar = this.f1482f;
            eVar.f1563b = aVar.A0;
            eVar.f1564c = aVar.B0;
            eVar.f1565d = aVar.C0;
            eVar.f1566e = aVar.D0;
            eVar.f1567f = aVar.E0;
            eVar.f1568g = aVar.F0;
            eVar.f1569h = aVar.G0;
            eVar.f1571j = aVar.H0;
            eVar.f1572k = aVar.I0;
            eVar.f1573l = aVar.J0;
            eVar.f1575n = aVar.f1579z0;
            eVar.f1574m = aVar.f1578y0;
        }

        /* INFO: Access modifiers changed from: private */
        public void h(b bVar, int i8, e.a aVar) {
            g(i8, aVar);
            if (bVar instanceof Barrier) {
                b bVar2 = this.f1481e;
                bVar2.f1517j0 = 1;
                Barrier barrier = (Barrier) bVar;
                bVar2.f1513h0 = barrier.getType();
                this.f1481e.f1519k0 = barrier.getReferencedIds();
                this.f1481e.f1515i0 = barrier.getMargin();
            }
        }

        public void d(ConstraintLayout.b bVar) {
            b bVar2 = this.f1481e;
            bVar.f1376e = bVar2.f1516j;
            bVar.f1378f = bVar2.f1518k;
            bVar.f1380g = bVar2.f1520l;
            bVar.f1382h = bVar2.f1522m;
            bVar.f1384i = bVar2.f1524n;
            bVar.f1386j = bVar2.f1526o;
            bVar.f1388k = bVar2.f1528p;
            bVar.f1390l = bVar2.f1530q;
            bVar.f1392m = bVar2.f1532r;
            bVar.f1394n = bVar2.f1533s;
            bVar.f1396o = bVar2.f1534t;
            bVar.f1404s = bVar2.f1535u;
            bVar.f1406t = bVar2.f1536v;
            bVar.f1408u = bVar2.f1537w;
            bVar.f1410v = bVar2.f1538x;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.H;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.I;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.J;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.K;
            bVar.A = bVar2.T;
            bVar.B = bVar2.S;
            bVar.f1414x = bVar2.P;
            bVar.f1416z = bVar2.R;
            bVar.G = bVar2.f1539y;
            bVar.H = bVar2.f1540z;
            bVar.f1398p = bVar2.B;
            bVar.f1400q = bVar2.C;
            bVar.f1402r = bVar2.D;
            bVar.I = bVar2.A;
            bVar.X = bVar2.E;
            bVar.Y = bVar2.F;
            bVar.M = bVar2.V;
            bVar.L = bVar2.W;
            bVar.O = bVar2.Y;
            bVar.N = bVar2.X;
            bVar.f1369a0 = bVar2.f1525n0;
            bVar.f1371b0 = bVar2.f1527o0;
            bVar.P = bVar2.Z;
            bVar.Q = bVar2.f1499a0;
            bVar.T = bVar2.f1501b0;
            bVar.U = bVar2.f1503c0;
            bVar.R = bVar2.f1505d0;
            bVar.S = bVar2.f1507e0;
            bVar.V = bVar2.f1509f0;
            bVar.W = bVar2.f1511g0;
            bVar.Z = bVar2.G;
            bVar.f1372c = bVar2.f1512h;
            bVar.f1368a = bVar2.f1508f;
            bVar.f1370b = bVar2.f1510g;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f1504d;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f1506e;
            String str = bVar2.f1523m0;
            if (str != null) {
                bVar.f1373c0 = str;
            }
            bVar.f1375d0 = bVar2.f1531q0;
            if (Build.VERSION.SDK_INT >= 17) {
                bVar.setMarginStart(bVar2.M);
                bVar.setMarginEnd(this.f1481e.L);
            }
            bVar.a();
        }

        /* renamed from: e */
        public a clone() {
            a aVar = new a();
            aVar.f1481e.a(this.f1481e);
            aVar.f1480d.a(this.f1480d);
            aVar.f1479c.a(this.f1479c);
            aVar.f1482f.a(this.f1482f);
            aVar.f1477a = this.f1477a;
            aVar.f1484h = this.f1484h;
            return aVar;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: r0  reason: collision with root package name */
        private static SparseIntArray f1497r0;

        /* renamed from: d  reason: collision with root package name */
        public int f1504d;

        /* renamed from: e  reason: collision with root package name */
        public int f1506e;

        /* renamed from: k0  reason: collision with root package name */
        public int[] f1519k0;

        /* renamed from: l0  reason: collision with root package name */
        public String f1521l0;

        /* renamed from: m0  reason: collision with root package name */
        public String f1523m0;

        /* renamed from: a  reason: collision with root package name */
        public boolean f1498a = false;

        /* renamed from: b  reason: collision with root package name */
        public boolean f1500b = false;

        /* renamed from: c  reason: collision with root package name */
        public boolean f1502c = false;

        /* renamed from: f  reason: collision with root package name */
        public int f1508f = -1;

        /* renamed from: g  reason: collision with root package name */
        public int f1510g = -1;

        /* renamed from: h  reason: collision with root package name */
        public float f1512h = -1.0f;

        /* renamed from: i  reason: collision with root package name */
        public boolean f1514i = true;

        /* renamed from: j  reason: collision with root package name */
        public int f1516j = -1;

        /* renamed from: k  reason: collision with root package name */
        public int f1518k = -1;

        /* renamed from: l  reason: collision with root package name */
        public int f1520l = -1;

        /* renamed from: m  reason: collision with root package name */
        public int f1522m = -1;

        /* renamed from: n  reason: collision with root package name */
        public int f1524n = -1;

        /* renamed from: o  reason: collision with root package name */
        public int f1526o = -1;

        /* renamed from: p  reason: collision with root package name */
        public int f1528p = -1;

        /* renamed from: q  reason: collision with root package name */
        public int f1530q = -1;

        /* renamed from: r  reason: collision with root package name */
        public int f1532r = -1;

        /* renamed from: s  reason: collision with root package name */
        public int f1533s = -1;

        /* renamed from: t  reason: collision with root package name */
        public int f1534t = -1;

        /* renamed from: u  reason: collision with root package name */
        public int f1535u = -1;

        /* renamed from: v  reason: collision with root package name */
        public int f1536v = -1;

        /* renamed from: w  reason: collision with root package name */
        public int f1537w = -1;

        /* renamed from: x  reason: collision with root package name */
        public int f1538x = -1;

        /* renamed from: y  reason: collision with root package name */
        public float f1539y = 0.5f;

        /* renamed from: z  reason: collision with root package name */
        public float f1540z = 0.5f;
        public String A = null;
        public int B = -1;
        public int C = 0;
        public float D = 0.0f;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = 0;
        public int O = Integer.MIN_VALUE;
        public int P = Integer.MIN_VALUE;
        public int Q = Integer.MIN_VALUE;
        public int R = Integer.MIN_VALUE;
        public int S = Integer.MIN_VALUE;
        public int T = Integer.MIN_VALUE;
        public int U = Integer.MIN_VALUE;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;

        /* renamed from: a0  reason: collision with root package name */
        public int f1499a0 = 0;

        /* renamed from: b0  reason: collision with root package name */
        public int f1501b0 = 0;

        /* renamed from: c0  reason: collision with root package name */
        public int f1503c0 = 0;

        /* renamed from: d0  reason: collision with root package name */
        public int f1505d0 = 0;

        /* renamed from: e0  reason: collision with root package name */
        public int f1507e0 = 0;

        /* renamed from: f0  reason: collision with root package name */
        public float f1509f0 = 1.0f;

        /* renamed from: g0  reason: collision with root package name */
        public float f1511g0 = 1.0f;

        /* renamed from: h0  reason: collision with root package name */
        public int f1513h0 = -1;

        /* renamed from: i0  reason: collision with root package name */
        public int f1515i0 = 0;

        /* renamed from: j0  reason: collision with root package name */
        public int f1517j0 = -1;

        /* renamed from: n0  reason: collision with root package name */
        public boolean f1525n0 = false;

        /* renamed from: o0  reason: collision with root package name */
        public boolean f1527o0 = false;

        /* renamed from: p0  reason: collision with root package name */
        public boolean f1529p0 = true;

        /* renamed from: q0  reason: collision with root package name */
        public int f1531q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1497r0 = sparseIntArray;
            sparseIntArray.append(i.K5, 24);
            f1497r0.append(i.L5, 25);
            f1497r0.append(i.N5, 28);
            f1497r0.append(i.O5, 29);
            f1497r0.append(i.T5, 35);
            f1497r0.append(i.S5, 34);
            f1497r0.append(i.f1769u5, 4);
            f1497r0.append(i.f1760t5, 3);
            f1497r0.append(i.f1742r5, 1);
            f1497r0.append(i.Z5, 6);
            f1497r0.append(i.f1590a6, 7);
            f1497r0.append(i.B5, 17);
            f1497r0.append(i.C5, 18);
            f1497r0.append(i.D5, 19);
            f1497r0.append(i.f1706n5, 90);
            f1497r0.append(i.Z4, 26);
            f1497r0.append(i.P5, 31);
            f1497r0.append(i.Q5, 32);
            f1497r0.append(i.A5, 10);
            f1497r0.append(i.f1810z5, 9);
            f1497r0.append(i.f1617d6, 13);
            f1497r0.append(i.f1644g6, 16);
            f1497r0.append(i.f1626e6, 14);
            f1497r0.append(i.f1599b6, 11);
            f1497r0.append(i.f1635f6, 15);
            f1497r0.append(i.f1608c6, 12);
            f1497r0.append(i.W5, 38);
            f1497r0.append(i.I5, 37);
            f1497r0.append(i.H5, 39);
            f1497r0.append(i.V5, 40);
            f1497r0.append(i.G5, 20);
            f1497r0.append(i.U5, 36);
            f1497r0.append(i.f1802y5, 5);
            f1497r0.append(i.J5, 91);
            f1497r0.append(i.R5, 91);
            f1497r0.append(i.M5, 91);
            f1497r0.append(i.f1751s5, 91);
            f1497r0.append(i.f1733q5, 91);
            f1497r0.append(i.f1607c5, 23);
            f1497r0.append(i.f1625e5, 27);
            f1497r0.append(i.f1643g5, 30);
            f1497r0.append(i.f1652h5, 8);
            f1497r0.append(i.f1616d5, 33);
            f1497r0.append(i.f1634f5, 2);
            f1497r0.append(i.f1589a5, 22);
            f1497r0.append(i.f1598b5, 21);
            f1497r0.append(i.X5, 41);
            f1497r0.append(i.E5, 42);
            f1497r0.append(i.f1724p5, 41);
            f1497r0.append(i.f1715o5, 42);
            f1497r0.append(i.f1653h6, 76);
            f1497r0.append(i.f1778v5, 61);
            f1497r0.append(i.f1794x5, 62);
            f1497r0.append(i.f1786w5, 63);
            f1497r0.append(i.Y5, 69);
            f1497r0.append(i.F5, 70);
            f1497r0.append(i.f1688l5, 71);
            f1497r0.append(i.f1670j5, 72);
            f1497r0.append(i.f1679k5, 73);
            f1497r0.append(i.f1697m5, 74);
            f1497r0.append(i.f1661i5, 75);
        }

        public void a(b bVar) {
            this.f1498a = bVar.f1498a;
            this.f1504d = bVar.f1504d;
            this.f1500b = bVar.f1500b;
            this.f1506e = bVar.f1506e;
            this.f1508f = bVar.f1508f;
            this.f1510g = bVar.f1510g;
            this.f1512h = bVar.f1512h;
            this.f1514i = bVar.f1514i;
            this.f1516j = bVar.f1516j;
            this.f1518k = bVar.f1518k;
            this.f1520l = bVar.f1520l;
            this.f1522m = bVar.f1522m;
            this.f1524n = bVar.f1524n;
            this.f1526o = bVar.f1526o;
            this.f1528p = bVar.f1528p;
            this.f1530q = bVar.f1530q;
            this.f1532r = bVar.f1532r;
            this.f1533s = bVar.f1533s;
            this.f1534t = bVar.f1534t;
            this.f1535u = bVar.f1535u;
            this.f1536v = bVar.f1536v;
            this.f1537w = bVar.f1537w;
            this.f1538x = bVar.f1538x;
            this.f1539y = bVar.f1539y;
            this.f1540z = bVar.f1540z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.E = bVar.E;
            this.F = bVar.F;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.S = bVar.S;
            this.T = bVar.T;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.f1499a0 = bVar.f1499a0;
            this.f1501b0 = bVar.f1501b0;
            this.f1503c0 = bVar.f1503c0;
            this.f1505d0 = bVar.f1505d0;
            this.f1507e0 = bVar.f1507e0;
            this.f1509f0 = bVar.f1509f0;
            this.f1511g0 = bVar.f1511g0;
            this.f1513h0 = bVar.f1513h0;
            this.f1515i0 = bVar.f1515i0;
            this.f1517j0 = bVar.f1517j0;
            this.f1523m0 = bVar.f1523m0;
            int[] iArr = bVar.f1519k0;
            if (iArr == null || bVar.f1521l0 != null) {
                this.f1519k0 = null;
            } else {
                this.f1519k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f1521l0 = bVar.f1521l0;
            this.f1525n0 = bVar.f1525n0;
            this.f1527o0 = bVar.f1527o0;
            this.f1529p0 = bVar.f1529p0;
            this.f1531q0 = bVar.f1531q0;
        }

        void b(Context context, AttributeSet attributeSet) {
            StringBuilder sb;
            String str;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.Y4);
            this.f1500b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                int i9 = f1497r0.get(index);
                switch (i9) {
                    case 1:
                        this.f1532r = d.o(obtainStyledAttributes, index, this.f1532r);
                        break;
                    case 2:
                        this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f1530q = d.o(obtainStyledAttributes, index, this.f1530q);
                        break;
                    case 4:
                        this.f1528p = d.o(obtainStyledAttributes, index, this.f1528p);
                        break;
                    case 5:
                        this.A = obtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.E = obtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                        break;
                    case 7:
                        this.F = obtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                        break;
                    case 8:
                        if (Build.VERSION.SDK_INT >= 17) {
                            this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        this.f1538x = d.o(obtainStyledAttributes, index, this.f1538x);
                        break;
                    case 10:
                        this.f1537w = d.o(obtainStyledAttributes, index, this.f1537w);
                        break;
                    case 11:
                        this.R = obtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 12:
                        this.S = obtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        break;
                    case 13:
                        this.O = obtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 14:
                        this.Q = obtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 15:
                        this.T = obtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        break;
                    case 16:
                        this.P = obtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 17:
                        this.f1508f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1508f);
                        break;
                    case 18:
                        this.f1510g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1510g);
                        break;
                    case 19:
                        this.f1512h = obtainStyledAttributes.getFloat(index, this.f1512h);
                        break;
                    case 20:
                        this.f1539y = obtainStyledAttributes.getFloat(index, this.f1539y);
                        break;
                    case 21:
                        this.f1506e = obtainStyledAttributes.getLayoutDimension(index, this.f1506e);
                        break;
                    case 22:
                        this.f1504d = obtainStyledAttributes.getLayoutDimension(index, this.f1504d);
                        break;
                    case 23:
                        this.H = obtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f1516j = d.o(obtainStyledAttributes, index, this.f1516j);
                        break;
                    case 25:
                        this.f1518k = d.o(obtainStyledAttributes, index, this.f1518k);
                        break;
                    case 26:
                        this.G = obtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = obtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f1520l = d.o(obtainStyledAttributes, index, this.f1520l);
                        break;
                    case 29:
                        this.f1522m = d.o(obtainStyledAttributes, index, this.f1522m);
                        break;
                    case 30:
                        if (Build.VERSION.SDK_INT >= 17) {
                            this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            break;
                        } else {
                            break;
                        }
                    case 31:
                        this.f1535u = d.o(obtainStyledAttributes, index, this.f1535u);
                        break;
                    case 32:
                        this.f1536v = d.o(obtainStyledAttributes, index, this.f1536v);
                        break;
                    case 33:
                        this.J = obtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 34:
                        this.f1526o = d.o(obtainStyledAttributes, index, this.f1526o);
                        break;
                    case 35:
                        this.f1524n = d.o(obtainStyledAttributes, index, this.f1524n);
                        break;
                    case 36:
                        this.f1540z = obtainStyledAttributes.getFloat(index, this.f1540z);
                        break;
                    case 37:
                        this.W = obtainStyledAttributes.getFloat(index, this.W);
                        break;
                    case 38:
                        this.V = obtainStyledAttributes.getFloat(index, this.V);
                        break;
                    case 39:
                        this.X = obtainStyledAttributes.getInt(index, this.X);
                        break;
                    case 40:
                        this.Y = obtainStyledAttributes.getInt(index, this.Y);
                        break;
                    case 41:
                        d.p(this, obtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        d.p(this, obtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i9) {
                            case 61:
                                this.B = d.o(obtainStyledAttributes, index, this.B);
                                continue;
                            case 62:
                                this.C = obtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                continue;
                            case 63:
                                this.D = obtainStyledAttributes.getFloat(index, this.D);
                                continue;
                            default:
                                switch (i9) {
                                    case 69:
                                        this.f1509f0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f1511g0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.f1513h0 = obtainStyledAttributes.getInt(index, this.f1513h0);
                                        break;
                                    case 73:
                                        this.f1515i0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f1515i0);
                                        break;
                                    case 74:
                                        this.f1521l0 = obtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f1529p0 = obtainStyledAttributes.getBoolean(index, this.f1529p0);
                                        break;
                                    case 76:
                                        this.f1531q0 = obtainStyledAttributes.getInt(index, this.f1531q0);
                                        break;
                                    case 77:
                                        this.f1533s = d.o(obtainStyledAttributes, index, this.f1533s);
                                        break;
                                    case 78:
                                        this.f1534t = d.o(obtainStyledAttributes, index, this.f1534t);
                                        break;
                                    case 79:
                                        this.U = obtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                        break;
                                    case 80:
                                        this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                        break;
                                    case 81:
                                        this.Z = obtainStyledAttributes.getInt(index, this.Z);
                                        break;
                                    case 82:
                                        this.f1499a0 = obtainStyledAttributes.getInt(index, this.f1499a0);
                                        break;
                                    case 83:
                                        this.f1503c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f1503c0);
                                        break;
                                    case 84:
                                        this.f1501b0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f1501b0);
                                        break;
                                    case 85:
                                        this.f1507e0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f1507e0);
                                        break;
                                    case 86:
                                        this.f1505d0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f1505d0);
                                        break;
                                    case 87:
                                        this.f1525n0 = obtainStyledAttributes.getBoolean(index, this.f1525n0);
                                        break;
                                    case 88:
                                        this.f1527o0 = obtainStyledAttributes.getBoolean(index, this.f1527o0);
                                        break;
                                    case 89:
                                        this.f1523m0 = obtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f1514i = obtainStyledAttributes.getBoolean(index, this.f1514i);
                                        break;
                                    case 91:
                                        sb = new StringBuilder();
                                        str = "unused attribute 0x";
                                        sb.append(str);
                                        sb.append(Integer.toHexString(index));
                                        sb.append("   ");
                                        sb.append(f1497r0.get(index));
                                        Log.w("ConstraintSet", sb.toString());
                                        continue;
                                    default:
                                        sb = new StringBuilder();
                                        str = "Unknown attribute 0x";
                                        sb.append(str);
                                        sb.append(Integer.toHexString(index));
                                        sb.append("   ");
                                        sb.append(f1497r0.get(index));
                                        Log.w("ConstraintSet", sb.toString());
                                        continue;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: o  reason: collision with root package name */
        private static SparseIntArray f1541o;

        /* renamed from: a  reason: collision with root package name */
        public boolean f1542a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f1543b = -1;

        /* renamed from: c  reason: collision with root package name */
        public int f1544c = 0;

        /* renamed from: d  reason: collision with root package name */
        public String f1545d = null;

        /* renamed from: e  reason: collision with root package name */
        public int f1546e = -1;

        /* renamed from: f  reason: collision with root package name */
        public int f1547f = 0;

        /* renamed from: g  reason: collision with root package name */
        public float f1548g = Float.NaN;

        /* renamed from: h  reason: collision with root package name */
        public int f1549h = -1;

        /* renamed from: i  reason: collision with root package name */
        public float f1550i = Float.NaN;

        /* renamed from: j  reason: collision with root package name */
        public float f1551j = Float.NaN;

        /* renamed from: k  reason: collision with root package name */
        public int f1552k = -1;

        /* renamed from: l  reason: collision with root package name */
        public String f1553l = null;

        /* renamed from: m  reason: collision with root package name */
        public int f1554m = -3;

        /* renamed from: n  reason: collision with root package name */
        public int f1555n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1541o = sparseIntArray;
            sparseIntArray.append(i.f1761t6, 1);
            f1541o.append(i.f1779v6, 2);
            f1541o.append(i.f1811z6, 3);
            f1541o.append(i.f1752s6, 4);
            f1541o.append(i.f1743r6, 5);
            f1541o.append(i.f1734q6, 6);
            f1541o.append(i.f1770u6, 7);
            f1541o.append(i.f1803y6, 8);
            f1541o.append(i.f1795x6, 9);
            f1541o.append(i.f1787w6, 10);
        }

        public void a(c cVar) {
            this.f1542a = cVar.f1542a;
            this.f1543b = cVar.f1543b;
            this.f1545d = cVar.f1545d;
            this.f1546e = cVar.f1546e;
            this.f1547f = cVar.f1547f;
            this.f1550i = cVar.f1550i;
            this.f1548g = cVar.f1548g;
            this.f1549h = cVar.f1549h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f1725p6);
            this.f1542a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                switch (f1541o.get(index)) {
                    case 1:
                        this.f1550i = obtainStyledAttributes.getFloat(index, this.f1550i);
                        break;
                    case 2:
                        this.f1546e = obtainStyledAttributes.getInt(index, this.f1546e);
                        break;
                    case 3:
                        this.f1545d = obtainStyledAttributes.peekValue(index).type == 3 ? obtainStyledAttributes.getString(index) : p.b.f9297c[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    case 4:
                        this.f1547f = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f1543b = d.o(obtainStyledAttributes, index, this.f1543b);
                        break;
                    case 6:
                        this.f1544c = obtainStyledAttributes.getInteger(index, this.f1544c);
                        break;
                    case 7:
                        this.f1548g = obtainStyledAttributes.getFloat(index, this.f1548g);
                        break;
                    case 8:
                        this.f1552k = obtainStyledAttributes.getInteger(index, this.f1552k);
                        break;
                    case 9:
                        this.f1551j = obtainStyledAttributes.getFloat(index, this.f1551j);
                        break;
                    case 10:
                        int i9 = obtainStyledAttributes.peekValue(index).type;
                        if (i9 == 1) {
                            int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                            this.f1555n = resourceId;
                            if (resourceId == -1) {
                                break;
                            }
                            this.f1554m = -2;
                            break;
                        } else if (i9 != 3) {
                            this.f1554m = obtainStyledAttributes.getInteger(index, this.f1555n);
                            break;
                        } else {
                            String string = obtainStyledAttributes.getString(index);
                            this.f1553l = string;
                            if (string.indexOf("/") <= 0) {
                                this.f1554m = -1;
                                break;
                            } else {
                                this.f1555n = obtainStyledAttributes.getResourceId(index, -1);
                                this.f1554m = -2;
                            }
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0022d {

        /* renamed from: a  reason: collision with root package name */
        public boolean f1556a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f1557b = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f1558c = 0;

        /* renamed from: d  reason: collision with root package name */
        public float f1559d = 1.0f;

        /* renamed from: e  reason: collision with root package name */
        public float f1560e = Float.NaN;

        public void a(C0022d dVar) {
            this.f1556a = dVar.f1556a;
            this.f1557b = dVar.f1557b;
            this.f1559d = dVar.f1559d;
            this.f1560e = dVar.f1560e;
            this.f1558c = dVar.f1558c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.M6);
            this.f1556a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                if (index == i.O6) {
                    this.f1559d = obtainStyledAttributes.getFloat(index, this.f1559d);
                } else if (index == i.N6) {
                    this.f1557b = obtainStyledAttributes.getInt(index, this.f1557b);
                    this.f1557b = d.f1469f[this.f1557b];
                } else if (index == i.Q6) {
                    this.f1558c = obtainStyledAttributes.getInt(index, this.f1558c);
                } else if (index == i.P6) {
                    this.f1560e = obtainStyledAttributes.getFloat(index, this.f1560e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: o  reason: collision with root package name */
        private static SparseIntArray f1561o;

        /* renamed from: a  reason: collision with root package name */
        public boolean f1562a = false;

        /* renamed from: b  reason: collision with root package name */
        public float f1563b = 0.0f;

        /* renamed from: c  reason: collision with root package name */
        public float f1564c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        public float f1565d = 0.0f;

        /* renamed from: e  reason: collision with root package name */
        public float f1566e = 1.0f;

        /* renamed from: f  reason: collision with root package name */
        public float f1567f = 1.0f;

        /* renamed from: g  reason: collision with root package name */
        public float f1568g = Float.NaN;

        /* renamed from: h  reason: collision with root package name */
        public float f1569h = Float.NaN;

        /* renamed from: i  reason: collision with root package name */
        public int f1570i = -1;

        /* renamed from: j  reason: collision with root package name */
        public float f1571j = 0.0f;

        /* renamed from: k  reason: collision with root package name */
        public float f1572k = 0.0f;

        /* renamed from: l  reason: collision with root package name */
        public float f1573l = 0.0f;

        /* renamed from: m  reason: collision with root package name */
        public boolean f1574m = false;

        /* renamed from: n  reason: collision with root package name */
        public float f1575n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1561o = sparseIntArray;
            sparseIntArray.append(i.f1690l7, 1);
            f1561o.append(i.f1699m7, 2);
            f1561o.append(i.f1708n7, 3);
            f1561o.append(i.f1672j7, 4);
            f1561o.append(i.f1681k7, 5);
            f1561o.append(i.f1636f7, 6);
            f1561o.append(i.f1645g7, 7);
            f1561o.append(i.f1654h7, 8);
            f1561o.append(i.f1663i7, 9);
            f1561o.append(i.f1717o7, 10);
            f1561o.append(i.f1726p7, 11);
            f1561o.append(i.f1735q7, 12);
        }

        public void a(e eVar) {
            this.f1562a = eVar.f1562a;
            this.f1563b = eVar.f1563b;
            this.f1564c = eVar.f1564c;
            this.f1565d = eVar.f1565d;
            this.f1566e = eVar.f1566e;
            this.f1567f = eVar.f1567f;
            this.f1568g = eVar.f1568g;
            this.f1569h = eVar.f1569h;
            this.f1570i = eVar.f1570i;
            this.f1571j = eVar.f1571j;
            this.f1572k = eVar.f1572k;
            this.f1573l = eVar.f1573l;
            this.f1574m = eVar.f1574m;
            this.f1575n = eVar.f1575n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f1627e7);
            this.f1562a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                switch (f1561o.get(index)) {
                    case 1:
                        this.f1563b = obtainStyledAttributes.getFloat(index, this.f1563b);
                        break;
                    case 2:
                        this.f1564c = obtainStyledAttributes.getFloat(index, this.f1564c);
                        break;
                    case 3:
                        this.f1565d = obtainStyledAttributes.getFloat(index, this.f1565d);
                        break;
                    case 4:
                        this.f1566e = obtainStyledAttributes.getFloat(index, this.f1566e);
                        break;
                    case 5:
                        this.f1567f = obtainStyledAttributes.getFloat(index, this.f1567f);
                        break;
                    case 6:
                        this.f1568g = obtainStyledAttributes.getDimension(index, this.f1568g);
                        break;
                    case 7:
                        this.f1569h = obtainStyledAttributes.getDimension(index, this.f1569h);
                        break;
                    case 8:
                        this.f1571j = obtainStyledAttributes.getDimension(index, this.f1571j);
                        break;
                    case 9:
                        this.f1572k = obtainStyledAttributes.getDimension(index, this.f1572k);
                        break;
                    case 10:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.f1573l = obtainStyledAttributes.getDimension(index, this.f1573l);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.f1574m = true;
                            this.f1575n = obtainStyledAttributes.getDimension(index, this.f1575n);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        this.f1570i = d.o(obtainStyledAttributes, index, this.f1570i);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        f1470g.append(i.A0, 25);
        f1470g.append(i.B0, 26);
        f1470g.append(i.D0, 29);
        f1470g.append(i.E0, 30);
        f1470g.append(i.K0, 36);
        f1470g.append(i.J0, 35);
        f1470g.append(i.f1647h0, 4);
        f1470g.append(i.f1638g0, 3);
        f1470g.append(i.f1602c0, 1);
        f1470g.append(i.f1620e0, 91);
        f1470g.append(i.f1611d0, 92);
        f1470g.append(i.T0, 6);
        f1470g.append(i.U0, 7);
        f1470g.append(i.f1710o0, 17);
        f1470g.append(i.f1719p0, 18);
        f1470g.append(i.f1728q0, 19);
        f1470g.append(i.Y, 99);
        f1470g.append(i.f1763u, 27);
        f1470g.append(i.F0, 32);
        f1470g.append(i.G0, 33);
        f1470g.append(i.f1701n0, 10);
        f1470g.append(i.f1692m0, 9);
        f1470g.append(i.X0, 13);
        f1470g.append(i.f1585a1, 16);
        f1470g.append(i.Y0, 14);
        f1470g.append(i.V0, 11);
        f1470g.append(i.Z0, 15);
        f1470g.append(i.W0, 12);
        f1470g.append(i.N0, 40);
        f1470g.append(i.f1797y0, 39);
        f1470g.append(i.f1789x0, 41);
        f1470g.append(i.M0, 42);
        f1470g.append(i.f1781w0, 20);
        f1470g.append(i.L0, 37);
        f1470g.append(i.f1683l0, 5);
        f1470g.append(i.f1805z0, 87);
        f1470g.append(i.I0, 87);
        f1470g.append(i.C0, 87);
        f1470g.append(i.f1629f0, 87);
        f1470g.append(i.f1593b0, 87);
        f1470g.append(i.f1804z, 24);
        f1470g.append(i.B, 28);
        f1470g.append(i.N, 31);
        f1470g.append(i.O, 8);
        f1470g.append(i.A, 34);
        f1470g.append(i.C, 2);
        f1470g.append(i.f1788x, 23);
        f1470g.append(i.f1796y, 21);
        f1470g.append(i.O0, 95);
        f1470g.append(i.f1737r0, 96);
        f1470g.append(i.f1780w, 22);
        f1470g.append(i.D, 43);
        f1470g.append(i.Q, 44);
        f1470g.append(i.L, 45);
        f1470g.append(i.M, 46);
        f1470g.append(i.K, 60);
        f1470g.append(i.I, 47);
        f1470g.append(i.J, 48);
        f1470g.append(i.E, 49);
        f1470g.append(i.F, 50);
        f1470g.append(i.G, 51);
        f1470g.append(i.H, 52);
        f1470g.append(i.P, 53);
        f1470g.append(i.P0, 54);
        f1470g.append(i.f1746s0, 55);
        f1470g.append(i.Q0, 56);
        f1470g.append(i.f1755t0, 57);
        f1470g.append(i.R0, 58);
        f1470g.append(i.f1764u0, 59);
        f1470g.append(i.f1656i0, 61);
        f1470g.append(i.f1674k0, 62);
        f1470g.append(i.f1665j0, 63);
        f1470g.append(i.R, 64);
        f1470g.append(i.f1675k1, 65);
        f1470g.append(i.X, 66);
        f1470g.append(i.f1684l1, 67);
        f1470g.append(i.f1612d1, 79);
        f1470g.append(i.f1772v, 38);
        f1470g.append(i.f1603c1, 68);
        f1470g.append(i.S0, 69);
        f1470g.append(i.f1773v0, 70);
        f1470g.append(i.f1594b1, 97);
        f1470g.append(i.V, 71);
        f1470g.append(i.T, 72);
        f1470g.append(i.U, 73);
        f1470g.append(i.W, 74);
        f1470g.append(i.S, 75);
        f1470g.append(i.f1621e1, 76);
        f1470g.append(i.H0, 77);
        f1470g.append(i.f1693m1, 78);
        f1470g.append(i.f1584a0, 80);
        f1470g.append(i.Z, 81);
        f1470g.append(i.f1630f1, 82);
        f1470g.append(i.f1666j1, 83);
        f1470g.append(i.f1657i1, 84);
        f1470g.append(i.f1648h1, 85);
        f1470g.append(i.f1639g1, 86);
        SparseIntArray sparseIntArray = f1471h;
        int i8 = i.R3;
        sparseIntArray.append(i8, 6);
        f1471h.append(i8, 7);
        f1471h.append(i.M2, 27);
        f1471h.append(i.U3, 13);
        f1471h.append(i.X3, 16);
        f1471h.append(i.V3, 14);
        f1471h.append(i.S3, 11);
        f1471h.append(i.W3, 15);
        f1471h.append(i.T3, 12);
        f1471h.append(i.L3, 40);
        f1471h.append(i.E3, 39);
        f1471h.append(i.D3, 41);
        f1471h.append(i.K3, 42);
        f1471h.append(i.C3, 20);
        f1471h.append(i.J3, 37);
        f1471h.append(i.f1784w3, 5);
        f1471h.append(i.F3, 87);
        f1471h.append(i.I3, 87);
        f1471h.append(i.G3, 87);
        f1471h.append(i.f1758t3, 87);
        f1471h.append(i.f1749s3, 87);
        f1471h.append(i.R2, 24);
        f1471h.append(i.T2, 28);
        f1471h.append(i.f1632f3, 31);
        f1471h.append(i.f1641g3, 8);
        f1471h.append(i.S2, 34);
        f1471h.append(i.U2, 2);
        f1471h.append(i.P2, 23);
        f1471h.append(i.Q2, 21);
        f1471h.append(i.M3, 95);
        f1471h.append(i.f1792x3, 96);
        f1471h.append(i.O2, 22);
        f1471h.append(i.V2, 43);
        f1471h.append(i.f1659i3, 44);
        f1471h.append(i.f1614d3, 45);
        f1471h.append(i.f1623e3, 46);
        f1471h.append(i.f1605c3, 60);
        f1471h.append(i.f1587a3, 47);
        f1471h.append(i.f1596b3, 48);
        f1471h.append(i.W2, 49);
        f1471h.append(i.X2, 50);
        f1471h.append(i.Y2, 51);
        f1471h.append(i.Z2, 52);
        f1471h.append(i.f1650h3, 53);
        f1471h.append(i.N3, 54);
        f1471h.append(i.f1800y3, 55);
        f1471h.append(i.O3, 56);
        f1471h.append(i.f1808z3, 57);
        f1471h.append(i.P3, 58);
        f1471h.append(i.A3, 59);
        f1471h.append(i.f1776v3, 62);
        f1471h.append(i.f1767u3, 63);
        f1471h.append(i.f1668j3, 64);
        f1471h.append(i.f1660i4, 65);
        f1471h.append(i.f1722p3, 66);
        f1471h.append(i.f1669j4, 67);
        f1471h.append(i.f1588a4, 79);
        f1471h.append(i.N2, 38);
        f1471h.append(i.f1597b4, 98);
        f1471h.append(i.Z3, 68);
        f1471h.append(i.Q3, 69);
        f1471h.append(i.B3, 70);
        f1471h.append(i.f1704n3, 71);
        f1471h.append(i.f1686l3, 72);
        f1471h.append(i.f1695m3, 73);
        f1471h.append(i.f1713o3, 74);
        f1471h.append(i.f1677k3, 75);
        f1471h.append(i.f1606c4, 76);
        f1471h.append(i.H3, 77);
        f1471h.append(i.f1678k4, 78);
        f1471h.append(i.f1740r3, 80);
        f1471h.append(i.f1731q3, 81);
        f1471h.append(i.f1615d4, 82);
        f1471h.append(i.f1651h4, 83);
        f1471h.append(i.f1642g4, 84);
        f1471h.append(i.f1633f4, 85);
        f1471h.append(i.f1624e4, 86);
        f1471h.append(i.Y3, 97);
    }

    private int[] j(View view, String str) {
        int i8;
        Object h8;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i9 = 0;
        for (String str2 : split) {
            String trim = str2.trim();
            try {
                i8 = h.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i8 = 0;
            }
            if (i8 == 0) {
                i8 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i8 == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (h8 = ((ConstraintLayout) view.getParent()).h(0, trim)) != null && (h8 instanceof Integer)) {
                i8 = ((Integer) h8).intValue();
            }
            i9++;
            iArr[i9] = i8;
        }
        return i9 != split.length ? Arrays.copyOf(iArr, i9) : iArr;
    }

    private a k(Context context, AttributeSet attributeSet, boolean z7) {
        a aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z7 ? i.L2 : i.f1754t);
        s(context, aVar, obtainStyledAttributes, z7);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private a l(int i8) {
        if (!this.f1476e.containsKey(Integer.valueOf(i8))) {
            this.f1476e.put(Integer.valueOf(i8), new a());
        }
        return this.f1476e.get(Integer.valueOf(i8));
    }

    /* INFO: Access modifiers changed from: private */
    public static int o(TypedArray typedArray, int i8, int i9) {
        int resourceId = typedArray.getResourceId(i8, i9);
        return resourceId == -1 ? typedArray.getInt(i8, -1) : resourceId;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void p(Object obj, TypedArray typedArray, int i8, int i9) {
        int i10;
        if (obj != null) {
            int i11 = typedArray.peekValue(i8).type;
            if (i11 != 3) {
                int i12 = -2;
                boolean z7 = false;
                if (i11 != 5) {
                    int i13 = typedArray.getInt(i8, 0);
                    if (i13 != -4) {
                        i12 = (i13 == -3 || !(i13 == -2 || i13 == -1)) ? 0 : i13;
                    } else {
                        z7 = true;
                    }
                } else {
                    i12 = typedArray.getDimensionPixelSize(i8, 0);
                }
                if (obj instanceof ConstraintLayout.b) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                    if (i9 == 0) {
                        ((ViewGroup.MarginLayoutParams) bVar).width = i12;
                        bVar.f1369a0 = z7;
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) bVar).height = i12;
                    bVar.f1371b0 = z7;
                } else if (obj instanceof b) {
                    b bVar2 = (b) obj;
                    if (i9 == 0) {
                        bVar2.f1504d = i12;
                        bVar2.f1525n0 = z7;
                        return;
                    }
                    bVar2.f1506e = i12;
                    bVar2.f1527o0 = z7;
                } else if (obj instanceof a.C0021a) {
                    a.C0021a aVar = (a.C0021a) obj;
                    if (i9 == 0) {
                        aVar.b(23, i12);
                        i10 = 80;
                    } else {
                        aVar.b(21, i12);
                        i10 = 81;
                    }
                    aVar.d(i10, z7);
                }
            } else {
                q(obj, typedArray.getString(i8), i9);
            }
        }
    }

    static void q(Object obj, String str, int i8) {
        int i9;
        int i10;
        if (str != null) {
            int indexOf = str.indexOf(61);
            int length = str.length();
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                String substring2 = str.substring(indexOf + 1);
                if (substring2.length() > 0) {
                    String trim = substring.trim();
                    String trim2 = substring2.trim();
                    if (!"ratio".equalsIgnoreCase(trim)) {
                        try {
                            if ("weight".equalsIgnoreCase(trim)) {
                                float parseFloat = Float.parseFloat(trim2);
                                if (obj instanceof ConstraintLayout.b) {
                                    ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                                    if (i8 == 0) {
                                        ((ViewGroup.MarginLayoutParams) bVar).width = 0;
                                        bVar.L = parseFloat;
                                        return;
                                    }
                                    ((ViewGroup.MarginLayoutParams) bVar).height = 0;
                                    bVar.M = parseFloat;
                                } else if (obj instanceof b) {
                                    b bVar2 = (b) obj;
                                    if (i8 == 0) {
                                        bVar2.f1504d = 0;
                                        bVar2.W = parseFloat;
                                        return;
                                    }
                                    bVar2.f1506e = 0;
                                    bVar2.V = parseFloat;
                                } else if (obj instanceof a.C0021a) {
                                    a.C0021a aVar = (a.C0021a) obj;
                                    if (i8 == 0) {
                                        aVar.b(23, 0);
                                        i10 = 39;
                                    } else {
                                        aVar.b(21, 0);
                                        i10 = 40;
                                    }
                                    aVar.a(i10, parseFloat);
                                }
                            } else if ("parent".equalsIgnoreCase(trim)) {
                                float max = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(trim2)));
                                if (obj instanceof ConstraintLayout.b) {
                                    ConstraintLayout.b bVar3 = (ConstraintLayout.b) obj;
                                    if (i8 == 0) {
                                        ((ViewGroup.MarginLayoutParams) bVar3).width = 0;
                                        bVar3.V = max;
                                        bVar3.P = 2;
                                        return;
                                    }
                                    ((ViewGroup.MarginLayoutParams) bVar3).height = 0;
                                    bVar3.W = max;
                                    bVar3.Q = 2;
                                } else if (obj instanceof b) {
                                    b bVar4 = (b) obj;
                                    if (i8 == 0) {
                                        bVar4.f1504d = 0;
                                        bVar4.f1509f0 = max;
                                        bVar4.Z = 2;
                                        return;
                                    }
                                    bVar4.f1506e = 0;
                                    bVar4.f1511g0 = max;
                                    bVar4.f1499a0 = 2;
                                } else if (obj instanceof a.C0021a) {
                                    a.C0021a aVar2 = (a.C0021a) obj;
                                    if (i8 == 0) {
                                        aVar2.b(23, 0);
                                        i9 = 54;
                                    } else {
                                        aVar2.b(21, 0);
                                        i9 = 55;
                                    }
                                    aVar2.b(i9, 2);
                                }
                            }
                        } catch (NumberFormatException unused) {
                        }
                    } else if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar5 = (ConstraintLayout.b) obj;
                        if (i8 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar5).width = 0;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar5).height = 0;
                        }
                        r(bVar5, trim2);
                    } else if (obj instanceof b) {
                        ((b) obj).A = trim2;
                    } else if (obj instanceof a.C0021a) {
                        ((a.C0021a) obj).c(5, trim2);
                    }
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void r(ConstraintLayout.b bVar, String str) {
        float f8 = Float.NaN;
        int i8 = -1;
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i9 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase("W")) {
                    i8 = 0;
                } else if (substring.equalsIgnoreCase("H")) {
                    i8 = 1;
                }
                i9 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            try {
                if (indexOf2 < 0 || indexOf2 >= length - 1) {
                    String substring2 = str.substring(i9);
                    if (substring2.length() > 0) {
                        f8 = Float.parseFloat(substring2);
                    }
                } else {
                    String substring3 = str.substring(i9, indexOf2);
                    String substring4 = str.substring(indexOf2 + 1);
                    if (substring3.length() > 0 && substring4.length() > 0) {
                        float parseFloat = Float.parseFloat(substring3);
                        float parseFloat2 = Float.parseFloat(substring4);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            f8 = i8 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        bVar.I = str;
        bVar.J = f8;
        bVar.K = i8;
    }

    private void s(Context context, a aVar, TypedArray typedArray, boolean z7) {
        c cVar;
        String str;
        c cVar2;
        String str2;
        StringBuilder sb;
        if (z7) {
            t(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i8 = 0; i8 < indexCount; i8++) {
            int index = typedArray.getIndex(i8);
            if (!(index == i.f1772v || i.N == index || i.O == index)) {
                aVar.f1480d.f1542a = true;
                aVar.f1481e.f1500b = true;
                aVar.f1479c.f1556a = true;
                aVar.f1482f.f1562a = true;
            }
            switch (f1470g.get(index)) {
                case 1:
                    b bVar = aVar.f1481e;
                    bVar.f1532r = o(typedArray, index, bVar.f1532r);
                    continue;
                case 2:
                    b bVar2 = aVar.f1481e;
                    bVar2.K = typedArray.getDimensionPixelSize(index, bVar2.K);
                    continue;
                case 3:
                    b bVar3 = aVar.f1481e;
                    bVar3.f1530q = o(typedArray, index, bVar3.f1530q);
                    continue;
                case 4:
                    b bVar4 = aVar.f1481e;
                    bVar4.f1528p = o(typedArray, index, bVar4.f1528p);
                    continue;
                case 5:
                    aVar.f1481e.A = typedArray.getString(index);
                    continue;
                case 6:
                    b bVar5 = aVar.f1481e;
                    bVar5.E = typedArray.getDimensionPixelOffset(index, bVar5.E);
                    continue;
                case 7:
                    b bVar6 = aVar.f1481e;
                    bVar6.F = typedArray.getDimensionPixelOffset(index, bVar6.F);
                    continue;
                case 8:
                    if (Build.VERSION.SDK_INT >= 17) {
                        b bVar7 = aVar.f1481e;
                        bVar7.L = typedArray.getDimensionPixelSize(index, bVar7.L);
                    } else {
                        continue;
                    }
                case 9:
                    b bVar8 = aVar.f1481e;
                    bVar8.f1538x = o(typedArray, index, bVar8.f1538x);
                    continue;
                case 10:
                    b bVar9 = aVar.f1481e;
                    bVar9.f1537w = o(typedArray, index, bVar9.f1537w);
                    continue;
                case 11:
                    b bVar10 = aVar.f1481e;
                    bVar10.R = typedArray.getDimensionPixelSize(index, bVar10.R);
                    continue;
                case 12:
                    b bVar11 = aVar.f1481e;
                    bVar11.S = typedArray.getDimensionPixelSize(index, bVar11.S);
                    continue;
                case 13:
                    b bVar12 = aVar.f1481e;
                    bVar12.O = typedArray.getDimensionPixelSize(index, bVar12.O);
                    continue;
                case 14:
                    b bVar13 = aVar.f1481e;
                    bVar13.Q = typedArray.getDimensionPixelSize(index, bVar13.Q);
                    continue;
                case 15:
                    b bVar14 = aVar.f1481e;
                    bVar14.T = typedArray.getDimensionPixelSize(index, bVar14.T);
                    continue;
                case 16:
                    b bVar15 = aVar.f1481e;
                    bVar15.P = typedArray.getDimensionPixelSize(index, bVar15.P);
                    continue;
                case 17:
                    b bVar16 = aVar.f1481e;
                    bVar16.f1508f = typedArray.getDimensionPixelOffset(index, bVar16.f1508f);
                    continue;
                case 18:
                    b bVar17 = aVar.f1481e;
                    bVar17.f1510g = typedArray.getDimensionPixelOffset(index, bVar17.f1510g);
                    continue;
                case 19:
                    b bVar18 = aVar.f1481e;
                    bVar18.f1512h = typedArray.getFloat(index, bVar18.f1512h);
                    continue;
                case 20:
                    b bVar19 = aVar.f1481e;
                    bVar19.f1539y = typedArray.getFloat(index, bVar19.f1539y);
                    continue;
                case 21:
                    b bVar20 = aVar.f1481e;
                    bVar20.f1506e = typedArray.getLayoutDimension(index, bVar20.f1506e);
                    continue;
                case 22:
                    C0022d dVar = aVar.f1479c;
                    dVar.f1557b = typedArray.getInt(index, dVar.f1557b);
                    C0022d dVar2 = aVar.f1479c;
                    dVar2.f1557b = f1469f[dVar2.f1557b];
                    continue;
                case 23:
                    b bVar21 = aVar.f1481e;
                    bVar21.f1504d = typedArray.getLayoutDimension(index, bVar21.f1504d);
                    continue;
                case 24:
                    b bVar22 = aVar.f1481e;
                    bVar22.H = typedArray.getDimensionPixelSize(index, bVar22.H);
                    continue;
                case 25:
                    b bVar23 = aVar.f1481e;
                    bVar23.f1516j = o(typedArray, index, bVar23.f1516j);
                    continue;
                case 26:
                    b bVar24 = aVar.f1481e;
                    bVar24.f1518k = o(typedArray, index, bVar24.f1518k);
                    continue;
                case 27:
                    b bVar25 = aVar.f1481e;
                    bVar25.G = typedArray.getInt(index, bVar25.G);
                    continue;
                case 28:
                    b bVar26 = aVar.f1481e;
                    bVar26.I = typedArray.getDimensionPixelSize(index, bVar26.I);
                    continue;
                case 29:
                    b bVar27 = aVar.f1481e;
                    bVar27.f1520l = o(typedArray, index, bVar27.f1520l);
                    continue;
                case 30:
                    b bVar28 = aVar.f1481e;
                    bVar28.f1522m = o(typedArray, index, bVar28.f1522m);
                    continue;
                case 31:
                    if (Build.VERSION.SDK_INT >= 17) {
                        b bVar29 = aVar.f1481e;
                        bVar29.M = typedArray.getDimensionPixelSize(index, bVar29.M);
                    } else {
                        continue;
                    }
                case 32:
                    b bVar30 = aVar.f1481e;
                    bVar30.f1535u = o(typedArray, index, bVar30.f1535u);
                    continue;
                case 33:
                    b bVar31 = aVar.f1481e;
                    bVar31.f1536v = o(typedArray, index, bVar31.f1536v);
                    continue;
                case 34:
                    b bVar32 = aVar.f1481e;
                    bVar32.J = typedArray.getDimensionPixelSize(index, bVar32.J);
                    continue;
                case 35:
                    b bVar33 = aVar.f1481e;
                    bVar33.f1526o = o(typedArray, index, bVar33.f1526o);
                    continue;
                case 36:
                    b bVar34 = aVar.f1481e;
                    bVar34.f1524n = o(typedArray, index, bVar34.f1524n);
                    continue;
                case 37:
                    b bVar35 = aVar.f1481e;
                    bVar35.f1540z = typedArray.getFloat(index, bVar35.f1540z);
                    continue;
                case 38:
                    aVar.f1477a = typedArray.getResourceId(index, aVar.f1477a);
                    continue;
                case 39:
                    b bVar36 = aVar.f1481e;
                    bVar36.W = typedArray.getFloat(index, bVar36.W);
                    continue;
                case 40:
                    b bVar37 = aVar.f1481e;
                    bVar37.V = typedArray.getFloat(index, bVar37.V);
                    continue;
                case 41:
                    b bVar38 = aVar.f1481e;
                    bVar38.X = typedArray.getInt(index, bVar38.X);
                    continue;
                case 42:
                    b bVar39 = aVar.f1481e;
                    bVar39.Y = typedArray.getInt(index, bVar39.Y);
                    continue;
                case 43:
                    C0022d dVar3 = aVar.f1479c;
                    dVar3.f1559d = typedArray.getFloat(index, dVar3.f1559d);
                    continue;
                case 44:
                    if (Build.VERSION.SDK_INT >= 21) {
                        e eVar = aVar.f1482f;
                        eVar.f1574m = true;
                        eVar.f1575n = typedArray.getDimension(index, eVar.f1575n);
                    } else {
                        continue;
                    }
                case 45:
                    e eVar2 = aVar.f1482f;
                    eVar2.f1564c = typedArray.getFloat(index, eVar2.f1564c);
                    continue;
                case 46:
                    e eVar3 = aVar.f1482f;
                    eVar3.f1565d = typedArray.getFloat(index, eVar3.f1565d);
                    continue;
                case 47:
                    e eVar4 = aVar.f1482f;
                    eVar4.f1566e = typedArray.getFloat(index, eVar4.f1566e);
                    continue;
                case 48:
                    e eVar5 = aVar.f1482f;
                    eVar5.f1567f = typedArray.getFloat(index, eVar5.f1567f);
                    continue;
                case 49:
                    e eVar6 = aVar.f1482f;
                    eVar6.f1568g = typedArray.getDimension(index, eVar6.f1568g);
                    continue;
                case 50:
                    e eVar7 = aVar.f1482f;
                    eVar7.f1569h = typedArray.getDimension(index, eVar7.f1569h);
                    continue;
                case 51:
                    e eVar8 = aVar.f1482f;
                    eVar8.f1571j = typedArray.getDimension(index, eVar8.f1571j);
                    continue;
                case 52:
                    e eVar9 = aVar.f1482f;
                    eVar9.f1572k = typedArray.getDimension(index, eVar9.f1572k);
                    continue;
                case 53:
                    if (Build.VERSION.SDK_INT >= 21) {
                        e eVar10 = aVar.f1482f;
                        eVar10.f1573l = typedArray.getDimension(index, eVar10.f1573l);
                    } else {
                        continue;
                    }
                case 54:
                    b bVar40 = aVar.f1481e;
                    bVar40.Z = typedArray.getInt(index, bVar40.Z);
                    continue;
                case 55:
                    b bVar41 = aVar.f1481e;
                    bVar41.f1499a0 = typedArray.getInt(index, bVar41.f1499a0);
                    continue;
                case 56:
                    b bVar42 = aVar.f1481e;
                    bVar42.f1501b0 = typedArray.getDimensionPixelSize(index, bVar42.f1501b0);
                    continue;
                case 57:
                    b bVar43 = aVar.f1481e;
                    bVar43.f1503c0 = typedArray.getDimensionPixelSize(index, bVar43.f1503c0);
                    continue;
                case 58:
                    b bVar44 = aVar.f1481e;
                    bVar44.f1505d0 = typedArray.getDimensionPixelSize(index, bVar44.f1505d0);
                    continue;
                case 59:
                    b bVar45 = aVar.f1481e;
                    bVar45.f1507e0 = typedArray.getDimensionPixelSize(index, bVar45.f1507e0);
                    continue;
                case 60:
                    e eVar11 = aVar.f1482f;
                    eVar11.f1563b = typedArray.getFloat(index, eVar11.f1563b);
                    continue;
                case 61:
                    b bVar46 = aVar.f1481e;
                    bVar46.B = o(typedArray, index, bVar46.B);
                    continue;
                case 62:
                    b bVar47 = aVar.f1481e;
                    bVar47.C = typedArray.getDimensionPixelSize(index, bVar47.C);
                    continue;
                case 63:
                    b bVar48 = aVar.f1481e;
                    bVar48.D = typedArray.getFloat(index, bVar48.D);
                    continue;
                case 64:
                    c cVar3 = aVar.f1480d;
                    cVar3.f1543b = o(typedArray, index, cVar3.f1543b);
                    continue;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        cVar = aVar.f1480d;
                        str = typedArray.getString(index);
                    } else {
                        cVar = aVar.f1480d;
                        str = p.b.f9297c[typedArray.getInteger(index, 0)];
                    }
                    cVar.f1545d = str;
                    continue;
                case 66:
                    aVar.f1480d.f1547f = typedArray.getInt(index, 0);
                    continue;
                case 67:
                    c cVar4 = aVar.f1480d;
                    cVar4.f1550i = typedArray.getFloat(index, cVar4.f1550i);
                    continue;
                case 68:
                    C0022d dVar4 = aVar.f1479c;
                    dVar4.f1560e = typedArray.getFloat(index, dVar4.f1560e);
                    continue;
                case 69:
                    aVar.f1481e.f1509f0 = typedArray.getFloat(index, 1.0f);
                    continue;
                case 70:
                    aVar.f1481e.f1511g0 = typedArray.getFloat(index, 1.0f);
                    continue;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    continue;
                case 72:
                    b bVar49 = aVar.f1481e;
                    bVar49.f1513h0 = typedArray.getInt(index, bVar49.f1513h0);
                    continue;
                case 73:
                    b bVar50 = aVar.f1481e;
                    bVar50.f1515i0 = typedArray.getDimensionPixelSize(index, bVar50.f1515i0);
                    continue;
                case 74:
                    aVar.f1481e.f1521l0 = typedArray.getString(index);
                    continue;
                case 75:
                    b bVar51 = aVar.f1481e;
                    bVar51.f1529p0 = typedArray.getBoolean(index, bVar51.f1529p0);
                    continue;
                case 76:
                    c cVar5 = aVar.f1480d;
                    cVar5.f1546e = typedArray.getInt(index, cVar5.f1546e);
                    continue;
                case 77:
                    aVar.f1481e.f1523m0 = typedArray.getString(index);
                    continue;
                case 78:
                    C0022d dVar5 = aVar.f1479c;
                    dVar5.f1558c = typedArray.getInt(index, dVar5.f1558c);
                    continue;
                case 79:
                    c cVar6 = aVar.f1480d;
                    cVar6.f1548g = typedArray.getFloat(index, cVar6.f1548g);
                    continue;
                case 80:
                    b bVar52 = aVar.f1481e;
                    bVar52.f1525n0 = typedArray.getBoolean(index, bVar52.f1525n0);
                    continue;
                case 81:
                    b bVar53 = aVar.f1481e;
                    bVar53.f1527o0 = typedArray.getBoolean(index, bVar53.f1527o0);
                    continue;
                case 82:
                    c cVar7 = aVar.f1480d;
                    cVar7.f1544c = typedArray.getInteger(index, cVar7.f1544c);
                    continue;
                case 83:
                    e eVar12 = aVar.f1482f;
                    eVar12.f1570i = o(typedArray, index, eVar12.f1570i);
                    continue;
                case 84:
                    c cVar8 = aVar.f1480d;
                    cVar8.f1552k = typedArray.getInteger(index, cVar8.f1552k);
                    continue;
                case 85:
                    c cVar9 = aVar.f1480d;
                    cVar9.f1551j = typedArray.getFloat(index, cVar9.f1551j);
                    continue;
                case 86:
                    int i9 = typedArray.peekValue(index).type;
                    if (i9 == 1) {
                        aVar.f1480d.f1555n = typedArray.getResourceId(index, -1);
                        cVar2 = aVar.f1480d;
                        if (cVar2.f1555n == -1) {
                            continue;
                        }
                        cVar2.f1554m = -2;
                    } else {
                        if (i9 == 3) {
                            aVar.f1480d.f1553l = typedArray.getString(index);
                            if (aVar.f1480d.f1553l.indexOf("/") > 0) {
                                aVar.f1480d.f1555n = typedArray.getResourceId(index, -1);
                                cVar2 = aVar.f1480d;
                                cVar2.f1554m = -2;
                            } else {
                                aVar.f1480d.f1554m = -1;
                            }
                        } else {
                            c cVar10 = aVar.f1480d;
                            cVar10.f1554m = typedArray.getInteger(index, cVar10.f1555n);
                        }
                    }
                case 87:
                    sb = new StringBuilder();
                    str2 = "unused attribute 0x";
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    sb = new StringBuilder();
                    str2 = "Unknown attribute 0x";
                    break;
                case 91:
                    b bVar54 = aVar.f1481e;
                    bVar54.f1533s = o(typedArray, index, bVar54.f1533s);
                    continue;
                case 92:
                    b bVar55 = aVar.f1481e;
                    bVar55.f1534t = o(typedArray, index, bVar55.f1534t);
                    continue;
                case 93:
                    b bVar56 = aVar.f1481e;
                    bVar56.N = typedArray.getDimensionPixelSize(index, bVar56.N);
                    continue;
                case 94:
                    b bVar57 = aVar.f1481e;
                    bVar57.U = typedArray.getDimensionPixelSize(index, bVar57.U);
                    continue;
                case 95:
                    p(aVar.f1481e, typedArray, index, 0);
                    continue;
                case 96:
                    p(aVar.f1481e, typedArray, index, 1);
                    continue;
                case 97:
                    b bVar58 = aVar.f1481e;
                    bVar58.f1531q0 = typedArray.getInt(index, bVar58.f1531q0);
                    continue;
            }
            sb.append(str2);
            sb.append(Integer.toHexString(index));
            sb.append("   ");
            sb.append(f1470g.get(index));
            Log.w("ConstraintSet", sb.toString());
        }
        b bVar59 = aVar.f1481e;
        if (bVar59.f1521l0 != null) {
            bVar59.f1519k0 = null;
        }
    }

    private static void t(Context context, a aVar, TypedArray typedArray) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f8;
        int i14;
        int i15;
        float f9;
        int i16;
        boolean z7;
        int i17;
        int i18;
        c cVar;
        StringBuilder sb;
        String str;
        int indexCount = typedArray.getIndexCount();
        a.C0021a aVar2 = new a.C0021a();
        aVar.f1484h = aVar2;
        aVar.f1480d.f1542a = false;
        aVar.f1481e.f1500b = false;
        aVar.f1479c.f1556a = false;
        aVar.f1482f.f1562a = false;
        for (int i19 = 0; i19 < indexCount; i19++) {
            int index = typedArray.getIndex(i19);
            float f10 = 1.0f;
            int i20 = 21;
            switch (f1471h.get(index)) {
                case 2:
                    i8 = 2;
                    i10 = aVar.f1481e.K;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    sb = new StringBuilder();
                    str = "Unknown attribute 0x";
                    sb.append(str);
                    sb.append(Integer.toHexString(index));
                    sb.append("   ");
                    sb.append(f1470g.get(index));
                    Log.w("ConstraintSet", sb.toString());
                    break;
                case 5:
                    i11 = 5;
                    aVar2.c(i11, typedArray.getString(index));
                    break;
                case 6:
                    i8 = 6;
                    i12 = aVar.f1481e.E;
                    i9 = typedArray.getDimensionPixelOffset(index, i12);
                    aVar2.b(i8, i9);
                    break;
                case 7:
                    i8 = 7;
                    i12 = aVar.f1481e.F;
                    i9 = typedArray.getDimensionPixelOffset(index, i12);
                    aVar2.b(i8, i9);
                    break;
                case 8:
                    if (Build.VERSION.SDK_INT >= 17) {
                        i8 = 8;
                        i10 = aVar.f1481e.L;
                        i9 = typedArray.getDimensionPixelSize(index, i10);
                        aVar2.b(i8, i9);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    i8 = 11;
                    i10 = aVar.f1481e.R;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 12:
                    i8 = 12;
                    i10 = aVar.f1481e.S;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 13:
                    i8 = 13;
                    i10 = aVar.f1481e.O;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 14:
                    i8 = 14;
                    i10 = aVar.f1481e.Q;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 15:
                    i8 = 15;
                    i10 = aVar.f1481e.T;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 16:
                    i8 = 16;
                    i10 = aVar.f1481e.P;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 17:
                    aVar2.b(17, typedArray.getDimensionPixelOffset(index, aVar.f1481e.f1508f));
                    break;
                case 18:
                    i8 = 18;
                    i12 = aVar.f1481e.f1510g;
                    i9 = typedArray.getDimensionPixelOffset(index, i12);
                    aVar2.b(i8, i9);
                    break;
                case 19:
                    i13 = 19;
                    f10 = aVar.f1481e.f1512h;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 20:
                    i13 = 20;
                    f10 = aVar.f1481e.f1539y;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 21:
                    i14 = typedArray.getLayoutDimension(index, aVar.f1481e.f1506e);
                    aVar2.b(i20, i14);
                    break;
                case 22:
                    i8 = 22;
                    i9 = f1469f[typedArray.getInt(index, aVar.f1479c.f1557b)];
                    aVar2.b(i8, i9);
                    break;
                case 23:
                    i8 = 23;
                    i9 = typedArray.getLayoutDimension(index, aVar.f1481e.f1504d);
                    aVar2.b(i8, i9);
                    break;
                case 24:
                    i8 = 24;
                    i10 = aVar.f1481e.H;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 27:
                    i8 = 27;
                    i15 = aVar.f1481e.G;
                    i9 = typedArray.getInt(index, i15);
                    aVar2.b(i8, i9);
                    break;
                case 28:
                    i8 = 28;
                    i10 = aVar.f1481e.I;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 31:
                    if (Build.VERSION.SDK_INT >= 17) {
                        i8 = 31;
                        i10 = aVar.f1481e.M;
                        i9 = typedArray.getDimensionPixelSize(index, i10);
                        aVar2.b(i8, i9);
                        break;
                    } else {
                        break;
                    }
                case 34:
                    i8 = 34;
                    i10 = aVar.f1481e.J;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 37:
                    i13 = 37;
                    f10 = aVar.f1481e.f1540z;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 38:
                    i9 = typedArray.getResourceId(index, aVar.f1477a);
                    aVar.f1477a = i9;
                    i8 = 38;
                    aVar2.b(i8, i9);
                    break;
                case 39:
                    i13 = 39;
                    f10 = aVar.f1481e.W;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 40:
                    i13 = 40;
                    f10 = aVar.f1481e.V;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 41:
                    i8 = 41;
                    i15 = aVar.f1481e.X;
                    i9 = typedArray.getInt(index, i15);
                    aVar2.b(i8, i9);
                    break;
                case 42:
                    i8 = 42;
                    i15 = aVar.f1481e.Y;
                    i9 = typedArray.getInt(index, i15);
                    aVar2.b(i8, i9);
                    break;
                case 43:
                    i13 = 43;
                    f10 = aVar.f1479c.f1559d;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 44:
                    if (Build.VERSION.SDK_INT >= 21) {
                        i13 = 44;
                        aVar2.d(44, true);
                        f9 = aVar.f1482f.f1575n;
                        f8 = typedArray.getDimension(index, f9);
                        aVar2.a(i13, f8);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    i13 = 45;
                    f10 = aVar.f1482f.f1564c;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 46:
                    i13 = 46;
                    f10 = aVar.f1482f.f1565d;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 47:
                    i13 = 47;
                    f10 = aVar.f1482f.f1566e;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 48:
                    i13 = 48;
                    f10 = aVar.f1482f.f1567f;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 49:
                    i13 = 49;
                    f9 = aVar.f1482f.f1568g;
                    f8 = typedArray.getDimension(index, f9);
                    aVar2.a(i13, f8);
                    break;
                case 50:
                    i13 = 50;
                    f9 = aVar.f1482f.f1569h;
                    f8 = typedArray.getDimension(index, f9);
                    aVar2.a(i13, f8);
                    break;
                case 51:
                    i13 = 51;
                    f9 = aVar.f1482f.f1571j;
                    f8 = typedArray.getDimension(index, f9);
                    aVar2.a(i13, f8);
                    break;
                case 52:
                    i13 = 52;
                    f9 = aVar.f1482f.f1572k;
                    f8 = typedArray.getDimension(index, f9);
                    aVar2.a(i13, f8);
                    break;
                case 53:
                    if (Build.VERSION.SDK_INT >= 21) {
                        i13 = 53;
                        f9 = aVar.f1482f.f1573l;
                        f8 = typedArray.getDimension(index, f9);
                        aVar2.a(i13, f8);
                        break;
                    } else {
                        break;
                    }
                case 54:
                    i8 = 54;
                    i15 = aVar.f1481e.Z;
                    i9 = typedArray.getInt(index, i15);
                    aVar2.b(i8, i9);
                    break;
                case 55:
                    i8 = 55;
                    i15 = aVar.f1481e.f1499a0;
                    i9 = typedArray.getInt(index, i15);
                    aVar2.b(i8, i9);
                    break;
                case 56:
                    i8 = 56;
                    i10 = aVar.f1481e.f1501b0;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 57:
                    i8 = 57;
                    i10 = aVar.f1481e.f1503c0;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 58:
                    i8 = 58;
                    i10 = aVar.f1481e.f1505d0;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 59:
                    i8 = 59;
                    i10 = aVar.f1481e.f1507e0;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 60:
                    i13 = 60;
                    f10 = aVar.f1482f.f1563b;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 62:
                    i8 = 62;
                    i10 = aVar.f1481e.C;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 63:
                    i13 = 63;
                    f10 = aVar.f1481e.D;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 64:
                    i8 = 64;
                    i16 = aVar.f1480d.f1543b;
                    i9 = o(typedArray, index, i16);
                    aVar2.b(i8, i9);
                    break;
                case 65:
                    aVar2.c(65, typedArray.peekValue(index).type == 3 ? typedArray.getString(index) : p.b.f9297c[typedArray.getInteger(index, 0)]);
                    break;
                case 66:
                    i8 = 66;
                    i9 = typedArray.getInt(index, 0);
                    aVar2.b(i8, i9);
                    break;
                case 67:
                    i13 = 67;
                    f10 = aVar.f1480d.f1550i;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 68:
                    i13 = 68;
                    f10 = aVar.f1479c.f1560e;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 69:
                    i13 = 69;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 70:
                    i13 = 70;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    i8 = 72;
                    i15 = aVar.f1481e.f1513h0;
                    i9 = typedArray.getInt(index, i15);
                    aVar2.b(i8, i9);
                    break;
                case 73:
                    i8 = 73;
                    i10 = aVar.f1481e.f1515i0;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 74:
                    i11 = 74;
                    aVar2.c(i11, typedArray.getString(index));
                    break;
                case 75:
                    i17 = 75;
                    z7 = aVar.f1481e.f1529p0;
                    aVar2.d(i17, typedArray.getBoolean(index, z7));
                    break;
                case 76:
                    i8 = 76;
                    i15 = aVar.f1480d.f1546e;
                    i9 = typedArray.getInt(index, i15);
                    aVar2.b(i8, i9);
                    break;
                case 77:
                    i11 = 77;
                    aVar2.c(i11, typedArray.getString(index));
                    break;
                case 78:
                    i8 = 78;
                    i15 = aVar.f1479c.f1558c;
                    i9 = typedArray.getInt(index, i15);
                    aVar2.b(i8, i9);
                    break;
                case 79:
                    i13 = 79;
                    f10 = aVar.f1480d.f1548g;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 80:
                    i17 = 80;
                    z7 = aVar.f1481e.f1525n0;
                    aVar2.d(i17, typedArray.getBoolean(index, z7));
                    break;
                case 81:
                    i17 = 81;
                    z7 = aVar.f1481e.f1527o0;
                    aVar2.d(i17, typedArray.getBoolean(index, z7));
                    break;
                case 82:
                    i8 = 82;
                    i18 = aVar.f1480d.f1544c;
                    i9 = typedArray.getInteger(index, i18);
                    aVar2.b(i8, i9);
                    break;
                case 83:
                    i8 = 83;
                    i16 = aVar.f1482f.f1570i;
                    i9 = o(typedArray, index, i16);
                    aVar2.b(i8, i9);
                    break;
                case 84:
                    i8 = 84;
                    i18 = aVar.f1480d.f1552k;
                    i9 = typedArray.getInteger(index, i18);
                    aVar2.b(i8, i9);
                    break;
                case 85:
                    i13 = 85;
                    f10 = aVar.f1480d.f1551j;
                    f8 = typedArray.getFloat(index, f10);
                    aVar2.a(i13, f8);
                    break;
                case 86:
                    int i21 = typedArray.peekValue(index).type;
                    i20 = 88;
                    if (i21 == 1) {
                        aVar.f1480d.f1555n = typedArray.getResourceId(index, -1);
                        aVar2.b(89, aVar.f1480d.f1555n);
                        cVar = aVar.f1480d;
                        if (cVar.f1555n == -1) {
                            break;
                        }
                        cVar.f1554m = -2;
                        aVar2.b(88, -2);
                        break;
                    } else if (i21 != 3) {
                        c cVar2 = aVar.f1480d;
                        cVar2.f1554m = typedArray.getInteger(index, cVar2.f1555n);
                        i14 = aVar.f1480d.f1554m;
                        aVar2.b(i20, i14);
                        break;
                    } else {
                        aVar.f1480d.f1553l = typedArray.getString(index);
                        aVar2.c(90, aVar.f1480d.f1553l);
                        if (aVar.f1480d.f1553l.indexOf("/") <= 0) {
                            aVar.f1480d.f1554m = -1;
                            aVar2.b(88, -1);
                            break;
                        } else {
                            aVar.f1480d.f1555n = typedArray.getResourceId(index, -1);
                            aVar2.b(89, aVar.f1480d.f1555n);
                            cVar = aVar.f1480d;
                            cVar.f1554m = -2;
                            aVar2.b(88, -2);
                        }
                    }
                case 87:
                    sb = new StringBuilder();
                    str = "unused attribute 0x";
                    sb.append(str);
                    sb.append(Integer.toHexString(index));
                    sb.append("   ");
                    sb.append(f1470g.get(index));
                    Log.w("ConstraintSet", sb.toString());
                    break;
                case 93:
                    i8 = 93;
                    i10 = aVar.f1481e.N;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 94:
                    i8 = 94;
                    i10 = aVar.f1481e.U;
                    i9 = typedArray.getDimensionPixelSize(index, i10);
                    aVar2.b(i8, i9);
                    break;
                case 95:
                    p(aVar2, typedArray, index, 0);
                    break;
                case 96:
                    p(aVar2, typedArray, index, 1);
                    break;
                case 97:
                    i8 = 97;
                    i15 = aVar.f1481e.f1531q0;
                    i9 = typedArray.getInt(index, i15);
                    aVar2.b(i8, i9);
                    break;
                case 98:
                    if (j.N1) {
                        int resourceId = typedArray.getResourceId(index, aVar.f1477a);
                        aVar.f1477a = resourceId;
                        if (resourceId != -1) {
                            break;
                        }
                        aVar.f1478b = typedArray.getString(index);
                        break;
                    } else {
                        if (typedArray.peekValue(index).type != 3) {
                            aVar.f1477a = typedArray.getResourceId(index, aVar.f1477a);
                            break;
                        }
                        aVar.f1478b = typedArray.getString(index);
                    }
                case 99:
                    i17 = 99;
                    z7 = aVar.f1481e.f1514i;
                    aVar2.d(i17, typedArray.getBoolean(index, z7));
                    break;
            }
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(ConstraintLayout constraintLayout, boolean z7) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f1476e.keySet());
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = constraintLayout.getChildAt(i8);
            int id = childAt.getId();
            if (!this.f1476e.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + androidx.constraintlayout.motion.widget.a.b(childAt));
            } else if (this.f1475d && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (id != -1) {
                if (this.f1476e.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    a aVar = this.f1476e.get(Integer.valueOf(id));
                    if (aVar != null) {
                        if (childAt instanceof Barrier) {
                            aVar.f1481e.f1517j0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(aVar.f1481e.f1513h0);
                            barrier.setMargin(aVar.f1481e.f1515i0);
                            barrier.setAllowsGoneWidget(aVar.f1481e.f1529p0);
                            b bVar = aVar.f1481e;
                            int[] iArr = bVar.f1519k0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f1521l0;
                                if (str != null) {
                                    bVar.f1519k0 = j(barrier, str);
                                    barrier.setReferencedIds(aVar.f1481e.f1519k0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.a();
                        aVar.d(bVar2);
                        if (z7) {
                            a.e(childAt, aVar.f1483g);
                        }
                        childAt.setLayoutParams(bVar2);
                        C0022d dVar = aVar.f1479c;
                        if (dVar.f1558c == 0) {
                            childAt.setVisibility(dVar.f1557b);
                        }
                        int i9 = Build.VERSION.SDK_INT;
                        if (i9 >= 17) {
                            childAt.setAlpha(aVar.f1479c.f1559d);
                            childAt.setRotation(aVar.f1482f.f1563b);
                            childAt.setRotationX(aVar.f1482f.f1564c);
                            childAt.setRotationY(aVar.f1482f.f1565d);
                            childAt.setScaleX(aVar.f1482f.f1566e);
                            childAt.setScaleY(aVar.f1482f.f1567f);
                            e eVar = aVar.f1482f;
                            if (eVar.f1570i != -1) {
                                View findViewById = ((View) childAt.getParent()).findViewById(aVar.f1482f.f1570i);
                                if (findViewById != null) {
                                    float top = (findViewById.getTop() + findViewById.getBottom()) / 2.0f;
                                    float left = (findViewById.getLeft() + findViewById.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(left - childAt.getLeft());
                                        childAt.setPivotY(top - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.f1568g)) {
                                    childAt.setPivotX(aVar.f1482f.f1568g);
                                }
                                if (!Float.isNaN(aVar.f1482f.f1569h)) {
                                    childAt.setPivotY(aVar.f1482f.f1569h);
                                }
                            }
                            childAt.setTranslationX(aVar.f1482f.f1571j);
                            childAt.setTranslationY(aVar.f1482f.f1572k);
                            if (i9 >= 21) {
                                childAt.setTranslationZ(aVar.f1482f.f1573l);
                                e eVar2 = aVar.f1482f;
                                if (eVar2.f1574m) {
                                    childAt.setElevation(eVar2.f1575n);
                                }
                            }
                        }
                    }
                } else {
                    Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            a aVar2 = this.f1476e.get(num);
            if (aVar2 != null) {
                if (aVar2.f1481e.f1517j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = aVar2.f1481e;
                    int[] iArr2 = bVar3.f1519k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f1521l0;
                        if (str2 != null) {
                            bVar3.f1519k0 = j(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f1481e.f1519k0);
                        }
                    }
                    barrier2.setType(aVar2.f1481e.f1513h0);
                    barrier2.setMargin(aVar2.f1481e.f1515i0);
                    ConstraintLayout.b f8 = constraintLayout.generateDefaultLayoutParams();
                    barrier2.s();
                    aVar2.d(f8);
                    constraintLayout.addView(barrier2, f8);
                }
                if (aVar2.f1481e.f1498a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.b f9 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.d(f9);
                    constraintLayout.addView(guideline, f9);
                }
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt2 = constraintLayout.getChildAt(i10);
            if (childAt2 instanceof b) {
                ((b) childAt2).i(constraintLayout);
            }
        }
    }

    public void e(int i8, int i9) {
        a aVar;
        if (this.f1476e.containsKey(Integer.valueOf(i8)) && (aVar = this.f1476e.get(Integer.valueOf(i8))) != null) {
            switch (i9) {
                case 1:
                    b bVar = aVar.f1481e;
                    bVar.f1518k = -1;
                    bVar.f1516j = -1;
                    bVar.H = -1;
                    bVar.O = Integer.MIN_VALUE;
                    return;
                case 2:
                    b bVar2 = aVar.f1481e;
                    bVar2.f1522m = -1;
                    bVar2.f1520l = -1;
                    bVar2.I = -1;
                    bVar2.Q = Integer.MIN_VALUE;
                    return;
                case 3:
                    b bVar3 = aVar.f1481e;
                    bVar3.f1526o = -1;
                    bVar3.f1524n = -1;
                    bVar3.J = 0;
                    bVar3.P = Integer.MIN_VALUE;
                    return;
                case 4:
                    b bVar4 = aVar.f1481e;
                    bVar4.f1528p = -1;
                    bVar4.f1530q = -1;
                    bVar4.K = 0;
                    bVar4.R = Integer.MIN_VALUE;
                    return;
                case 5:
                    b bVar5 = aVar.f1481e;
                    bVar5.f1532r = -1;
                    bVar5.f1533s = -1;
                    bVar5.f1534t = -1;
                    bVar5.N = 0;
                    bVar5.U = Integer.MIN_VALUE;
                    return;
                case 6:
                    b bVar6 = aVar.f1481e;
                    bVar6.f1535u = -1;
                    bVar6.f1536v = -1;
                    bVar6.M = 0;
                    bVar6.T = Integer.MIN_VALUE;
                    return;
                case 7:
                    b bVar7 = aVar.f1481e;
                    bVar7.f1537w = -1;
                    bVar7.f1538x = -1;
                    bVar7.L = 0;
                    bVar7.S = Integer.MIN_VALUE;
                    return;
                case 8:
                    b bVar8 = aVar.f1481e;
                    bVar8.D = -1.0f;
                    bVar8.C = -1;
                    bVar8.B = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public void f(Context context, int i8) {
        g((ConstraintLayout) LayoutInflater.from(context).inflate(i8, (ViewGroup) null));
    }

    public void g(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f1476e.clear();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = constraintLayout.getChildAt(i8);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!this.f1475d || id != -1) {
                if (!this.f1476e.containsKey(Integer.valueOf(id))) {
                    this.f1476e.put(Integer.valueOf(id), new a());
                }
                a aVar = this.f1476e.get(Integer.valueOf(id));
                if (aVar != null) {
                    aVar.f1483g = a.a(this.f1474c, childAt);
                    aVar.f(id, bVar);
                    aVar.f1479c.f1557b = childAt.getVisibility();
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 >= 17) {
                        aVar.f1479c.f1559d = childAt.getAlpha();
                        aVar.f1482f.f1563b = childAt.getRotation();
                        aVar.f1482f.f1564c = childAt.getRotationX();
                        aVar.f1482f.f1565d = childAt.getRotationY();
                        aVar.f1482f.f1566e = childAt.getScaleX();
                        aVar.f1482f.f1567f = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (!(pivotX == 0.0d && pivotY == 0.0d)) {
                            e eVar = aVar.f1482f;
                            eVar.f1568g = pivotX;
                            eVar.f1569h = pivotY;
                        }
                        aVar.f1482f.f1571j = childAt.getTranslationX();
                        aVar.f1482f.f1572k = childAt.getTranslationY();
                        if (i9 >= 21) {
                            aVar.f1482f.f1573l = childAt.getTranslationZ();
                            e eVar2 = aVar.f1482f;
                            if (eVar2.f1574m) {
                                eVar2.f1575n = childAt.getElevation();
                            }
                        }
                    }
                    if (childAt instanceof Barrier) {
                        Barrier barrier = (Barrier) childAt;
                        aVar.f1481e.f1529p0 = barrier.getAllowsGoneWidget();
                        aVar.f1481e.f1519k0 = barrier.getReferencedIds();
                        aVar.f1481e.f1513h0 = barrier.getType();
                        aVar.f1481e.f1515i0 = barrier.getMargin();
                    }
                }
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public void h(e eVar) {
        int childCount = eVar.getChildCount();
        this.f1476e.clear();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = eVar.getChildAt(i8);
            e.a aVar = (e.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!this.f1475d || id != -1) {
                if (!this.f1476e.containsKey(Integer.valueOf(id))) {
                    this.f1476e.put(Integer.valueOf(id), new a());
                }
                a aVar2 = this.f1476e.get(Integer.valueOf(id));
                if (aVar2 != null) {
                    if (childAt instanceof b) {
                        aVar2.h((b) childAt, id, aVar);
                    }
                    aVar2.g(id, aVar);
                }
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public void i(int i8, int i9, int i10, float f8) {
        b bVar = l(i8).f1481e;
        bVar.B = i9;
        bVar.C = i10;
        bVar.D = f8;
    }

    public void m(Context context, int i8) {
        XmlResourceParser xml = context.getResources().getXml(i8);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a k8 = k(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        k8.f1481e.f1498a = true;
                    }
                    this.f1476e.put(Integer.valueOf(k8.f1477a), k8);
                }
            }
        } catch (IOException e8) {
            e8.printStackTrace();
        } catch (XmlPullParserException e9) {
            e9.printStackTrace();
        }
    }

    /* WARN: Code restructure failed: missing block: B:117:0x01cb, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.d.n(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }
}
