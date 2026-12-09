// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zb extends bic {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(KeyEvent.Callback callback, hf9 hf9Var, Context context, int i, zkc zkcVar, iwb iwbVar, byte b) {
        super(hf9Var, context, i, 0, false, zkcVar, iwbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override // bic, mf9
    public final void t(ig9 ig9Var, int i) {
        df6 df6Var;
        if6 if6Var;
        switch (this.Q) {
            case 2:
                super.t(ig9Var, i);
                wc8 wc8Var = (wc8) this.R;
                if (wc8Var.E) {
                    View view = ig9Var.a;
                    if ((view instanceof df6) && (if6Var = (df6Var = (df6) view).L) != null && if6Var.a == wc8Var.y) {
                        df6Var.a();
                        wc8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.t(ig9Var, i);
                break;
        }
    }

    @Override // bic, mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        iwb iwbVar;
        iwb iwbVar2;
        iwb iwbVar3;
        iwb iwbVar4;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = nwb.L6;
                    iwbVar = ((e) fcVar).resourceProvider;
                    zk5 zk5Var = new zk5(parentActivity, i2, 21, 0, false, iwbVar);
                    zk5Var.setHeight(25);
                    break;
                }
            case 1:
                yh1 yh1Var = (yh1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = yh1Var.getParentActivity();
                    int i3 = nwb.L6;
                    iwbVar2 = ((e) yh1Var).resourceProvider;
                    zk5 zk5Var2 = new zk5(parentActivity2, i3, 21, 0, false, iwbVar2);
                    zk5Var2.setHeight(25);
                    break;
                }
            case 3:
                il9 il9Var = (il9) obj;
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
                y7b y7bVar = (y7b) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = y7bVar.getParentActivity();
                    int i4 = nwb.L6;
                    iwbVar3 = ((e) y7bVar).resourceProvider;
                    zk5 zk5Var3 = new zk5(parentActivity3, i4, 21, 0, false, iwbVar3);
                    zk5Var3.setHeight(25);
                    break;
                }
            case 5:
                gqb gqbVar = (gqb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = gqbVar.getParentActivity();
                    int i5 = nwb.L6;
                    iwbVar4 = ((e) gqbVar).resourceProvider;
                    zk5 zk5Var4 = new zk5(parentActivity4, i5, 21, 0, false, iwbVar4);
                    zk5Var4.setHeight(25);
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // bic, mf9
    public final void y(ig9 ig9Var) {
        df6 df6Var;
        if6 if6Var;
        switch (this.Q) {
            case 2:
                super.y(ig9Var);
                wc8 wc8Var = (wc8) this.R;
                if (wc8Var.E) {
                    View view = ig9Var.a;
                    if ((view instanceof df6) && (if6Var = (df6Var = (df6) view).L) != null && if6Var.a == wc8Var.y) {
                        df6Var.a();
                        wc8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.y(ig9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(p65 p65Var, hf9 hf9Var, Activity activity, int i, int i2, zkc zkcVar, iwb iwbVar, byte b) {
        super(hf9Var, activity, i, i2, true, zkcVar, iwbVar);
        this.Q = b;
        this.R = p65Var;
    }
}
