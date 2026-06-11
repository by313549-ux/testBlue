package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.icu.text.DateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
class s {

    /* renamed from: a  reason: collision with root package name */
    static AtomicReference<r> f4684a = new AtomicReference<>();

    /* INFO: Access modifiers changed from: package-private */
    public static long a(long j8) {
        Calendar k8 = k();
        k8.setTimeInMillis(j8);
        return d(k8).getTimeInMillis();
    }

    /* INFO: Access modifiers changed from: package-private */
    @TargetApi(24)
    public static DateFormat b(Locale locale) {
        return c("MMMEd", locale);
    }

    @TargetApi(24)
    private static DateFormat c(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(j());
        return instanceForSkeleton;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static Calendar d(Calendar calendar) {
        Calendar l8 = l(calendar);
        Calendar k8 = k();
        k8.set(l8.get(1), l8.get(2), l8.get(5));
        return k8;
    }

    private static java.text.DateFormat e(int i8, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i8, locale);
        dateInstance.setTimeZone(h());
        return dateInstance;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static java.text.DateFormat f(Locale locale) {
        return e(0, locale);
    }

    static r g() {
        r rVar = f4684a.get();
        return rVar == null ? r.c() : rVar;
    }

    private static TimeZone h() {
        return TimeZone.getTimeZone("UTC");
    }

    /* INFO: Access modifiers changed from: package-private */
    public static Calendar i() {
        Calendar a8 = g().a();
        a8.set(11, 0);
        a8.set(12, 0);
        a8.set(13, 0);
        a8.set(14, 0);
        a8.setTimeZone(h());
        return a8;
    }

    @TargetApi(24)
    private static android.icu.util.TimeZone j() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* INFO: Access modifiers changed from: package-private */
    public static Calendar k() {
        return l(null);
    }

    static Calendar l(Calendar calendar) {
        Calendar instance = Calendar.getInstance(h());
        if (calendar == null) {
            instance.clear();
        } else {
            instance.setTimeInMillis(calendar.getTimeInMillis());
        }
        return instance;
    }

    /* INFO: Access modifiers changed from: package-private */
    @TargetApi(24)
    public static DateFormat m(Locale locale) {
        return c("yMMMEd", locale);
    }
}
