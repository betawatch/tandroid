// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vhb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ q90 e;

    public vhb(q90 q90Var, int i) {
        this.e = q90Var;
        this.a = i;
    }

    public final void a() {
        q90 q90Var = this.e;
        ukb ukbVar = (ukb) q90Var.f;
        d74 d74Var = (d74) q90Var.a;
        int v0 = d74Var.v0();
        if (!d74Var.s() || d74Var.h() == 1 || d74Var.h() == 4 || v0 == 0 || v0 == 1) {
            if (this.c) {
                ukbVar.g(4);
            }
            this.c = false;
            return;
        }
        ((skb) q90Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == v0) {
            if (elapsedRealtime - this.d >= i) {
                ((y64) q90Var.c).a.t1(new p64(2, new whb(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = elapsedRealtime;
        this.b = v0;
        ukbVar.g(4);
        ukbVar.a.sendEmptyMessageDelayed(4, i);
    }
}
