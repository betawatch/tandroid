// default package

import android.app.Activity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
