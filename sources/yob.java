// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yob implements pra, sa4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cpb b;

    public /* synthetic */ yob(cpb cpbVar, byte b) {
        this.a = b;
        this.b = cpbVar;
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        byte b = this.a;
        cpb cpbVar = this.b;
        switch (b) {
            case 1:
                cpbVar.H0();
                break;
            case 2:
                cpbVar.H0();
                break;
            default:
                cpbVar.X.setAlpha(f);
                break;
        }
    }

    @Override // sa4
    public final void J(float f, int i) {
        byte b = this.a;
    }

    @Override // pra
    public final int c() {
        return this.b.b0;
    }

    private final void a(float f, int i) {
    }

    private final void b(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
