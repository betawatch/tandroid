// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vb extends ccc {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(KeyEvent.Callback callback, l99 l99Var, Context context, int i, zec zecVar, kqb kqbVar, byte b) {
        super(l99Var, context, i, 0, false, zecVar, kqbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override // ccc, r99
    public final void t(na9 na9Var, int i) {
        la6 la6Var;
        qa6 qa6Var;
        switch (this.Q) {
            case 2:
                super.t(na9Var, i);
                a78 a78Var = (a78) this.R;
                if (a78Var.E) {
                    View view = na9Var.a;
                    if ((view instanceof la6) && (qa6Var = (la6Var = (la6) view).L) != null && qa6Var.a == a78Var.y) {
                        la6Var.a();
                        a78Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.t(na9Var, i);
                break;
        }
    }

    @Override // ccc, r99
    public final na9 x(ViewGroup viewGroup, int i) {
        kqb kqbVar;
        kqb kqbVar2;
        kqb kqbVar3;
        kqb kqbVar4;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                bc bcVar = (bc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = bcVar.getParentActivity();
                    int i2 = pqb.L6;
                    kqbVar = ((e) bcVar).resourceProvider;
                    kg5 kg5Var = new kg5(parentActivity, i2, 21, 0, false, kqbVar);
                    kg5Var.setHeight(25);
                    break;
                }
            case 1:
                pg1 pg1Var = (pg1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = pg1Var.getParentActivity();
                    int i3 = pqb.L6;
                    kqbVar2 = ((e) pg1Var).resourceProvider;
                    kg5 kg5Var2 = new kg5(parentActivity2, i3, 21, 0, false, kqbVar2);
                    kg5Var2.setHeight(25);
                    break;
                }
            case 3:
                wf9 wf9Var = (wf9) obj;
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
                b2b b2bVar = (b2b) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = b2bVar.getParentActivity();
                    int i4 = pqb.L6;
                    kqbVar3 = ((e) b2bVar).resourceProvider;
                    kg5 kg5Var3 = new kg5(parentActivity3, i4, 21, 0, false, kqbVar3);
                    kg5Var3.setHeight(25);
                    break;
                }
            case 5:
                ikb ikbVar = (ikb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = ikbVar.getParentActivity();
                    int i5 = pqb.L6;
                    kqbVar4 = ((e) ikbVar).resourceProvider;
                    kg5 kg5Var4 = new kg5(parentActivity4, i5, 21, 0, false, kqbVar4);
                    kg5Var4.setHeight(25);
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // ccc, r99
    public final void y(na9 na9Var) {
        la6 la6Var;
        qa6 qa6Var;
        switch (this.Q) {
            case 2:
                super.y(na9Var);
                a78 a78Var = (a78) this.R;
                if (a78Var.E) {
                    View view = na9Var.a;
                    if ((view instanceof la6) && (qa6Var = (la6Var = (la6) view).L) != null && qa6Var.a == a78Var.y) {
                        la6Var.a();
                        a78Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.y(na9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(j25 j25Var, l99 l99Var, Activity activity, int i, int i2, zec zecVar, kqb kqbVar, byte b) {
        super(l99Var, activity, i, i2, true, zecVar, kqbVar);
        this.Q = b;
        this.R = j25Var;
    }
}
