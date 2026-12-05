// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class v85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ x85 c;
    public final /* synthetic */ gp7 d;

    public /* synthetic */ v85(boolean[] zArr, x85 x85Var, gp7 gp7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = x85Var;
        this.d = gp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gp7 gp7Var = this.d;
        x85 x85Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!x85Var.m) {
                        gp7Var.dismiss();
                        break;
                    } else {
                        pl.f3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!x85Var.m) {
                        gp7Var.dismiss();
                        break;
                    } else {
                        pl.f3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
