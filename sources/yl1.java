// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yl1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm1 b;

    public /* synthetic */ yl1(pm1 pm1Var, byte b) {
        this.a = b;
        this.b = pm1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final pm1 pm1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.Updates) {
                        cn.g3(new ul1(pm1Var, (byte) 3));
                        pq7.v1(pm1Var.r0).d4((TLRPC.Updates) tLObject, false);
                        break;
                    }
                } else {
                    cn.g3(new am1(tL_error, (byte) 0));
                    break;
                }
                break;
            case 1:
                cn.g3(new Runnable() { // from class: bm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        pm1 pm1Var2 = pm1Var;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    pm1Var2.o1 = llb.n0(tL_payments_starsRevenueStats.top_hours_graph, xo6.M0(2131748033, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    pm1Var2.p1 = llb.n0(statsGraph, xo6.M0(2131748032, null), 2, false);
                                    ykb ykbVar = pm1Var2.o1;
                                    if (ykbVar != null) {
                                        ykbVar.n = true;
                                    }
                                    pm1Var2.j1 = tL_payments_starsRevenueStats.usd_rate;
                                    pm1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    pm1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(m93.h).withEndAction(new ul1(pm1Var2, (byte) 5)).start();
                                    pm1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    pm1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: bm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        pm1 pm1Var2 = pm1Var;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    pm1Var2.o1 = llb.n0(tL_payments_starsRevenueStats.top_hours_graph, xo6.M0(2131748033, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    pm1Var2.p1 = llb.n0(statsGraph, xo6.M0(2131748032, null), 2, false);
                                    ykb ykbVar = pm1Var2.o1;
                                    if (ykbVar != null) {
                                        ykbVar.n = true;
                                    }
                                    pm1Var2.j1 = tL_payments_starsRevenueStats.usd_rate;
                                    pm1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    pm1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(m93.h).withEndAction(new ul1(pm1Var2, (byte) 5)).start();
                                    pm1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    pm1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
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
