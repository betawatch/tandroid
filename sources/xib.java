// default package

import android.os.SystemClock;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xib {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final /* synthetic */ aa0 i;

    public xib(aa0 aa0Var, int i) {
        this.i = aa0Var;
        this.a = i;
    }

    public final void a() {
        Object obj;
        aa0 aa0Var = this.i;
        zlb zlbVar = (zlb) aa0Var.f;
        z74 z74Var = (z74) aa0Var.a;
        if (z74Var.h() != 2 || !z74Var.s() || z74Var.v0() != 0) {
            if (this.g) {
                zlbVar.g(1);
            }
            this.g = false;
            return;
        }
        cxb y0 = z74Var.y0();
        Object l = y0.p() ? null : y0.l(z74Var.A());
        int k0 = z74Var.k0();
        int L = z74Var.L();
        long b0 = z74Var.b0();
        long max = Math.max(0L, z74Var.o() - Math.max(0L, b0 - z74Var.k()));
        if (l != null && k0 == -1) {
            b0 -= jhc.i0(y0.g(l, (zwb) aa0Var.e).e);
        }
        ((xlb) aa0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.g;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
            obj = l;
            if (b0 == this.e && max == this.f) {
                if (elapsedRealtime - this.h >= i) {
                    ((u74) aa0Var.c).a.t1(new l74(2, new bjb(1, i), 1003));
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
        zlbVar.g(1);
        zlbVar.a.sendEmptyMessageDelayed(1, i);
    }
}
