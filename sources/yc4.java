// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class yc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd4 b;

    public /* synthetic */ yc4(dd4 dd4Var, byte b) {
        this.a = b;
        this.b = dd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dd4 dd4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = dd4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = dd4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
