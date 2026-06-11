package u7;

import androidx.lifecycle.LiveData;

/* loaded from: classes.dex */
public class e extends LiveData<e> {

    /* renamed from: l  reason: collision with root package name */
    private boolean f10550l = false;

    /* renamed from: m  reason: collision with root package name */
    private boolean f10551m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f10552n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f10553o;

    /* INFO: Access modifiers changed from: package-private */
    public e(boolean z7, boolean z8) {
        this.f10552n = z7;
        this.f10553o = z8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public synchronized void n() {
        this.f10552n = false;
        this.f10551m = false;
        j(this);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void o() {
        this.f10552n = true;
        j(this);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void p() {
        if (this.f10551m) {
            this.f10551m = false;
            j(this);
        }
    }

    public boolean q() {
        return this.f10551m;
    }

    public boolean r() {
        return this.f10552n;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean s() {
        return this.f10550l;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void t() {
        if (!this.f10551m) {
            this.f10551m = true;
            j(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void u() {
        j(this);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void v() {
        this.f10550l = true;
        j(this);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void w() {
        this.f10550l = false;
        j(this);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void x(boolean z7) {
        this.f10553o = z7;
        j(this);
    }
}
