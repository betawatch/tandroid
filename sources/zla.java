// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
                cc9 adapter = zmaVar.n.getAdapter();
                foa foaVar = (foa) viewGroup;
                zna znaVar = foaVar.L;
                if (adapter == znaVar) {
                    if (znaVar.d(i) == 2) {
                        return zmaVar.r.J;
                    }
                    return 1;
                }
                if (foaVar.y1(adapter) == -1) {
                    return 1;
                }
                ((coa) adapter).getClass();
                return 1;
            case 1:
                tec tecVar = (tec) obj;
                qec qecVar = ((vec) viewGroup).g3;
                if (qecVar == null) {
                    return tecVar.J;
                }
                hdc G = qecVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? tecVar.J : i2;
            default:
                tec tecVar2 = (tec) obj;
                qec qecVar2 = ((vec) viewGroup).g3;
                if (qecVar2 == null) {
                    return tecVar2.J;
                }
                hdc G2 = qecVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? tecVar2.J : i3;
        }
    }
}
