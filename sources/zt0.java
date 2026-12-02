// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu0 b;
    public final /* synthetic */ long c;

    public /* synthetic */ zt0(iu0 iu0Var, long j, byte b) {
        this.a = b;
        this.b = iu0Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 1;
                final iu0 iu0Var = this.b;
                final long j = this.c;
                ol.d3(new Runnable() { // from class: bu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        TLObject tLObject2 = tLObject;
                        iu0 iu0Var2 = iu0Var;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = iu0Var2.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j2), null);
                                }
                                iu0Var2.d.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                es7.f(iu0Var2.a).k(es7.D3, Long.valueOf(j2));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = iu0Var2.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j2), null);
                                }
                                iu0Var2.b.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                es7.f(iu0Var2.a).k(es7.D3, Long.valueOf(j2));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final iu0 iu0Var2 = this.b;
                final long j2 = this.c;
                ol.d3(new Runnable() { // from class: bu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j22 = j2;
                        TLObject tLObject2 = tLObject;
                        iu0 iu0Var22 = iu0Var2;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = iu0Var22.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j22), null);
                                }
                                iu0Var22.d.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                es7.f(iu0Var22.a).k(es7.D3, Long.valueOf(j22));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = iu0Var22.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j22), null);
                                }
                                iu0Var22.b.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                es7.f(iu0Var22.a).k(es7.D3, Long.valueOf(j22));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
