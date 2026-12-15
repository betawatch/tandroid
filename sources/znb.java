// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class znb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ za0 e;

    public znb(za0 za0Var, int i) {
        this.e = za0Var;
        this.a = i;
    }

    public final void a() {
        za0 za0Var = this.e;
        yqb yqbVar = (yqb) za0Var.f;
        q94 q94Var = (q94) za0Var.a;
        int v0 = q94Var.v0();
        if (!q94Var.s() || q94Var.h() == 1 || q94Var.h() == 4 || v0 == 0 || v0 == 1) {
            if (this.c) {
                yqbVar.g(4);
            }
            this.c = false;
            return;
        }
        ((wqb) za0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == v0) {
            if (elapsedRealtime - this.d >= i) {
                ((l94) za0Var.c).a.t1(new c94(2, new aob(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = elapsedRealtime;
        this.b = v0;
        yqbVar.g(4);
        yqbVar.a.sendEmptyMessageDelayed(4, i);
    }
}
