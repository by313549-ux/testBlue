package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f1453a;

    /* renamed from: b  reason: collision with root package name */
    d f1454b;

    /* renamed from: c  reason: collision with root package name */
    int f1455c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f1456d = -1;

    /* renamed from: e  reason: collision with root package name */
    private SparseArray<a> f1457e = new SparseArray<>();

    /* renamed from: f  reason: collision with root package name */
    private SparseArray<d> f1458f = new SparseArray<>();

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f1459a;

        /* renamed from: b  reason: collision with root package name */
        ArrayList<b> f1460b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        int f1461c;

        /* renamed from: d  reason: collision with root package name */
        d f1462d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f1461c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.U6);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                if (index == i.V6) {
                    this.f1459a = obtainStyledAttributes.getResourceId(index, this.f1459a);
                } else if (index == i.W6) {
                    this.f1461c = obtainStyledAttributes.getResourceId(index, this.f1461c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f1461c);
                    context.getResources().getResourceName(this.f1461c);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f1462d = dVar;
                        dVar.f(context, this.f1461c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f1460b.add(bVar);
        }

        public int b(float f8, float f9) {
            for (int i8 = 0; i8 < this.f1460b.size(); i8++) {
                if (this.f1460b.get(i8).a(f8, f9)) {
                    return i8;
                }
            }
            return -1;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        float f1463a;

        /* renamed from: b  reason: collision with root package name */
        float f1464b;

        /* renamed from: c  reason: collision with root package name */
        float f1465c;

        /* renamed from: d  reason: collision with root package name */
        float f1466d;

        /* renamed from: e  reason: collision with root package name */
        int f1467e;

        /* renamed from: f  reason: collision with root package name */
        d f1468f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f1463a = Float.NaN;
            this.f1464b = Float.NaN;
            this.f1465c = Float.NaN;
            this.f1466d = Float.NaN;
            this.f1467e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.f1753s7);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                if (index == i.f1762t7) {
                    this.f1467e = obtainStyledAttributes.getResourceId(index, this.f1467e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f1467e);
                    context.getResources().getResourceName(this.f1467e);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f1468f = dVar;
                        dVar.f(context, this.f1467e);
                    }
                } else if (index == i.f1771u7) {
                    this.f1466d = obtainStyledAttributes.getDimension(index, this.f1466d);
                } else if (index == i.v7) {
                    this.f1464b = obtainStyledAttributes.getDimension(index, this.f1464b);
                } else if (index == i.w7) {
                    this.f1465c = obtainStyledAttributes.getDimension(index, this.f1465c);
                } else if (index == i.x7) {
                    this.f1463a = obtainStyledAttributes.getDimension(index, this.f1463a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        boolean a(float f8, float f9) {
            if (!Float.isNaN(this.f1463a) && f8 < this.f1463a) {
                return false;
            }
            if (!Float.isNaN(this.f1464b) && f9 < this.f1464b) {
                return false;
            }
            if (Float.isNaN(this.f1465c) || f8 <= this.f1465c) {
                return Float.isNaN(this.f1466d) || f9 <= this.f1466d;
            }
            return false;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public c(Context context, ConstraintLayout constraintLayout, int i8) {
        this.f1453a = constraintLayout;
        a(context, i8);
    }

    private void a(Context context, int i8) {
        XmlResourceParser xml = context.getResources().getXml(i8);
        a aVar = null;
        try {
            int eventType = xml.getEventType();
            while (true) {
                char c8 = 1;
                if (eventType != 1) {
                    if (eventType == 0) {
                        xml.getName();
                    } else if (eventType == 2) {
                        String name = xml.getName();
                        switch (name.hashCode()) {
                            case -1349929691:
                                if (name.equals("ConstraintSet")) {
                                    c8 = 4;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 80204913:
                                if (name.equals("State")) {
                                    c8 = 2;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 1382829617:
                                if (name.equals("StateSet")) {
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 1657696882:
                                if (name.equals("layoutDescription")) {
                                    c8 = 0;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 1901439077:
                                if (name.equals("Variant")) {
                                    c8 = 3;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            default:
                                c8 = 65535;
                                break;
                        }
                        if (c8 == 2) {
                            aVar = new a(context, xml);
                            this.f1457e.put(aVar.f1459a, aVar);
                        } else if (c8 == 3) {
                            b bVar = new b(context, xml);
                            if (aVar != null) {
                                aVar.a(bVar);
                            }
                        } else if (c8 == 4) {
                            b(context, xml);
                        }
                    }
                    eventType = xml.next();
                } else {
                    return;
                }
            }
        } catch (IOException e8) {
            e8.printStackTrace();
        } catch (XmlPullParserException e9) {
            e9.printStackTrace();
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        d dVar = new d();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i8 = 0; i8 < attributeCount; i8++) {
            String attributeName = xmlPullParser.getAttributeName(i8);
            String attributeValue = xmlPullParser.getAttributeValue(i8);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                dVar.n(context, xmlPullParser);
                this.f1458f.put(identifier, dVar);
                return;
            }
        }
    }

    public void c(f fVar) {
    }

    public void d(int i8, float f8, float f9) {
        int b8;
        int i9 = this.f1455c;
        if (i9 == i8) {
            a valueAt = i8 == -1 ? this.f1457e.valueAt(0) : this.f1457e.get(i9);
            int i10 = this.f1456d;
            if ((i10 == -1 || !valueAt.f1460b.get(i10).a(f8, f9)) && this.f1456d != (b8 = valueAt.b(f8, f9))) {
                d dVar = b8 == -1 ? this.f1454b : valueAt.f1460b.get(b8).f1468f;
                if (b8 != -1) {
                    int i11 = valueAt.f1460b.get(b8).f1467e;
                }
                if (dVar != null) {
                    this.f1456d = b8;
                    dVar.c(this.f1453a);
                    return;
                }
                return;
            }
            return;
        }
        this.f1455c = i8;
        a aVar = this.f1457e.get(i8);
        int b9 = aVar.b(f8, f9);
        d dVar2 = b9 == -1 ? aVar.f1462d : aVar.f1460b.get(b9).f1468f;
        if (b9 != -1) {
            int i12 = aVar.f1460b.get(b9).f1467e;
        }
        if (dVar2 == null) {
            Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i8 + ", dim =" + f8 + ", " + f9);
            return;
        }
        this.f1456d = b9;
        dVar2.c(this.f1453a);
    }
}
