// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class vb extends qec {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(KeyEvent.Callback callback, ub9 ub9Var, Context context, int i, ohc ohcVar, atb atbVar, byte b) {
        super(ub9Var, context, i, 0, false, ohcVar, atbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override // qec, cc9
    public final void t(zc9 zc9Var, int i) {
        nc6 nc6Var;
        sc6 sc6Var;
        switch (this.Q) {
            case 2:
                super.t(zc9Var, i);
                l98 l98Var = (l98) this.R;
                if (l98Var.E) {
                    View view = zc9Var.a;
                    if ((view instanceof nc6) && (sc6Var = (nc6Var = (nc6) view).L) != null && sc6Var.a == l98Var.y) {
                        nc6Var.a();
                        l98Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.t(zc9Var, i);
                break;
        }
    }

    @Override // qec, cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        atb atbVar;
        atb atbVar2;
        atb atbVar3;
        atb atbVar4;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                bc bcVar = (bc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = bcVar.getParentActivity();
                    int i2 = etb.L6;
                    atbVar = ((e) bcVar).resourceProvider;
                    li5 li5Var = new li5(parentActivity, i2, 21, 0, false, atbVar);
                    li5Var.setHeight(25);
                    break;
                }
            case 1:
                bh1 bh1Var = (bh1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = bh1Var.getParentActivity();
                    int i3 = etb.L6;
                    atbVar2 = ((e) bh1Var).resourceProvider;
                    li5 li5Var2 = new li5(parentActivity2, i3, 21, 0, false, atbVar2);
                    li5Var2.setHeight(25);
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
                m4b m4bVar = (m4b) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = m4bVar.getParentActivity();
                    int i4 = etb.L6;
                    atbVar3 = ((e) m4bVar).resourceProvider;
                    li5 li5Var3 = new li5(parentActivity3, i4, 21, 0, false, atbVar3);
                    li5Var3.setHeight(25);
                    break;
                }
            case 5:
                wmb wmbVar = (wmb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = wmbVar.getParentActivity();
                    int i5 = etb.L6;
                    atbVar4 = ((e) wmbVar).resourceProvider;
                    li5 li5Var4 = new li5(parentActivity4, i5, 21, 0, false, atbVar4);
                    li5Var4.setHeight(25);
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // qec, cc9
    public final void y(zc9 zc9Var) {
        nc6 nc6Var;
        sc6 sc6Var;
        switch (this.Q) {
            case 2:
                super.y(zc9Var);
                l98 l98Var = (l98) this.R;
                if (l98Var.E) {
                    View view = zc9Var.a;
                    if ((view instanceof nc6) && (sc6Var = (nc6Var = (nc6) view).L) != null && sc6Var.a == l98Var.y) {
                        nc6Var.a();
                        l98Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.y(zc9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(b45 b45Var, ub9 ub9Var, Activity activity, int i, int i2, ohc ohcVar, atb atbVar, byte b) {
        super(ub9Var, activity, i, i2, true, ohcVar, atbVar);
        this.Q = b;
        this.R = b45Var;
    }
}
