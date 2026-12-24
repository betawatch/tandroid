// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw0 b;
    public final /* synthetic */ long c;

    public /* synthetic */ xv0(gw0 gw0Var, long j, byte b) {
        this.a = b;
        this.b = gw0Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 1;
                final gw0 gw0Var = this.b;
                final long j = this.c;
                cn.g3(new Runnable() { // from class: zv0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        TLObject tLObject2 = tLObject;
                        gw0 gw0Var2 = gw0Var;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = gw0Var2.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j2), null);
                                }
                                gw0Var2.d.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                j38.f(gw0Var2.a).k(j38.I3, Long.valueOf(j2));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = gw0Var2.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j2), null);
                                }
                                gw0Var2.b.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                j38.f(gw0Var2.a).k(j38.I3, Long.valueOf(j2));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final gw0 gw0Var2 = this.b;
                final long j2 = this.c;
                cn.g3(new Runnable() { // from class: zv0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j22 = j2;
                        TLObject tLObject2 = tLObject;
                        gw0 gw0Var22 = gw0Var2;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = gw0Var22.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j22), null);
                                }
                                gw0Var22.d.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                j38.f(gw0Var22.a).k(j38.I3, Long.valueOf(j22));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = gw0Var22.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j22), null);
                                }
                                gw0Var22.b.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                j38.f(gw0Var22.a).k(j38.I3, Long.valueOf(j22));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
