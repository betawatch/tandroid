// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wgb implements ag4, g3b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wib b;

    public /* synthetic */ wgb(wib wibVar, byte b) {
        this.a = b;
        this.b = wibVar;
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        byte b = this.a;
        wib wibVar = this.b;
        switch (b) {
            case 0:
                wibVar.A1();
                break;
            case 1:
                wibVar.A1();
                break;
            default:
                wibVar.a0.setAlpha(f);
                break;
        }
    }

    @Override // g3b
    public final int b() {
        return this.b.e0;
    }

    @Override // ag4
    public final void e0(float f, int i) {
        byte b = this.a;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
