package com.jjoe64.graphview;

import java.text.NumberFormat;

/* loaded from: classes.dex */
public class b implements d {

    /* renamed from: a  reason: collision with root package name */
    protected NumberFormat[] f5299a = new NumberFormat[2];

    /* renamed from: b  reason: collision with root package name */
    protected h f5300b;

    @Override // com.jjoe64.graphview.d
    public void a(h hVar) {
        this.f5300b = hVar;
    }

    /* WARN: Multi-variable type inference failed */
    @Override // com.jjoe64.graphview.d
    public String b(double d8, boolean z7) {
        NumberFormat numberFormat;
        int i8;
        NumberFormat[] numberFormatArr = this.f5299a;
        if (numberFormatArr[z7 ? 1 : 0] == null) {
            numberFormatArr[z7] = NumberFormat.getNumberInstance();
            h hVar = this.f5300b;
            double q8 = z7 != 0 ? hVar.q(false) : hVar.r(false);
            h hVar2 = this.f5300b;
            double s8 = q8 - (z7 != 0 ? hVar2.s(false) : hVar2.t(false));
            if (s8 < 0.1d) {
                numberFormat = this.f5299a[z7];
                i8 = 6;
            } else if (s8 < 1.0d) {
                numberFormat = this.f5299a[z7];
                i8 = 4;
            } else if (s8 < 20.0d) {
                numberFormat = this.f5299a[z7];
                i8 = 3;
            } else if (s8 < 100.0d) {
                numberFormat = this.f5299a[z7];
                i8 = 1;
            } else {
                this.f5299a[z7].setMaximumFractionDigits(0);
            }
            numberFormat.setMaximumFractionDigits(i8);
        }
        return this.f5299a[z7].format(d8);
    }
}
