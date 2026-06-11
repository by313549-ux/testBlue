package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import w.i;
import x.d;

/* loaded from: classes.dex */
public class d {

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a implements TypeEvaluator<d.b[]> {

        /* renamed from: a  reason: collision with root package name */
        private d.b[] f3351a;

        a() {
        }

        /* renamed from: a */
        public d.b[] evaluate(float f8, d.b[] bVarArr, d.b[] bVarArr2) {
            if (x.d.b(bVarArr, bVarArr2)) {
                if (!x.d.b(this.f3351a, bVarArr)) {
                    this.f3351a = x.d.f(bVarArr);
                }
                for (int i8 = 0; i8 < bVarArr.length; i8++) {
                    this.f3351a[i8].d(bVarArr[i8], bVarArr2[i8], f8);
                }
                return this.f3351a;
            }
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
    }

    private static Animator a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f8) {
        return b(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f8);
    }

    /* WARN: Multi-variable type inference failed */
    /* WARN: Removed duplicated region for block: B:32:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.animation.Animator b(android.content.Context r18, android.content.res.Resources r19, android.content.res.Resources.Theme r20, org.xmlpull.v1.XmlPullParser r21, android.util.AttributeSet r22, android.animation.AnimatorSet r23, int r24, float r25) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.d.b(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.animation.AnimatorSet, int, float):android.animation.Animator");
    }

    private static Keyframe c(Keyframe keyframe, float f8) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f8) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f8) : Keyframe.ofObject(f8);
    }

    private static void d(Keyframe[] keyframeArr, float f8, int i8, int i9) {
        float f9 = f8 / ((i9 - i8) + 2);
        while (i8 <= i9) {
            keyframeArr[i8].setFraction(keyframeArr[i8 - 1].getFraction() + f9);
            i8++;
        }
    }

    private static PropertyValuesHolder e(TypedArray typedArray, int i8, int i9, int i10, String str) {
        PropertyValuesHolder propertyValuesHolder;
        TypedValue peekValue = typedArray.peekValue(i9);
        boolean z7 = peekValue != null;
        int i11 = z7 ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i10);
        boolean z8 = peekValue2 != null;
        int i12 = z8 ? peekValue2.type : 0;
        if (i8 == 4) {
            i8 = ((!z7 || !h(i11)) && (!z8 || !h(i12))) ? 0 : 3;
        }
        boolean z9 = i8 == 0;
        PropertyValuesHolder propertyValuesHolder2 = null;
        if (i8 == 2) {
            String string = typedArray.getString(i9);
            String string2 = typedArray.getString(i10);
            d.b[] d8 = x.d.d(string);
            d.b[] d9 = x.d.d(string2);
            if (d8 == null && d9 == null) {
                return null;
            }
            if (d8 != null) {
                a aVar = new a();
                if (d9 == null) {
                    propertyValuesHolder = PropertyValuesHolder.ofObject(str, aVar, d8);
                } else if (x.d.b(d8, d9)) {
                    propertyValuesHolder = PropertyValuesHolder.ofObject(str, aVar, d8, d9);
                } else {
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                return propertyValuesHolder;
            } else if (d9 != null) {
                return PropertyValuesHolder.ofObject(str, new a(), d9);
            } else {
                return null;
            }
        } else {
            e a8 = i8 == 3 ? e.a() : null;
            if (z9) {
                if (z7) {
                    float dimension = i11 == 5 ? typedArray.getDimension(i9, 0.0f) : typedArray.getFloat(i9, 0.0f);
                    if (z8) {
                        propertyValuesHolder2 = PropertyValuesHolder.ofFloat(str, dimension, i12 == 5 ? typedArray.getDimension(i10, 0.0f) : typedArray.getFloat(i10, 0.0f));
                    } else {
                        propertyValuesHolder2 = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    propertyValuesHolder2 = PropertyValuesHolder.ofFloat(str, i12 == 5 ? typedArray.getDimension(i10, 0.0f) : typedArray.getFloat(i10, 0.0f));
                }
            } else if (z7) {
                int dimension2 = i11 == 5 ? (int) typedArray.getDimension(i9, 0.0f) : h(i11) ? typedArray.getColor(i9, 0) : typedArray.getInt(i9, 0);
                if (z8) {
                    propertyValuesHolder2 = PropertyValuesHolder.ofInt(str, dimension2, i12 == 5 ? (int) typedArray.getDimension(i10, 0.0f) : h(i12) ? typedArray.getColor(i10, 0) : typedArray.getInt(i10, 0));
                } else {
                    propertyValuesHolder2 = PropertyValuesHolder.ofInt(str, dimension2);
                }
            } else if (z8) {
                propertyValuesHolder2 = PropertyValuesHolder.ofInt(str, i12 == 5 ? (int) typedArray.getDimension(i10, 0.0f) : h(i12) ? typedArray.getColor(i10, 0) : typedArray.getInt(i10, 0));
            }
            if (propertyValuesHolder2 == null || a8 == null) {
                return propertyValuesHolder2;
            }
            propertyValuesHolder2.setEvaluator(a8);
            return propertyValuesHolder2;
        }
    }

    private static int f(TypedArray typedArray, int i8, int i9) {
        TypedValue peekValue = typedArray.peekValue(i8);
        boolean z7 = true;
        boolean z8 = peekValue != null;
        int i10 = z8 ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i9);
        if (peekValue2 == null) {
            z7 = false;
        }
        return ((!z8 || !h(i10)) && (!z7 || !h(z7 ? peekValue2.type : 0))) ? 0 : 3;
    }

    private static int g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray k8 = i.k(resources, theme, attributeSet, a.f3335j);
        int i8 = 0;
        TypedValue l8 = i.l(k8, xmlPullParser, "value", 0);
        if ((l8 != null) && h(l8.type)) {
            i8 = 3;
        }
        k8.recycle();
        return i8;
    }

    private static boolean h(int i8) {
        return i8 >= 28 && i8 <= 31;
    }

    public static Animator i(Context context, int i8) {
        return Build.VERSION.SDK_INT >= 24 ? AnimatorInflater.loadAnimator(context, i8) : j(context, context.getResources(), context.getTheme(), i8);
    }

    public static Animator j(Context context, Resources resources, Resources.Theme theme, int i8) {
        return k(context, resources, theme, i8, 1.0f);
    }

    public static Animator k(Context context, Resources resources, Resources.Theme theme, int i8, float f8) {
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = resources.getAnimation(i8);
                    return a(context, resources, theme, xmlResourceParser, f8);
                } catch (XmlPullParserException e8) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i8));
                    notFoundException.initCause(e8);
                    throw notFoundException;
                }
            } catch (IOException e9) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i8));
                notFoundException2.initCause(e9);
                throw notFoundException2;
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }

    private static ValueAnimator l(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f8, XmlPullParser xmlPullParser) {
        TypedArray k8 = i.k(resources, theme, attributeSet, a.f3332g);
        TypedArray k9 = i.k(resources, theme, attributeSet, a.f3336k);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        q(valueAnimator, k8, k9, f8, xmlPullParser);
        int h8 = i.h(k8, xmlPullParser, "interpolator", 0, 0);
        if (h8 > 0) {
            valueAnimator.setInterpolator(c.b(context, h8));
        }
        k8.recycle();
        if (k9 != null) {
            k9.recycle();
        }
        return valueAnimator;
    }

    private static Keyframe m(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i8, XmlPullParser xmlPullParser) {
        TypedArray k8 = i.k(resources, theme, attributeSet, a.f3335j);
        float f8 = i.f(k8, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue l8 = i.l(k8, xmlPullParser, "value", 0);
        boolean z7 = l8 != null;
        if (i8 == 4) {
            i8 = (!z7 || !h(l8.type)) ? 0 : 3;
        }
        Keyframe ofInt = z7 ? i8 != 0 ? (i8 == 1 || i8 == 3) ? Keyframe.ofInt(f8, i.g(k8, xmlPullParser, "value", 0, 0)) : null : Keyframe.ofFloat(f8, i.f(k8, xmlPullParser, "value", 0, 0.0f)) : i8 == 0 ? Keyframe.ofFloat(f8) : Keyframe.ofInt(f8);
        int h8 = i.h(k8, xmlPullParser, "interpolator", 1, 0);
        if (h8 > 0) {
            ofInt.setInterpolator(c.b(context, h8));
        }
        k8.recycle();
        return ofInt;
    }

    private static ObjectAnimator n(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f8, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        l(context, resources, theme, attributeSet, objectAnimator, f8, xmlPullParser);
        return objectAnimator;
    }

    private static PropertyValuesHolder o(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i8) {
        int size;
        PropertyValuesHolder propertyValuesHolder = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            } else if (xmlPullParser.getName().equals("keyframe")) {
                if (i8 == 4) {
                    i8 = g(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                Keyframe m8 = m(context, resources, theme, Xml.asAttributeSet(xmlPullParser), i8, xmlPullParser);
                if (m8 != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(m8);
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null && (size = arrayList.size()) > 0) {
            Keyframe keyframe = (Keyframe) arrayList.get(0);
            Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
            float fraction = keyframe2.getFraction();
            if (fraction < 1.0f) {
                if (fraction < 0.0f) {
                    keyframe2.setFraction(1.0f);
                } else {
                    arrayList.add(arrayList.size(), c(keyframe2, 1.0f));
                    size++;
                }
            }
            float fraction2 = keyframe.getFraction();
            if (fraction2 != 0.0f) {
                if (fraction2 < 0.0f) {
                    keyframe.setFraction(0.0f);
                } else {
                    arrayList.add(0, c(keyframe, 0.0f));
                    size++;
                }
            }
            Keyframe[] keyframeArr = new Keyframe[size];
            arrayList.toArray(keyframeArr);
            for (int i9 = 0; i9 < size; i9++) {
                Keyframe keyframe3 = keyframeArr[i9];
                if (keyframe3.getFraction() < 0.0f) {
                    if (i9 == 0) {
                        keyframe3.setFraction(0.0f);
                    } else {
                        int i10 = size - 1;
                        if (i9 == i10) {
                            keyframe3.setFraction(1.0f);
                        } else {
                            int i11 = i9 + 1;
                            int i12 = i9;
                            while (i11 < i10 && keyframeArr[i11].getFraction() < 0.0f) {
                                i11++;
                                i12 = i11;
                            }
                            d(keyframeArr, keyframeArr[i12 + 1].getFraction() - keyframeArr[i9 - 1].getFraction(), i9, i12);
                        }
                    }
                }
            }
            propertyValuesHolder = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
            if (i8 == 3) {
                propertyValuesHolder.setEvaluator(e.a());
            }
        }
        return propertyValuesHolder;
    }

    private static PropertyValuesHolder[] p(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        int i8;
        PropertyValuesHolder[] propertyValuesHolderArr = null;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType == 2 && xmlPullParser.getName().equals("propertyValuesHolder")) {
                TypedArray k8 = i.k(resources, theme, attributeSet, a.f3334i);
                String i9 = i.i(k8, xmlPullParser, "propertyName", 3);
                int g8 = i.g(k8, xmlPullParser, "valueType", 2, 4);
                PropertyValuesHolder o8 = o(context, resources, theme, xmlPullParser, i9, g8);
                if (o8 == null) {
                    o8 = e(k8, g8, 0, 1, i9);
                }
                if (o8 != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(o8);
                }
                k8.recycle();
            }
            xmlPullParser.next();
        }
        if (arrayList != null) {
            int size = arrayList.size();
            propertyValuesHolderArr = new PropertyValuesHolder[size];
            for (i8 = 0; i8 < size; i8++) {
                propertyValuesHolderArr[i8] = (PropertyValuesHolder) arrayList.get(i8);
            }
        }
        return propertyValuesHolderArr;
    }

    private static void q(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f8, XmlPullParser xmlPullParser) {
        long g8 = i.g(typedArray, xmlPullParser, "duration", 1, 300);
        long g9 = i.g(typedArray, xmlPullParser, "startOffset", 2, 0);
        int g10 = i.g(typedArray, xmlPullParser, "valueType", 7, 4);
        if (i.j(xmlPullParser, "valueFrom") && i.j(xmlPullParser, "valueTo")) {
            if (g10 == 4) {
                g10 = f(typedArray, 5, 6);
            }
            PropertyValuesHolder e8 = e(typedArray, g10, 5, 6, "");
            if (e8 != null) {
                valueAnimator.setValues(e8);
            }
        }
        valueAnimator.setDuration(g8);
        valueAnimator.setStartDelay(g9);
        valueAnimator.setRepeatCount(i.g(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(i.g(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            r(valueAnimator, typedArray2, g10, f8, xmlPullParser);
        }
    }

    private static void r(ValueAnimator valueAnimator, TypedArray typedArray, int i8, float f8, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String i9 = i.i(typedArray, xmlPullParser, "pathData", 1);
        if (i9 != null) {
            String i10 = i.i(typedArray, xmlPullParser, "propertyXName", 2);
            String i11 = i.i(typedArray, xmlPullParser, "propertyYName", 3);
            if (i8 != 2) {
            }
            if (i10 == null && i11 == null) {
                throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
            }
            s(x.d.e(i9), objectAnimator, f8 * 0.5f, i10, i11);
            return;
        }
        objectAnimator.setPropertyName(i.i(typedArray, xmlPullParser, "propertyName", 0));
    }

    private static void s(Path path, ObjectAnimator objectAnimator, float f8, String str, String str2) {
        PropertyValuesHolder propertyValuesHolder;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f9 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float f10 = 0.0f;
        do {
            f10 += pathMeasure.getLength();
            arrayList.add(Float.valueOf(f10));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int min = Math.min(100, ((int) (f10 / f8)) + 1);
        float[] fArr = new float[min];
        float[] fArr2 = new float[min];
        float[] fArr3 = new float[2];
        float f11 = f10 / (min - 1);
        int i8 = 0;
        int i9 = 0;
        while (true) {
            propertyValuesHolder = null;
            if (i8 >= min) {
                break;
            }
            pathMeasure2.getPosTan(f9 - ((Float) arrayList.get(i9)).floatValue(), fArr3, null);
            fArr[i8] = fArr3[0];
            fArr2[i8] = fArr3[1];
            f9 += f11;
            int i10 = i9 + 1;
            if (i10 < arrayList.size() && f9 > ((Float) arrayList.get(i10)).floatValue()) {
                pathMeasure2.nextContour();
                i9 = i10;
            }
            i8++;
        }
        PropertyValuesHolder ofFloat = str != null ? PropertyValuesHolder.ofFloat(str, fArr) : null;
        if (str2 != null) {
            propertyValuesHolder = PropertyValuesHolder.ofFloat(str2, fArr2);
        }
        if (ofFloat == null) {
            objectAnimator.setValues(propertyValuesHolder);
        } else if (propertyValuesHolder == null) {
            objectAnimator.setValues(ofFloat);
        } else {
            objectAnimator.setValues(ofFloat, propertyValuesHolder);
        }
    }
}
