// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ xo2(dp2 dp2Var, long j, byte b) {
        this.a = b;
        this.b = dp2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        dp2 dp2Var = this.b;
        switch (b) {
            case 0:
                dp2Var.a0(j);
                break;
            default:
                dp2Var.presentFragment(zv1.ha(j));
                break;
        }
    }
}
