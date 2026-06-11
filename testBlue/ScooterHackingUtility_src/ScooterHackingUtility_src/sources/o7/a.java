package o7;

import android.bluetooth.BluetoothDevice;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private BluetoothDevice f9042a;

    /* renamed from: b  reason: collision with root package name */
    private String f9043b;

    /* renamed from: c  reason: collision with root package name */
    private String f9044c;

    /* renamed from: d  reason: collision with root package name */
    private String f9045d;

    /* renamed from: e  reason: collision with root package name */
    private String f9046e;

    /* renamed from: f  reason: collision with root package name */
    private String f9047f;

    /* renamed from: g  reason: collision with root package name */
    private String f9048g;

    /* renamed from: h  reason: collision with root package name */
    private String f9049h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f9050i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f9051j;

    public a(BluetoothDevice bluetoothDevice, String str, String str2, String str3, String str4, String str5, boolean z7, boolean z8) {
        this.f9042a = bluetoothDevice;
        this.f9043b = str;
        this.f9044c = str2;
        this.f9045d = str3;
        this.f9046e = str4;
        this.f9047f = str5;
        this.f9051j = z7;
        this.f9050i = z8;
    }

    public a(String str, String str2, String str3, String str4, boolean z7, boolean z8) {
        this.f9044c = str;
        this.f9045d = str2;
        this.f9046e = str3;
        this.f9047f = str4;
        this.f9051j = z7;
        this.f9050i = z8;
    }

    public String a() {
        return this.f9049h;
    }

    public BluetoothDevice b() {
        return this.f9042a;
    }

    public String c() {
        return this.f9047f;
    }

    public String d() {
        return this.f9045d;
    }

    public String e() {
        return this.f9044c;
    }

    public String f() {
        return this.f9043b;
    }

    public String g() {
        return this.f9048g;
    }

    public boolean h() {
        return this.f9045d.equals("esx") || this.f9045d.equals("e");
    }

    public boolean i() {
        return this.f9051j;
    }

    public void j(String str) {
        this.f9049h = str;
    }

    public void k(String str) {
        this.f9048g = str;
    }

    public boolean l() {
        return this.f9050i;
    }
}
