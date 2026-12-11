// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yb extends rhc {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(KeyEvent.Callback callback, ye9 ye9Var, Context context, int i, qkc qkcVar, ewb ewbVar, byte b) {
        super(ye9Var, context, i, 0, false, qkcVar, ewbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override // rhc, df9
    public final void t(zf9 zf9Var, int i) {
        cf6 cf6Var;
        hf6 hf6Var;
        switch (this.Q) {
            case 2:
                super.t(zf9Var, i);
                nc8 nc8Var = (nc8) this.R;
                if (nc8Var.E) {
                    View view = zf9Var.a;
                    if ((view instanceof cf6) && (hf6Var = (cf6Var = (cf6) view).L) != null && hf6Var.a == nc8Var.y) {
                        cf6Var.a();
                        nc8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.t(zf9Var, i);
                break;
        }
    }

    @Override // rhc, df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ewb ewbVar;
        ewb ewbVar2;
        ewb ewbVar3;
        ewb ewbVar4;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                ec ecVar = (ec) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = ecVar.getParentActivity();
                    int i2 = jwb.L6;
                    ewbVar = ((e) ecVar).resourceProvider;
                    yk5 yk5Var = new yk5(parentActivity, i2, 21, 0, false, ewbVar);
                    yk5Var.setHeight(25);
                    break;
                }
            case 1:
                wh1 wh1Var = (wh1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = wh1Var.getParentActivity();
                    int i3 = jwb.L6;
                    ewbVar2 = ((e) wh1Var).resourceProvider;
                    yk5 yk5Var2 = new yk5(parentActivity2, i3, 21, 0, false, ewbVar2);
                    yk5Var2.setHeight(25);
                    break;
                }
            case 3:
                al9 al9Var = (al9) obj;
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
                t7b t7bVar = (t7b) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = t7bVar.getParentActivity();
                    int i4 = jwb.L6;
                    ewbVar3 = ((e) t7bVar).resourceProvider;
                    yk5 yk5Var3 = new yk5(parentActivity3, i4, 21, 0, false, ewbVar3);
                    yk5Var3.setHeight(25);
                    break;
                }
            case 5:
                cqb cqbVar = (cqb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = cqbVar.getParentActivity();
                    int i5 = jwb.L6;
                    ewbVar4 = ((e) cqbVar).resourceProvider;
                    yk5 yk5Var4 = new yk5(parentActivity4, i5, 21, 0, false, ewbVar4);
                    yk5Var4.setHeight(25);
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // rhc, df9
    public final void y(zf9 zf9Var) {
        cf6 cf6Var;
        hf6 hf6Var;
        switch (this.Q) {
            case 2:
                super.y(zf9Var);
                nc8 nc8Var = (nc8) this.R;
                if (nc8Var.E) {
                    View view = zf9Var.a;
                    if ((view instanceof cf6) && (hf6Var = (cf6Var = (cf6) view).L) != null && hf6Var.a == nc8Var.y) {
                        cf6Var.a();
                        nc8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.y(zf9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(p65 p65Var, ye9 ye9Var, Activity activity, int i, int i2, qkc qkcVar, ewb ewbVar, byte b) {
        super(ye9Var, activity, i, i2, true, qkcVar, ewbVar);
        this.Q = b;
        this.R = p65Var;
    }
}
