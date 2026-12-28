// default package

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w51 extends v22 {
    public final /* synthetic */ byte Q4;
    public final /* synthetic */ Object R4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w51(Context context, e eVar, wie wieVar, ep1 ep1Var) {
        super(context, eVar, false, false, true, wieVar);
        this.Q4 = (byte) 2;
        this.R4 = ep1Var;
    }

    @Override // v22, xz
    public final void d() {
        int i;
        int i2;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                x51 x51Var = (x51) obj;
                w51 w51Var = x51Var.P;
                if (w51Var != null && w51Var.isShowing()) {
                    Activity parentActivity = x51Var.getParentActivity();
                    i = ((e) x51Var).classGuid;
                    nm.a3(parentActivity, i);
                }
                super.d();
                break;
            case 1:
                yv1 yv1Var = (yv1) obj;
                w51 w51Var2 = yv1Var.c2;
                if (w51Var2 != null && (w51Var2.isShowing() || this.G1)) {
                    Activity parentActivity2 = yv1Var.getParentActivity();
                    i2 = ((e) yv1Var).classGuid;
                    nm.a3(parentActivity2, i2);
                }
                super.d();
                yv1Var.ta(false, true);
                pu1 pu1Var = yv1Var.q1;
                if (pu1Var != null) {
                    WeakHashMap weakHashMap = fef.a;
                    vdf.c(pu1Var);
                    break;
                }
                break;
            case 2:
                super.d();
                ep1 ep1Var = (ep1) obj;
                if (ep1Var != null) {
                    ep1Var.run();
                    break;
                }
                break;
            default:
                super.d();
                break;
        }
    }

    @Override // xz
    public final void p() {
        int i;
        int i2;
        rs1 rs1Var;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                x51 x51Var = (x51) obj;
                w51 w51Var = x51Var.P;
                if (w51Var != null) {
                    w51Var.u(false, false);
                }
                w51 w51Var2 = x51Var.P;
                if (w51Var2 != null && w51Var2.isShowing()) {
                    Activity parentActivity = x51Var.getParentActivity();
                    i = ((e) x51Var).classGuid;
                    nm.a3(parentActivity, i);
                    break;
                }
                break;
            case 1:
                yv1 yv1Var = (yv1) obj;
                boolean z = this.G1;
                boolean Y = this.K1.Y();
                if (!Y) {
                    yv1Var.W3 = false;
                    rs1 rs1Var2 = yv1Var.e0;
                    if (rs1Var2 != null) {
                        if (!z) {
                            rs1Var2.W();
                        }
                        if (yv1Var.e0.getEditField() != null) {
                            yv1Var.e0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    w51 w51Var3 = yv1Var.c2;
                    if (w51Var3 != null) {
                        w51Var3.u(false, false);
                    }
                    if (Y && (rs1Var = yv1Var.e0) != null && rs1Var.getEditField() != null) {
                        yv1Var.e0.getEditField().requestFocus();
                    }
                    w51 w51Var4 = yv1Var.c2;
                    if (w51Var4 != null && w51Var4.isShowing()) {
                        Activity parentActivity2 = yv1Var.getParentActivity();
                        i2 = ((e) yv1Var).classGuid;
                        nm.a3(parentActivity2, i2);
                    }
                    yv1Var.ta(false, false);
                    pu1 pu1Var = yv1Var.q1;
                    if (pu1Var != null) {
                        WeakHashMap weakHashMap = fef.a;
                        vdf.c(pu1Var);
                        break;
                    }
                }
                break;
            case 3:
                bf8 bf8Var = (bf8) obj;
                w51 w51Var5 = bf8Var.m2;
                if (w51Var5 != null) {
                    w51Var5.u(false, false);
                }
                vd8 vd8Var = bf8Var.F1;
                if (vd8Var != null && vd8Var.getEditField() != null) {
                    bf8Var.F1.getEditField().requestFocus();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w51(e eVar, Activity activity, e eVar2, wie wieVar, byte b) {
        super(activity, eVar2, false, false, true, wieVar);
        this.Q4 = b;
        this.R4 = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w51(bf8 bf8Var, Context context, x73 x73Var) {
        super(context, null, false, false, true, x73Var);
        this.Q4 = (byte) 3;
        this.R4 = bf8Var;
    }
}
