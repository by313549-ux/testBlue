package i0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class c extends a {

    /* renamed from: m  reason: collision with root package name */
    private int f6978m;

    /* renamed from: n  reason: collision with root package name */
    private int f6979n;

    /* renamed from: p  reason: collision with root package name */
    private LayoutInflater f6980p;

    @Deprecated
    public c(Context context, int i8, Cursor cursor, boolean z7) {
        super(context, cursor, z7);
        this.f6979n = i8;
        this.f6978m = i8;
        this.f6980p = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // i0.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f6980p.inflate(this.f6979n, viewGroup, false);
    }

    @Override // i0.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f6980p.inflate(this.f6978m, viewGroup, false);
    }
}
