// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wvb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ kb0 e;

    public wvb(kb0 kb0Var, int i) {
        this.e = kb0Var;
        this.a = i;
    }

    public final void a() {
        kb0 kb0Var = this.e;
        fzb fzbVar = (fzb) kb0Var.f;
        vc4 vc4Var = (vc4) kb0Var.a;
        int v0 = vc4Var.v0();
        if (!vc4Var.s() || vc4Var.h() == 1 || vc4Var.h() == 4 || v0 == 0 || v0 == 1) {
            if (this.c) {
                fzbVar.i(4);
            }
            this.c = false;
            return;
        }
        ((dzb) kb0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == v0) {
            if (elapsedRealtime - this.d >= i) {
                ((pc4) kb0Var.c).a.w1(new dc4(2, new xvb(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = elapsedRealtime;
        this.b = v0;
        fzbVar.i(4);
        fzbVar.k(4, i);
    }
}
