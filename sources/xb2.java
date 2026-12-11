// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc2 b;

    public /* synthetic */ xb2(kc2 kc2Var, byte b) {
        this.a = b;
        this.b = kc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kc2 kc2Var = this.b;
        switch (b) {
            case 0:
                ce ceVar = kc2Var.r;
                if (ceVar != null) {
                    ceVar.setOnCancelListener(new lt0(kc2Var, (byte) 7));
                    kc2Var.showDialog(kc2Var.r);
                    break;
                }
                break;
            case 1:
                kc2Var.getMessagesController().e3(0, kc2Var.F, true);
                break;
            default:
                kc2Var.getMessagesController().e3(0, kc2Var.F, true);
                break;
        }
    }
}
