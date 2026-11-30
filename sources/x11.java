// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class x11 implements at3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a21 b;
    public final /* synthetic */ yt2 c;

    public /* synthetic */ x11(yt2 yt2Var, a21 a21Var, byte b) {
        this.a = b;
        this.c = yt2Var;
        this.b = a21Var;
    }

    @Override // at3
    public final void a(hsa hsaVar, float f, float f2) {
        byte b = this.a;
        a21 a21Var = this.b;
        yt2 yt2Var = this.c;
        switch (b) {
            case 0:
                ((gw) yt2Var).accept(Float.valueOf(a21Var.getTranslationY()));
                break;
            default:
                ((d52) yt2Var).accept(Float.valueOf(a21Var.getTranslationY()));
                break;
        }
    }
}
