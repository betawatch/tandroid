// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class w88 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ v28 b;
    public final /* synthetic */ r28[] c;

    public /* synthetic */ w88(v28 v28Var, r28[] r28VarArr) {
        this.b = v28Var;
        this.c = r28VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r28[] r28VarArr = this.c;
        v28 v28Var = this.b;
        switch (b) {
            case 0:
                r28 r28Var = r28VarArr[0];
                if (r28Var != null) {
                    v28Var.n(r28Var, 1);
                    r28VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(v28Var, r28VarArr);
                break;
        }
    }

    public /* synthetic */ w88(r28[] r28VarArr, v28 v28Var) {
        this.c = r28VarArr;
        this.b = v28Var;
    }
}
