// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xl8 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn8 b;

    public /* synthetic */ xl8(jn8 jn8Var, byte b) {
        this.a = b;
        this.b = jn8Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                jn8Var.getClass();
                jn8Var.o3 = ((Long) obj).longValue();
                dm8 dm8Var = jn8Var.F1;
                if (dm8Var != null) {
                    dm8Var.R(true);
                    jn8Var.F1.Q2();
                }
                jn8Var.b0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    jn8Var.m3 = tL_premium_boostsStatus;
                    pq7.v1(jn8Var.g2).H0().b(jn8Var.f1, tL_premium_boostsStatus, new je5(jn8Var, tL_premium_boostsStatus, (byte) 24));
                    break;
                } else {
                    lwb lwbVar = jn8Var.n0;
                    if (lwbVar != null) {
                        lwbVar.n1 = false;
                        lwbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
