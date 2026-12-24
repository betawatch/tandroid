// default package

import android.os.Bundle;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr2 b;

    public /* synthetic */ wq2(gr2 gr2Var, byte b) {
        this.a = b;
        this.b = gr2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                gr2Var.q1.d.f3.g1(1, gr2Var.K1.b);
                gr2Var.h1.a(false, true);
                gr2Var.p0 = true;
                ou4 ou4Var = gr2Var.t1;
                bm.x1(ou4Var.r);
                ou4Var.r.clearFocus();
                break;
            case 1:
                gr2Var.s1.d.f3.g1(1, gr2Var.K1.b);
                gr2Var.i1.a(false, true);
                gr2Var.p0 = true;
                ou4 ou4Var2 = gr2Var.u1;
                bm.x1(ou4Var2.r);
                ou4Var2.r.clearFocus();
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", gr2Var.k1);
                gr2Var.p1.presentFragment(new gq2(bundle));
                gr2Var.dismiss();
                break;
        }
    }
}
