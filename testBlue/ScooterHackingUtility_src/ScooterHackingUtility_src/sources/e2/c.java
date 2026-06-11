package e2;

import b2.e;
import b2.r;
import b2.v;
import b2.w;
import d2.j;
import j2.b;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class c extends v<Date> {

    /* renamed from: b  reason: collision with root package name */
    public static final w f6300b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final List<DateFormat> f6301a;

    /* loaded from: classes.dex */
    class a implements w {
        a() {
        }

        @Override // b2.w
        public <T> v<T> a(e eVar, i2.a<T> aVar) {
            if (aVar.c() == Date.class) {
                return new c();
            }
            return null;
        }
    }

    public c() {
        ArrayList arrayList = new ArrayList();
        this.f6301a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (d2.e.d()) {
            arrayList.add(j.c(2, 2));
        }
    }

    private Date e(j2.a aVar) {
        String X = aVar.X();
        synchronized (this.f6301a) {
            for (DateFormat dateFormat : this.f6301a) {
                try {
                    return dateFormat.parse(X);
                } catch (ParseException unused) {
                }
            }
            try {
                return f2.a.c(X, new ParsePosition(0));
            } catch (ParseException e8) {
                throw new r("Failed parsing '" + X + "' as Date; at path " + aVar.F(), e8);
            }
        }
    }

    /* renamed from: f */
    public Date b(j2.a aVar) {
        if (aVar.Z() != b.NULL) {
            return e(aVar);
        }
        aVar.V();
        return null;
    }

    /* renamed from: g */
    public void d(j2.c cVar, Date date) {
        String format;
        if (date == null) {
            cVar.N();
            return;
        }
        DateFormat dateFormat = this.f6301a.get(0);
        synchronized (this.f6301a) {
            format = dateFormat.format(date);
        }
        cVar.a0(format);
    }
}
