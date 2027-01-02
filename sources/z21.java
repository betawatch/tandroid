// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class z21 implements gt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c31 b;
    public final /* synthetic */ dt2 c;

    public /* synthetic */ z21(dt2 dt2Var, c31 c31Var, byte b) {
        this.a = b;
        this.c = dt2Var;
        this.b = c31Var;
    }

    @Override // gt3
    public final void a(eoa eoaVar, float f, float f2) {
        byte b = this.a;
        c31 c31Var = this.b;
        dt2 dt2Var = this.c;
        switch (b) {
            case 0:
                ((lx) dt2Var).accept(Float.valueOf(c31Var.getTranslationY()));
                break;
            default:
                ((r42) dt2Var).accept(Float.valueOf(c31Var.getTranslationY()));
                break;
        }
    }
}
