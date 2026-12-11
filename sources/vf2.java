// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg2 b;

    public /* synthetic */ vf2(mg2 mg2Var, byte b) {
        this.a = b;
        this.b = mg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mg2 mg2Var = this.b;
        switch (b) {
            case 0:
                mg2Var.m1.f();
                break;
            case 1:
                mg2Var.z0(true);
                break;
            case 2:
                hw1 hw1Var = mg2Var.q1;
                e f0 = cab.f0(hw1Var.getMessagesController().M0(Long.valueOf(-hw1Var.a())), true);
                kh0 kh0Var = new kh0();
                kh0Var.a = true;
                f0.setResourceProvider(hw1Var.getResourceProvider());
                kh0Var.c = new uc((byte) 23);
                kh0Var.d = new vf2(mg2Var, (byte) 3);
                kh0Var.b = new vf2(mg2Var, (byte) 4);
                kh0Var.e = true;
                mg2Var.M1 = f0;
                hw1Var.showAsSheet(f0, kh0Var);
                break;
            case 3:
                mg2Var.D0();
                break;
            case 4:
                mg2Var.M1 = null;
                break;
            case 5:
                mg2Var.D0();
                break;
            case 6:
                mg2Var.M1 = null;
                break;
            default:
                mg2Var.J1.c(mg2Var.v1);
                break;
        }
    }
}
