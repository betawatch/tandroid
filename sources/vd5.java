// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vd5 implements Runnable {
    public final /* synthetic */ jg5 a;

    public vd5(jg5 jg5Var) {
        this.a = jg5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jg5 jg5Var = this.a;
        xxa xxaVar = jg5Var.J1;
        qf5 qf5Var = jg5Var.K1;
        if (qf5Var == null || jg5Var.I) {
            return;
        }
        ze2 ze2Var = jg5Var.P2;
        int i = ze2Var != null ? ze2Var.b.schedule_date : jg5Var.Y3;
        if (i != 0) {
            int currentTime = i - ConnectionsManager.getInstance(jg5Var.j1.a).getCurrentTime();
            if (currentTime >= 86400) {
                qf5Var.l(wi6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
            } else {
                qf5Var.l(bm.k0(Math.abs(currentTime)), false);
                if (currentTime < 0 && xxaVar.getTag() == null) {
                    xxaVar.setTag(1);
                    xxaVar.l(wi6.M0(2131742914, null), false);
                }
            }
            jg5Var.L1.l(wi6.W(3, i, true), false);
            bm.h3(jg5Var.k4, 1000L);
        }
    }
}
