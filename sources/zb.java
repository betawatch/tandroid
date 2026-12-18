// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zb extends ksc {
    public final /* synthetic */ byte T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(KeyEvent.Callback callback, bn9 bn9Var, Context context, int i, rvc rvcVar, f6c f6cVar, byte b) {
        super(bn9Var, context, i, 0, false, rvcVar, f6cVar);
        this.T = b;
        this.U = callback;
    }

    @Override // ksc, gn9
    public final void t(co9 co9Var, int i) {
        hl6 hl6Var;
        ml6 ml6Var;
        switch (this.T) {
            case 2:
                super.t(co9Var, i);
                mk8 mk8Var = (mk8) this.U;
                if (mk8Var.H) {
                    View view = co9Var.a;
                    if ((view instanceof hl6) && (ml6Var = (hl6Var = (hl6) view).O) != null && ml6Var.a == mk8Var.y) {
                        hl6Var.a();
                        mk8Var.H = false;
                        break;
                    }
                }
                break;
            default:
                super.t(co9Var, i);
                break;
        }
    }

    @Override // ksc, gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        f6c f6cVar;
        f6c f6cVar2;
        f6c f6cVar3;
        f6c f6cVar4;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = fcVar.getParentActivity();
                    int i2 = j6c.F6;
                    f6cVar = ((e) fcVar).resourceProvider;
                    qq5 qq5Var = new qq5(parentActivity, i2, 21, 0, false, f6cVar);
                    qq5Var.setHeight(25);
                    break;
                }
            case 1:
                ti1 ti1Var = (ti1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = ti1Var.getParentActivity();
                    int i3 = j6c.F6;
                    f6cVar2 = ((e) ti1Var).resourceProvider;
                    qq5 qq5Var2 = new qq5(parentActivity2, i3, 21, 0, false, f6cVar2);
                    qq5Var2.setHeight(25);
                    break;
                }
            case 3:
                ht9 ht9Var = (ht9) obj;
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
                fhb fhbVar = (fhb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = fhbVar.getParentActivity();
                    int i4 = j6c.F6;
                    f6cVar3 = ((e) fhbVar).resourceProvider;
                    qq5 qq5Var3 = new qq5(parentActivity3, i4, 21, 0, false, f6cVar3);
                    qq5Var3.setHeight(25);
                    break;
                }
            case 5:
                c0c c0cVar = (c0c) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = c0cVar.getParentActivity();
                    int i5 = j6c.F6;
                    f6cVar4 = ((e) c0cVar).resourceProvider;
                    qq5 qq5Var4 = new qq5(parentActivity4, i5, 21, 0, false, f6cVar4);
                    qq5Var4.setHeight(25);
                    break;
                }
            case 6:
                wsc wscVar = (wsc) obj;
                if (i != 0) {
                    break;
                } else {
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // ksc, gn9
    public final void y(co9 co9Var) {
        hl6 hl6Var;
        ml6 ml6Var;
        switch (this.T) {
            case 2:
                super.y(co9Var);
                mk8 mk8Var = (mk8) this.U;
                if (mk8Var.H) {
                    View view = co9Var.a;
                    if ((view instanceof hl6) && (ml6Var = (hl6Var = (hl6) view).O) != null && ml6Var.a == mk8Var.y) {
                        hl6Var.a();
                        mk8Var.H = false;
                        break;
                    }
                }
                break;
            default:
                super.y(co9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb(yb5 yb5Var, bn9 bn9Var, Activity activity, int i, int i2, rvc rvcVar, f6c f6cVar, byte b) {
        super(bn9Var, activity, i, i2, true, rvcVar, f6cVar);
        this.T = b;
        this.U = yb5Var;
    }
}
