// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yb extends hhc {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(KeyEvent.Callback callback, ce9 ce9Var, Context context, int i, fkc fkcVar, nvb nvbVar, byte b) {
        super(ce9Var, context, i, 0, false, fkcVar, nvbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override // hhc, ie9
    public final void t(ef9 ef9Var, int i) {
        yd6 yd6Var;
        de6 de6Var;
        switch (this.Q) {
            case 2:
                super.t(ef9Var, i);
                rb8 rb8Var = (rb8) this.R;
                if (rb8Var.E) {
                    View view = ef9Var.a;
                    if ((view instanceof yd6) && (de6Var = (yd6Var = (yd6) view).L) != null && de6Var.a == rb8Var.y) {
                        yd6Var.a();
                        rb8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.t(ef9Var, i);
                break;
        }
    }

    @Override // hhc, ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        nvb nvbVar;
        nvb nvbVar2;
        nvb nvbVar3;
        nvb nvbVar4;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                ec ecVar = (ec) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = ecVar.getParentActivity();
                    int i2 = svb.L6;
                    nvbVar = ((e) ecVar).resourceProvider;
                    vj5 vj5Var = new vj5(parentActivity, i2, 21, 0, false, nvbVar);
                    vj5Var.setHeight(25);
                    break;
                }
            case 1:
                uh1 uh1Var = (uh1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = uh1Var.getParentActivity();
                    int i3 = svb.L6;
                    nvbVar2 = ((e) uh1Var).resourceProvider;
                    vj5 vj5Var2 = new vj5(parentActivity2, i3, 21, 0, false, nvbVar2);
                    vj5Var2.setHeight(25);
                    break;
                }
            case 3:
                ok9 ok9Var = (ok9) obj;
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
                c7b c7bVar = (c7b) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = c7bVar.getParentActivity();
                    int i4 = svb.L6;
                    nvbVar3 = ((e) c7bVar).resourceProvider;
                    vj5 vj5Var3 = new vj5(parentActivity3, i4, 21, 0, false, nvbVar3);
                    vj5Var3.setHeight(25);
                    break;
                }
            case 5:
                kpb kpbVar = (kpb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = kpbVar.getParentActivity();
                    int i5 = svb.L6;
                    nvbVar4 = ((e) kpbVar).resourceProvider;
                    vj5 vj5Var4 = new vj5(parentActivity4, i5, 21, 0, false, nvbVar4);
                    vj5Var4.setHeight(25);
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // hhc, ie9
    public final void y(ef9 ef9Var) {
        yd6 yd6Var;
        de6 de6Var;
        switch (this.Q) {
            case 2:
                super.y(ef9Var);
                rb8 rb8Var = (rb8) this.R;
                if (rb8Var.E) {
                    View view = ef9Var.a;
                    if ((view instanceof yd6) && (de6Var = (yd6Var = (yd6) view).L) != null && de6Var.a == rb8Var.y) {
                        yd6Var.a();
                        rb8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.y(ef9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(l55 l55Var, ce9 ce9Var, Activity activity, int i, int i2, fkc fkcVar, nvb nvbVar, byte b) {
        super(ce9Var, activity, i, i2, true, fkcVar, nvbVar);
        this.Q = b;
        this.R = l55Var;
    }
}
