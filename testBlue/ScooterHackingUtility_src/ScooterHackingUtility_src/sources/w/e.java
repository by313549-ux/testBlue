package w;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.Base64;
import android.util.TypedValue;
import android.util.Xml;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class e {

    /* loaded from: classes.dex */
    public interface a {
    }

    /* loaded from: classes.dex */
    public static final class b implements a {

        /* renamed from: a  reason: collision with root package name */
        private final c[] f10846a;

        public b(c[] cVarArr) {
            this.f10846a = cVarArr;
        }

        public c[] a() {
            return this.f10846a;
        }
    }

    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final String f10847a;

        /* renamed from: b  reason: collision with root package name */
        private int f10848b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10849c;

        /* renamed from: d  reason: collision with root package name */
        private String f10850d;

        /* renamed from: e  reason: collision with root package name */
        private int f10851e;

        /* renamed from: f  reason: collision with root package name */
        private int f10852f;

        public c(String str, int i8, boolean z7, String str2, int i9, int i10) {
            this.f10847a = str;
            this.f10848b = i8;
            this.f10849c = z7;
            this.f10850d = str2;
            this.f10851e = i9;
            this.f10852f = i10;
        }

        public String a() {
            return this.f10847a;
        }

        public int b() {
            return this.f10852f;
        }

        public int c() {
            return this.f10851e;
        }

        public String d() {
            return this.f10850d;
        }

        public int e() {
            return this.f10848b;
        }

        public boolean f() {
            return this.f10849c;
        }
    }

    /* loaded from: classes.dex */
    public static final class d implements a {

        /* renamed from: a  reason: collision with root package name */
        private final c0.d f10853a;

        /* renamed from: b  reason: collision with root package name */
        private final int f10854b;

        /* renamed from: c  reason: collision with root package name */
        private final int f10855c;

        /* renamed from: d  reason: collision with root package name */
        private final String f10856d;

        public d(c0.d dVar, int i8, int i9, String str) {
            this.f10853a = dVar;
            this.f10855c = i8;
            this.f10854b = i9;
            this.f10856d = str;
        }

        public int a() {
            return this.f10855c;
        }

        public c0.d b() {
            return this.f10853a;
        }

        public String c() {
            return this.f10856d;
        }

        public int d() {
            return this.f10854b;
        }
    }

    private static int a(TypedArray typedArray, int i8) {
        if (Build.VERSION.SDK_INT >= 21) {
            return typedArray.getType(i8);
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i8, typedValue);
        return typedValue.type;
    }

    public static a b(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List<List<byte[]>> c(Resources resources, int i8) {
        if (i8 == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i8);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (a(obtainTypedArray, 0) == 1) {
                for (int i9 = 0; i9 < obtainTypedArray.length(); i9++) {
                    int resourceId = obtainTypedArray.getResourceId(i9, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i8)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    private static a d(XmlPullParser xmlPullParser, Resources resources) {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static a e(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), v.c.f10572h);
        String string = obtainAttributes.getString(v.c.f10573i);
        String string2 = obtainAttributes.getString(v.c.f10577m);
        String string3 = obtainAttributes.getString(v.c.f10578n);
        int resourceId = obtainAttributes.getResourceId(v.c.f10574j, 0);
        int integer = obtainAttributes.getInteger(v.c.f10575k, 1);
        int integer2 = obtainAttributes.getInteger(v.c.f10576l, 500);
        String string4 = obtainAttributes.getString(v.c.f10579o);
        obtainAttributes.recycle();
        if (string == null || string2 == null || string3 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("font")) {
                        arrayList.add(f(xmlPullParser, resources));
                    } else {
                        g(xmlPullParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new b((c[]) arrayList.toArray(new c[arrayList.size()]));
        }
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new d(new c0.d(string, string2, string3, c(resources, resourceId)), integer, integer2, string4);
    }

    private static c f(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), v.c.f10580p);
        int i8 = v.c.f10589y;
        if (!obtainAttributes.hasValue(i8)) {
            i8 = v.c.f10582r;
        }
        int i9 = obtainAttributes.getInt(i8, 400);
        int i10 = v.c.f10587w;
        if (!obtainAttributes.hasValue(i10)) {
            i10 = v.c.f10583s;
        }
        boolean z7 = 1 == obtainAttributes.getInt(i10, 0);
        int i11 = v.c.f10590z;
        if (!obtainAttributes.hasValue(i11)) {
            i11 = v.c.f10584t;
        }
        int i12 = v.c.f10588x;
        if (!obtainAttributes.hasValue(i12)) {
            i12 = v.c.f10585u;
        }
        String string = obtainAttributes.getString(i12);
        int i13 = obtainAttributes.getInt(i11, 0);
        int i14 = v.c.f10586v;
        if (!obtainAttributes.hasValue(i14)) {
            i14 = v.c.f10581q;
        }
        int resourceId = obtainAttributes.getResourceId(i14, 0);
        String string2 = obtainAttributes.getString(i14);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new c(string2, i9, z7, string, i13, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) {
        int i8 = 1;
        while (i8 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i8++;
            } else if (next == 3) {
                i8--;
            }
        }
    }

    private static List<byte[]> h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
