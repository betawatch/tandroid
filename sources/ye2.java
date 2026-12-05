// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ye2(gf2 gf2Var, long j, byte b) {
        this.a = b;
        this.b = gf2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gf2 gf2Var = this.b;
        switch (b) {
            case 0:
                gf2Var.n = j;
                gf2Var.r = true;
                gf2Var.d0();
                break;
            default:
                gf2Var.i0(j);
                break;
        }
    }
}
