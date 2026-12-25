// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zwb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ kc0 e;

    public zwb(kc0 kc0Var, int i) {
        this.e = kc0Var;
        this.a = i;
    }

    public final void a() {
        kc0 kc0Var = this.e;
        a0c a0cVar = (a0c) kc0Var.f;
        yd4 yd4Var = (yd4) kc0Var.a;
        int v0 = yd4Var.v0();
        if (!yd4Var.s() || yd4Var.h() == 1 || yd4Var.h() == 4 || v0 == 0 || v0 == 1) {
            if (this.c) {
                a0cVar.i(4);
            }
            this.c = false;
            return;
        }
        ((yzb) kc0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == v0) {
            if (elapsedRealtime - this.d >= i) {
                ((sd4) kc0Var.c).a.w1(new hd4(2, new axb(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = elapsedRealtime;
        this.b = v0;
        a0cVar.i(4);
        a0cVar.k(4, i);
    }
}
