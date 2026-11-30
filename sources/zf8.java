// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg8 b;

    public /* synthetic */ zf8(bg8 bg8Var, byte b) {
        this.a = b;
        this.b = bg8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bg8 bg8Var = this.b;
        switch (b) {
            case 0:
                bg8Var.d.a(false);
                break;
            default:
                Runnable runnable = bg8Var.I;
                bg8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = bg8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
