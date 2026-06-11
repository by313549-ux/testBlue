package w;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import v.c;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class f {

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final int[] f10857a;

        /* renamed from: b  reason: collision with root package name */
        final float[] f10858b;

        a(int i8, int i9) {
            this.f10857a = new int[]{i8, i9};
            this.f10858b = new float[]{0.0f, 1.0f};
        }

        a(int i8, int i9, int i10) {
            this.f10857a = new int[]{i8, i9, i10};
            this.f10858b = new float[]{0.0f, 0.5f, 1.0f};
        }

        a(List<Integer> list, List<Float> list2) {
            int size = list.size();
            this.f10857a = new int[size];
            this.f10858b = new float[size];
            for (int i8 = 0; i8 < size; i8++) {
                this.f10857a[i8] = list.get(i8).intValue();
                this.f10858b[i8] = list2.get(i8).floatValue();
            }
        }
    }

    private static a a(a aVar, int i8, int i9, boolean z7, int i10) {
        return aVar != null ? aVar : z7 ? new a(i8, i10, i9) : new a(i8, i9);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static Shader b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (name.equals("gradient")) {
            TypedArray k8 = i.k(resources, theme, attributeSet, c.A);
            float f8 = i.f(k8, xmlPullParser, "startX", c.J, 0.0f);
            float f9 = i.f(k8, xmlPullParser, "startY", c.K, 0.0f);
            float f10 = i.f(k8, xmlPullParser, "endX", c.L, 0.0f);
            float f11 = i.f(k8, xmlPullParser, "endY", c.M, 0.0f);
            float f12 = i.f(k8, xmlPullParser, "centerX", c.E, 0.0f);
            float f13 = i.f(k8, xmlPullParser, "centerY", c.F, 0.0f);
            int g8 = i.g(k8, xmlPullParser, "type", c.D, 0);
            int b8 = i.b(k8, xmlPullParser, "startColor", c.B, 0);
            boolean j8 = i.j(xmlPullParser, "centerColor");
            int b9 = i.b(k8, xmlPullParser, "centerColor", c.I, 0);
            int b10 = i.b(k8, xmlPullParser, "endColor", c.C, 0);
            int g9 = i.g(k8, xmlPullParser, "tileMode", c.H, 0);
            float f14 = i.f(k8, xmlPullParser, "gradientRadius", c.G, 0.0f);
            k8.recycle();
            a a8 = a(c(resources, xmlPullParser, attributeSet, theme), b8, b10, j8, b9);
            if (g8 != 1) {
                return g8 != 2 ? new LinearGradient(f8, f9, f10, f11, a8.f10857a, a8.f10858b, d(g9)) : new SweepGradient(f12, f13, a8.f10857a, a8.f10858b);
            }
            if (f14 > 0.0f) {
                return new RadialGradient(f12, f13, f14, a8.f10857a, a8.f10858b, d(g9));
            }
            throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
    }

    /* WARN: Code restructure failed: missing block: B:19:0x0080, code lost:
        throw new org.xmlpull.v1.XmlPullParserException(r10.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static w.f.a c(android.content.res.Resources r9, org.xmlpull.v1.XmlPullParser r10, android.util.AttributeSet r11, android.content.res.Resources.Theme r12) {
        /*
            int r0 = r10.getDepth()
            r1 = 1
            int r0 = r0 + r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 20
            r2.<init>(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r3)
        L_0x0012:
            int r3 = r10.next()
            if (r3 == r1) goto L_0x0081
            int r5 = r10.getDepth()
            if (r5 >= r0) goto L_0x0021
            r6 = 3
            if (r3 == r6) goto L_0x0081
        L_0x0021:
            r6 = 2
            if (r3 == r6) goto L_0x0025
            goto L_0x0012
        L_0x0025:
            if (r5 > r0) goto L_0x0012
            java.lang.String r3 = r10.getName()
            java.lang.String r5 = "item"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x0034
            goto L_0x0012
        L_0x0034:
            int[] r3 = v.c.N
            android.content.res.TypedArray r3 = w.i.k(r9, r12, r11, r3)
            int r5 = v.c.O
            boolean r6 = r3.hasValue(r5)
            int r7 = v.c.P
            boolean r8 = r3.hasValue(r7)
            if (r6 == 0) goto L_0x0066
            if (r8 == 0) goto L_0x0066
            r6 = 0
            int r5 = r3.getColor(r5, r6)
            r6 = 0
            float r6 = r3.getFloat(r7, r6)
            r3.recycle()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r4.add(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r6)
            r2.add(r3)
            goto L_0x0012
        L_0x0066:
            org.xmlpull.v1.XmlPullParserException r9 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r10 = r10.getPositionDescription()
            r11.append(r10)
            java.lang.String r10 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r9.<init>(r10)
            throw r9
        L_0x0081:
            int r9 = r4.size()
            if (r9 <= 0) goto L_0x008d
            w.f$a r9 = new w.f$a
            r9.<init>(r4, r2)
            return r9
        L_0x008d:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: w.f.c(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):w.f$a");
    }

    private static Shader.TileMode d(int i8) {
        return i8 != 1 ? i8 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }
}
