// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wb extends ncc {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(KeyEvent.Callback callback, u99 u99Var, Context context, int i, kfc kfcVar, wqb wqbVar, byte b) {
        super(u99Var, context, i, 0, false, kfcVar, wqbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override // ncc, aa9
    public final void t(xa9 xa9Var, int i) {
        hb6 hb6Var;
        mb6 mb6Var;
        switch (this.Q) {
            case 2:
                super.t(xa9Var, i);
                k78 k78Var = (k78) this.R;
                if (k78Var.E) {
                    View view = xa9Var.a;
                    if ((view instanceof hb6) && (mb6Var = (hb6Var = (hb6) view).L) != null && mb6Var.a == k78Var.y) {
                        hb6Var.a();
                        k78Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.t(xa9Var, i);
                break;
        }
    }

    @Override // ncc, aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        wqb wqbVar;
        wqb wqbVar2;
        wqb wqbVar3;
        wqb wqbVar4;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                cc ccVar = (cc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = ccVar.getParentActivity();
                    int i2 = brb.L6;
                    wqbVar = ((e) ccVar).resourceProvider;
                    fh5 fh5Var = new fh5(parentActivity, i2, 21, 0, false, wqbVar);
                    fh5Var.setHeight(25);
                    break;
                }
            case 1:
                nh1 nh1Var = (nh1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = nh1Var.getParentActivity();
                    int i3 = brb.L6;
                    wqbVar2 = ((e) nh1Var).resourceProvider;
                    fh5 fh5Var2 = new fh5(parentActivity2, i3, 21, 0, false, wqbVar2);
                    fh5Var2.setHeight(25);
                    break;
                }
            case 3:
                gg9 gg9Var = (gg9) obj;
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
                h2b h2bVar = (h2b) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = h2bVar.getParentActivity();
                    int i4 = brb.L6;
                    wqbVar3 = ((e) h2bVar).resourceProvider;
                    fh5 fh5Var3 = new fh5(parentActivity3, i4, 21, 0, false, wqbVar3);
                    fh5Var3.setHeight(25);
                    break;
                }
            case 5:
                tkb tkbVar = (tkb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = tkbVar.getParentActivity();
                    int i5 = brb.L6;
                    wqbVar4 = ((e) tkbVar).resourceProvider;
                    fh5 fh5Var4 = new fh5(parentActivity4, i5, 21, 0, false, wqbVar4);
                    fh5Var4.setHeight(25);
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // ncc, aa9
    public final void y(xa9 xa9Var) {
        hb6 hb6Var;
        mb6 mb6Var;
        switch (this.Q) {
            case 2:
                super.y(xa9Var);
                k78 k78Var = (k78) this.R;
                if (k78Var.E) {
                    View view = xa9Var.a;
                    if ((view instanceof hb6) && (mb6Var = (hb6Var = (hb6) view).L) != null && mb6Var.a == k78Var.y) {
                        hb6Var.a();
                        k78Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.y(xa9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(e35 e35Var, u99 u99Var, Activity activity, int i, int i2, kfc kfcVar, wqb wqbVar, byte b) {
        super(u99Var, activity, i, i2, true, kfcVar, wqbVar);
        this.Q = b;
        this.R = e35Var;
    }
}
