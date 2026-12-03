// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mv1 b;
    public final /* synthetic */ u87 c;

    public /* synthetic */ wu1(mv1 mv1Var, u87 u87Var, byte b) {
        this.a = b;
        this.b = mv1Var;
        this.c = u87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u87 u87Var = this.c;
        mv1 mv1Var = this.b;
        switch (b) {
            case 0:
                cw1 cw1Var = mv1Var.a;
                cw1Var.i6();
                UndoView undoView = cw1Var.N3;
                if (undoView != null) {
                    undoView.k(0L, (cw1Var.a0.getVisibility() != 0 || cw1Var.T.getVisibility() == 0) ? 17 : 16, u87Var.C0(), null, null, new wu1(mv1Var, u87Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                cw1 cw1Var2 = mv1Var.a;
                cw1Var2.pc = u87Var.f1();
                cw1Var2.qc = 0;
                break;
            default:
                cw1 cw1Var3 = mv1Var.a;
                if (cw1Var3.r5()) {
                    bda b2 = bda.b(u87Var.C0(), cw1Var3.l6, cw1Var3.F5, cw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = cw1Var3.X6();
                    cw1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
