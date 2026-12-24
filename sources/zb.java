// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zb extends suc {
    public final /* synthetic */ byte T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(KeyEvent.Callback callback, uo9 uo9Var, Context context, int i, dyc dycVar, h8c h8cVar, byte b) {
        super(uo9Var, context, i, 0, false, dycVar, h8cVar);
        this.T = b;
        this.U = callback;
    }

    @Override // suc, zo9
    public final void t(vp9 vp9Var, int i) {
        qm6 qm6Var;
        vm6 vm6Var;
        switch (this.T) {
            case 2:
                super.t(vp9Var, i);
                yl8 yl8Var = (yl8) this.U;
                if (yl8Var.H) {
                    View view = vp9Var.a;
                    if ((view instanceof qm6) && (vm6Var = (qm6Var = (qm6) view).O) != null && vm6Var.a == yl8Var.y) {
                        qm6Var.a();
                        yl8Var.H = false;
                        break;
                    }
                }
                break;
            default:
                super.t(vp9Var, i);
                break;
        }
    }

    @Override // suc, zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        h8c h8cVar;
        h8c h8cVar2;
        h8c h8cVar3;
        h8c h8cVar4;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = l8c.F6;
                    h8cVar = ((e) fcVar).resourceProvider;
                    xr5 xr5Var = new xr5(parentActivity, i2, 21, 0, false, h8cVar);
                    xr5Var.setHeight(25);
                    break;
                }
            case 1:
                rj1 rj1Var = (rj1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = rj1Var.getParentActivity();
                    int i3 = l8c.F6;
                    h8cVar2 = ((e) rj1Var).resourceProvider;
                    xr5 xr5Var2 = new xr5(parentActivity2, i3, 21, 0, false, h8cVar2);
                    xr5Var2.setHeight(25);
                    break;
                }
            case 3:
                yu9 yu9Var = (yu9) obj;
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
                djb djbVar = (djb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = djbVar.getParentActivity();
                    int i4 = l8c.F6;
                    h8cVar3 = ((e) djbVar).resourceProvider;
                    xr5 xr5Var3 = new xr5(parentActivity3, i4, 21, 0, false, h8cVar3);
                    xr5Var3.setHeight(25);
                    break;
                }
            case 5:
                d2c d2cVar = (d2c) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = d2cVar.getParentActivity();
                    int i5 = l8c.F6;
                    h8cVar4 = ((e) d2cVar).resourceProvider;
                    xr5 xr5Var4 = new xr5(parentActivity4, i5, 21, 0, false, h8cVar4);
                    xr5Var4.setHeight(25);
                    break;
                }
            case 6:
                evc evcVar = (evc) obj;
                if (i != 0) {
                    break;
                } else {
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // suc, zo9
    public final void y(vp9 vp9Var) {
        qm6 qm6Var;
        vm6 vm6Var;
        switch (this.T) {
            case 2:
                super.y(vp9Var);
                yl8 yl8Var = (yl8) this.U;
                if (yl8Var.H) {
                    View view = vp9Var.a;
                    if ((view instanceof qm6) && (vm6Var = (qm6Var = (qm6) view).O) != null && vm6Var.a == yl8Var.y) {
                        qm6Var.a();
                        yl8Var.H = false;
                        break;
                    }
                }
                break;
            default:
                super.y(vp9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(hd5 hd5Var, uo9 uo9Var, Activity activity, int i, int i2, dyc dycVar, h8c h8cVar, byte b) {
        super(uo9Var, activity, i, i2, true, dycVar, h8cVar);
        this.T = b;
        this.U = hd5Var;
    }
}
