// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xg2 implements cs6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((epb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((epb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // cs6
    public final void c(fn8 fn8Var) {
        if (this.c) {
            a(k());
        }
        this.e = fn8Var;
    }

    @Override // cs6
    public final fn8 j() {
        return (fn8) this.e;
    }

    @Override // cs6
    public final long k() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((epb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((fn8) this.e).a == 1.0f ? nkc.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // cs6
    public final boolean l() {
        return false;
    }
}
