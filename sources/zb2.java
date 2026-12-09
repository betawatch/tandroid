// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc2 b;

    public /* synthetic */ zb2(mc2 mc2Var, byte b) {
        this.a = b;
        this.b = mc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mc2 mc2Var = this.b;
        switch (b) {
            case 0:
                de deVar = mc2Var.r;
                if (deVar != null) {
                    deVar.setOnCancelListener(new lt0(mc2Var, (byte) 7));
                    mc2Var.showDialog(mc2Var.r);
                    break;
                }
                break;
            case 1:
                mc2Var.getMessagesController().e3(0, mc2Var.F, true);
                break;
            default:
                mc2Var.getMessagesController().e3(0, mc2Var.F, true);
                break;
        }
    }
}
