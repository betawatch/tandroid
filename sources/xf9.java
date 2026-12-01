// default package

import android.app.Activity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ysb d;
    public final /* synthetic */ a87 e;

    public /* synthetic */ xf9(ov1 ov1Var, Activity activity, ysb ysbVar, a87 a87Var, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = activity;
        this.d = ysbVar;
        this.e = a87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a87 a87Var = this.e;
        ysb ysbVar = this.d;
        Activity activity = this.c;
        ov1 ov1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                p31.b0(ov1Var).c(gl.O2(ve6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), ysbVar)).j();
                ov1Var.Za(a87Var);
                ov1Var.bb(a87Var);
                break;
            case 1:
                p31.b0(ov1Var).c(gl.O2(ve6.M0(2131754480, null), -1, 2, new m9(activity, b2), ysbVar)).j();
                ov1Var.Za(a87Var);
                ov1Var.bb(a87Var);
                break;
            default:
                p31.b0(ov1Var).c(gl.O2(ve6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), ysbVar)).j();
                ov1Var.Za(a87Var);
                ov1Var.bb(a87Var);
                break;
        }
    }
}
