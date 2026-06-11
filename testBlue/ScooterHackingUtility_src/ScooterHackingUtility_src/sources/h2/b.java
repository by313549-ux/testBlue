package h2;

import b2.e;
import b2.r;
import b2.v;
import b2.w;
import j2.c;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
final class b extends v<Time> {

    /* renamed from: b  reason: collision with root package name */
    static final w f6855b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final DateFormat f6856a;

    /* loaded from: classes.dex */
    class a implements w {
        a() {
        }

        @Override // b2.w
        public <T> v<T> a(e eVar, i2.a<T> aVar) {
            if (aVar.c() == Time.class) {
                return new b(null);
            }
            return null;
        }
    }

    private b() {
        this.f6856a = new SimpleDateFormat("hh:mm:ss a");
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    /* renamed from: e */
    public Time b(j2.a aVar) {
        Time time;
        if (aVar.Z() == j2.b.NULL) {
            aVar.V();
            return null;
        }
        String X = aVar.X();
        try {
            synchronized (this) {
                time = new Time(this.f6856a.parse(X).getTime());
            }
            return time;
        } catch (ParseException e8) {
            throw new r("Failed parsing '" + X + "' as SQL Time; at path " + aVar.F(), e8);
        }
    }

    /* renamed from: f */
    public void d(c cVar, Time time) {
        String format;
        if (time == null) {
            cVar.N();
            return;
        }
        synchronized (this) {
            format = this.f6856a.format((Date) time);
        }
        cVar.a0(format);
    }
}
