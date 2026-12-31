// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class zu6 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw6 b;
    public final /* synthetic */ rzc c;

    public /* synthetic */ zu6(cw6 cw6Var, rzc rzcVar, byte b) {
        this.a = b;
        this.b = cw6Var;
        this.c = rzcVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        rzc rzcVar = this.c;
        cw6 cw6Var = this.b;
        switch (b) {
            case 0:
                cw6Var.j1(rzcVar.id, false);
                break;
            default:
                cw6Var.i1(rzcVar.id, false);
                break;
        }
    }
}
