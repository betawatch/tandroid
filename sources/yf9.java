// default package

import android.app.Activity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ atb d;
    public final /* synthetic */ z77 e;

    public /* synthetic */ yf9(ov1 ov1Var, Activity activity, atb atbVar, z77 z77Var, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = activity;
        this.d = atbVar;
        this.e = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z77 z77Var = this.e;
        atb atbVar = this.d;
        Activity activity = this.c;
        ov1 ov1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                p31.b0(ov1Var).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), atbVar)).j();
                ov1Var.ab(z77Var);
                ov1Var.cb(z77Var);
                break;
            case 1:
                p31.b0(ov1Var).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new m9(activity, b2), atbVar)).j();
                ov1Var.ab(z77Var);
                ov1Var.cb(z77Var);
                break;
            default:
                p31.b0(ov1Var).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), atbVar)).j();
                ov1Var.ab(z77Var);
                ov1Var.cb(z77Var);
                break;
        }
    }
}
