// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ym1(bw1 bw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.U9(j2, j);
                break;
            default:
                bw1Var.s9(j2, j);
                break;
        }
    }
}
