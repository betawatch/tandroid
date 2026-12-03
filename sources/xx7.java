// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ds7 b;
    public final /* synthetic */ zr7[] c;

    public /* synthetic */ xx7(ds7 ds7Var, zr7[] zr7VarArr) {
        this.b = ds7Var;
        this.c = zr7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zr7[] zr7VarArr = this.c;
        ds7 ds7Var = this.b;
        switch (b) {
            case 0:
                zr7 zr7Var = zr7VarArr[0];
                if (zr7Var != null) {
                    ds7Var.n(zr7Var, 1);
                    zr7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(ds7Var, zr7VarArr);
                break;
        }
    }

    public /* synthetic */ xx7(zr7[] zr7VarArr, ds7 ds7Var) {
        this.c = zr7VarArr;
        this.b = ds7Var;
    }
}
