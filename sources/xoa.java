// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xoa extends xp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ xoa(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    @Override // xp
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ypa ypaVar = (ypa) obj;
                df9 adapter = ypaVar.n.getAdapter();
                era eraVar = (era) viewGroup;
                yqa yqaVar = eraVar.L;
                if (adapter == yqaVar) {
                    if (yqaVar.d(i) == 2) {
                        return ypaVar.r.J;
                    }
                    return 1;
                }
                if (eraVar.D1(adapter) == -1) {
                    return 1;
                }
                ((bra) adapter).getClass();
                return 1;
            case 1:
                uhc uhcVar = (uhc) obj;
                rhc rhcVar = ((whc) viewGroup).h3;
                if (rhcVar == null) {
                    return uhcVar.J;
                }
                ggc G = rhcVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? uhcVar.J : i2;
            default:
                uhc uhcVar2 = (uhc) obj;
                rhc rhcVar2 = ((whc) viewGroup).h3;
                if (rhcVar2 == null) {
                    return uhcVar2.J;
                }
                ggc G2 = rhcVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? uhcVar2.J : i3;
        }
    }
}
