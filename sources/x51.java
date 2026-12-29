// default package

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x51 extends w22 {
    public final /* synthetic */ byte Q4;
    public final /* synthetic */ Object R4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x51(Context context, e eVar, ule uleVar, jp1 jp1Var) {
        super(context, eVar, false, false, true, uleVar);
        this.Q4 = (byte) 2;
        this.R4 = jp1Var;
    }

    @Override // w22, xz
    public final void d() {
        int i;
        int i2;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                y51 y51Var = (y51) obj;
                x51 x51Var = y51Var.P;
                if (x51Var != null && x51Var.isShowing()) {
                    Activity parentActivity = y51Var.getParentActivity();
                    i = ((e) y51Var).classGuid;
                    nm.a3(parentActivity, i);
                }
                super.d();
                break;
            case 1:
                yv1 yv1Var = (yv1) obj;
                x51 x51Var2 = yv1Var.c2;
                if (x51Var2 != null && (x51Var2.isShowing() || this.G1)) {
                    Activity parentActivity2 = yv1Var.getParentActivity();
                    i2 = ((e) yv1Var).classGuid;
                    nm.a3(parentActivity2, i2);
                }
                super.d();
                yv1Var.ta(false, true);
                qu1 qu1Var = yv1Var.q1;
                if (qu1Var != null) {
                    WeakHashMap weakHashMap = cif.a;
                    shf.c(qu1Var);
                    break;
                }
                break;
            case 2:
                super.d();
                jp1 jp1Var = (jp1) obj;
                if (jp1Var != null) {
                    jp1Var.run();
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
        ts1 ts1Var;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                y51 y51Var = (y51) obj;
                x51 x51Var = y51Var.P;
                if (x51Var != null) {
                    x51Var.u(false, false);
                }
                x51 x51Var2 = y51Var.P;
                if (x51Var2 != null && x51Var2.isShowing()) {
                    Activity parentActivity = y51Var.getParentActivity();
                    i = ((e) y51Var).classGuid;
                    nm.a3(parentActivity, i);
                    break;
                }
                break;
            case 1:
                yv1 yv1Var = (yv1) obj;
                boolean z = this.G1;
                boolean Z = this.K1.Z();
                if (!Z) {
                    yv1Var.W3 = false;
                    ts1 ts1Var2 = yv1Var.e0;
                    if (ts1Var2 != null) {
                        if (!z) {
                            ts1Var2.X();
                        }
                        if (yv1Var.e0.getEditField() != null) {
                            yv1Var.e0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    x51 x51Var3 = yv1Var.c2;
                    if (x51Var3 != null) {
                        x51Var3.u(false, false);
                    }
                    if (Z && (ts1Var = yv1Var.e0) != null && ts1Var.getEditField() != null) {
                        yv1Var.e0.getEditField().requestFocus();
                    }
                    x51 x51Var4 = yv1Var.c2;
                    if (x51Var4 != null && x51Var4.isShowing()) {
                        Activity parentActivity2 = yv1Var.getParentActivity();
                        i2 = ((e) yv1Var).classGuid;
                        nm.a3(parentActivity2, i2);
                    }
                    yv1Var.ta(false, false);
                    qu1 qu1Var = yv1Var.q1;
                    if (qu1Var != null) {
                        WeakHashMap weakHashMap = cif.a;
                        shf.c(qu1Var);
                        break;
                    }
                }
                break;
            case 3:
                tg8 tg8Var = (tg8) obj;
                x51 x51Var5 = tg8Var.m2;
                if (x51Var5 != null) {
                    x51Var5.u(false, false);
                }
                nf8 nf8Var = tg8Var.F1;
                if (nf8Var != null && nf8Var.getEditField() != null) {
                    tg8Var.F1.getEditField().requestFocus();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x51(e eVar, Activity activity, e eVar2, ule uleVar, byte b) {
        super(activity, eVar2, false, false, true, uleVar);
        this.Q4 = b;
        this.R4 = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x51(tg8 tg8Var, Context context, y73 y73Var) {
        super(context, null, false, false, true, y73Var);
        this.Q4 = (byte) 3;
        this.R4 = tg8Var;
    }
}
