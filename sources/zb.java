// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class zb extends jmc {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(KeyEvent.Callback callback, bi9 bi9Var, Context context, int i, vpc vpcVar, k0c k0cVar, byte b) {
        super(bi9Var, context, i, 0, false, vpcVar, k0cVar);
        this.Q = b;
        this.R = callback;
    }

    @Override // jmc, gi9
    public final void t(cj9 cj9Var, int i) {
        pg6 pg6Var;
        ug6 ug6Var;
        switch (this.Q) {
            case 2:
                super.t(cj9Var, i);
                kf8 kf8Var = (kf8) this.R;
                if (kf8Var.E) {
                    View view = cj9Var.a;
                    if ((view instanceof pg6) && (ug6Var = (pg6Var = (pg6) view).L) != null && ug6Var.a == kf8Var.y) {
                        pg6Var.a();
                        kf8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.t(cj9Var, i);
                break;
        }
    }

    @Override // jmc, gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        k0c k0cVar;
        k0c k0cVar2;
        k0c k0cVar3;
        k0c k0cVar4;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = p0c.F6;
                    k0cVar = ((e) fcVar).resourceProvider;
                    jm5 jm5Var = new jm5(parentActivity, i2, 21, 0, false, k0cVar);
                    jm5Var.setHeight(25);
                    break;
                }
            case 1:
                wh1 wh1Var = (wh1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = wh1Var.getParentActivity();
                    int i3 = p0c.F6;
                    k0cVar2 = ((e) wh1Var).resourceProvider;
                    jm5 jm5Var2 = new jm5(parentActivity2, i3, 21, 0, false, k0cVar2);
                    jm5Var2.setHeight(25);
                    break;
                }
            case 3:
                go9 go9Var = (go9) obj;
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
                fbb fbbVar = (fbb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = fbbVar.getParentActivity();
                    int i4 = p0c.F6;
                    k0cVar3 = ((e) fbbVar).resourceProvider;
                    jm5 jm5Var3 = new jm5(parentActivity3, i4, 21, 0, false, k0cVar3);
                    jm5Var3.setHeight(25);
                    break;
                }
            case 5:
                hub hubVar = (hub) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = hubVar.getParentActivity();
                    int i5 = p0c.F6;
                    k0cVar4 = ((e) hubVar).resourceProvider;
                    jm5 jm5Var4 = new jm5(parentActivity4, i5, 21, 0, false, k0cVar4);
                    jm5Var4.setHeight(25);
                    break;
                }
            case 6:
                wmc wmcVar = (wmc) obj;
                if (i != 0) {
                    break;
                } else {
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // jmc, gi9
    public final void y(cj9 cj9Var) {
        pg6 pg6Var;
        ug6 ug6Var;
        switch (this.Q) {
            case 2:
                super.y(cj9Var);
                kf8 kf8Var = (kf8) this.R;
                if (kf8Var.E) {
                    View view = cj9Var.a;
                    if ((view instanceof pg6) && (ug6Var = (pg6Var = (pg6) view).L) != null && ug6Var.a == kf8Var.y) {
                        pg6Var.a();
                        kf8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.y(cj9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(s75 s75Var, bi9 bi9Var, Activity activity, int i, int i2, vpc vpcVar, k0c k0cVar, byte b) {
        super(bi9Var, activity, i, i2, true, vpcVar, k0cVar);
        this.Q = b;
        this.R = s75Var;
    }
}
