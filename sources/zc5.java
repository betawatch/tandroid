// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad5 b;

    public /* synthetic */ zc5(ad5 ad5Var, byte b) {
        this.a = b;
        this.b = ad5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ad5 ad5Var = this.b;
        switch (b) {
            case 0:
                tb tbVar = ad5Var.b;
                if (tbVar != null) {
                    tbVar.setVisibility(0);
                }
                pl.f3(new zc5(ad5Var, (byte) 2), 16L);
                break;
            case 1:
                tb tbVar2 = ad5Var.b;
                if (tbVar2 != null) {
                    tbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                ad5Var.b();
                break;
        }
    }
}
