// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class v51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b51 b;

    public /* synthetic */ v51(b51 b51Var, byte b) {
        this.a = b;
        this.b = b51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b51 b51Var = this.b;
        switch (b) {
            case 0:
                b51Var.performHapticFeedback(3, 2);
                break;
            default:
                b51Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
