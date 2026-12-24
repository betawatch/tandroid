// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class x41 implements mz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a51 b;
    public final /* synthetic */ oy2 c;

    public /* synthetic */ x41(oy2 oy2Var, a51 a51Var, byte b) {
        this.a = b;
        this.c = oy2Var;
        this.b = a51Var;
    }

    @Override // mz3
    public final void a(g9b g9bVar, float f, float f2) {
        byte b = this.a;
        a51 a51Var = this.b;
        oy2 oy2Var = this.c;
        switch (b) {
            case 0:
                ((gy) oy2Var).accept(Float.valueOf(a51Var.getTranslationY()));
                break;
            default:
                ((o82) oy2Var).accept(Float.valueOf(a51Var.getTranslationY()));
                break;
        }
    }
}
