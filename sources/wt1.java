// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu1 b;
    public final /* synthetic */ y57 c;

    public /* synthetic */ wt1(mu1 mu1Var, y57 y57Var, byte b) {
        this.a = b;
        this.b = mu1Var;
        this.c = y57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y57 y57Var = this.c;
        mu1 mu1Var = this.b;
        switch (b) {
            case 0:
                cv1 cv1Var = mu1Var.a;
                cv1Var.h6();
                UndoView undoView = cv1Var.N3;
                if (undoView != null) {
                    undoView.k(0L, (cv1Var.a0.getVisibility() != 0 || cv1Var.T.getVisibility() == 0) ? 17 : 16, y57Var.C0(), null, null, new wt1(mu1Var, y57Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                cv1 cv1Var2 = mu1Var.a;
                cv1Var2.mc = y57Var.e1();
                cv1Var2.nc = 0;
                break;
            default:
                cv1 cv1Var3 = mu1Var.a;
                if (cv1Var3.q5()) {
                    caa b2 = caa.b(y57Var.C0(), cv1Var3.l6, cv1Var3.F5, cv1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = cv1Var3.W6();
                    cv1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
