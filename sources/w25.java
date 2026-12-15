// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q35 b;
    public final /* synthetic */ zmc c;

    public /* synthetic */ w25(q35 q35Var, zmc zmcVar, byte b) {
        this.a = b;
        this.b = q35Var;
        this.c = zmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zmc zmcVar = this.c;
        q35 q35Var = this.b;
        switch (b) {
            case 0:
                if (zmcVar != null) {
                    zmcVar.a(Boolean.FALSE);
                }
                q35Var.dismiss();
                break;
            case 1:
                if (zmcVar != null) {
                    zmcVar.a(Boolean.FALSE);
                }
                q35Var.dismiss();
                break;
            default:
                if (zmcVar != null) {
                    zmcVar.a(Boolean.FALSE);
                }
                q35Var.dismiss();
                break;
        }
    }
}
