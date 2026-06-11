package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: classes.dex */
class r {

    /* renamed from: c  reason: collision with root package name */
    private static final r f4681c = new r(null, null);

    /* renamed from: a  reason: collision with root package name */
    private final Long f4682a;

    /* renamed from: b  reason: collision with root package name */
    private final TimeZone f4683b;

    private r(Long l8, TimeZone timeZone) {
        this.f4682a = l8;
        this.f4683b = timeZone;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static r c() {
        return f4681c;
    }

    /* INFO: Access modifiers changed from: package-private */
    public Calendar a() {
        return b(this.f4683b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar instance = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l8 = this.f4682a;
        if (l8 != null) {
            instance.setTimeInMillis(l8.longValue());
        }
        return instance;
    }
}
