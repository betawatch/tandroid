// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zib {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ aa0 g;

    public zib(aa0 aa0Var, int i) {
        this.g = aa0Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        aa0 aa0Var = this.g;
        zwb zwbVar = (zwb) aa0Var.e;
        zlb zlbVar = (zlb) aa0Var.f;
        z74 z74Var = (z74) aa0Var.a;
        cxb y0 = z74Var.y0();
        Object l = y0.p() ? null : y0.l(z74Var.A());
        int k0 = z74Var.k0();
        int L = z74Var.L();
        long k = z74Var.k();
        if (l == null || k0 != -1) {
            duration = k0 != -1 ? z74Var.getDuration() : -9223372036854775807L;
        } else {
            y0.g(l, zwbVar);
            k -= jhc.i0(zwbVar.e);
            duration = jhc.i0(zwbVar.d);
        }
        boolean g = z74Var.g();
        if (!g || duration == -9223372036854775807L || k < duration) {
            zlbVar.g(3);
            if (g && duration != -9223372036854775807L) {
                zlbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil((duration - k) / z74Var.i().a));
            }
            this.e = false;
            return;
        }
        ((xlb) aa0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            if (elapsedRealtime - this.f >= i) {
                ((u74) aa0Var.c).a.t1(new l74(2, new bjb(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = k0;
        this.d = L;
        zlbVar.g(3);
        zlbVar.a.sendEmptyMessageDelayed(3, i);
    }
}
