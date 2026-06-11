package t3;

import f3.j;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, String> f10230a;

    /* renamed from: b  reason: collision with root package name */
    private final String f10231b;

    public h(String str, Map<String, String> map) {
        String str2;
        j.d(str, "scheme");
        j.d(map, "authParams");
        this.f10231b = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                Locale locale = Locale.US;
                j.c(locale, "US");
                str2 = key.toLowerCase(locale);
                j.c(str2, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                str2 = null;
            }
            linkedHashMap.put(str2, value);
        }
        Map<String, String> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        j.c(unmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f10230a = unmodifiableMap;
    }

    public final Charset a() {
        String str = this.f10230a.get("charset");
        if (str != null) {
            try {
                Charset forName = Charset.forName(str);
                j.c(forName, "Charset.forName(charset)");
                return forName;
            } catch (Exception unused) {
            }
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        j.c(charset, "ISO_8859_1");
        return charset;
    }

    public final String b() {
        return this.f10230a.get("realm");
    }

    public final String c() {
        return this.f10231b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (j.a(hVar.f10231b, this.f10231b) && j.a(hVar.f10230a, this.f10230a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f10231b.hashCode()) * 31) + this.f10230a.hashCode();
    }

    public String toString() {
        return this.f10231b + " authParams=" + this.f10230a;
    }
}
