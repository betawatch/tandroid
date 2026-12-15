// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xrb implements gua, qb4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bsb b;

    public /* synthetic */ xrb(bsb bsbVar, byte b) {
        this.a = b;
        this.b = bsbVar;
    }

    @Override // qb4
    public final void E(float f, int i) {
        byte b = this.a;
    }

    @Override // gua
    public final int b() {
        return this.b.b0;
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        byte b = this.a;
        bsb bsbVar = this.b;
        switch (b) {
            case 1:
                bsbVar.I0();
                break;
            case 2:
                bsbVar.I0();
                break;
            default:
                bsbVar.X.setAlpha(f);
                break;
        }
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
