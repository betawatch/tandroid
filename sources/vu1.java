// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv1 b;
    public final /* synthetic */ s87 c;

    public /* synthetic */ vu1(lv1 lv1Var, s87 s87Var, byte b) {
        this.a = b;
        this.b = lv1Var;
        this.c = s87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s87 s87Var = this.c;
        lv1 lv1Var = this.b;
        switch (b) {
            case 0:
                bw1 bw1Var = lv1Var.a;
                bw1Var.i6();
                UndoView undoView = bw1Var.N3;
                if (undoView != null) {
                    undoView.k(0L, (bw1Var.a0.getVisibility() != 0 || bw1Var.T.getVisibility() == 0) ? 17 : 16, s87Var.C0(), null, null, new vu1(lv1Var, s87Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                bw1 bw1Var2 = lv1Var.a;
                bw1Var2.pc = s87Var.e1();
                bw1Var2.qc = 0;
                break;
            default:
                bw1 bw1Var3 = lv1Var.a;
                if (bw1Var3.r5()) {
                    ada b2 = ada.b(s87Var.C0(), bw1Var3.l6, bw1Var3.F5, bw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = bw1Var3.X6();
                    bw1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
