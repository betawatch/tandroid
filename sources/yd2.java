// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le2 b;

    public /* synthetic */ yd2(le2 le2Var, byte b) {
        this.a = b;
        this.b = le2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        le2 le2Var = this.b;
        switch (b) {
            case 0:
                df dfVar = le2Var.r;
                if (dfVar != null) {
                    dfVar.setOnCancelListener(new tu0(le2Var, (byte) 7));
                    le2Var.showDialog(le2Var.r);
                    break;
                }
                break;
            case 1:
                le2Var.getMessagesController().j3(0, le2Var.I, true);
                break;
            default:
                le2Var.getMessagesController().j3(0, le2Var.I, true);
                break;
        }
    }
}
