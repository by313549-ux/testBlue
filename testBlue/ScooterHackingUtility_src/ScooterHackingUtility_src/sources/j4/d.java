package j4;

import android.os.Looper;
import i4.c;
import i4.f;
import i4.h;
import i4.l;

/* loaded from: classes.dex */
public class d implements h {
    @Override // i4.h
    public l a(c cVar) {
        return new f(cVar, Looper.getMainLooper(), 10);
    }

    @Override // i4.h
    public boolean b() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
