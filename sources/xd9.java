// default package

import android.app.Activity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ wqb d;
    public final /* synthetic */ s67 e;

    public /* synthetic */ xd9(zv1 zv1Var, Activity activity, wqb wqbVar, s67 s67Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = activity;
        this.d = wqbVar;
        this.e = s67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s67 s67Var = this.e;
        wqb wqbVar = this.d;
        Activity activity = this.c;
        zv1 zv1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                d41.b0(zv1Var).c(hm.N2(nd6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), wqbVar)).j();
                zv1Var.ab(s67Var);
                zv1Var.cb(s67Var);
                break;
            case 1:
                d41.b0(zv1Var).c(hm.N2(nd6.M0(2131754480, null), -1, 2, new m9(activity, b2), wqbVar)).j();
                zv1Var.ab(s67Var);
                zv1Var.cb(s67Var);
                break;
            default:
                d41.b0(zv1Var).c(hm.N2(nd6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), wqbVar)).j();
                zv1Var.ab(s67Var);
                zv1Var.cb(s67Var);
                break;
        }
    }
}
