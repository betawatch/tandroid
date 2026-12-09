// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am8 b;

    public /* synthetic */ yl8(am8 am8Var, byte b) {
        this.a = b;
        this.b = am8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        am8 am8Var = this.b;
        switch (b) {
            case 0:
                am8Var.d.a(false);
                break;
            default:
                Runnable runnable = am8Var.I;
                am8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = am8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
