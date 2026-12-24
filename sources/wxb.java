// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wxb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ kc0 g;

    public wxb(kc0 kc0Var, int i) {
        this.g = kc0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        kc0 kc0Var = this.g;
        tcc tccVar = (tcc) kc0Var.e;
        h1c h1cVar = (h1c) kc0Var.f;
        ae4 ae4Var = (ae4) kc0Var.a;
        wcc y0 = ae4Var.y0();
        Object l = y0.p() ? null : y0.l(ae4Var.A());
        int k0 = ae4Var.k0();
        int L = ae4Var.L();
        long k = ae4Var.k();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? ae4Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, tccVar);
            k -= ayc.n0(tccVar.e);
            duration = ayc.n0(tccVar.d);
        }
        boolean g = ae4Var.g();
        if (!g || duration == -9223372036854775807L || k < duration) {
            h1cVar.i(3);
            if (g && duration != -9223372036854775807L) {
                h1cVar.k(3, (int) Math.ceil((duration - k) / ae4Var.j().a));
            }
            this.e = false;
            return;
        }
        ((f1c) kc0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((ud4) kc0Var.c).a.w1(new jd4(2, new yxb(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        h1cVar.i(3);
        h1cVar.k(3, i);
    }
}
