// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v75 implements Runnable {
    public final /* synthetic */ ha5 a;

    public v75(ha5 ha5Var) {
        this.a = ha5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ha5 ha5Var = this.a;
        qoa qoaVar = ha5Var.N1;
        p95 p95Var = ha5Var.O1;
        if (p95Var == null || ha5Var.J) {
            return;
        }
        dd2 dd2Var = ha5Var.T2;
        int i = dd2Var != null ? dd2Var.b.schedule_date : ha5Var.c4;
        if (i != 0) {
            int currentTime = i - ConnectionsManager.getInstance(ha5Var.n1.a).getCurrentTime();
            if (currentTime >= 86400) {
                p95Var.l(sc6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
            } else {
                p95Var.l(gl.k0(Math.abs(currentTime)), false);
                if (currentTime < 0 && qoaVar.getTag() == null) {
                    qoaVar.setTag(1);
                    qoaVar.l(sc6.M0(2131743085, null), false);
                }
            }
            ha5Var.P1.l(sc6.W(3, i, true), false);
            gl.e3(ha5Var.o4, 1000L);
        }
    }
}
