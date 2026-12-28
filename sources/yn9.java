// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do9 b;

    public /* synthetic */ yn9(do9 do9Var, byte b) {
        this.a = b;
        this.b = do9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        do9 do9Var = this.b;
        switch (b) {
            case 0:
                ar9 ar9Var = do9Var.P2;
                if (ar9Var != null && do9Var.j2 != null) {
                    do9Var.Q2 = true;
                    ar9Var.b().a.m(false);
                    try {
                        do9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((np9) do9Var.j2).a(do9Var, do9Var.P2, true);
                    break;
                }
                break;
            case 1:
                do9Var.L();
                break;
            default:
                do9Var.Q();
                break;
        }
    }
}
