// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x11 implements et3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a21 b;
    public final /* synthetic */ yt2 c;

    public /* synthetic */ x11(yt2 yt2Var, a21 a21Var, byte b) {
        this.a = b;
        this.c = yt2Var;
        this.b = a21Var;
    }

    @Override // et3
    public final void a(pta ptaVar, float f, float f2) {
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
