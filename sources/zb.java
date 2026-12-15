// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zb extends rjc {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(KeyEvent.Callback callback, dg9 dg9Var, Context context, int i, qmc qmcVar, yxb yxbVar, byte b) {
        super(dg9Var, context, i, 0, false, qmcVar, yxbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override // rjc, ig9
    public final void t(eh9 eh9Var, int i) {
        ag6 ag6Var;
        fg6 fg6Var;
        switch (this.Q) {
            case 2:
                super.t(eh9Var, i);
                sd8 sd8Var = (sd8) this.R;
                if (sd8Var.E) {
                    View view = eh9Var.a;
                    if ((view instanceof ag6) && (fg6Var = (ag6Var = (ag6) view).L) != null && fg6Var.a == sd8Var.y) {
                        ag6Var.a();
                        sd8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.t(eh9Var, i);
                break;
        }
    }

    @Override // rjc, ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        yxb yxbVar;
        yxb yxbVar2;
        yxb yxbVar3;
        yxb yxbVar4;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = cyb.F6;
                    yxbVar = ((e) fcVar).resourceProvider;
                    vl5 vl5Var = new vl5(parentActivity, i2, 21, 0, false, yxbVar);
                    vl5Var.setHeight(25);
                    break;
                }
            case 1:
                zh1 zh1Var = (zh1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = zh1Var.getParentActivity();
                    int i3 = cyb.F6;
                    yxbVar2 = ((e) zh1Var).resourceProvider;
                    vl5 vl5Var2 = new vl5(parentActivity2, i3, 21, 0, false, yxbVar2);
                    vl5Var2.setHeight(25);
                    break;
                }
            case 3:
                gm9 gm9Var = (gm9) obj;
                if (i != 0) {
                    if (i != 42) {
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            case 4:
                j9b j9bVar = (j9b) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = j9bVar.getParentActivity();
                    int i4 = cyb.F6;
                    yxbVar3 = ((e) j9bVar).resourceProvider;
                    vl5 vl5Var3 = new vl5(parentActivity3, i4, 21, 0, false, yxbVar3);
                    vl5Var3.setHeight(25);
                    break;
                }
            case 5:
                urb urbVar = (urb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = urbVar.getParentActivity();
                    int i5 = cyb.F6;
                    yxbVar4 = ((e) urbVar).resourceProvider;
                    vl5 vl5Var4 = new vl5(parentActivity4, i5, 21, 0, false, yxbVar4);
                    vl5Var4.setHeight(25);
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // rjc, ig9
    public final void y(eh9 eh9Var) {
        ag6 ag6Var;
        fg6 fg6Var;
        switch (this.Q) {
            case 2:
                super.y(eh9Var);
                sd8 sd8Var = (sd8) this.R;
                if (sd8Var.E) {
                    View view = eh9Var.a;
                    if ((view instanceof ag6) && (fg6Var = (ag6Var = (ag6) view).L) != null && fg6Var.a == sd8Var.y) {
                        ag6Var.a();
                        sd8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.y(eh9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(h75 h75Var, dg9 dg9Var, Activity activity, int i, int i2, qmc qmcVar, yxb yxbVar, byte b) {
        super(dg9Var, activity, i, i2, true, qmcVar, yxbVar);
        this.Q = b;
        this.R = h75Var;
    }
}
