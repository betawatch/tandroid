// default package

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y61 extends s42 {
    public final /* synthetic */ byte Q4;
    public final /* synthetic */ Object R4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y61(Context context, e eVar, bqd bqdVar, sq1 sq1Var) {
        super(context, eVar, false, false, true, bqdVar);
        this.Q4 = (byte) 2;
        this.R4 = sq1Var;
    }

    @Override // s42, m00
    public final void d() {
        int i;
        int i2;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                z61 z61Var = (z61) obj;
                y61 y61Var = z61Var.P;
                if (y61Var != null && y61Var.isShowing()) {
                    Activity parentActivity = z61Var.getParentActivity();
                    i = ((e) z61Var).classGuid;
                    an.a3(parentActivity, i);
                }
                super.d();
                break;
            case 1:
                qx1 qx1Var = (qx1) obj;
                y61 y61Var2 = qx1Var.c2;
                if (y61Var2 != null && (y61Var2.isShowing() || this.G1)) {
                    Activity parentActivity2 = qx1Var.getParentActivity();
                    i2 = ((e) qx1Var).classGuid;
                    an.a3(parentActivity2, i2);
                }
                super.d();
                qx1Var.ta(false, true);
                dw1 dw1Var = qx1Var.q1;
                if (dw1Var != null) {
                    WeakHashMap weakHashMap = dme.a;
                    tle.c(dw1Var);
                    break;
                }
                break;
            case 2:
                super.d();
                sq1 sq1Var = (sq1) obj;
                if (sq1Var != null) {
                    sq1Var.run();
                    break;
                }
                break;
            default:
                super.d();
                break;
        }
    }

    @Override // m00
    public final void p() {
        int i;
        int i2;
        du1 du1Var;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                z61 z61Var = (z61) obj;
                y61 y61Var = z61Var.P;
                if (y61Var != null) {
                    y61Var.u(false, false);
                }
                y61 y61Var2 = z61Var.P;
                if (y61Var2 != null && y61Var2.isShowing()) {
                    Activity parentActivity = z61Var.getParentActivity();
                    i = ((e) z61Var).classGuid;
                    an.a3(parentActivity, i);
                    break;
                }
                break;
            case 1:
                qx1 qx1Var = (qx1) obj;
                boolean z = this.G1;
                boolean Y = this.K1.Y();
                if (!Y) {
                    qx1Var.W3 = false;
                    du1 du1Var2 = qx1Var.e0;
                    if (du1Var2 != null) {
                        if (!z) {
                            du1Var2.W();
                        }
                        if (qx1Var.e0.getEditField() != null) {
                            qx1Var.e0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    y61 y61Var3 = qx1Var.c2;
                    if (y61Var3 != null) {
                        y61Var3.u(false, false);
                    }
                    if (Y && (du1Var = qx1Var.e0) != null && du1Var.getEditField() != null) {
                        qx1Var.e0.getEditField().requestFocus();
                    }
                    y61 y61Var4 = qx1Var.c2;
                    if (y61Var4 != null && y61Var4.isShowing()) {
                        Activity parentActivity2 = qx1Var.getParentActivity();
                        i2 = ((e) qx1Var).classGuid;
                        an.a3(parentActivity2, i2);
                    }
                    qx1Var.ta(false, false);
                    dw1 dw1Var = qx1Var.q1;
                    if (dw1Var != null) {
                        WeakHashMap weakHashMap = dme.a;
                        tle.c(dw1Var);
                        break;
                    }
                }
                break;
            case 3:
                fm8 fm8Var = (fm8) obj;
                y61 y61Var5 = fm8Var.m2;
                if (y61Var5 != null) {
                    y61Var5.u(false, false);
                }
                yk8 yk8Var = fm8Var.F1;
                if (yk8Var != null && yk8Var.getEditField() != null) {
                    fm8Var.F1.getEditField().requestFocus();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y61(e eVar, Activity activity, e eVar2, bqd bqdVar, byte b) {
        super(activity, eVar2, false, false, true, bqdVar);
        this.Q4 = b;
        this.R4 = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y61(fm8 fm8Var, Context context, ta3 ta3Var) {
        super(context, null, false, false, true, ta3Var);
        this.Q4 = (byte) 3;
        this.R4 = fm8Var;
    }
}
