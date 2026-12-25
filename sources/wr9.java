// default package

import android.app.Activity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class wr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ z6c d;
    public final /* synthetic */ qh7 e;

    public /* synthetic */ wr9(wx1 wx1Var, Activity activity, z6c z6cVar, qh7 qh7Var, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = activity;
        this.d = z6cVar;
        this.e = qh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qh7 qh7Var = this.e;
        z6c z6cVar = this.d;
        Activity activity = this.c;
        wx1 wx1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                b61.b0(wx1Var).c(cn.R2(uo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), z6cVar)).j();
                wx1Var.ib(qh7Var);
                wx1Var.kb(qh7Var);
                break;
            case 1:
                b61.b0(wx1Var).c(cn.R2(uo6.M0(2131754480, null), -1, 2, new p9(activity, b2), z6cVar)).j();
                wx1Var.ib(qh7Var);
                wx1Var.kb(qh7Var);
                break;
            default:
                b61.b0(wx1Var).c(cn.R2(uo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), z6cVar)).j();
                wx1Var.ib(qh7Var);
                wx1Var.kb(qh7Var);
                break;
        }
    }
}
