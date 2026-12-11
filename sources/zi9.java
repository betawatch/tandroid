// default package

import android.app.Activity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ewb d;
    public final /* synthetic */ ca7 e;

    public /* synthetic */ zi9(hw1 hw1Var, Activity activity, ewb ewbVar, ca7 ca7Var, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = activity;
        this.d = ewbVar;
        this.e = ca7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ca7 ca7Var = this.e;
        ewb ewbVar = this.d;
        Activity activity = this.c;
        hw1 hw1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                m41.b0(hw1Var).c(am.Q2(jh6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 3), ewbVar)).j();
                hw1Var.bb(ca7Var);
                hw1Var.db(ca7Var);
                break;
            case 1:
                m41.b0(hw1Var).c(am.Q2(jh6.M0(2131754480, null), -1, 2, new o9(activity, b2), ewbVar)).j();
                hw1Var.bb(ca7Var);
                hw1Var.db(ca7Var);
                break;
            default:
                m41.b0(hw1Var).c(am.Q2(jh6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 4), ewbVar)).j();
                hw1Var.bb(ca7Var);
                hw1Var.db(ca7Var);
                break;
        }
    }
}
