package e2;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* loaded from: classes.dex */
public final class n {
    public static final b2.w C;
    public static final b2.v<StringBuilder> D;
    public static final b2.w E;
    public static final b2.v<StringBuffer> F;
    public static final b2.w G;
    public static final b2.v<URL> H;
    public static final b2.w I;
    public static final b2.v<URI> J;
    public static final b2.w K;
    public static final b2.v<InetAddress> L;
    public static final b2.w M;
    public static final b2.v<UUID> N;
    public static final b2.w O;
    public static final b2.v<Currency> P;
    public static final b2.w Q;
    public static final b2.v<Calendar> R;
    public static final b2.w S;
    public static final b2.v<Locale> T;
    public static final b2.w U;
    public static final b2.v<b2.j> V;
    public static final b2.w W;

    /* renamed from: a  reason: collision with root package name */
    public static final b2.v<Class> f6350a;

    /* renamed from: b  reason: collision with root package name */
    public static final b2.w f6351b;

    /* renamed from: c  reason: collision with root package name */
    public static final b2.v<BitSet> f6352c;

    /* renamed from: d  reason: collision with root package name */
    public static final b2.w f6353d;

    /* renamed from: e  reason: collision with root package name */
    public static final b2.v<Boolean> f6354e;

    /* renamed from: g  reason: collision with root package name */
    public static final b2.w f6356g;

    /* renamed from: h  reason: collision with root package name */
    public static final b2.v<Number> f6357h;

    /* renamed from: i  reason: collision with root package name */
    public static final b2.w f6358i;

    /* renamed from: j  reason: collision with root package name */
    public static final b2.v<Number> f6359j;

    /* renamed from: k  reason: collision with root package name */
    public static final b2.w f6360k;

    /* renamed from: l  reason: collision with root package name */
    public static final b2.v<Number> f6361l;

    /* renamed from: m  reason: collision with root package name */
    public static final b2.w f6362m;

    /* renamed from: n  reason: collision with root package name */
    public static final b2.v<AtomicInteger> f6363n;

    /* renamed from: o  reason: collision with root package name */
    public static final b2.w f6364o;

    /* renamed from: p  reason: collision with root package name */
    public static final b2.v<AtomicBoolean> f6365p;

    /* renamed from: q  reason: collision with root package name */
    public static final b2.w f6366q;

    /* renamed from: r  reason: collision with root package name */
    public static final b2.v<AtomicIntegerArray> f6367r;

    /* renamed from: s  reason: collision with root package name */
    public static final b2.w f6368s;

    /* renamed from: w  reason: collision with root package name */
    public static final b2.v<Character> f6372w;

    /* renamed from: x  reason: collision with root package name */
    public static final b2.w f6373x;

    /* renamed from: y  reason: collision with root package name */
    public static final b2.v<String> f6374y;

    /* renamed from: f  reason: collision with root package name */
    public static final b2.v<Boolean> f6355f = new c0();

    /* renamed from: t  reason: collision with root package name */
    public static final b2.v<Number> f6369t = new b();

    /* renamed from: u  reason: collision with root package name */
    public static final b2.v<Number> f6370u = new c();

    /* renamed from: v  reason: collision with root package name */
    public static final b2.v<Number> f6371v = new d();

    /* renamed from: z  reason: collision with root package name */
    public static final b2.v<BigDecimal> f6375z = new g();
    public static final b2.v<BigInteger> A = new h();
    public static final b2.v<d2.g> B = new i();
    public static final b2.w X = new u();

    /* loaded from: classes.dex */
    class a extends b2.v<AtomicIntegerArray> {
        a() {
        }

