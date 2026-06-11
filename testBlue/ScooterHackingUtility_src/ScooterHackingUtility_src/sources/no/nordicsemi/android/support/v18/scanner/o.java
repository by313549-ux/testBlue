package no.nordicsemi.android.support.v18.scanner;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import s3.a;

/* loaded from: classes.dex */
class o extends a {

    /* renamed from: a  reason: collision with root package name */
    private final PendingIntent f8789a;

    /* renamed from: b  reason: collision with root package name */
    private Context f8790b;

    /* renamed from: c  reason: collision with root package name */
    private Context f8791c;

    /* renamed from: d  reason: collision with root package name */
    private long f8792d;

    /* renamed from: e  reason: collision with root package name */
    private final long f8793e;

    /* INFO: Access modifiers changed from: package-private */
    public o(PendingIntent pendingIntent, t tVar) {
        this.f8789a = pendingIntent;
        this.f8793e = tVar.B();
    }

    /* INFO: Access modifiers changed from: package-private */
    public o(PendingIntent pendingIntent, t tVar, Service service) {
        this.f8789a = pendingIntent;
        this.f8793e = tVar.B();
        this.f8791c = service;
    }

    @Override // s3.a
    public void a(List<s> list) {
        Context context = this.f8790b;
        if (context == null) {
            context = this.f8791c;
        }
        if (context != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f8792d <= (elapsedRealtime - this.f8793e) + 5) {
                this.f8792d = elapsedRealtime;
                try {
                    Intent intent = new Intent();
                    intent.putExtra("android.bluetooth.le.extra.CALLBACK_TYPE", 1);
                    intent.putParcelableArrayListExtra("android.bluetooth.le.extra.LIST_SCAN_RESULT", new ArrayList<>(list));
                    intent.setExtrasClassLoader(s.class.getClassLoader());
                    this.f8789a.send(context, 0, intent);
                } catch (PendingIntent.CanceledException unused) {
                }
            }
        }
    }

    @Override // s3.a
    public void b(int i8) {
        Context context = this.f8790b;
        if (context == null) {
            context = this.f8791c;
        }
        if (context != null) {
            try {
                Intent intent = new Intent();
                intent.putExtra("android.bluetooth.le.extra.ERROR_CODE", i8);
                this.f8789a.send(context, 0, intent);
            } catch (PendingIntent.CanceledException unused) {
            }
        }
    }

    @Override // s3.a
    public void c(int i8, s sVar) {
        Context context = this.f8790b;
        if (context == null) {
            context = this.f8791c;
        }
        if (context != null) {
            try {
                Intent intent = new Intent();
                intent.putExtra("android.bluetooth.le.extra.CALLBACK_TYPE", i8);
                intent.putParcelableArrayListExtra("android.bluetooth.le.extra.LIST_SCAN_RESULT", new ArrayList<>(Collections.singletonList(sVar)));
                this.f8789a.send(context, 0, intent);
            } catch (PendingIntent.CanceledException unused) {
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(Context context) {
        this.f8790b = context;
    }
}
