// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z98 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb8 b;

    public /* synthetic */ z98(nb8 nb8Var, byte b) {
        this.a = b;
        this.b = nb8Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        nb8 nb8Var = this.b;
        switch (b) {
            case 0:
                nb8Var.getClass();
                nb8Var.E3 = ((Long) obj).longValue();
                fa8 fa8Var = nb8Var.V1;
                if (fa8Var != null) {
                    fa8Var.Q(true);
                    nb8Var.V1.J2();
                }
                nb8Var.j0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    nb8Var.C3 = tL_premium_boostsStatus;
                    yg7.s1(nb8Var.w2).G0().b(nb8Var.v1, tL_premium_boostsStatus, new t65(nb8Var, tL_premium_boostsStatus, (byte) 19));
                    break;
                } else {
                    gib gibVar = nb8Var.D0;
                    if (gibVar != null) {
                        gibVar.k1 = false;
                        gibVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
