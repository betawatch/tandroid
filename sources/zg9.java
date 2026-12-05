// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah9 b;

    public /* synthetic */ zg9(ah9 ah9Var, byte b) {
        this.a = b;
        this.b = ah9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ah9 ah9Var = this.b;
        switch (b) {
            case 0:
                ch9 ch9Var = ah9Var.b.d;
                if (ch9Var != null) {
                    ch9Var.postRunnable(ch9Var.x);
                    break;
                }
                break;
            case 1:
                ch9 ch9Var2 = ah9Var.b.d;
                if (ch9Var2 != null) {
                    ch9Var2.postRunnable(ch9Var2.x);
                    break;
                }
                break;
            default:
                eh9 eh9Var = ah9Var.b;
                ch9 ch9Var3 = eh9Var.d;
                ch9Var3.getClass();
                ch9Var3.postRunnable(new bh9(ch9Var3, (byte) 1));
                eh9Var.d = null;
                break;
        }
    }
}
