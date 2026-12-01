// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x95 implements Runnable {
    public final /* synthetic */ jc5 a;

    public x95(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jc5 jc5Var = this.a;
        dra draVar = jc5Var.J1;
        rb5 rb5Var = jc5Var.K1;
        if (rb5Var == null || jc5Var.I) {
            return;
        }
        yd2 yd2Var = jc5Var.P2;
        int i = yd2Var != null ? yd2Var.b.schedule_date : jc5Var.Y3;
        if (i != 0) {
            int currentTime = i - ConnectionsManager.getInstance(jc5Var.j1.a).getCurrentTime();
            if (currentTime >= 86400) {
                rb5Var.l(ve6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
            } else {
                rb5Var.l(gl.k0(Math.abs(currentTime)), false);
                if (currentTime < 0 && draVar.getTag() == null) {
                    draVar.setTag(1);
                    draVar.l(ve6.M0(2131743085, null), false);
                }
            }
            jc5Var.L1.l(ve6.W(3, i, true), false);
            gl.e3(jc5Var.k4, 1000L);
        }
    }
}
