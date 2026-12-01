// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vb extends oec {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(KeyEvent.Callback callback, tb9 tb9Var, Context context, int i, lhc lhcVar, ysb ysbVar, byte b) {
        super(tb9Var, context, i, 0, false, lhcVar, ysbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override // oec, bc9
    public final void t(yc9 yc9Var, int i) {
        oc6 oc6Var;
        tc6 tc6Var;
        switch (this.Q) {
            case 2:
                super.t(yc9Var, i);
                k98 k98Var = (k98) this.R;
                if (k98Var.E) {
                    View view = yc9Var.a;
                    if ((view instanceof oc6) && (tc6Var = (oc6Var = (oc6) view).L) != null && tc6Var.a == k98Var.y) {
                        oc6Var.a();
                        k98Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.t(yc9Var, i);
                break;
        }
    }

    @Override // oec, bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        ysb ysbVar;
        ysb ysbVar2;
        ysb ysbVar3;
        ysb ysbVar4;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                bc bcVar = (bc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = bcVar.getParentActivity();
                    int i2 = ctb.L6;
                    ysbVar = ((e) bcVar).resourceProvider;
                    mi5 mi5Var = new mi5(parentActivity, i2, 21, 0, false, ysbVar);
                    mi5Var.setHeight(25);
                    break;
                }
            case 1:
                bh1 bh1Var = (bh1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = bh1Var.getParentActivity();
                    int i3 = ctb.L6;
                    ysbVar2 = ((e) bh1Var).resourceProvider;
                    mi5 mi5Var2 = new mi5(parentActivity2, i3, 21, 0, false, ysbVar2);
                    mi5Var2.setHeight(25);
                    break;
                }
            case 3:
                hi9 hi9Var = (hi9) obj;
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
                l4b l4bVar = (l4b) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = l4bVar.getParentActivity();
                    int i4 = ctb.L6;
                    ysbVar3 = ((e) l4bVar).resourceProvider;
                    mi5 mi5Var3 = new mi5(parentActivity3, i4, 21, 0, false, ysbVar3);
                    mi5Var3.setHeight(25);
                    break;
                }
            case 5:
                vmb vmbVar = (vmb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = vmbVar.getParentActivity();
                    int i5 = ctb.L6;
                    ysbVar4 = ((e) vmbVar).resourceProvider;
                    mi5 mi5Var4 = new mi5(parentActivity4, i5, 21, 0, false, ysbVar4);
                    mi5Var4.setHeight(25);
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // oec, bc9
    public final void y(yc9 yc9Var) {
        oc6 oc6Var;
        tc6 tc6Var;
        switch (this.Q) {
            case 2:
                super.y(yc9Var);
                k98 k98Var = (k98) this.R;
                if (k98Var.E) {
                    View view = yc9Var.a;
                    if ((view instanceof oc6) && (tc6Var = (oc6Var = (oc6) view).L) != null && tc6Var.a == k98Var.y) {
                        oc6Var.a();
                        k98Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.y(yc9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(c45 c45Var, tb9 tb9Var, Activity activity, int i, int i2, lhc lhcVar, ysb ysbVar, byte b) {
        super(tb9Var, activity, i, i2, true, lhcVar, ysbVar);
        this.Q = b;
        this.R = c45Var;
    }
}
