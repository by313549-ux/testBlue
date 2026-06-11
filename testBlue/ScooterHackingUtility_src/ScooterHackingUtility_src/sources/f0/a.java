package f0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    private final int f6450a;

    /* renamed from: c  reason: collision with root package name */
    private final c f6451c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6452d;

    public a(int i8, c cVar, int i9) {
        this.f6450a = i8;
        this.f6451c = cVar;
        this.f6452d = i9;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f6450a);
        this.f6451c.N(this.f6452d, bundle);
    }
}
