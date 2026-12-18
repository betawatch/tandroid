// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl1 b;

    public /* synthetic */ zk1(rl1 rl1Var, byte b) {
        this.a = b;
        this.b = rl1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final rl1 rl1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.Updates) {
                        cm.f3(new vk1(rl1Var, (byte) 3));
                        ep7.s1(rl1Var.r0).Z3((TLRPC.Updates) tLObject, false);
                        break;
                    }
                } else {
                    cm.f3(new cl1(tL_error, (byte) 0));
                    break;
                }
                break;
            case 1:
                cm.f3(new Runnable() { // from class: dl1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        rl1 rl1Var2 = rl1Var;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    rl1Var2.o1 = njb.n0(tL_payments_starsRevenueStats.top_hours_graph, on6.M0(2131748077, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    rl1Var2.p1 = njb.n0(statsGraph, on6.M0(2131748076, null), 2, false);
                                    ajb ajbVar = rl1Var2.o1;
                                    if (ajbVar != null) {
                                        ajbVar.n = true;
                                    }
                                    rl1Var2.j1 = tL_payments_starsRevenueStats.usd_rate;
                                    rl1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    rl1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(i83.h).withEndAction(new vk1(rl1Var2, (byte) 5)).start();
                                    rl1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    rl1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cm.f3(new Runnable() { // from class: dl1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        rl1 rl1Var2 = rl1Var;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    rl1Var2.o1 = njb.n0(tL_payments_starsRevenueStats.top_hours_graph, on6.M0(2131748077, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    rl1Var2.p1 = njb.n0(statsGraph, on6.M0(2131748076, null), 2, false);
                                    ajb ajbVar = rl1Var2.o1;
                                    if (ajbVar != null) {
                                        ajbVar.n = true;
                                    }
                                    rl1Var2.j1 = tL_payments_starsRevenueStats.usd_rate;
                                    rl1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    rl1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(i83.h).withEndAction(new vk1(rl1Var2, (byte) 5)).start();
                                    rl1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    rl1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
