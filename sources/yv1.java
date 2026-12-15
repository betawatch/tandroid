// default package

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        fr5 fr5Var;
        fr5 fr5Var2;
        byte b = this.a;
        ew1 ew1Var = this.b;
        switch (b) {
            case 0:
                ew1Var.e = new SparseIntArray();
                gw1 gw1Var = ew1Var.z;
                z97 z97Var = (z97) gw1Var.getThemedDrawable("drawableMsgOut");
                ew1Var.m = z97Var;
                fr5Var = ((e) gw1Var).parentLayout;
                z97Var.J = fr5Var.getMessageDrawableOutStart();
                z97 z97Var2 = (z97) gw1Var.getThemedDrawable("drawableMsgOutMedia");
                ew1Var.n = z97Var2;
                fr5Var2 = ((e) gw1Var).parentLayout;
                z97Var2.J = fr5Var2.getMessageDrawableOutMediaStart();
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
