// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z68 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m88 b;

    public /* synthetic */ z68(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                m88Var.getClass();
                m88Var.u3 = ((Long) obj).longValue();
                f78 f78Var = m88Var.L1;
                if (f78Var != null) {
                    f78Var.P(true);
                    m88Var.L1.K2();
                }
                m88Var.h0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    m88Var.s3 = tL_premium_boostsStatus;
                    ce7.s1(m88Var.m2).G0().b(m88Var.l1, tL_premium_boostsStatus, new s45(m88Var, tL_premium_boostsStatus, (byte) 18));
                    break;
                } else {
                    cfb cfbVar = m88Var.t0;
                    if (cfbVar != null) {
                        cfbVar.k1 = false;
                        cfbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
