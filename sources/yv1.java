// default package

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ew1 b;

    public /* synthetic */ yv1(ew1 ew1Var, byte b) {
        this.a = b;
        this.b = ew1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ir5 ir5Var;
        ir5 ir5Var2;
        byte b = this.a;
        ew1 ew1Var = this.b;
        switch (b) {
            case 0:
                ew1Var.e = new SparseIntArray();
                gw1 gw1Var = ew1Var.z;
                ca7 ca7Var = (ca7) gw1Var.getThemedDrawable("drawableMsgOut");
                ew1Var.m = ca7Var;
                ir5Var = ((e) gw1Var).parentLayout;
                ca7Var.J = ir5Var.getMessageDrawableOutStart();
                ca7 ca7Var2 = (ca7) gw1Var.getThemedDrawable("drawableMsgOutMedia");
                ew1Var.n = ca7Var2;
                ir5Var2 = ((e) gw1Var).parentLayout;
                ca7Var2.J = ir5Var2.getMessageDrawableOutMediaStart();
                ew1Var.m.K = 0.0f;
                ew1Var.n.K = 0.0f;
                gw1Var.dd();
                ew1Var.u(0.0f);
                break;
            default:
                ew1Var.m.J = null;
                ew1Var.n.J = null;
                ew1Var.e = null;
                ew1Var.u(1.0f);
                break;
        }
    }
}
