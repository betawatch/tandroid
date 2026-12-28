// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv1 b;
    public final /* synthetic */ xa7 c;

    public /* synthetic */ xu1(kv1 kv1Var, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = kv1Var;
        this.c = xa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xa7 xa7Var = this.c;
        kv1 kv1Var = this.b;
        switch (b) {
            case 0:
                yv1 yv1Var = kv1Var.a;
                yv1Var.o6();
                UndoView undoView = yv1Var.R3;
                if (undoView != null) {
                    undoView.k(0L, (yv1Var.e0.getVisibility() != 0 || yv1Var.X.getVisibility() == 0) ? 17 : 16, xa7Var.F0(), null, null, new xu1(kv1Var, xa7Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                yv1 yv1Var2 = kv1Var.a;
                yv1Var2.Gc = xa7Var.j1();
                yv1Var2.Hc = 0;
                break;
            default:
                yv1 yv1Var3 = kv1Var.a;
                if (yv1Var3.y5()) {
                    tfa c = tfa.c(xa7Var.F0(), yv1Var3.q6, yv1Var3.K5, yv1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                    c.K = yv1Var3.h7();
                    yv1Var3.getSendMessagesHelper().q0(c);
                    break;
                }
                break;
        }
    }
}
