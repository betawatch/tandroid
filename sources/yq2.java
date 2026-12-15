// default package

import android.os.Bundle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ir2 b;

    public /* synthetic */ yq2(ir2 ir2Var, byte b) {
        this.a = b;
        this.b = ir2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                ir2Var.q1.d.g3.g1(1, ir2Var.K1.b);
                ir2Var.h1.a(false, true);
                ir2Var.p0 = true;
                pu4 pu4Var = ir2Var.t1;
                bm.w1(pu4Var.r);
                pu4Var.r.clearFocus();
                break;
            case 1:
                ir2Var.s1.d.g3.g1(1, ir2Var.K1.b);
                ir2Var.i1.a(false, true);
                ir2Var.p0 = true;
                pu4 pu4Var2 = ir2Var.u1;
                bm.w1(pu4Var2.r);
                pu4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", ir2Var.k1);
                ir2Var.p1.presentFragment(new iq2(bundle));
                ir2Var.dismiss();
                break;
        }
    }
}
