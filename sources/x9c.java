// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x9c implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gac b;

    public /* synthetic */ x9c(gac gacVar, byte b) {
        this.a = b;
        this.b = gacVar;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        gac gacVar = this.b;
        switch (b) {
            case 0:
                gacVar.finishFragment();
                break;
            case 1:
                gacVar.F0();
                gacVar.finishFragment();
                break;
            case 2:
                gacVar.S = "";
                gacVar.I0(false);
                break;
            case 3:
                gacVar.m0();
                break;
            default:
                gacVar.s0();
                break;
        }
    }
}
