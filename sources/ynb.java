// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ynb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ za0 g;

    public ynb(za0 za0Var, int i) {
        this.g = za0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        za0 za0Var = this.g;
        e2c e2cVar = (e2c) za0Var.e;
        yqb yqbVar = (yqb) za0Var.f;
        q94 q94Var = (q94) za0Var.a;
        h2c y0 = q94Var.y0();
        Object l = y0.p() ? null : y0.l(q94Var.A());
        int k0 = q94Var.k0();
        int L = q94Var.L();
        long n = q94Var.n();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? q94Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, e2cVar);
            n -= nmc.i0(e2cVar.e);
            duration = nmc.i0(e2cVar.d);
        }
        boolean k = q94Var.k();
        if (!k || duration == -9223372036854775807L || n < duration) {
            yqbVar.g(3);
            if (k && duration != -9223372036854775807L) {
                yqbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil((duration - n) / q94Var.e().a));
            }
            this.e = false;
            return;
        }
        ((wqb) za0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((l94) za0Var.c).a.t1(new c94(2, new aob(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        yqbVar.g(3);
        yqbVar.a.sendEmptyMessageDelayed(3, i);
    }
}
