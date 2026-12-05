// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q15 b;
    public final /* synthetic */ fkc c;

    public /* synthetic */ w05(q15 q15Var, fkc fkcVar, byte b) {
        this.a = b;
        this.b = q15Var;
        this.c = fkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.c;
        q15 q15Var = this.b;
        switch (b) {
            case 0:
                if (fkcVar != null) {
                    fkcVar.a(Boolean.FALSE);
                }
                q15Var.dismiss();
                break;
            case 1:
                if (fkcVar != null) {
                    fkcVar.a(Boolean.FALSE);
                }
                q15Var.dismiss();
                break;
            default:
                if (fkcVar != null) {
                    fkcVar.a(Boolean.FALSE);
                }
                q15Var.dismiss();
                break;
        }
    }
}
