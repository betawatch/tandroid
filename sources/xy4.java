// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz4 b;
    public final /* synthetic */ rfc c;

    public /* synthetic */ xy4(rz4 rz4Var, rfc rfcVar, byte b) {
        this.a = b;
        this.b = rz4Var;
        this.c = rfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rfc rfcVar = this.c;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                if (rfcVar != null) {
                    rfcVar.a(Boolean.FALSE);
                }
                rz4Var.dismiss();
                break;
            case 1:
                if (rfcVar != null) {
                    rfcVar.a(Boolean.FALSE);
                }
                rz4Var.dismiss();
                break;
            default:
                if (rfcVar != null) {
                    rfcVar.a(Boolean.FALSE);
                }
                rz4Var.dismiss();
                break;
        }
    }
}
