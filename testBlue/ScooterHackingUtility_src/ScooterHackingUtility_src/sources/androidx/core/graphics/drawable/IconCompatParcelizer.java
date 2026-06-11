package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f1961a = aVar.p(iconCompat.f1961a, 1);
        iconCompat.f1963c = aVar.j(iconCompat.f1963c, 2);
        iconCompat.f1964d = aVar.r(iconCompat.f1964d, 3);
        iconCompat.f1965e = aVar.p(iconCompat.f1965e, 4);
        iconCompat.f1966f = aVar.p(iconCompat.f1966f, 5);
        iconCompat.f1967g = (ColorStateList) aVar.r(iconCompat.f1967g, 6);
        iconCompat.f1969i = aVar.t(iconCompat.f1969i, 7);
        iconCompat.f1970j = aVar.t(iconCompat.f1970j, 8);
        iconCompat.l();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.m(aVar.f());
        int i8 = iconCompat.f1961a;
        if (-1 != i8) {
            aVar.F(i8, 1);
        }
        byte[] bArr = iconCompat.f1963c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f1964d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i9 = iconCompat.f1965e;
        if (i9 != 0) {
            aVar.F(i9, 4);
        }
        int i10 = iconCompat.f1966f;
        if (i10 != 0) {
            aVar.F(i10, 5);
        }
        ColorStateList colorStateList = iconCompat.f1967g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f1969i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f1970j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
