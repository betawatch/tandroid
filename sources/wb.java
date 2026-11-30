// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wb extends jdc {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(KeyEvent.Callback callback, ra9 ra9Var, Context context, int i, ggc ggcVar, trb trbVar, byte b) {
        super(ra9Var, context, i, 0, false, ggcVar, trbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override // jdc, xa9
    public final void t(ub9 ub9Var, int i) {
        qb6 qb6Var;
        vb6 vb6Var;
        switch (this.Q) {
            case 2:
                super.t(ub9Var, i);
                h88 h88Var = (h88) this.R;
                if (h88Var.E) {
                    View view = ub9Var.a;
                    if ((view instanceof qb6) && (vb6Var = (qb6Var = (qb6) view).L) != null && vb6Var.a == h88Var.y) {
                        qb6Var.a();
                        h88Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.t(ub9Var, i);
                break;
        }
    }

    @Override // jdc, xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        trb trbVar;
        trb trbVar2;
        trb trbVar3;
        trb trbVar4;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                cc ccVar = (cc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = ccVar.getParentActivity();
                    int i2 = xrb.L6;
                    trbVar = ((e) ccVar).resourceProvider;
                    oh5 oh5Var = new oh5(parentActivity, i2, 21, 0, false, trbVar);
                    oh5Var.setHeight(25);
                    break;
                }
            case 1:
                pg1 pg1Var = (pg1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = pg1Var.getParentActivity();
                    int i3 = xrb.L6;
                    trbVar2 = ((e) pg1Var).resourceProvider;
                    oh5 oh5Var2 = new oh5(parentActivity2, i3, 21, 0, false, trbVar2);
                    oh5Var2.setHeight(25);
                    break;
                }
            case 3:
                dh9 dh9Var = (dh9) obj;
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
                h3b h3bVar = (h3b) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = h3bVar.getParentActivity();
                    int i4 = xrb.L6;
                    trbVar3 = ((e) h3bVar).resourceProvider;
                    oh5 oh5Var3 = new oh5(parentActivity3, i4, 21, 0, false, trbVar3);
                    oh5Var3.setHeight(25);
                    break;
                }
            case 5:
                qlb qlbVar = (qlb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = qlbVar.getParentActivity();
                    int i5 = xrb.L6;
                    trbVar4 = ((e) qlbVar).resourceProvider;
                    oh5 oh5Var4 = new oh5(parentActivity4, i5, 21, 0, false, trbVar4);
                    oh5Var4.setHeight(25);
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // jdc, xa9
    public final void y(ub9 ub9Var) {
        qb6 qb6Var;
        vb6 vb6Var;
        switch (this.Q) {
            case 2:
                super.y(ub9Var);
                h88 h88Var = (h88) this.R;
                if (h88Var.E) {
                    View view = ub9Var.a;
                    if ((view instanceof qb6) && (vb6Var = (qb6Var = (qb6) view).L) != null && vb6Var.a == h88Var.y) {
                        qb6Var.a();
                        h88Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.y(ub9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(e35 e35Var, ra9 ra9Var, Activity activity, int i, int i2, ggc ggcVar, trb trbVar, byte b) {
        super(ra9Var, activity, i, i2, true, ggcVar, trbVar);
        this.Q = b;
        this.R = e35Var;
    }
}
