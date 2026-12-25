// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zb extends jtc {
    public final /* synthetic */ byte T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(KeyEvent.Callback callback, un9 un9Var, Context context, int i, vwc vwcVar, z6c z6cVar, byte b) {
        super(un9Var, context, i, 0, false, vwcVar, z6cVar);
        this.T = b;
        this.U = callback;
    }

    @Override // jtc, zn9
    public final void t(vo9 vo9Var, int i) {
        nm6 nm6Var;
        sm6 sm6Var;
        switch (this.T) {
            case 2:
                super.t(vo9Var, i);
                yk8 yk8Var = (yk8) this.U;
                if (yk8Var.H) {
                    View view = vo9Var.a;
                    if ((view instanceof nm6) && (sm6Var = (nm6Var = (nm6) view).O) != null && sm6Var.a == yk8Var.y) {
                        nm6Var.a();
                        yk8Var.H = false;
                        break;
                    }
                }
                break;
            default:
                super.t(vo9Var, i);
                break;
        }
    }

    @Override // jtc, zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        z6c z6cVar;
        z6c z6cVar2;
        z6c z6cVar3;
        z6c z6cVar4;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = d7c.F6;
                    z6cVar = ((e) fcVar).resourceProvider;
                    tr5 tr5Var = new tr5(parentActivity, i2, 21, 0, false, z6cVar);
                    tr5Var.setHeight(25);
                    break;
                }
            case 1:
                pj1 pj1Var = (pj1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = pj1Var.getParentActivity();
                    int i3 = d7c.F6;
                    z6cVar2 = ((e) pj1Var).resourceProvider;
                    tr5 tr5Var2 = new tr5(parentActivity2, i3, 21, 0, false, z6cVar2);
                    tr5Var2.setHeight(25);
                    break;
                }
            case 3:
                yt9 yt9Var = (yt9) obj;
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
                eib eibVar = (eib) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = eibVar.getParentActivity();
                    int i4 = d7c.F6;
                    z6cVar3 = ((e) eibVar).resourceProvider;
                    tr5 tr5Var3 = new tr5(parentActivity3, i4, 21, 0, false, z6cVar3);
                    tr5Var3.setHeight(25);
                    break;
                }
            case 5:
                x0c x0cVar = (x0c) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = x0cVar.getParentActivity();
                    int i5 = d7c.F6;
                    z6cVar4 = ((e) x0cVar).resourceProvider;
                    tr5 tr5Var4 = new tr5(parentActivity4, i5, 21, 0, false, z6cVar4);
                    tr5Var4.setHeight(25);
                    break;
                }
            case 6:
                vtc vtcVar = (vtc) obj;
                if (i != 0) {
                    break;
                } else {
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // jtc, zn9
    public final void y(vo9 vo9Var) {
        nm6 nm6Var;
        sm6 sm6Var;
        switch (this.T) {
            case 2:
                super.y(vo9Var);
                yk8 yk8Var = (yk8) this.U;
                if (yk8Var.H) {
                    View view = vo9Var.a;
                    if ((view instanceof nm6) && (sm6Var = (nm6Var = (nm6) view).O) != null && sm6Var.a == yk8Var.y) {
                        nm6Var.a();
                        yk8Var.H = false;
                        break;
                    }
                }
                break;
            default:
                super.y(vo9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(ed5 ed5Var, un9 un9Var, Activity activity, int i, int i2, vwc vwcVar, z6c z6cVar, byte b) {
        super(un9Var, activity, i, i2, true, vwcVar, z6cVar);
        this.T = b;
        this.U = ed5Var;
    }
}
