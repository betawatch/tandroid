// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x31 implements ey3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a41 b;
    public final /* synthetic */ lx2 c;

    public /* synthetic */ x31(lx2 lx2Var, a41 a41Var, byte b) {
        this.a = b;
        this.c = lx2Var;
        this.b = a41Var;
    }

    @Override // ey3
    public final void a(j7b j7bVar, float f, float f2) {
        byte b = this.a;
        a41 a41Var = this.b;
        lx2 lx2Var = this.c;
        switch (b) {
            case 0:
                ((fx) lx2Var).accept(Float.valueOf(a41Var.getTranslationY()));
                break;
            default:
                ((r72) lx2Var).accept(Float.valueOf(a41Var.getTranslationY()));
                break;
        }
    }
}
