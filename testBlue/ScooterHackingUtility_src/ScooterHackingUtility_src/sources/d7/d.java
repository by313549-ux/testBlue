package d7;

import f3.h;
import f3.j;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f5839a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f5840b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f5841c;

    /* renamed from: d  reason: collision with root package name */
    private final String f5842d;

    public d(byte[] bArr, byte[] bArr2, byte[] bArr3, String str) {
        j.d(str, "ssid");
        this.f5839a = bArr;
        this.f5840b = bArr2;
        this.f5841c = bArr3;
        this.f5842d = str;
    }

    public /* synthetic */ d(byte[] bArr, byte[] bArr2, byte[] bArr3, String str, int i8, h hVar) {
        this((i8 & 1) != 0 ? null : bArr, (i8 & 2) != 0 ? null : bArr2, (i8 & 4) != 0 ? null : bArr3, str);
    }

    public final byte[] a() {
        return this.f5841c;
    }

    public final byte[] b() {
        return this.f5839a;
    }

    public final byte[] c() {
        return this.f5840b;
    }

    public final String d() {
        return this.f5842d;
    }
}
