// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xna extends lp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ xna(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    @Override // lp
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                xoa xoaVar = (xoa) obj;
                yd9 adapter = xoaVar.n.getAdapter();
                bqa bqaVar = (bqa) viewGroup;
                vpa vpaVar = bqaVar.L;
                if (adapter == vpaVar) {
                    if (vpaVar.d(i) == 2) {
                        return xoaVar.r.J;
                    }
                    return 1;
                }
                if (bqaVar.D1(adapter) == -1) {
                    return 1;
                }
                ((ypa) adapter).getClass();
                return 1;
            case 1:
                dhc dhcVar = (dhc) obj;
                ahc ahcVar = ((fhc) viewGroup).g3;
                if (ahcVar == null) {
                    return dhcVar.J;
                }
                rfc G = ahcVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? dhcVar.J : i2;
            default:
                dhc dhcVar2 = (dhc) obj;
                ahc ahcVar2 = ((fhc) viewGroup).g3;
                if (ahcVar2 == null) {
                    return dhcVar2.J;
                }
                rfc G2 = ahcVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? dhcVar2.J : i3;
        }
    }
}
