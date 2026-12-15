// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s35 b;
    public final /* synthetic */ cnc c;

    public /* synthetic */ y25(s35 s35Var, cnc cncVar, byte b) {
        this.a = b;
        this.b = s35Var;
        this.c = cncVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cnc cncVar = this.c;
        s35 s35Var = this.b;
        switch (b) {
            case 0:
                if (cncVar != null) {
                    cncVar.a(Boolean.FALSE);
                }
                s35Var.dismiss();
                break;
            case 1:
                if (cncVar != null) {
                    cncVar.a(Boolean.FALSE);
                }
                s35Var.dismiss();
                break;
            default:
                if (cncVar != null) {
                    cncVar.a(Boolean.FALSE);
                }
                s35Var.dismiss();
                break;
        }
    }
}
