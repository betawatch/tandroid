// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp3 b;

    public /* synthetic */ wo3(dp3 dp3Var, byte b) {
        this.a = b;
        this.b = dp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gp3 gp3Var;
        gp3 gp3Var2;
        gp3 gp3Var3;
        byte b = this.a;
        dp3 dp3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = dp3Var.r;
                if ((b2 == 3 || b2 == 4) && !vh3.B(dp3Var.f.a.F3)) {
                    dp3Var.w.setIsland(true);
                    break;
                }
                break;
            case 1:
                wy1 wy1Var = dp3Var.f.a.F0;
                if (wy1Var != null) {
                    wy1Var.requestFocus();
                    break;
                }
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = dp3Var.f.a;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                break;
            case 3:
                d dVar = dp3Var.f;
                String B = dp3Var.B();
                xl3 xl3Var = new xl3(dp3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = dVar.a;
                int i = ChatActivityEnterView.Y7;
                chatActivityEnterView2.m1(B, xl3Var);
                break;
            case 4:
                wy1 wy1Var2 = dp3Var.f.a.F0;
                if (wy1Var2 != null) {
                    wy1Var2.requestFocus();
                    break;
                }
                break;
            case 5:
                if (dp3Var.r == 3 && (gp3Var = dp3Var.s) != null) {
                    gp3Var.e();
                    break;
                }
                break;
            case 6:
                if (dp3Var.r == 1) {
                    dp3Var.Q(true);
                    break;
                }
                break;
            case 7:
                if (dp3Var.r == 1) {
                    dp3Var.Q(false);
                    break;
                }
                break;
            case 8:
                dp3Var.b(0.0f, 320L, k63.h);
                pl.f3(new wo3(dp3Var, (byte) 11), 360L);
                break;
            case 9:
                if (!dp3Var.s()) {
                    dp3Var.f.d(null);
                    dp3Var.b(0.0f, 240L, k63.g);
                    break;
                }
                break;
            case 10:
                if (!dp3Var.s() && (gp3Var2 = dp3Var.s) != null) {
                    gp3Var2.setShown(false);
                    break;
                }
                break;
            default:
                if (!dp3Var.s() && (gp3Var3 = dp3Var.s) != null) {
                    gp3Var3.e();
                    break;
                }
                break;
        }
    }
}
