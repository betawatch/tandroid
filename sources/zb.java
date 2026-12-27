// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zb extends wde {
    public final /* synthetic */ byte T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(KeyEvent.Callback callback, oo9 oo9Var, Context context, int i, jhe jheVar, krd krdVar, byte b) {
        super(oo9Var, context, i, 0, false, jheVar, krdVar);
        this.T = b;
        this.U = callback;
    }

    @Override // wde, to9
    public final void t(pp9 pp9Var, int i) {
        jm6 jm6Var;
        om6 om6Var;
        switch (this.T) {
            case 2:
                super.t(pp9Var, i);
                tl8 tl8Var = (tl8) this.U;
                if (tl8Var.H) {
                    View view = pp9Var.a;
                    if ((view instanceof jm6) && (om6Var = (jm6Var = (jm6) view).O) != null && om6Var.a == tl8Var.y) {
                        jm6Var.a();
                        tl8Var.H = false;
                        break;
                    }
                }
                break;
            default:
                super.t(pp9Var, i);
                break;
        }
    }

    @Override // wde, to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        krd krdVar;
        krd krdVar2;
        krd krdVar3;
        krd krdVar4;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = ord.F6;
                    krdVar = ((e) fcVar).resourceProvider;
                    or5 or5Var = new or5(parentActivity, i2, 21, 0, false, krdVar);
                    or5Var.setHeight(25);
                    break;
                }
            case 1:
                lj1 lj1Var = (lj1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = lj1Var.getParentActivity();
                    int i3 = ord.F6;
                    krdVar2 = ((e) lj1Var).resourceProvider;
                    or5 or5Var2 = new or5(parentActivity2, i3, 21, 0, false, krdVar2);
                    or5Var2.setHeight(25);
                    break;
                }
            case 3:
                tu9 tu9Var = (tu9) obj;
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
                wib wibVar = (wib) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = wibVar.getParentActivity();
                    int i4 = ord.F6;
                    krdVar3 = ((e) wibVar).resourceProvider;
                    or5 or5Var3 = new or5(parentActivity3, i4, 21, 0, false, krdVar3);
                    or5Var3.setHeight(25);
                    break;
                }
            case 5:
                ild ildVar = (ild) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = ildVar.getParentActivity();
                    int i5 = ord.F6;
                    krdVar4 = ((e) ildVar).resourceProvider;
                    or5 or5Var4 = new or5(parentActivity4, i5, 21, 0, false, krdVar4);
                    or5Var4.setHeight(25);
                    break;
                }
            case 6:
                iee ieeVar = (iee) obj;
                if (i != 0) {
                    break;
                } else {
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // wde, to9
    public final void y(pp9 pp9Var) {
        jm6 jm6Var;
        om6 om6Var;
        switch (this.T) {
            case 2:
                super.y(pp9Var);
                tl8 tl8Var = (tl8) this.U;
                if (tl8Var.H) {
                    View view = pp9Var.a;
                    if ((view instanceof jm6) && (om6Var = (jm6Var = (jm6) view).O) != null && om6Var.a == tl8Var.y) {
                        jm6Var.a();
                        tl8Var.H = false;
                        break;
                    }
                }
                break;
            default:
                super.y(pp9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(bd5 bd5Var, oo9 oo9Var, Activity activity, int i, int i2, jhe jheVar, krd krdVar, byte b) {
        super(oo9Var, activity, i, i2, true, jheVar, krdVar);
        this.T = b;
        this.U = bd5Var;
    }
}
