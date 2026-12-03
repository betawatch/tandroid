// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv1 b;
    public final /* synthetic */ t87 c;

    public /* synthetic */ vu1(lv1 lv1Var, t87 t87Var, byte b) {
        this.a = b;
        this.b = lv1Var;
        this.c = t87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t87 t87Var = this.c;
        lv1 lv1Var = this.b;
        switch (b) {
            case 0:
                bw1 bw1Var = lv1Var.a;
                bw1Var.i6();
                UndoView undoView = bw1Var.N3;
                if (undoView != null) {
                    undoView.k(0L, (bw1Var.a0.getVisibility() != 0 || bw1Var.T.getVisibility() == 0) ? 17 : 16, t87Var.C0(), null, null, new vu1(lv1Var, t87Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                bw1 bw1Var2 = lv1Var.a;
                bw1Var2.pc = t87Var.e1();
                bw1Var2.qc = 0;
                break;
            default:
                bw1 bw1Var3 = lv1Var.a;
                if (bw1Var3.r5()) {
                    bda b2 = bda.b(t87Var.C0(), bw1Var3.l6, bw1Var3.F5, bw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = bw1Var3.X6();
                    bw1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
