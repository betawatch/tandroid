// default package

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        gr5 gr5Var;
        gr5 gr5Var2;
        byte b = this.a;
        ew1 ew1Var = this.b;
        switch (b) {
            case 0:
                ew1Var.e = new SparseIntArray();
                gw1 gw1Var = ew1Var.z;
                aa7 aa7Var = (aa7) gw1Var.getThemedDrawable("drawableMsgOut");
                ew1Var.m = aa7Var;
                gr5Var = ((e) gw1Var).parentLayout;
                aa7Var.J = gr5Var.getMessageDrawableOutStart();
                aa7 aa7Var2 = (aa7) gw1Var.getThemedDrawable("drawableMsgOutMedia");
                ew1Var.n = aa7Var2;
                gr5Var2 = ((e) gw1Var).parentLayout;
                aa7Var2.J = gr5Var2.getMessageDrawableOutMediaStart();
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
