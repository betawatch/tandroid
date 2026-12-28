// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc2 b;

    public /* synthetic */ xb2(dc2 dc2Var, byte b) {
        this.a = b;
        this.b = dc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dc2 dc2Var = this.b;
        switch (b) {
            case 0:
                dc2Var.getMessagesController().j3(0, dc2Var.I, true);
                break;
            case 1:
                dc2Var.getMessagesController().j3(0, dc2Var.I, true);
                break;
            default:
                ze zeVar = dc2Var.r;
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new vt0(dc2Var, (byte) 7));
                    dc2Var.showDialog(dc2Var.r);
                    break;
                }
                break;
        }
    }
}
