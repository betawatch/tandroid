// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class w21 implements zt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z21 b;
    public final /* synthetic */ uu2 c;

    public /* synthetic */ w21(uu2 uu2Var, z21 z21Var, byte b) {
        this.a = b;
        this.c = uu2Var;
        this.b = z21Var;
    }

    @Override // zt3
    public final void a(qsa qsaVar, float f, float f2) {
        byte b = this.a;
        z21 z21Var = this.b;
        uu2 uu2Var = this.c;
        switch (b) {
            case 0:
                ((gx) uu2Var).accept(Float.valueOf(z21Var.getTranslationY()));
                break;
            default:
                ((z52) uu2Var).accept(Float.valueOf(z21Var.getTranslationY()));
                break;
        }
    }
}
