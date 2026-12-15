// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xma extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ wna d;

    public /* synthetic */ xma(wna wnaVar, byte b) {
        this.c = b;
        this.d = wnaVar;
    }

    @Override // yp
    public final int i(int i) {
        byte b = this.c;
        wna wnaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return wnaVar.y1.J;
                }
                return 1;
            case 1:
                tna tnaVar = wnaVar.D1;
                return (i == tnaVar.x || i == tnaVar.y || i == tnaVar.E || i == tnaVar.G || tnaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return wnaVar.z1.J;
                }
                return 1;
        }
    }
}
