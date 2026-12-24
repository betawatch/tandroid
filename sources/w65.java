// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w65 implements mz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z65 b;

    public /* synthetic */ w65(z65 z65Var, byte b) {
        this.a = b;
        this.b = z65Var;
    }

    @Override // mz3
    public final void a(g9b g9bVar, float f, float f2) {
        byte b = this.a;
        z65 z65Var = this.b;
        switch (b) {
            case 0:
                z65Var.b(f / 1000.0f);
                break;
            default:
                z65Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