        /* renamed from: e */
        public AtomicIntegerArray b(j2.a aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.H()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.R()));
                } catch (NumberFormatException e8) {
                    throw new b2.r(e8);
                }
            }
            aVar.k();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i8 = 0; i8 < size; i8++) {
                atomicIntegerArray.set(i8, ((Integer) arrayList.get(i8)).intValue());
            }
            return atomicIntegerArray;
        }

        /* renamed from: f */
        public void d(j2.c cVar, AtomicIntegerArray atomicIntegerArray) {
            cVar.g();
            int length = atomicIntegerArray.length();
            for (int i8 = 0; i8 < length; i8++) {
                cVar.X(atomicIntegerArray.get(i8));
            }
            cVar.k();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a0 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6376a;

        static {
            int[] iArr = new int[j2.b.values().length];
            f6376a = iArr;
            try {
                iArr[j2.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6376a[j2.b.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6376a[j2.b.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6376a[j2.b.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6376a[j2.b.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6376a[j2.b.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6376a[j2.b.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6376a[j2.b.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6376a[j2.b.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6376a[j2.b.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* loaded from: classes.dex */
    class b extends b2.v<Number> {
        b() {
        }

        /* renamed from: e */
        public Number b(j2.a aVar) {
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            try {
                return Long.valueOf(aVar.S());
            } catch (NumberFormatException e8) {
                throw new b2.r(e8);
            }
        }

        /* renamed from: f */
        public void d(j2.c cVar, Number number) {
            cVar.Z(number);
        }
    }

    /* loaded from: classes.dex */
    class b0 extends b2.v<Boolean> {
        b0() {
        }

        /* renamed from: e */
        public Boolean b(j2.a aVar) {
            j2.b Z = aVar.Z();
            if (Z != j2.b.NULL) {
                return Z == j2.b.STRING ? Boolean.valueOf(Boolean.parseBoolean(aVar.X())) : Boolean.valueOf(aVar.P());
            }
            aVar.V();
            return null;
        }

        /* renamed from: f */
        public void d(j2.c cVar, Boolean bool) {
            cVar.Y(bool);
        }
    }

    /* loaded from: classes.dex */
    class c extends b2.v<Number> {
        c() {
        }

        /* renamed from: e */
        public Number b(j2.a aVar) {
            if (aVar.Z() != j2.b.NULL) {
                return Float.valueOf((float) aVar.Q());
            }
            aVar.V();
            return null;
        }

        /* renamed from: f */
        public void d(j2.c cVar, Number number) {
            cVar.Z(number);
        }
    }

    /* loaded from: classes.dex */
    class c0 extends b2.v<Boolean> {
        c0() {
        }

        /* renamed from: e */
        public Boolean b(j2.a aVar) {
            if (aVar.Z() != j2.b.NULL) {
                return Boolean.valueOf(aVar.X());
            }
            aVar.V();
            return null;
        }

        /* renamed from: f */
        public void d(j2.c cVar, Boolean bool) {
            cVar.a0(bool == null ? "null" : bool.toString());
        }
    }

    /* loaded from: classes.dex */
    class d extends b2.v<Number> {
        d() {
        }

        /* renamed from: e */
        public Number b(j2.a aVar) {
            if (aVar.Z() != j2.b.NULL) {
                return Double.valueOf(aVar.Q());
            }
            aVar.V();
            return null;
        }

        /* renamed from: f */
        public void d(j2.c cVar, Number number) {
            cVar.Z(number);
        }
    }

    /* loaded from: classes.dex */
    class d0 extends b2.v<Number> {
        d0() {
        }

        /* renamed from: e */
        public Number b(j2.a aVar) {
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            try {
                int R = aVar.R();
                if (R <= 255 && R >= -128) {
                    return Byte.valueOf((byte) R);
                }
                throw new b2.r("Lossy conversion from " + R + " to byte; at path " + aVar.F());
            } catch (NumberFormatException e8) {
                throw new b2.r(e8);
            }
        }

        /* renamed from: f */
        public void d(j2.c cVar, Number number) {
            cVar.Z(number);
        }
    }

    /* loaded from: classes.dex */
    class e extends b2.v<Character> {
        e() {
        }

        /* renamed from: e */
        public Character b(j2.a aVar) {
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            String X = aVar.X();
            if (X.length() == 1) {
                return Character.valueOf(X.charAt(0));
            }
            throw new b2.r("Expecting character, got: " + X + "; at " + aVar.F());
        }

        /* renamed from: f */
        public void d(j2.c cVar, Character ch) {
            cVar.a0(ch == null ? null : String.valueOf(ch));
        }
    }

    /* loaded from: classes.dex */
    class e0 extends b2.v<Number> {
        e0() {
        }

        /* renamed from: e */
        public Number b(j2.a aVar) {
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            try {
                int R = aVar.R();
                if (R <= 65535 && R >= -32768) {
                    return Short.valueOf((short) R);
                }
                throw new b2.r("Lossy conversion from " + R + " to short; at path " + aVar.F());
            } catch (NumberFormatException e8) {
                throw new b2.r(e8);
            }
        }

        /* renamed from: f */
        public void d(j2.c cVar, Number number) {
            cVar.Z(number);
        }
    }

    /* loaded from: classes.dex */
    class f extends b2.v<String> {
        f() {
        }

        /* renamed from: e */
        public String b(j2.a aVar) {
            j2.b Z = aVar.Z();
            if (Z != j2.b.NULL) {
                return Z == j2.b.BOOLEAN ? Boolean.toString(aVar.P()) : aVar.X();
            }
            aVar.V();
            return null;
        }

        /* renamed from: f */
        public void d(j2.c cVar, String str) {
            cVar.a0(str);
        }
    }

    /* loaded from: classes.dex */
    class f0 extends b2.v<Number> {
        f0() {
        }

        /* renamed from: e */
        public Number b(j2.a aVar) {
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            try {
                return Integer.valueOf(aVar.R());
            } catch (NumberFormatException e8) {
                throw new b2.r(e8);
            }
        }

        /* renamed from: f */
        public void d(j2.c cVar, Number number) {
            cVar.Z(number);
        }
    }

    /* loaded from: classes.dex */
    class g extends b2.v<BigDecimal> {
        g() {
        }

        /* renamed from: e */
        public BigDecimal b(j2.a aVar) {
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            String X = aVar.X();
            try {
                return new BigDecimal(X);
            } catch (NumberFormatException e8) {
                throw new b2.r("Failed parsing '" + X + "' as BigDecimal; at path " + aVar.F(), e8);
            }
        }

        /* renamed from: f */
        public void d(j2.c cVar, BigDecimal bigDecimal) {
            cVar.Z(bigDecimal);
        }
    }

    /* loaded from: classes.dex */
    class g0 extends b2.v<AtomicInteger> {
        g0() {
        }

        /* renamed from: e */
        public AtomicInteger b(j2.a aVar) {
            try {
                return new AtomicInteger(aVar.R());
            } catch (NumberFormatException e8) {
                throw new b2.r(e8);
            }
        }

        /* renamed from: f */
        public void d(j2.c cVar, AtomicInteger atomicInteger) {
            cVar.X(atomicInteger.get());
        }
    }

    /* loaded from: classes.dex */
    class h extends b2.v<BigInteger> {
        h() {
        }

        /* renamed from: e */
        public BigInteger b(j2.a aVar) {
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            String X = aVar.X();
            try {
                return new BigInteger(X);
            } catch (NumberFormatException e8) {
                throw new b2.r("Failed parsing '" + X + "' as BigInteger; at path " + aVar.F(), e8);
            }
        }

        /* renamed from: f */
        public void d(j2.c cVar, BigInteger bigInteger) {
            cVar.Z(bigInteger);
        }
    }

    /* loaded from: classes.dex */
    class h0 extends b2.v<AtomicBoolean> {
        h0() {
        }

        /* renamed from: e */
        public AtomicBoolean b(j2.a aVar) {
            return new AtomicBoolean(aVar.P());
        }

        /* renamed from: f */
        public void d(j2.c cVar, AtomicBoolean atomicBoolean) {
            cVar.b0(atomicBoolean.get());
        }
    }

    /* loaded from: classes.dex */
    class i extends b2.v<d2.g> {
        i() {
        }

        /* renamed from: e */
        public d2.g b(j2.a aVar) {
            if (aVar.Z() != j2.b.NULL) {
                return new d2.g(aVar.X());
            }
            aVar.V();
            return null;
        }

        /* renamed from: f */
        public void d(j2.c cVar, d2.g gVar) {
            cVar.Z(gVar);
        }
    }

    /* loaded from: classes.dex */
    private static final class i0<T extends Enum<T>> extends b2.v<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, T> f6377a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private final Map<T, String> f6378b = new HashMap();

        /* loaded from: classes.dex */
        class a implements PrivilegedAction<Field[]> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Class f6379a;

            a(Class cls) {
                this.f6379a = cls;
            }

            /* renamed from: a */
            public Field[] run() {
                Field[] declaredFields = this.f6379a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        /* WARN: Multi-variable type inference failed */
        public i0(Class<T> cls) {
            Field[] fieldArr;
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new a(cls))) {
                    Enum r42 = (Enum) field.get(null);
                    String name = r42.name();
                    c2.c cVar = (c2.c) field.getAnnotation(c2.c.class);
                    if (cVar != null) {
                        name = cVar.value();
                        for (String str : cVar.alternate()) {
                            this.f6377a.put(str, r42);
                        }
                    }
                    this.f6377a.put(name, r42);
                    this.f6378b.put(r42, name);
                }
            } catch (IllegalAccessException e8) {
                throw new AssertionError(e8);
            }
        }

        /* renamed from: e */
        public T b(j2.a aVar) {
            if (aVar.Z() != j2.b.NULL) {
                return this.f6377a.get(aVar.X());
            }
            aVar.V();
            return null;
        }

        /* renamed from: f */
        public void d(j2.c cVar, T t8) {
            cVar.a0(t8 == null ? null : this.f6378b.get(t8));
        }
    }

    /* loaded from: classes.dex */
    class j extends b2.v<StringBuilder> {
        j() {
        }

        /* renamed from: e */
        public StringBuilder b(j2.a aVar) {
            if (aVar.Z() != j2.b.NULL) {
                return new StringBuilder(aVar.X());
            }
            aVar.V();
            return null;
        }

        /* renamed from: f */
        public void d(j2.c cVar, StringBuilder sb) {
            cVar.a0(sb == null ? null : sb.toString());
        }
    }

    /* loaded from: classes.dex */
    class k extends b2.v<Class> {
        k() {
        }

        /* renamed from: e */
        public Class b(j2.a aVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        /* renamed from: f */
        public void d(j2.c cVar, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* loaded from: classes.dex */
    class l extends b2.v<StringBuffer> {
        l() {
        }

        /* renamed from: e */
        public StringBuffer b(j2.a aVar) {
            if (aVar.Z() != j2.b.NULL) {
                return new StringBuffer(aVar.X());
            }
            aVar.V();
            return null;
        }

        /* renamed from: f */
        public void d(j2.c cVar, StringBuffer stringBuffer) {
            cVar.a0(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* loaded from: classes.dex */
    class m extends b2.v<URL> {
        m() {
        }

        /* renamed from: e */
        public URL b(j2.a aVar) {
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            String X = aVar.X();
            if ("null".equals(X)) {
                return null;
            }
            return new URL(X);
        }

        /* renamed from: f */
        public void d(j2.c cVar, URL url) {
            cVar.a0(url == null ? null : url.toExternalForm());
        }
    }

    /* renamed from: e2.n$n  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0092n extends b2.v<URI> {
        C0092n() {
        }

        /* renamed from: e */
        public URI b(j2.a aVar) {
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            try {
                String X = aVar.X();
                if ("null".equals(X)) {
                    return null;
                }
                return new URI(X);
            } catch (URISyntaxException e8) {
                throw new b2.k(e8);
            }
        }

        /* renamed from: f */
        public void d(j2.c cVar, URI uri) {
            cVar.a0(uri == null ? null : uri.toASCIIString());
        }
    }

    /* loaded from: classes.dex */
    class o extends b2.v<InetAddress> {
        o() {
        }

        /* renamed from: e */
        public InetAddress b(j2.a aVar) {
            if (aVar.Z() != j2.b.NULL) {
                return InetAddress.getByName(aVar.X());
            }
            aVar.V();
            return null;
        }

        /* renamed from: f */
        public void d(j2.c cVar, InetAddress inetAddress) {
            cVar.a0(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* loaded from: classes.dex */
    class p extends b2.v<UUID> {
        p() {
        }

        /* renamed from: e */
        public UUID b(j2.a aVar) {
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            String X = aVar.X();
            try {
                return UUID.fromString(X);
            } catch (IllegalArgumentException e8) {
                throw new b2.r("Failed parsing '" + X + "' as UUID; at path " + aVar.F(), e8);
            }
        }

        /* renamed from: f */
        public void d(j2.c cVar, UUID uuid) {
            cVar.a0(uuid == null ? null : uuid.toString());
        }
    }

    /* loaded from: classes.dex */
    class q extends b2.v<Currency> {
        q() {
        }

        /* renamed from: e */
        public Currency b(j2.a aVar) {
            String X = aVar.X();
            try {
                return Currency.getInstance(X);
            } catch (IllegalArgumentException e8) {
                throw new b2.r("Failed parsing '" + X + "' as Currency; at path " + aVar.F(), e8);
            }
        }

        /* renamed from: f */
        public void d(j2.c cVar, Currency currency) {
            cVar.a0(currency.getCurrencyCode());
        }
    }

    /* loaded from: classes.dex */
    class r extends b2.v<Calendar> {
        r() {
        }

        /* renamed from: e */
        public Calendar b(j2.a aVar) {
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            aVar.e();
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (aVar.Z() != j2.b.END_OBJECT) {
                String T = aVar.T();
                int R = aVar.R();
                if ("year".equals(T)) {
                    i8 = R;
                } else if ("month".equals(T)) {
                    i9 = R;
                } else if ("dayOfMonth".equals(T)) {
                    i10 = R;
                } else if ("hourOfDay".equals(T)) {
                    i11 = R;
                } else if ("minute".equals(T)) {
                    i12 = R;
                } else if ("second".equals(T)) {
                    i13 = R;
                }
            }
            aVar.m();
            return new GregorianCalendar(i8, i9, i10, i11, i12, i13);
        }

        /* renamed from: f */
        public void d(j2.c cVar, Calendar calendar) {
            if (calendar == null) {
                cVar.N();
                return;
            }
            cVar.h();
            cVar.H("year");
            cVar.X(calendar.get(1));
            cVar.H("month");
            cVar.X(calendar.get(2));
            cVar.H("dayOfMonth");
            cVar.X(calendar.get(5));
            cVar.H("hourOfDay");
            cVar.X(calendar.get(11));
            cVar.H("minute");
            cVar.X(calendar.get(12));
            cVar.H("second");
            cVar.X(calendar.get(13));
            cVar.m();
        }
    }

    /* loaded from: classes.dex */
    class s extends b2.v<Locale> {
        s() {
        }

        /* renamed from: e */
        public Locale b(j2.a aVar) {
            String str = null;
            if (aVar.Z() == j2.b.NULL) {
                aVar.V();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.X(), "_");
            String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (stringTokenizer.hasMoreElements()) {
                str = stringTokenizer.nextToken();
            }
            return (nextToken2 == null && str == null) ? new Locale(nextToken) : str == null ? new Locale(nextToken, nextToken2) : new Locale(nextToken, nextToken2, str);
        }

        /* renamed from: f */
        public void d(j2.c cVar, Locale locale) {
            cVar.a0(locale == null ? null : locale.toString());
        }
    }

    /* loaded from: classes.dex */
    class t extends b2.v<b2.j> {
        t() {
        }

        /* renamed from: e */
        public b2.j b(j2.a aVar) {
            if (aVar instanceof f) {
                return ((f) aVar).m0();
            }
            switch (a0.f6376a[aVar.Z().ordinal()]) {
                case 1:
                    return new b2.o(new d2.g(aVar.X()));
                case 2:
                    return new b2.o(aVar.X());
                case 3:
                    return new b2.o(Boolean.valueOf(aVar.P()));
                case 4:
                    aVar.V();
                    return b2.l.f3629a;
                case 5:
                    b2.g gVar = new b2.g();
                    aVar.a();
                    while (aVar.H()) {
                        gVar.h(b(aVar));
                    }
                    aVar.k();
                    return gVar;
                case 6:
                    b2.m mVar = new b2.m();
                    aVar.e();
                    while (aVar.H()) {
                        mVar.h(aVar.T(), b(aVar));
                    }
                    aVar.m();
                    return mVar;
                default:
                    throw new IllegalArgumentException();
            }
        }

        /* renamed from: f */
        public void d(j2.c cVar, b2.j jVar) {
            if (jVar == null || jVar.e()) {
                cVar.N();
            } else if (jVar.g()) {
                b2.o c8 = jVar.c();
                if (c8.p()) {
                    cVar.Z(c8.l());
                } else if (c8.n()) {
                    cVar.b0(c8.h());
                } else {
                    cVar.a0(c8.m());
                }
            } else if (jVar.d()) {
                cVar.g();
                Iterator<b2.j> it = jVar.a().iterator();
                while (it.hasNext()) {
                    d(cVar, it.next());
                }
                cVar.k();
            } else if (jVar.f()) {
                cVar.h();
                for (Map.Entry<String, b2.j> entry : jVar.b().i()) {
                    cVar.H(entry.getKey());
                    d(cVar, entry.getValue());
                }
                cVar.m();
            } else {
                throw new IllegalArgumentException("Couldn't write " + jVar.getClass());
            }
        }
    }

    /* loaded from: classes.dex */
    class u implements b2.w {
        u() {
        }

        @Override // b2.w
        public <T> b2.v<T> a(b2.e eVar, i2.a<T> aVar) {
            Class c8 = aVar.c();
            if (!Enum.class.isAssignableFrom(c8) || c8 == Enum.class) {
                return null;
            }
            if (!c8.isEnum()) {
                c8 = (Class<? super Object>) c8.getSuperclass();
            }
            return new i0(c8);
        }
    }

    /* loaded from: classes.dex */
    class v extends b2.v<BitSet> {
        v() {
        }

        /* renamed from: e */
        public BitSet b(j2.a aVar) {
            BitSet bitSet = new BitSet();
            aVar.a();
            j2.b Z = aVar.Z();
            int i8 = 0;
            while (Z != j2.b.END_ARRAY) {
                int i9 = a0.f6376a[Z.ordinal()];
                boolean z7 = true;
                if (i9 == 1 || i9 == 2) {
                    int R = aVar.R();
                    if (R == 0) {
                        z7 = false;
                    } else if (R != 1) {
                        throw new b2.r("Invalid bitset value " + R + ", expected 0 or 1; at path " + aVar.F());
                    }
                } else if (i9 == 3) {
                    z7 = aVar.P();
                } else {
                    throw new b2.r("Invalid bitset value type: " + Z + "; at path " + aVar.w());
                }
                if (z7) {
                    bitSet.set(i8);
                }
                i8++;
                Z = aVar.Z();
            }
            aVar.k();
            return bitSet;
        }

        /* renamed from: f */
        public void d(j2.c cVar, BitSet bitSet) {
            cVar.g();
            int length = bitSet.length();
            for (int i8 = 0; i8 < length; i8++) {
                cVar.X(bitSet.get(i8) ? 1L : 0L);
            }
            cVar.k();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class w implements b2.w {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f6381a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b2.v f6382c;

        w(Class cls, b2.v vVar) {
            this.f6381a = cls;
            this.f6382c = vVar;
        }

        @Override // b2.w
        public <T> b2.v<T> a(b2.e eVar, i2.a<T> aVar) {
            if (aVar.c() == this.f6381a) {
                return this.f6382c;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f6381a.getName() + ",adapter=" + this.f6382c + "]";
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class x implements b2.w {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f6383a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Class f6384c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b2.v f6385d;

        x(Class cls, Class cls2, b2.v vVar) {
            this.f6383a = cls;
            this.f6384c = cls2;
            this.f6385d = vVar;
        }

        @Override // b2.w
        public <T> b2.v<T> a(b2.e eVar, i2.a<T> aVar) {
            Class<? super T> c8 = aVar.c();
            if (c8 == this.f6383a || c8 == this.f6384c) {
                return this.f6385d;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f6384c.getName() + "+" + this.f6383a.getName() + ",adapter=" + this.f6385d + "]";
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class y implements b2.w {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f6386a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Class f6387c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b2.v f6388d;

        y(Class cls, Class cls2, b2.v vVar) {
            this.f6386a = cls;
            this.f6387c = cls2;
            this.f6388d = vVar;
        }

        @Override // b2.w
        public <T> b2.v<T> a(b2.e eVar, i2.a<T> aVar) {
            Class<? super T> c8 = aVar.c();
            if (c8 == this.f6386a || c8 == this.f6387c) {
                return this.f6388d;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f6386a.getName() + "+" + this.f6387c.getName() + ",adapter=" + this.f6388d + "]";
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class z implements b2.w {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f6389a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b2.v f6390c;

        /* loaded from: classes.dex */
        class a extends b2.v<T1> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Class f6391a;

            a(Class cls) {
                this.f6391a = cls;
            }

            /* WARN: Multi-variable type inference failed */
            /* WARN: Type inference failed for: r0v2, types: [java.lang.Object, T1] */
            /* WARN: Unknown variable types count: 1 */
            @Override // b2.v
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public T1 b(j2.a r5) {
                /*
                    r4 = this;
                    e2.n$z r0 = e2.n.z.this
                    b2.v r0 = r0.f6390c
                    java.lang.Object r0 = r0.b(r5)
                    if (r0 == 0) goto L_0x004c
                    java.lang.Class r1 = r4.f6391a
                    boolean r1 = r1.isInstance(r0)
                    if (r1 == 0) goto L_0x0013
                    goto L_0x004c
                L_0x0013:
                    b2.r r1 = new b2.r
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                    r2.<init>()
                    java.lang.String r3 = "Expected a "
                    r2.append(r3)
                    java.lang.Class r3 = r4.f6391a
                    java.lang.String r3 = r3.getName()
                    r2.append(r3)
                    java.lang.String r3 = " but was "
                    r2.append(r3)
                    java.lang.Class r0 = r0.getClass()
                    java.lang.String r0 = r0.getName()
                    r2.append(r0)
                    java.lang.String r0 = "; at path "
                    r2.append(r0)
                    java.lang.String r5 = r5.F()
                    r2.append(r5)
                    java.lang.String r5 = r2.toString()
                    r1.<init>(r5)
                    throw r1
                L_0x004c:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: e2.n.z.a.b(j2.a):java.lang.Object");
            }

            @Override // b2.v
            public void d(j2.c cVar, T1 t12) {
                z.this.f6390c.d(cVar, t12);
            }
        }

        z(Class cls, b2.v vVar) {
            this.f6389a = cls;
            this.f6390c = vVar;
        }

        @Override // b2.w
        public <T2> b2.v<T2> a(b2.e eVar, i2.a<T2> aVar) {
            Class<? super T2> c8 = aVar.c();
            if (!this.f6389a.isAssignableFrom(c8)) {
                return null;
            }
            return new a(c8);
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f6389a.getName() + ",adapter=" + this.f6390c + "]";
        }
    }

    static {
        b2.v<Class> a8 = new k().a();
        f6350a = a8;
        f6351b = a(Class.class, a8);
        b2.v<BitSet> a9 = new v().a();
        f6352c = a9;
        f6353d = a(BitSet.class, a9);
        b0 b0Var = new b0();
        f6354e = b0Var;
        f6356g = b(Boolean.TYPE, Boolean.class, b0Var);
        d0 d0Var = new d0();
        f6357h = d0Var;
        f6358i = b(Byte.TYPE, Byte.class, d0Var);
        e0 e0Var = new e0();
        f6359j = e0Var;
        f6360k = b(Short.TYPE, Short.class, e0Var);
        f0 f0Var = new f0();
        f6361l = f0Var;
        f6362m = b(Integer.TYPE, Integer.class, f0Var);
        b2.v<AtomicInteger> a10 = new g0().a();
        f6363n = a10;
        f6364o = a(AtomicInteger.class, a10);
        b2.v<AtomicBoolean> a11 = new h0().a();
        f6365p = a11;
        f6366q = a(AtomicBoolean.class, a11);
        b2.v<AtomicIntegerArray> a12 = new a().a();
        f6367r = a12;
        f6368s = a(AtomicIntegerArray.class, a12);
        e eVar = new e();
        f6372w = eVar;
        f6373x = b(Character.TYPE, Character.class, eVar);
        f fVar = new f();
        f6374y = fVar;
        C = a(String.class, fVar);
        j jVar = new j();
        D = jVar;
        E = a(StringBuilder.class, jVar);
        l lVar = new l();
        F = lVar;
        G = a(StringBuffer.class, lVar);
        m mVar = new m();
        H = mVar;
        I = a(URL.class, mVar);
        C0092n nVar = new C0092n();
        J = nVar;
        K = a(URI.class, nVar);
        o oVar = new o();
        L = oVar;
        M = d(InetAddress.class, oVar);
        p pVar = new p();
        N = pVar;
        O = a(UUID.class, pVar);
        b2.v<Currency> a13 = new q().a();
        P = a13;
        Q = a(Currency.class, a13);
        r rVar = new r();
        R = rVar;
        S = c(Calendar.class, GregorianCalendar.class, rVar);
        s sVar = new s();
        T = sVar;
        U = a(Locale.class, sVar);
        t tVar = new t();
        V = tVar;
        W = d(b2.j.class, tVar);
    }

    public static <TT> b2.w a(Class<TT> cls, b2.v<TT> vVar) {
        return new w(cls, vVar);
    }

    public static <TT> b2.w b(Class<TT> cls, Class<TT> cls2, b2.v<? super TT> vVar) {
        return new x(cls, cls2, vVar);
    }

    public static <TT> b2.w c(Class<TT> cls, Class<? extends TT> cls2, b2.v<? super TT> vVar) {
        return new y(cls, cls2, vVar);
    }

    public static <T1> b2.w d(Class<T1> cls, b2.v<T1> vVar) {
        return new z(cls, vVar);
    }
}
