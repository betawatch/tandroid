// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ys2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht2 b;

    public /* synthetic */ ys2(ht2 ht2Var, byte b) {
        this.a = b;
        this.b = ht2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ht2 ht2Var = this.b;
        switch (b) {
            case 0:
                ht2Var.t1.d.i3.g1(1, ht2Var.N1.b);
                ht2Var.k1.a(false, true);
                ht2Var.s0 = true;
                hz4 hz4Var = ht2Var.w1;
                an.x1(hz4Var.r);
                hz4Var.r.clearFocus();
                break;
            case 1:
                ht2Var.v1.d.i3.g1(1, ht2Var.N1.b);
                ht2Var.l1.a(false, true);
                ht2Var.s0 = true;
                hz4 hz4Var2 = ht2Var.x1;
                an.x1(hz4Var2.r);
                hz4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", ht2Var.n1);
                ht2Var.s1.presentFragment(new hs2(bundle));
                ht2Var.dismiss();
                break;
        }
    }
}
