// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class wv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw0 b;
    public final /* synthetic */ long c;

    public /* synthetic */ wv0(fw0 fw0Var, long j, byte b) {
        this.a = b;
        this.b = fw0Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 1;
                final fw0 fw0Var = this.b;
                final long j = this.c;
                cn.g3(new Runnable() { // from class: yv0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        TLObject tLObject2 = tLObject;
                        fw0 fw0Var2 = fw0Var;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = fw0Var2.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j2), null);
                                }
                                fw0Var2.d.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                v28.f(fw0Var2.a).k(v28.I3, Long.valueOf(j2));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = fw0Var2.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j2), null);
                                }
                                fw0Var2.b.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                v28.f(fw0Var2.a).k(v28.I3, Long.valueOf(j2));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final fw0 fw0Var2 = this.b;
                final long j2 = this.c;
                cn.g3(new Runnable() { // from class: yv0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j22 = j2;
                        TLObject tLObject2 = tLObject;
                        fw0 fw0Var22 = fw0Var2;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = fw0Var22.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j22), null);
                                }
                                fw0Var22.d.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                v28.f(fw0Var22.a).k(v28.I3, Long.valueOf(j22));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = fw0Var22.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j22), null);
                                }
                                fw0Var22.b.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                v28.f(fw0Var22.a).k(v28.I3, Long.valueOf(j22));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
