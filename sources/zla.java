// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zla extends xo {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ zla(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    @Override // xo
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                zma zmaVar = (zma) obj;
                bc9 adapter = zmaVar.n.getAdapter();
                eoa eoaVar = (eoa) viewGroup;
                yna ynaVar = eoaVar.L;
                if (adapter == ynaVar) {
                    if (ynaVar.d(i) == 2) {
                        return zmaVar.r.J;
                    }
                    return 1;
                }
                if (eoaVar.y1(adapter) == -1) {
                    return 1;
                }
                ((boa) adapter).getClass();
                return 1;
            case 1:
                rec recVar = (rec) obj;
                oec oecVar = ((tec) viewGroup).g3;
                if (oecVar == null) {
                    return recVar.J;
                }
                fdc G = oecVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? recVar.J : i2;
            default:
                rec recVar2 = (rec) obj;
                oec oecVar2 = ((tec) viewGroup).g3;
                if (oecVar2 == null) {
                    return recVar2.J;
                }
                fdc G2 = oecVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? recVar2.J : i3;
        }
    }
}
