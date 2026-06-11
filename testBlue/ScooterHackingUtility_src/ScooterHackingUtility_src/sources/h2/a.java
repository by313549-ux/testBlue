package h2;

import b2.e;
import b2.r;
import b2.v;
import b2.w;
import j2.b;
import j2.c;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* loaded from: classes.dex */
final class a extends v<Date> {

    /* renamed from: b  reason: collision with root package name */
    static final w f6853b = new C0104a();

    /* renamed from: a  reason: collision with root package name */
    private final DateFormat f6854a;

    /* renamed from: h2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0104a implements w {
        C0104a() {
        }

        @Override // b2.w
        public <T> v<T> a(e eVar, i2.a<T> aVar) {
            if (aVar.c() == Date.class) {
                return new a(null);
            }
            return null;
        }
    }

    private a() {
        this.f6854a = new SimpleDateFormat("MMM d, yyyy");
    }

    /* synthetic */ a(C0104a aVar) {
        this();
    }

    /* renamed from: e */
    public Date b(j2.a aVar) {
        java.util.Date parse;
        if (aVar.Z() == b.NULL) {
            aVar.V();
            return null;
        }
        String X = aVar.X();
        try {
            synchronized (this) {
                parse = this.f6854a.parse(X);
            }
            return new Date(parse.getTime());
        } catch (ParseException e8) {
            throw new r("Failed parsing '" + X + "' as SQL Date; at path " + aVar.F(), e8);
        }
    }

    /* renamed from: f */
    public void d(c cVar, Date date) {
        String format;
        if (date == null) {
            cVar.N();
            return;
        }
        synchronized (this) {
            format = this.f6854a.format((java.util.Date) date);
        }
        cVar.a0(format);
    }
}
