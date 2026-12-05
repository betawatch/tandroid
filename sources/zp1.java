// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ bw1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zp1(int i, bw1 bw1Var, boolean z) {
        this.b = i;
        this.c = bw1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        bw1 bw1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                bw1Var.hd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    bw1Var.ja();
                    bw1Var.Dc();
                }
                xq2.f(c41.b0(bw1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zp1(bw1 bw1Var, boolean z, int i) {
        this.c = bw1Var;
        this.d = z;
        this.b = i;
    }
}
