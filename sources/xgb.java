// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xgb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ qa0 g;

    public xgb(qa0 qa0Var, int i) {
        this.g = qa0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        qa0 qa0Var = this.g;
        zub zubVar = (zub) qa0Var.e;
        xjb xjbVar = (xjb) qa0Var.f;
        v74 v74Var = (v74) qa0Var.a;
        cvb y0 = v74Var.y0();
        Object l = y0.p() ? null : y0.l(v74Var.A());
        int k0 = v74Var.k0();
        int L = v74Var.L();
        long k = v74Var.k();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? v74Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, zubVar);
            k -= ifc.i0(zubVar.e);
            duration = ifc.i0(zubVar.d);
        }
        boolean i = v74Var.i();
        if (!i || duration == -9223372036854775807L || k < duration) {
            xjbVar.g(3);
            if (i && duration != -9223372036854775807L) {
                xjbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil((duration - k) / v74Var.f().a));
            }
            this.e = false;
            return;
        }
        ((vjb) qa0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i2 = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i2) {
                ((q74) qa0Var.c).a.t1(new i74(2, new zgb(3, i2), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        xjbVar.g(3);
        xjbVar.a.sendEmptyMessageDelayed(3, i2);
    }
}
