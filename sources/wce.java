// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wce implements isa, kc4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ade b;

    public /* synthetic */ wce(ade adeVar, byte b) {
        this.a = b;
        this.b = adeVar;
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        byte b = this.a;
        ade adeVar = this.b;
        switch (b) {
            case 1:
                adeVar.P0();
                break;
            case 2:
                adeVar.P0();
                break;
            default:
                adeVar.a0.setAlpha(f);
                break;
        }
    }

    @Override // kc4
    public final void a0(float f, int i) {
        byte b = this.a;
    }

    @Override // isa
    public final int b() {
        return this.b.e0;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
