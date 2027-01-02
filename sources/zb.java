// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zb extends jgf {
    public final /* synthetic */ byte T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb(mpa mpaVar, a89 a89Var, Context context, int i, uk8 uk8Var, ave aveVar) {
        super(a89Var, context, i, 0, true, uk8Var, aveVar);
        this.T = (byte) 4;
        this.U = mpaVar;
    }

    @Override // jgf, d89
    public final void t(z89 z89Var, int i) {
        ra6 ra6Var;
        wa6 wa6Var;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 2:
                super.t(z89Var, i);
                y78 y78Var = (y78) obj;
                if (y78Var.H) {
                    View view = z89Var.a;
                    if ((view instanceof ra6) && (wa6Var = (ra6Var = (ra6) view).O) != null && wa6Var.a == y78Var.y) {
                        ra6Var.a();
                        y78Var.H = false;
                        break;
                    }
                }
                break;
            case 3:
            default:
                super.t(z89Var, i);
                break;
            case 4:
                super.t(z89Var, i);
                View view2 = z89Var.a;
                if (view2 instanceof kpa) {
                    kpa kpaVar = (kpa) view2;
                    ipa ipaVar = kpaVar.w;
                    boolean W0 = ((mpa) obj).W0(ipaVar);
                    kpaVar.c.f(W0, false);
                    kpaVar.r.a(W0, false);
                    kpaVar.setOnClickListener(new pr8(this, ipaVar, (byte) 18));
                    break;
                }
                break;
        }
    }

    @Override // jgf, d89
    public final z89 x(ViewGroup viewGroup, int i) {
        ave aveVar;
        ave aveVar2;
        ave aveVar3;
        ave aveVar4;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = eve.F6;
                    aveVar = ((e) fcVar).resourceProvider;
                    bh5 bh5Var = new bh5(parentActivity, i2, 21, 0, false, aveVar);
                    bh5Var.setHeight(25);
                    break;
                }
            case 1:
                gh1 gh1Var = (gh1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = gh1Var.getParentActivity();
                    int i3 = eve.F6;
                    aveVar2 = ((e) gh1Var).resourceProvider;
                    bh5 bh5Var2 = new bh5(parentActivity2, i3, 21, 0, false, aveVar2);
                    bh5Var2.setHeight(25);
                    break;
                }
            case 3:
                yd9 yd9Var = (yd9) obj;
                if (i != 0) {
                    if (i != 42) {
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            case 5:
                oxa oxaVar = (oxa) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = oxaVar.getParentActivity();
                    int i4 = eve.F6;
                    aveVar3 = ((e) oxaVar).resourceProvider;
                    bh5 bh5Var3 = new bh5(parentActivity3, i4, 21, 0, false, aveVar3);
                    bh5Var3.setHeight(25);
                    break;
                }
            case 6:
                epe epeVar = (epe) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = epeVar.getParentActivity();
                    int i5 = eve.F6;
                    aveVar4 = ((e) epeVar).resourceProvider;
                    bh5 bh5Var4 = new bh5(parentActivity4, i5, 21, 0, false, aveVar4);
                    bh5Var4.setHeight(25);
                    break;
                }
            case 7:
                tgf tgfVar = (tgf) obj;
                if (i != 0) {
                    break;
                } else {
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // jgf, d89
    public final void y(z89 z89Var) {
        ra6 ra6Var;
        wa6 wa6Var;
        switch (this.T) {
            case 2:
                super.y(z89Var);
                y78 y78Var = (y78) this.U;
                if (y78Var.H) {
                    View view = z89Var.a;
                    if ((view instanceof ra6) && (wa6Var = (ra6Var = (ra6) view).O) != null && wa6Var.a == y78Var.y) {
                        ra6Var.a();
                        y78Var.H = false;
                        break;
                    }
                }
                break;
            default:
                super.y(z89Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(KeyEvent.Callback callback, a89 a89Var, Context context, int i, qjf qjfVar, ave aveVar, byte b) {
        super(a89Var, context, i, 0, false, qjfVar, aveVar);
        this.T = b;
        this.U = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(i45 i45Var, a89 a89Var, Activity activity, int i, int i2, qjf qjfVar, ave aveVar, byte b) {
        super(a89Var, activity, i, i2, true, qjfVar, aveVar);
        this.T = b;
        this.U = i45Var;
    }
}
