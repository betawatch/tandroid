// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zb extends tjc {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(KeyEvent.Callback callback, eg9 eg9Var, Context context, int i, smc smcVar, ayb aybVar, byte b) {
        super(eg9Var, context, i, 0, false, smcVar, aybVar);
        this.Q = b;
        this.R = callback;
    }

    @Override // tjc, jg9
    public final void t(fh9 fh9Var, int i) {
        bg6 bg6Var;
        gg6 gg6Var;
        switch (this.Q) {
            case 2:
                super.t(fh9Var, i);
                td8 td8Var = (td8) this.R;
                if (td8Var.E) {
                    View view = fh9Var.a;
                    if ((view instanceof bg6) && (gg6Var = (bg6Var = (bg6) view).L) != null && gg6Var.a == td8Var.y) {
                        bg6Var.a();
                        td8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.t(fh9Var, i);
                break;
        }
    }

    @Override // tjc, jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        ayb aybVar;
        ayb aybVar2;
        ayb aybVar3;
        ayb aybVar4;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = eyb.F6;
                    aybVar = ((e) fcVar).resourceProvider;
                    wl5 wl5Var = new wl5(parentActivity, i2, 21, 0, false, aybVar);
                    wl5Var.setHeight(25);
                    break;
                }
            case 1:
                zh1 zh1Var = (zh1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = zh1Var.getParentActivity();
                    int i3 = eyb.F6;
                    aybVar2 = ((e) zh1Var).resourceProvider;
                    wl5 wl5Var2 = new wl5(parentActivity2, i3, 21, 0, false, aybVar2);
                    wl5Var2.setHeight(25);
                    break;
                }
            case 3:
                hm9 hm9Var = (hm9) obj;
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
                k9b k9bVar = (k9b) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = k9bVar.getParentActivity();
                    int i4 = eyb.F6;
                    aybVar3 = ((e) k9bVar).resourceProvider;
                    wl5 wl5Var3 = new wl5(parentActivity3, i4, 21, 0, false, aybVar3);
                    wl5Var3.setHeight(25);
                    break;
                }
            case 5:
                yrb yrbVar = (yrb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = yrbVar.getParentActivity();
                    int i5 = eyb.F6;
                    aybVar4 = ((e) yrbVar).resourceProvider;
                    wl5 wl5Var4 = new wl5(parentActivity4, i5, 21, 0, false, aybVar4);
                    wl5Var4.setHeight(25);
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // tjc, jg9
    public final void y(fh9 fh9Var) {
        bg6 bg6Var;
        gg6 gg6Var;
        switch (this.Q) {
            case 2:
                super.y(fh9Var);
                td8 td8Var = (td8) this.R;
                if (td8Var.E) {
                    View view = fh9Var.a;
                    if ((view instanceof bg6) && (gg6Var = (bg6Var = (bg6) view).L) != null && gg6Var.a == td8Var.y) {
                        bg6Var.a();
                        td8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.y(fh9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(i75 i75Var, eg9 eg9Var, Activity activity, int i, int i2, smc smcVar, ayb aybVar, byte b) {
        super(eg9Var, activity, i, i2, true, smcVar, aybVar);
        this.Q = b;
        this.R = i75Var;
    }
}
