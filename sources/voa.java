// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class voa extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ tpa d;

    public /* synthetic */ voa(tpa tpaVar, byte b) {
        this.c = b;
        this.d = tpaVar;
    }

    @Override // yp
    public final int i(int i) {
        byte b = this.c;
        tpa tpaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return tpaVar.y1.J;
                }
                return 1;
            case 1:
                qpa qpaVar = tpaVar.D1;
                return (i == qpaVar.x || i == qpaVar.y || i == qpaVar.E || i == qpaVar.G || qpaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return tpaVar.z1.J;
                }
                return 1;
        }
    }
}
