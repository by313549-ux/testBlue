package s2;

import android.graphics.Color;
import r2.a;

/* loaded from: classes.dex */
public enum c {
    _50("#FFFDE7", a.G),
    _100("#FFF9C4", a.C),
    _200("#FFF59D", a.D),
    _300("#FFF176", a.E),
    _400("#FFEE58", a.F),
    _500("#FFEB3B", a.H),
    _600("#FDD835", a.I),
    _700("#FBC02D", a.J),
    _800("#F9A825", a.K),
    _900("#F57F17", a.L),
    _A100("#FFFF8D", a.M),
    _A200("#FFFF00", a.N),
    _A400("#FFEA00", a.O),
    _A700("#FFD600", a.P);
    

    /* renamed from: a  reason: collision with root package name */
    String f9935a;

    /* renamed from: c  reason: collision with root package name */
    int f9936c;

    c(String str, int i8) {
        this.f9935a = str;
        this.f9936c = i8;
    }

    public int a() {
        return Color.parseColor(this.f9935a);
    }
}
