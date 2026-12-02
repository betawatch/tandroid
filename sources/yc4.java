// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
