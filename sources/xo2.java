// default package

import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xo2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hp2 b;

    public /* synthetic */ xo2(hp2 hp2Var, byte b) {
        this.a = b;
        this.b = hp2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hp2 hp2Var = this.b;
        switch (b) {
            case 0:
                hp2Var.u1.d.f3.g1(1, hp2Var.O1.b);
                hp2Var.l1.a(false, true);
                hp2Var.r0 = true;
                tr4 tr4Var = hp2Var.x1;
                hl.u1(tr4Var.r);
                tr4Var.r.clearFocus();
                break;
            case 1:
                hp2Var.w1.d.f3.g1(1, hp2Var.O1.b);
                hp2Var.m1.a(false, true);
                hp2Var.r0 = true;
                tr4 tr4Var2 = hp2Var.y1;
                hl.u1(tr4Var2.r);
                tr4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", hp2Var.o1);
                hp2Var.t1.presentFragment(new ho2(bundle));
                hp2Var.dismiss();
                break;
        }
    }
}
