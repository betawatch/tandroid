// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec2 b;

    public /* synthetic */ yb2(ec2 ec2Var, byte b) {
        this.a = b;
        this.b = ec2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ec2 ec2Var = this.b;
        switch (b) {
            case 0:
                ec2Var.getMessagesController().h3(0, ec2Var.I, true);
                break;
            case 1:
                ec2Var.getMessagesController().h3(0, ec2Var.I, true);
                break;
            default:
                ze zeVar = ec2Var.r;
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new vt0(ec2Var, (byte) 7));
                    ec2Var.showDialog(ec2Var.r);
                    break;
                }
                break;
        }
    }
}
