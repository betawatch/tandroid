// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xb extends o4f {
    public final /* synthetic */ byte T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(gza gzaVar, kf9 kf9Var, Context context, int i, xq8 xq8Var, wie wieVar) {
        super(kf9Var, context, i, 0, true, xq8Var, wieVar);
        this.T = (byte) 4;
        this.U = gzaVar;
    }

    @Override // o4f, of9
    public final void t(kg9 kg9Var, int i) {
        dg6 dg6Var;
        ig6 ig6Var;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 2:
                super.t(kg9Var, i);
                qd8 qd8Var = (qd8) obj;
                if (qd8Var.H) {
                    View view = kg9Var.a;
                    if ((view instanceof dg6) && (ig6Var = (dg6Var = (dg6) view).O) != null && ig6Var.a == qd8Var.y) {
                        dg6Var.a();
                        qd8Var.H = false;
                        break;
                    }
                }
                break;
            case 3:
            default:
                super.t(kg9Var, i);
                break;
            case 4:
                super.t(kg9Var, i);
                View view2 = kg9Var.a;
                if (view2 instanceof eza) {
                    eza ezaVar = (eza) view2;
                    cza czaVar = ezaVar.w;
                    boolean W0 = ((gza) obj).W0(czaVar);
                    ezaVar.c.f(W0, false);
                    ezaVar.r.a(W0, false);
                    ezaVar.setOnClickListener(new zx8(this, czaVar, (byte) 19));
                    break;
                }
                break;
        }
    }

    @Override // o4f, of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        wie wieVar;
        wie wieVar2;
        wie wieVar3;
        wie wieVar4;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 0:
                dc dcVar = (dc) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity = dcVar.getParentActivity();
                    int i2 = aje.F6;
                    wieVar = ((e) dcVar).resourceProvider;
                    zl5 zl5Var = new zl5(parentActivity, i2, 21, 0, false, wieVar);
                    zl5Var.setHeight(25);
                    break;
                }
            case 1:
                ai1 ai1Var = (ai1) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity2 = ai1Var.getParentActivity();
                    int i3 = aje.F6;
                    wieVar2 = ((e) ai1Var).resourceProvider;
                    zl5 zl5Var2 = new zl5(parentActivity2, i3, 21, 0, false, wieVar2);
                    zl5Var2.setHeight(25);
                    break;
                }
            case 3:
                nl9 nl9Var = (nl9) obj;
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
                s7b s7bVar = (s7b) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity3 = s7bVar.getParentActivity();
                    int i4 = aje.F6;
                    wieVar3 = ((e) s7bVar).resourceProvider;
                    zl5 zl5Var3 = new zl5(parentActivity3, i4, 21, 0, false, wieVar3);
                    zl5Var3.setHeight(25);
                    break;
                }
            case 6:
                ade adeVar = (ade) obj;
                if (i != 42) {
                    break;
                } else {
                    Activity parentActivity4 = adeVar.getParentActivity();
                    int i5 = aje.F6;
                    wieVar4 = ((e) adeVar).resourceProvider;
                    zl5 zl5Var4 = new zl5(parentActivity4, i5, 21, 0, false, wieVar4);
                    zl5Var4.setHeight(25);
                    break;
                }
            case 7:
                a5f a5fVar = (a5f) obj;
                if (i != 0) {
                    break;
                } else {
                    break;
                }
        }
        return super.x(viewGroup, i);
    }

    @Override // o4f, of9
    public final void y(kg9 kg9Var) {
        dg6 dg6Var;
        ig6 ig6Var;
        switch (this.T) {
            case 2:
                super.y(kg9Var);
                qd8 qd8Var = (qd8) this.U;
                if (qd8Var.H) {
                    View view = kg9Var.a;
                    if ((view instanceof dg6) && (ig6Var = (dg6Var = (dg6) view).O) != null && ig6Var.a == qd8Var.y) {
                        dg6Var.a();
                        qd8Var.H = false;
                        break;
                    }
                }
                break;
            default:
                super.y(kg9Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb(KeyEvent.Callback callback, kf9 kf9Var, Context context, int i, w7f w7fVar, wie wieVar, byte b) {
        super(kf9Var, context, i, 0, false, w7fVar, wieVar);
        this.T = b;
        this.U = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb(y85 y85Var, kf9 kf9Var, Activity activity, int i, int i2, w7f w7fVar, wie wieVar, byte b) {
        super(kf9Var, activity, i, i2, true, w7fVar, wieVar);
        this.T = b;
        this.U = y85Var;
    }
}
