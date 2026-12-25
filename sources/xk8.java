// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class xk8 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm8 b;

    public /* synthetic */ xk8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                jm8Var.getClass();
                jm8Var.o3 = ((Long) obj).longValue();
                dl8 dl8Var = jm8Var.F1;
                if (dl8Var != null) {
                    dl8Var.R(true);
                    jm8Var.F1.R2();
                }
                jm8Var.b0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    jm8Var.m3 = tL_premium_boostsStatus;
                    cq7.w1(jm8Var.g2).I0().b(jm8Var.f1, tL_premium_boostsStatus, new fe5(jm8Var, tL_premium_boostsStatus, (byte) 23));
                    break;
                } else {
                    nvb nvbVar = jm8Var.n0;
                    if (nvbVar != null) {
                        nvbVar.n1 = false;
                        nvbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
