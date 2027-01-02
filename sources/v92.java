// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ba2 b;

    public /* synthetic */ v92(ba2 ba2Var, byte b) {
        this.a = b;
        this.b = ba2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ba2 ba2Var = this.b;
        switch (b) {
            case 0:
                ba2Var.getMessagesController().h3(0, ba2Var.I, true);
                break;
            case 1:
                ba2Var.getMessagesController().h3(0, ba2Var.I, true);
                break;
            default:
                bf bfVar = ba2Var.r;
                if (bfVar != null) {
                    bfVar.setOnCancelListener(new ht0(ba2Var, (byte) 7));
                    ba2Var.showDialog(ba2Var.r);
                    break;
                }
                break;
        }
    }
}
