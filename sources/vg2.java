// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh2 b;

    public /* synthetic */ vg2(uh2 uh2Var, byte b) {
        this.a = b;
        this.b = uh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uh2 uh2Var = this.b;
        switch (b) {
            case 0:
                uh2Var.C0();
                break;
            default:
                uh2Var.getMessagesController().j3(0, uh2Var.Q, true);
                break;
        }
    }
}
