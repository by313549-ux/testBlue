package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes.dex */
class e {
    /* INFO: Access modifiers changed from: package-private */
    public static String a(long j8) {
        return b(j8, Locale.getDefault());
    }

    static String b(long j8, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? s.b(locale).format(new Date(j8)) : s.f(locale).format(new Date(j8));
    }

    /* INFO: Access modifiers changed from: package-private */
    public static String c(Context context, long j8) {
        return DateUtils.formatDateTime(context, j8 - TimeZone.getDefault().getOffset(j8), 36);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static String d(long j8) {
        return e(j8, Locale.getDefault());
    }

    static String e(long j8, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? s.m(locale).format(new Date(j8)) : s.f(locale).format(new Date(j8));
    }
}
