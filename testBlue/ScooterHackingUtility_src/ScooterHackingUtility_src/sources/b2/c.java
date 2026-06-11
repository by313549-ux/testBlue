package b2;

import java.lang.reflect.Field;
import java.util.Locale;

/* WARN: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes.dex */
public abstract class c extends Enum<c> implements d {

    /* renamed from: a  reason: collision with root package name */
    public static final c f3589a;

    /* renamed from: c  reason: collision with root package name */
    public static final c f3590c;

    /* renamed from: d  reason: collision with root package name */
    public static final c f3591d;

    /* renamed from: e  reason: collision with root package name */
    public static final c f3592e;

    /* renamed from: g  reason: collision with root package name */
    public static final c f3593g;

    /* renamed from: h  reason: collision with root package name */
    public static final c f3594h;

    /* renamed from: j  reason: collision with root package name */
    public static final c f3595j;

    /* renamed from: l  reason: collision with root package name */
    private static final /* synthetic */ c[] f3596l;

    /* WARN: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes.dex */
    final class a extends c {
        a(String str, int i8) {
            super(str, i8, null);
        }

        @Override // b2.d
        public String a(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f3589a = aVar;
        c bVar = new c("UPPER_CAMEL_CASE", 1) { // from class: b2.c.b
            @Override // b2.d
            public String a(Field field) {
                return c.d(field.getName());
            }
        };
        f3590c = bVar;
        c cVar = new c("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: b2.c.c
            @Override // b2.d
            public String a(Field field) {
                return c.d(c.c(field.getName(), ' '));
            }
        };
        f3591d = cVar;
        c dVar = new c("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: b2.c.d
            @Override // b2.d
            public String a(Field field) {
                return c.c(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        f3592e = dVar;
        c eVar = new c("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: b2.c.e
            @Override // b2.d
            public String a(Field field) {
                return c.c(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        };
        f3593g = eVar;
        c fVar = new c("LOWER_CASE_WITH_DASHES", 5) { // from class: b2.c.f
            @Override // b2.d
            public String a(Field field) {
                return c.c(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        };
        f3594h = fVar;
        c gVar = new c("LOWER_CASE_WITH_DOTS", 6) { // from class: b2.c.g
            @Override // b2.d
            public String a(Field field) {
                return c.c(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        };
        f3595j = gVar;
        f3596l = new c[]{aVar, bVar, cVar, dVar, eVar, fVar, gVar};
    }

    private c(String str, int i8) {
    }

    /* synthetic */ c(String str, int i8, a aVar) {
        this(str, i8);
    }

    static String c(String str, char c8) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = str.charAt(i8);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(c8);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    static String d(String str) {
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = str.charAt(i8);
            if (Character.isLetter(charAt)) {
                if (Character.isUpperCase(charAt)) {
                    return str;
                } else {
                    char upperCase = Character.toUpperCase(charAt);
                    if (i8 == 0) {
                        return upperCase + str.substring(1);
                    }
                    return str.substring(0, i8) + upperCase + str.substring(i8 + 1);
                }
            }
        }
        return str;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f3596l.clone();
    }
}
