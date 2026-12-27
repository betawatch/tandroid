// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ke2 b;

    public /* synthetic */ xd2(ke2 ke2Var, byte b) {
        this.a = b;
        this.b = ke2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ke2 ke2Var = this.b;
        switch (b) {
            case 0:
                df dfVar = ke2Var.r;
                if (dfVar != null) {
                    dfVar.setOnCancelListener(new tu0(ke2Var, (byte) 7));
                    ke2Var.showDialog(ke2Var.r);
                    break;
                }
                break;
            case 1:
                ke2Var.getMessagesController().j3(0, ke2Var.I, true);
                break;
            default:
                ke2Var.getMessagesController().j3(0, ke2Var.I, true);
                break;
        }
    }
}
