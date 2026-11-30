// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class xb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc4 b;

    public /* synthetic */ xb4(cc4 cc4Var, byte b) {
        this.a = b;
        this.b = cc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cc4 cc4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = cc4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = cc4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
