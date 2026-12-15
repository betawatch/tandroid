// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wnb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final /* synthetic */ za0 i;

    public wnb(za0 za0Var, int i) {
        this.i = za0Var;
        this.a = i;
    }

    public final void a() {
        Object obj;
        za0 za0Var = this.i;
        yqb yqbVar = (yqb) za0Var.f;
        q94 q94Var = (q94) za0Var.a;
        if (q94Var.h() != 2 || !q94Var.s() || q94Var.v0() != 0) {
            if (this.g) {
                yqbVar.g(1);
            }
            this.g = false;
            return;
        }
        h2c y0 = q94Var.y0();
        Object l = y0.p() ? null : y0.l(q94Var.A());
        int k0 = q94Var.k0();
        int L = q94Var.L();
        long b0 = q94Var.b0();
        long max = Math.max(0L, q94Var.o() - Math.max(0L, b0 - q94Var.n()));
        if (l != null && k0 == -1) {
            b0 -= nmc.i0(y0.g(l, (e2c) za0Var.e).e);
        }
        ((wqb) za0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.g;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            obj = l;
            if (b0 == this.e && max == this.f) {
                if (elapsedRealtime - this.h >= i) {
                    ((l94) za0Var.c).a.t1(new c94(2, new aob(1, i), 1003));
                    return;
                }
                return;
            }
        } else {
            obj = l;
        }
        this.g = true;
        this.h = elapsedRealtime;
        this.b = obj;
        this.c = k0;
        this.d = L;
        this.e = b0;
        this.f = max;
        yqbVar.g(1);
        yqbVar.a.sendEmptyMessageDelayed(1, i);
    }
}
