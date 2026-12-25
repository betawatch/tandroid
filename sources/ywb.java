// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ywb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ kc0 g;

    public ywb(kc0 kc0Var, int i) {
        this.g = kc0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        kc0 kc0Var = this.g;
        ibc ibcVar = (ibc) kc0Var.e;
        a0c a0cVar = (a0c) kc0Var.f;
        yd4 yd4Var = (yd4) kc0Var.a;
        lbc y0 = yd4Var.y0();
        Object l = y0.p() ? null : y0.l(yd4Var.A());
        int k0 = yd4Var.k0();
        int L = yd4Var.L();
        long k = yd4Var.k();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? yd4Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, ibcVar);
            k -= swc.n0(ibcVar.e);
            duration = swc.n0(ibcVar.d);
        }
        boolean g = yd4Var.g();
        if (!g || duration == -9223372036854775807L || k < duration) {
            a0cVar.i(3);
            if (g && duration != -9223372036854775807L) {
                a0cVar.k(3, (int) Math.ceil((duration - k) / yd4Var.j().a));
            }
            this.e = false;
            return;
        }
        ((yzb) kc0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((sd4) kc0Var.c).a.w1(new hd4(2, new axb(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        a0cVar.i(3);
        a0cVar.k(3, i);
    }
}
