// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yg2 implements ds6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((ipb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((ipb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // ds6
    public final void c(pn8 pn8Var) {
        if (this.c) {
            a(k());
        }
        this.e = pn8Var;
    }

    @Override // ds6
    public final pn8 j() {
        return (pn8) this.e;
    }

    @Override // ds6
    public final long k() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((ipb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((pn8) this.e).a == 1.0f ? wkc.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // ds6
    public final boolean l() {
        return false;
    }
}
