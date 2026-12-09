// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ng2 b;

    public /* synthetic */ wf2(ng2 ng2Var, byte b) {
        this.a = b;
        this.b = ng2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ng2 ng2Var = this.b;
        switch (b) {
            case 0:
                ng2Var.m1.f();
                break;
            case 1:
                ng2Var.z0(true);
                break;
            case 2:
                kw1 kw1Var = ng2Var.q1;
                e e0 = hab.e0(kw1Var.getMessagesController().M0(Long.valueOf(-kw1Var.a())), true);
                jh0 jh0Var = new jh0();
                jh0Var.a = true;
                e0.setResourceProvider(kw1Var.getResourceProvider());
                jh0Var.c = new vc((byte) 23);
                jh0Var.d = new wf2(ng2Var, (byte) 3);
                jh0Var.b = new wf2(ng2Var, (byte) 4);
                jh0Var.e = true;
                ng2Var.M1 = e0;
                kw1Var.showAsSheet(e0, jh0Var);
                break;
            case 3:
                ng2Var.D0();
                break;
            case 4:
                ng2Var.M1 = null;
                break;
            case 5:
                ng2Var.D0();
                break;
            case 6:
                ng2Var.M1 = null;
                break;
            default:
                ng2Var.J1.c(ng2Var.v1);
                break;
        }
    }
}
