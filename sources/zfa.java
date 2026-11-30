// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zfa extends yo {
    public final /* synthetic */ byte c;
    public final /* synthetic */ xga d;

    public /* synthetic */ zfa(xga xgaVar, byte b) {
        this.c = b;
        this.d = xgaVar;
    }

    @Override // yo
    public final int i(int i) {
        byte b = this.c;
        xga xgaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return xgaVar.C1.J;
                }
                return 1;
            case 1:
                uga ugaVar = xgaVar.H1;
                return (i == ugaVar.x || i == ugaVar.y || i == ugaVar.E || i == ugaVar.G || ugaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return xgaVar.D1.J;
                }
                return 1;
        }
    }
}
