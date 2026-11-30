// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ ap7[] c;

    public /* synthetic */ wu7(ep7 ep7Var, ap7[] ap7VarArr) {
        this.b = ep7Var;
        this.c = ap7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ap7[] ap7VarArr = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ap7 ap7Var = ap7VarArr[0];
                if (ap7Var != null) {
                    ep7Var.n(ap7Var, 1);
                    ap7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(ep7Var, ap7VarArr);
                break;
        }
    }

    public /* synthetic */ wu7(ap7[] ap7VarArr, ep7 ep7Var) {
        this.c = ap7VarArr;
        this.b = ep7Var;
    }
}
