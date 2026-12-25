// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt8 b;

    public /* synthetic */ wt8(yt8 yt8Var, byte b) {
        this.a = b;
        this.b = yt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yt8 yt8Var = this.b;
        switch (b) {
            case 0:
                yt8Var.d.a(false);
                break;
            default:
                Runnable runnable = yt8Var.L;
                yt8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = yt8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
