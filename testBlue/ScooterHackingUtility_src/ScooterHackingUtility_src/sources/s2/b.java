package s2;

import android.graphics.Color;
import r2.a;

/* loaded from: classes.dex */
public enum b {
    _50("#FFEBEE", a.f9648s),
    _100("#FFCDD2", a.o_res_0x7f0602fb),
    _200("#EF9A9A", a.f9645p),
    _300("#E57373", a.f9646q),
    _400("#EF5350", a.f9647r),
    _500("#F44336", a.f9649t),
    _600("#E53935", a.f9650u),
    _700("#D32F2F", a.f9651v),
    _800("#C62828", a.f9652w),
    _900("#B71C1C", a.f9653x),
    _A100("#FF8A80", a.f9654y),
    _A200("#FF5252", a.f9655z),
    _A400("#FF1744", a.A),
    _A700("#D50000", a.B);
    

    /* renamed from: a  reason: collision with root package name */
    String f9920a;

    /* renamed from: c  reason: collision with root package name */
    int f9921c;

    b(String str, int i8) {
        this.f9920a = str;
        this.f9921c = i8;
    }

    public int a() {
        return Color.parseColor(this.f9920a);
    }
}
