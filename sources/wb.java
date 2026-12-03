// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class wb extends lfc {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(KeyEvent.Callback callback, mc9 mc9Var, Context context, int i, jic jicVar, stb stbVar, byte b) {
        super(mc9Var, context, i, 0, false, jicVar, stbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override // lfc, sc9
    public final void t(pd9 pd9Var, int i) {
        jd6 jd6Var;
        od6 od6Var;
        switch (this.Q) {
            case 2:
                super.t(pd9Var, i);
                ba8 ba8Var = (ba8) this.R;
                if (ba8Var.E) {
                    View view = pd9Var.a;
                    if ((view instanceof jd6) && (od6Var = (jd6Var = (jd6) view).L) != null && od6Var.a == ba8Var.y) {
                        jd6Var.a();
                        ba8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.t(pd9Var, i);
                break;
        }
    }

    @Override // lfc, sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        stb stbVar;
        stb stbVar2;
        stb stbVar3;
        stb stbVar4;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                cc ccVar = (cc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = ccVar.getParentActivity();
                    int i2 = wtb.L6;
                    stbVar = ((e) ccVar).resourceProvider;
                    hj5 hj5Var = new hj5(parentActivity, i2, 21, 0, false, stbVar);
                    hj5Var.setHeight(25);
                    break;
                }
            case 1:
                ph1 ph1Var = (ph1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = ph1Var.getParentActivity();
                    int i3 = wtb.L6;
                    stbVar2 = ((e) ph1Var).resourceProvider;
                    hj5 hj5Var2 = new hj5(parentActivity2, i3, 21, 0, false, stbVar2);
                    hj5Var2.setHeight(25);
                    break;
                }
            case 3:
                xi9 xi9Var = (xi9) obj;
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
                f5b f5bVar = (f5b) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = f5bVar.getParentActivity();
                    int i4 = wtb.L6;
                    stbVar3 = ((e) f5bVar).resourceProvider;
                    hj5 hj5Var3 = new hj5(parentActivity3, i4, 21, 0, false, stbVar3);
                    hj5Var3.setHeight(25);
                    break;
                }
            case 5:
                pnb pnbVar = (pnb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = pnbVar.getParentActivity();
                    int i5 = wtb.L6;
                    stbVar4 = ((e) pnbVar).resourceProvider;
                    hj5 hj5Var4 = new hj5(parentActivity4, i5, 21, 0, false, stbVar4);
                    hj5Var4.setHeight(25);
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // lfc, sc9
    public final void y(pd9 pd9Var) {
        jd6 jd6Var;
        od6 od6Var;
        switch (this.Q) {
            case 2:
                super.y(pd9Var);
                ba8 ba8Var = (ba8) this.R;
                if (ba8Var.E) {
                    View view = pd9Var.a;
                    if ((view instanceof jd6) && (od6Var = (jd6Var = (jd6) view).L) != null && od6Var.a == ba8Var.y) {
                        jd6Var.a();
                        ba8Var.E = false;
                        break;
                    }
                }
                break;
            default:
                super.y(pd9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(x45 x45Var, mc9 mc9Var, Activity activity, int i, int i2, jic jicVar, stb stbVar, byte b) {
        super(mc9Var, activity, i, i2, true, jicVar, stbVar);
        this.Q = b;
        this.R = x45Var;
    }
}
