// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        id6 id6Var;
        nd6 nd6Var;
        switch (this.Q) {
            case 2:
                super.t(pd9Var, i);
                ba8 ba8Var = (ba8) this.R;
                if (ba8Var.E) {
                    View view = pd9Var.a;
                    if ((view instanceof id6) && (nd6Var = (id6Var = (id6) view).L) != null && nd6Var.a == ba8Var.y) {
                        id6Var.a();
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
                    int i2 = xtb.L6;
                    stbVar = ((e) ccVar).resourceProvider;
                    gj5 gj5Var = new gj5(parentActivity, i2, 21, 0, false, stbVar);
                    gj5Var.setHeight(25);
                    break;
                }
            case 1:
                oh1 oh1Var = (oh1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = oh1Var.getParentActivity();
                    int i3 = xtb.L6;
                    stbVar2 = ((e) oh1Var).resourceProvider;
                    gj5 gj5Var2 = new gj5(parentActivity2, i3, 21, 0, false, stbVar2);
                    gj5Var2.setHeight(25);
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
                    int i4 = xtb.L6;
                    stbVar3 = ((e) f5bVar).resourceProvider;
                    gj5 gj5Var3 = new gj5(parentActivity3, i4, 21, 0, false, stbVar3);
                    gj5Var3.setHeight(25);
                    break;
                }
            case 5:
                pnb pnbVar = (pnb) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = pnbVar.getParentActivity();
                    int i5 = xtb.L6;
                    stbVar4 = ((e) pnbVar).resourceProvider;
                    gj5 gj5Var4 = new gj5(parentActivity4, i5, 21, 0, false, stbVar4);
                    gj5Var4.setHeight(25);
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // lfc, sc9
    public final void y(pd9 pd9Var) {
        id6 id6Var;
        nd6 nd6Var;
        switch (this.Q) {
            case 2:
                super.y(pd9Var);
                ba8 ba8Var = (ba8) this.R;
                if (ba8Var.E) {
                    View view = pd9Var.a;
                    if ((view instanceof id6) && (nd6Var = (id6Var = (id6) view).L) != null && nd6Var.a == ba8Var.y) {
                        id6Var.a();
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
    public /* synthetic */ wb(w45 w45Var, mc9 mc9Var, Activity activity, int i, int i2, jic jicVar, stb stbVar, byte b) {
        super(mc9Var, activity, i, i2, true, jicVar, stbVar);
        this.Q = b;
        this.R = w45Var;
    }
}
