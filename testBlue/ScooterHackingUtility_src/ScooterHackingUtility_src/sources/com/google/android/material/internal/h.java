package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import t1.d;
import t1.f;

/* loaded from: classes.dex */
public class h {

    /* renamed from: c  reason: collision with root package name */
    private float f4875c;

    /* renamed from: f  reason: collision with root package name */
    private d f4878f;

    /* renamed from: a  reason: collision with root package name */
    private final TextPaint f4873a = new TextPaint(1);

    /* renamed from: b  reason: collision with root package name */
    private final f f4874b = new a();

    /* renamed from: d  reason: collision with root package name */
    private boolean f4876d = true;

    /* renamed from: e  reason: collision with root package name */
    private WeakReference<b> f4877e = new WeakReference<>(null);

    /* loaded from: classes.dex */
    class a extends f {
        a() {
        }

        @Override // t1.f
        public void a(int i8) {
            h.this.f4876d = true;
            b bVar = (b) h.this.f4877e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // t1.f
        public void b(Typeface typeface, boolean z7) {
            if (!z7) {
                h.this.f4876d = true;
                b bVar = (b) h.this.f4877e.get();
                if (bVar != null) {
                    bVar.a();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public h(b bVar) {
        g(bVar);
    }

    private float c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f4873a.measureText(charSequence, 0, charSequence.length());
    }

    public d d() {
        return this.f4878f;
    }

    public TextPaint e() {
        return this.f4873a;
    }

    public float f(String str) {
        if (!this.f4876d) {
            return this.f4875c;
        }
        float c8 = c(str);
        this.f4875c = c8;
        this.f4876d = false;
        return c8;
    }

    public void g(b bVar) {
        this.f4877e = new WeakReference<>(bVar);
    }

    public void h(d dVar, Context context) {
        if (this.f4878f != dVar) {
            this.f4878f = dVar;
            if (dVar != null) {
                dVar.o(context, this.f4873a, this.f4874b);
                b bVar = this.f4877e.get();
                if (bVar != null) {
                    this.f4873a.drawableState = bVar.getState();
                }
                dVar.n(context, this.f4873a, this.f4874b);
                this.f4876d = true;
            }
            b bVar2 = this.f4877e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void i(boolean z7) {
        this.f4876d = z7;
    }

    public void j(Context context) {
        this.f4878f.n(context, this.f4873a, this.f4874b);
    }
}
