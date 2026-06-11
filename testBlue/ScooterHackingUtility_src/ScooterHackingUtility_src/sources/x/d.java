package x;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d {

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f11040a;

        /* renamed from: b  reason: collision with root package name */
        boolean f11041b;

        a() {
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public char f11042a;

        /* renamed from: b  reason: collision with root package name */
        public float[] f11043b;

        b(char c8, float[] fArr) {
            this.f11042a = c8;
            this.f11043b = fArr;
        }

        b(b bVar) {
            this.f11042a = bVar.f11042a;
            float[] fArr = bVar.f11043b;
            this.f11043b = d.c(fArr, 0, fArr.length);
        }

        /* WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private static void a(Path path, float[] fArr, char c8, char c9, float[] fArr2) {
            int i8;
            int i9;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            char c10 = c9;
            float f14 = fArr[0];
            float f15 = fArr[1];
            float f16 = fArr[2];
            float f17 = fArr[3];
            float f18 = fArr[4];
            float f19 = fArr[5];
            switch (c10) {
                case 'A':
                case 'a':
                    i8 = 7;
                    break;
                case 'C':
                case 'c':
                    i8 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i8 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i8 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i8 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f18, f19);
                    f14 = f18;
                    f16 = f14;
                    f15 = f19;
                    f17 = f15;
                    i8 = 2;
                    break;
            }
            float f20 = f18;
            float f21 = f19;
            int i10 = 0;
            char c11 = c8;
            while (i10 < fArr2.length) {
                if (c10 != 'A') {
                    if (c10 == 'C') {
                        i9 = i10;
                        int i11 = i9 + 2;
                        int i12 = i9 + 3;
                        int i13 = i9 + 4;
                        int i14 = i9 + 5;
                        path.cubicTo(fArr2[i9 + 0], fArr2[i9 + 1], fArr2[i11], fArr2[i12], fArr2[i13], fArr2[i14]);
                        f14 = fArr2[i13];
                        f15 = fArr2[i14];
                        f16 = fArr2[i11];
                        f17 = fArr2[i12];
                    } else if (c10 == 'H') {
                        i9 = i10;
                        int i15 = i9 + 0;
                        path.lineTo(fArr2[i15], f15);
                        f14 = fArr2[i15];
                    } else if (c10 == 'Q') {
                        i9 = i10;
                        int i16 = i9 + 0;
                        int i17 = i9 + 1;
                        int i18 = i9 + 2;
                        int i19 = i9 + 3;
                        path.quadTo(fArr2[i16], fArr2[i17], fArr2[i18], fArr2[i19]);
                        f16 = fArr2[i16];
                        f17 = fArr2[i17];
                        f14 = fArr2[i18];
                        f15 = fArr2[i19];
                    } else if (c10 == 'V') {
                        i9 = i10;
                        int i20 = i9 + 0;
                        path.lineTo(f14, fArr2[i20]);
                        f15 = fArr2[i20];
                    } else if (c10 != 'a') {
                        if (c10 != 'c') {
                            if (c10 == 'h') {
                                int i21 = i10 + 0;
                                path.rLineTo(fArr2[i21], 0.0f);
                                f14 += fArr2[i21];
                            } else if (c10 != 'q') {
                                if (c10 == 'v') {
                                    int i22 = i10 + 0;
                                    path.rLineTo(0.0f, fArr2[i22]);
                                    f9 = fArr2[i22];
                                } else if (c10 == 'L') {
                                    int i23 = i10 + 0;
                                    int i24 = i10 + 1;
                                    path.lineTo(fArr2[i23], fArr2[i24]);
                                    f14 = fArr2[i23];
                                    f15 = fArr2[i24];
                                } else if (c10 == 'M') {
                                    int i25 = i10 + 0;
                                    f14 = fArr2[i25];
                                    int i26 = i10 + 1;
                                    f15 = fArr2[i26];
                                    if (i10 > 0) {
                                        path.lineTo(fArr2[i25], fArr2[i26]);
                                    } else {
                                        path.moveTo(fArr2[i25], fArr2[i26]);
                                        i9 = i10;
                                        f21 = f15;
                                        f20 = f14;
                                    }
                                } else if (c10 == 'S') {
                                    if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                        f14 = (f14 * 2.0f) - f16;
                                        f15 = (f15 * 2.0f) - f17;
                                    }
                                    int i27 = i10 + 0;
                                    int i28 = i10 + 1;
                                    int i29 = i10 + 2;
                                    int i30 = i10 + 3;
                                    path.cubicTo(f14, f15, fArr2[i27], fArr2[i28], fArr2[i29], fArr2[i30]);
                                    f16 = fArr2[i27];
                                    f17 = fArr2[i28];
                                    f14 = fArr2[i29];
                                    f15 = fArr2[i30];
                                } else if (c10 == 'T') {
                                    if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                        f14 = (f14 * 2.0f) - f16;
                                        f15 = (f15 * 2.0f) - f17;
                                    }
                                    int i31 = i10 + 0;
                                    int i32 = i10 + 1;
                                    path.quadTo(f14, f15, fArr2[i31], fArr2[i32]);
                                    f14 = fArr2[i31];
                                    f15 = fArr2[i32];
                                    i9 = i10;
                                    f17 = f15;
                                    f16 = f14;
                                } else if (c10 == 'l') {
                                    int i33 = i10 + 0;
                                    int i34 = i10 + 1;
                                    path.rLineTo(fArr2[i33], fArr2[i34]);
                                    f14 += fArr2[i33];
                                    f9 = fArr2[i34];
                                } else if (c10 == 'm') {
                                    int i35 = i10 + 0;
                                    f14 += fArr2[i35];
                                    int i36 = i10 + 1;
                                    f15 += fArr2[i36];
                                    if (i10 > 0) {
                                        path.rLineTo(fArr2[i35], fArr2[i36]);
                                    } else {
                                        path.rMoveTo(fArr2[i35], fArr2[i36]);
                                        i9 = i10;
                                        f21 = f15;
                                        f20 = f14;
                                    }
                                } else if (c10 == 's') {
                                    if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                        f11 = f14 - f16;
                                        f10 = f15 - f17;
                                    } else {
                                        f11 = 0.0f;
                                        f10 = 0.0f;
                                    }
                                    int i37 = i10 + 0;
                                    int i38 = i10 + 1;
                                    int i39 = i10 + 2;
                                    int i40 = i10 + 3;
                                    path.rCubicTo(f11, f10, fArr2[i37], fArr2[i38], fArr2[i39], fArr2[i40]);
                                    f16 = fArr2[i37] + f14;
                                    f17 = fArr2[i38] + f15;
                                    f14 += fArr2[i39];
                                    f8 = fArr2[i40];
                                } else if (c10 == 't') {
                                    if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                        f12 = f14 - f16;
                                        f13 = f15 - f17;
                                    } else {
                                        f13 = 0.0f;
                                        f12 = 0.0f;
                                    }
                                    int i41 = i10 + 0;
                                    int i42 = i10 + 1;
                                    path.rQuadTo(f12, f13, fArr2[i41], fArr2[i42]);
                                    f16 = f12 + f14;
                                    f17 = f13 + f15;
                                    f14 += fArr2[i41];
                                    f15 += fArr2[i42];
                                }
                                f15 += f9;
                            } else {
                                int i43 = i10 + 0;
                                int i44 = i10 + 1;
                                int i45 = i10 + 2;
                                int i46 = i10 + 3;
                                path.rQuadTo(fArr2[i43], fArr2[i44], fArr2[i45], fArr2[i46]);
                                f16 = fArr2[i43] + f14;
                                f17 = fArr2[i44] + f15;
                                f14 += fArr2[i45];
                                f8 = fArr2[i46];
                            }
                            i9 = i10;
                        } else {
                            int i47 = i10 + 2;
                            int i48 = i10 + 3;
                            int i49 = i10 + 4;
                            int i50 = i10 + 5;
                            path.rCubicTo(fArr2[i10 + 0], fArr2[i10 + 1], fArr2[i47], fArr2[i48], fArr2[i49], fArr2[i50]);
                            f16 = fArr2[i47] + f14;
                            f17 = fArr2[i48] + f15;
                            f14 += fArr2[i49];
                            f8 = fArr2[i50];
                        }
                        f15 += f8;
                        i9 = i10;
                    } else {
                        int i51 = i10 + 5;
                        int i52 = i10 + 6;
                        i9 = i10;
                        c(path, f14, f15, fArr2[i51] + f14, fArr2[i52] + f15, fArr2[i10 + 0], fArr2[i10 + 1], fArr2[i10 + 2], fArr2[i10 + 3] != 0.0f, fArr2[i10 + 4] != 0.0f);
                        f14 += fArr2[i51];
                        f15 += fArr2[i52];
                    }
                    i10 = i9 + i8;
                    c11 = c9;
                    c10 = c11;
                } else {
                    i9 = i10;
                    int i53 = i9 + 5;
                    int i54 = i9 + 6;
                    c(path, f14, f15, fArr2[i53], fArr2[i54], fArr2[i9 + 0], fArr2[i9 + 1], fArr2[i9 + 2], fArr2[i9 + 3] != 0.0f, fArr2[i9 + 4] != 0.0f);
                    f14 = fArr2[i53];
                    f15 = fArr2[i54];
                }
                f17 = f15;
                f16 = f14;
                i10 = i9 + i8;
                c11 = c9;
                c10 = c11;
            }
            fArr[0] = f14;
            fArr[1] = f15;
            fArr[2] = f16;
            fArr[3] = f17;
            fArr[4] = f20;
            fArr[5] = f21;
        }

        private static void b(Path path, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
            double d17 = d10;
            int ceil = (int) Math.ceil(Math.abs((d16 * 4.0d) / 3.141592653589793d));
            double cos = Math.cos(d14);
            double sin = Math.sin(d14);
            double cos2 = Math.cos(d15);
            double sin2 = Math.sin(d15);
            double d18 = -d17;
            double d19 = d18 * cos;
            double d20 = d11 * sin;
            double d21 = (d19 * sin2) - (d20 * cos2);
            double d22 = d18 * sin;
            double d23 = d11 * cos;
            double d24 = (sin2 * d22) + (cos2 * d23);
            double d25 = d16 / ceil;
            double d26 = d15;
            int i8 = 0;
            double d27 = d12;
            double d28 = d13;
            while (i8 < ceil) {
                double d29 = d26 + d25;
                double sin3 = Math.sin(d29);
                double cos3 = Math.cos(d29);
                double d30 = (d8 + ((d17 * cos) * cos3)) - (d20 * sin3);
                double d31 = d9 + (d17 * sin * cos3) + (d23 * sin3);
                double d32 = (d19 * sin3) - (d20 * cos3);
                double d33 = (sin3 * d22) + (cos3 * d23);
                double d34 = d29 - d26;
                double tan = Math.tan(d34 / 2.0d);
                double sin4 = (Math.sin(d34) * (Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) (d27 + (d21 * sin4)), (float) (d28 + (d24 * sin4)), (float) (d30 - (sin4 * d32)), (float) (d31 - (sin4 * d33)), (float) d30, (float) d31);
                i8++;
                d25 = d25;
                sin = sin;
                d27 = d30;
                d22 = d22;
                cos = cos;
                d26 = d29;
                d24 = d33;
                d21 = d32;
                ceil = ceil;
                d28 = d31;
                d17 = d10;
            }
        }

        private static void c(Path path, float f8, float f9, float f10, float f11, float f12, float f13, float f14, boolean z7, boolean z8) {
            double d8;
            double d9;
            double radians = Math.toRadians(f14);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d10 = f8;
            double d11 = d10 * cos;
            double d12 = f9;
            double d13 = f12;
            double d14 = (d11 + (d12 * sin)) / d13;
            double d15 = f13;
            double d16 = (((-f8) * sin) + (d12 * cos)) / d15;
            double d17 = f11;
            double d18 = ((f10 * cos) + (d17 * sin)) / d13;
            double d19 = (((-f10) * sin) + (d17 * cos)) / d15;
            double d20 = d14 - d18;
            double d21 = d16 - d19;
            double d22 = (d14 + d18) / 2.0d;
            double d23 = (d16 + d19) / 2.0d;
            double d24 = (d20 * d20) + (d21 * d21);
            if (d24 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d25 = (1.0d / d24) - 0.25d;
            if (d25 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d24);
                float sqrt = (float) (Math.sqrt(d24) / 1.99999d);
                c(path, f8, f9, f10, f11, f12 * sqrt, f13 * sqrt, f14, z7, z8);
                return;
            }
            double sqrt2 = Math.sqrt(d25);
            double d26 = d20 * sqrt2;
            double d27 = sqrt2 * d21;
            if (z7 == z8) {
                d9 = d22 - d27;
                d8 = d23 + d26;
            } else {
                d9 = d22 + d27;
                d8 = d23 - d26;
            }
            double atan2 = Math.atan2(d16 - d8, d14 - d9);
            double atan22 = Math.atan2(d19 - d8, d18 - d9) - atan2;
            int i8 = (atan22 > 0.0d ? 1 : (atan22 == 0.0d ? 0 : -1));
            if (z8 != (i8 >= 0)) {
                atan22 = i8 > 0 ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
            }
            double d28 = d9 * d13;
            double d29 = d8 * d15;
            b(path, (d28 * cos) - (d29 * sin), (d28 * sin) + (d29 * cos), d13, d15, d10, d12, radians, atan2, atan22);
        }

        public static void e(b[] bVarArr, Path path) {
            float[] fArr = new float[6];
            char c8 = 'm';
            for (int i8 = 0; i8 < bVarArr.length; i8++) {
                a(path, fArr, c8, bVarArr[i8].f11042a, bVarArr[i8].f11043b);
                c8 = bVarArr[i8].f11042a;
            }
        }

        public void d(b bVar, b bVar2, float f8) {
            this.f11042a = bVar.f11042a;
            int i8 = 0;
            while (true) {
                float[] fArr = bVar.f11043b;
                if (i8 < fArr.length) {
                    this.f11043b[i8] = (fArr[i8] * (1.0f - f8)) + (bVar2.f11043b[i8] * f8);
                    i8++;
                } else {
                    return;
                }
            }
        }
    }

    private static void a(ArrayList<b> arrayList, char c8, float[] fArr) {
        arrayList.add(new b(c8, fArr));
    }

    public static boolean b(b[] bVarArr, b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i8 = 0; i8 < bVarArr.length; i8++) {
            if (!(bVarArr[i8].f11042a == bVarArr2[i8].f11042a && bVarArr[i8].f11043b.length == bVarArr2[i8].f11043b.length)) {
                return false;
            }
        }
        return true;
    }

    static float[] c(float[] fArr, int i8, int i9) {
        if (i8 <= i9) {
            int length = fArr.length;
            if (i8 < 0 || i8 > length) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i10 = i9 - i8;
            int min = Math.min(i10, length - i8);
            float[] fArr2 = new float[i10];
            System.arraycopy(fArr, i8, fArr2, 0, min);
            return fArr2;
        }
        throw new IllegalArgumentException();
    }

    public static b[] d(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i8 = 1;
        int i9 = 0;
        while (i8 < str.length()) {
            int i10 = i(str, i8);
            String trim = str.substring(i9, i10).trim();
            if (trim.length() > 0) {
                a(arrayList, trim.charAt(0), h(trim));
            }
            i8 = i10 + 1;
            i9 = i10;
        }
        if (i8 - i9 == 1 && i9 < str.length()) {
            a(arrayList, str.charAt(i9), new float[0]);
        }
        return (b[]) arrayList.toArray(new b[arrayList.size()]);
    }

    public static Path e(String str) {
        Path path = new Path();
        b[] d8 = d(str);
        if (d8 == null) {
            return null;
        }
        try {
            b.e(d8, path);
            return path;
        } catch (RuntimeException e8) {
            throw new RuntimeException("Error in parsing " + str, e8);
        }
    }

    public static b[] f(b[] bVarArr) {
        if (bVarArr == null) {
            return null;
        }
        b[] bVarArr2 = new b[bVarArr.length];
        for (int i8 = 0; i8 < bVarArr.length; i8++) {
            bVarArr2[i8] = new b(bVarArr[i8]);
        }
        return bVarArr2;
    }

    /* WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        if (r2 == false) goto L_0x0027;
     */
    /* WARN: Removed duplicated region for block: B:21:0x0038 A[LOOP:0: B:3:0x0007->B:21:0x0038, LOOP_END] */
    /* WARN: Removed duplicated region for block: B:25:0x003b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void g(java.lang.String r8, int r9, x.d.a r10) {
        /*
            r0 = 0
            r10.f11041b = r0
            r1 = r9
            r2 = 0
            r3 = 0
            r4 = 0
        L_0x0007:
            int r5 = r8.length()
            if (r1 >= r5) goto L_0x003b
            char r5 = r8.charAt(r1)
            r6 = 32
            r7 = 1
            if (r5 == r6) goto L_0x0033
            r6 = 69
            if (r5 == r6) goto L_0x0031
            r6 = 101(0x65, float:1.42E-43)
            if (r5 == r6) goto L_0x0031
            switch(r5) {
                case 44: goto L_0x0033;
                case 45: goto L_0x002a;
                case 46: goto L_0x0022;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x002f
        L_0x0022:
            if (r3 != 0) goto L_0x0027
            r2 = 0
            r3 = 1
            goto L_0x0035
        L_0x0027:
            r10.f11041b = r7
            goto L_0x0033
        L_0x002a:
            if (r1 == r9) goto L_0x002f
            if (r2 != 0) goto L_0x002f
            goto L_0x0027
        L_0x002f:
            r2 = 0
            goto L_0x0035
        L_0x0031:
            r2 = 1
            goto L_0x0035
        L_0x0033:
            r2 = 0
            r4 = 1
        L_0x0035:
            if (r4 == 0) goto L_0x0038
            goto L_0x003b
        L_0x0038:
            int r1 = r1 + 1
            goto L_0x0007
        L_0x003b:
            r10.f11040a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x.d.g(java.lang.String, int, x.d$a):void");
    }

    private static float[] h(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            a aVar = new a();
            int length = str.length();
            int i8 = 1;
            int i9 = 0;
            while (i8 < length) {
                g(str, i8, aVar);
                int i10 = aVar.f11040a;
                if (i8 < i10) {
                    i9++;
                    fArr[i9] = Float.parseFloat(str.substring(i8, i10));
                }
                i8 = aVar.f11041b ? i10 : i10 + 1;
            }
            return c(fArr, 0, i9);
        } catch (NumberFormatException e8) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e8);
        }
    }

    private static int i(String str, int i8) {
        while (i8 < str.length()) {
            char charAt = str.charAt(i8);
            if (((charAt - 'A') * (charAt - 'Z') <= 0 || (charAt - 'a') * (charAt - 'z') <= 0) && charAt != 'e' && charAt != 'E') {
                return i8;
            }
            i8++;
        }
        return i8;
    }

    public static void j(b[] bVarArr, b[] bVarArr2) {
        for (int i8 = 0; i8 < bVarArr2.length; i8++) {
            bVarArr[i8].f11042a = bVarArr2[i8].f11042a;
            for (int i9 = 0; i9 < bVarArr2[i8].f11043b.length; i9++) {
                bVarArr[i8].f11043b[i9] = bVarArr2[i8].f11043b[i9];
            }
        }
    }
}
