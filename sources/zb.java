// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zb extends kce {
    public final /* synthetic */ byte T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(KeyEvent.Callback callback, pn9 pn9Var, Context context, int i, xfe xfeVar, bqd bqdVar, byte b) {
        super(pn9Var, context, i, 0, false, xfeVar, bqdVar);
        this.T = b;
        this.U = callback;
    }

    @Override // kce, un9
    public final void t(qo9 qo9Var, int i) {
        hm6 hm6Var;
        mm6 mm6Var;
        switch (this.T) {
            case 2:
                super.t(qo9Var, i);
                tk8 tk8Var = (tk8) this.U;
                if (tk8Var.H) {
                    View view = qo9Var.a;
                    if ((view instanceof hm6) && (mm6Var = (hm6Var = (hm6) view).O) != null && mm6Var.a == tk8Var.y) {
                        hm6Var.a();
                        tk8Var.H = false;
                        break;
                    }
                }
                break;
            default:
                super.t(qo9Var, i);
                break;
        }
    }

    @Override // kce, un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        bqd bqdVar;
        bqd bqdVar2;
        bqd bqdVar3;
        bqd bqdVar4;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = fqd.F6;
                    bqdVar = ((e) fcVar).resourceProvider;
                    mr5 mr5Var = new mr5(parentActivity, i2, 21, 0, false, bqdVar);
                    mr5Var.setHeight(25);
                    break;
                }
            case 1:
                kj1 kj1Var = (kj1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = kj1Var.getParentActivity();
                    int i3 = fqd.F6;
                    bqdVar2 = ((e) kj1Var).resourceProvider;
                    mr5 mr5Var2 = new mr5(parentActivity2, i3, 21, 0, false, bqdVar2);
                    mr5Var2.setHeight(25);
                    break;
                }
            case 3:
                ut9 ut9Var = (ut9) obj;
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
                xhb xhbVar = (xhb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = xhbVar.getParentActivity();
                    int i4 = fqd.F6;
                    bqdVar3 = ((e) xhbVar).resourceProvider;
                    mr5 mr5Var3 = new mr5(parentActivity3, i4, 21, 0, false, bqdVar3);
                    mr5Var3.setHeight(25);
                    break;
                }
            case 5:
                zjd zjdVar = (zjd) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = zjdVar.getParentActivity();
                    int i5 = fqd.F6;
                    bqdVar4 = ((e) zjdVar).resourceProvider;
                    mr5 mr5Var4 = new mr5(parentActivity4, i5, 21, 0, false, bqdVar4);
                    mr5Var4.setHeight(25);
                    break;
                }
            case 6:
                wce wceVar = (wce) obj;
                if (i != 0) {
                    break;
                } else {
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // kce, un9
    public final void y(qo9 qo9Var) {
        hm6 hm6Var;
        mm6 mm6Var;
        switch (this.T) {
            case 2:
                super.y(qo9Var);
                tk8 tk8Var = (tk8) this.U;
                if (tk8Var.H) {
                    View view = qo9Var.a;
                    if ((view instanceof hm6) && (mm6Var = (hm6Var = (hm6) view).O) != null && mm6Var.a == tk8Var.y) {
                        hm6Var.a();
                        tk8Var.H = false;
                        break;
                    }
                }
                break;
            default:
                super.y(qo9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(ad5 ad5Var, pn9 pn9Var, Activity activity, int i, int i2, xfe xfeVar, bqd bqdVar, byte b) {
        super(pn9Var, activity, i, i2, true, xfeVar, bqdVar);
        this.T = b;
        this.U = ad5Var;
    }
}
