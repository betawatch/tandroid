// default package

import android.os.Bundle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zs2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it2 b;

    public /* synthetic */ zs2(it2 it2Var, byte b) {
        this.a = b;
        this.b = it2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        it2 it2Var = this.b;
        switch (b) {
            case 0:
                it2Var.t1.d.i3.g1(1, it2Var.N1.b);
                it2Var.k1.a(false, true);
                it2Var.s0 = true;
                iz4 iz4Var = it2Var.w1;
                an.x1(iz4Var.r);
                iz4Var.r.clearFocus();
                break;
            case 1:
                it2Var.v1.d.i3.g1(1, it2Var.N1.b);
                it2Var.l1.a(false, true);
                it2Var.s0 = true;
                iz4 iz4Var2 = it2Var.x1;
                an.x1(iz4Var2.r);
                iz4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", it2Var.n1);
                it2Var.s1.presentFragment(new is2(bundle));
                it2Var.dismiss();
                break;
        }
    }
}
