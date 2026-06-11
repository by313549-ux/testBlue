package g;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import g.b;

@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
class d extends b {

    /* renamed from: x  reason: collision with root package name */
    private a f6611x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f6612y;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a extends b.d {
        int[][] J;

        /* INFO: Access modifiers changed from: package-private */
        public a(a aVar, d dVar, Resources resources) {
            super(aVar, dVar, resources);
            if (aVar != null) {
                this.J = aVar.J;
            } else {
                this.J = new int[f()];
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        public int A(int[] iArr) {
            int[][] iArr2 = this.J;
            int h8 = h();
            for (int i8 = 0; i8 < h8; i8++) {
                if (StateSet.stateSetMatches(iArr2[i8], iArr)) {
                    return i8;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new d(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new d(this, resources);
        }

        @Override // g.b.d
        public void o(int i8, int i9) {
            super.o(i8, i9);
            int[][] iArr = new int[i9];
            System.arraycopy(this.J, 0, iArr, 0, i8);
            this.J = iArr;
        }

        @Override // g.b.d
        void r() {
            int[][] iArr = this.J;
            int[][] iArr2 = new int[iArr.length];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[][] iArr3 = this.J;
                iArr2[length] = iArr3[length] != null ? (int[]) iArr3[length].clone() : null;
            }
            this.J = iArr2;
        }

        /* INFO: Access modifiers changed from: package-private */
        public int z(int[] iArr, Drawable drawable) {
            int a8 = a(drawable);
            this.J[a8] = iArr;
            return a8;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public d(a aVar) {
        if (aVar != null) {
            h(aVar);
        }
    }

    d(a aVar, Resources resources) {
        h(new a(aVar, this, resources));
        onStateChange(getState());
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // g.b
    public void h(b.d dVar) {
        super.h(dVar);
        if (dVar instanceof a) {
            this.f6611x = (a) dVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public a b() {
        return new a(this.f6611x, this, null);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int[] k(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i8 = 0;
        for (int i9 = 0; i9 < attributeCount; i9++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i9);
            if (!(attributeNameResource == 0 || attributeNameResource == 16842960 || attributeNameResource == 16843161)) {
                i8++;
                if (!attributeSet.getAttributeBooleanValue(i9, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i8] = attributeNameResource;
            }
        }
        return StateSet.trimStateSet(iArr, i8);
    }

    @Override // g.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f6612y && super.mutate() == this) {
            this.f6611x.r();
            this.f6612y = true;
        }
        return this;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // g.b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int A = this.f6611x.A(iArr);
        if (A < 0) {
            A = this.f6611x.A(StateSet.WILD_CARD);
        }
        return g(A) || onStateChange;
    }
}
